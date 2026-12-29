<script setup lang="ts">
import { computed, onMounted, ref, watch } from 'vue'
import {
  fetchProduct,
  fetchCategories,
  fetchProductPage,
  type Product,
} from '../api/products'
import { useCartStore } from '../stores/cart'

const cart = useCartStore()
const products = ref<Product[]>([])
const cartCatalog = ref(new Map<number, Product>())
const isCartLoading = ref(cart.items.length > 0)
const currentPage = ref(1)
const pageSize = 2
const totalProducts = ref(0)
const totalPages = ref(0)
const isLoading = ref(true)
const loadError = ref('')
let latestProductRequest = 0
const selectedCategoryId = ref<number | null>(null)
const validProducts = computed(() =>
  products.value.filter(
    (product) =>
      Number.isInteger(product.id) &&
      product.id > 0 &&
      Number.isInteger(product.categoryId) &&
      product.categoryId > 0 &&
      product.name.trim().length > 0 &&
      product.category.trim().length > 0 &&
      Number.isFinite(product.price) &&
      product.price >= 0 &&
      product.image.trim().length > 0,
  ),
)
const categories = ref<Awaited<ReturnType<typeof fetchCategories>>>([])
const searchKeyword = ref('')
const cartProducts = computed(() =>
  cart.items.flatMap((item) => {
    const product = cartCatalog.value.get(item.productId)

    return product ? [{ ...product, quantity: item.quantity }] : []
  }),
)

async function loadProducts(page = currentPage.value) {
  const requestId = ++latestProductRequest
  isLoading.value = true
  loadError.value = ''

  try {
    const pageResult = await fetchProductPage(
      page,
      pageSize,
      searchKeyword.value.trim(),
      selectedCategoryId.value,
    )
    if (requestId !== latestProductRequest) {
      return
    }

    products.value = pageResult.items
    for (const product of pageResult.items) {
      cartCatalog.value.set(product.id, product)
    }
    currentPage.value = pageResult.page
    totalProducts.value = pageResult.total
    totalPages.value = pageResult.totalPages
  } catch {
    if (requestId === latestProductRequest) {
      loadError.value = '商品加载失败，请检查后端服务后重试。'
    }
  } finally {
    if (requestId === latestProductRequest) {
      isLoading.value = false
    }
  }
}

onMounted(async () => {
  const categoryResults = await Promise.allSettled([fetchCategories()])
  const categoryResult = categoryResults[0]
  if (categoryResult.status === 'fulfilled') {
    categories.value = categoryResult.value
  }

  await loadProducts(1)

  const missingIds = new Set(
    cart.items.map((item) => item.productId).filter((id) => !cartCatalog.value.has(id)),
  )
  const results = await Promise.allSettled(Array.from(missingIds, fetchProduct))
  for (const result of results) {
    if (result.status === 'fulfilled') {
      cartCatalog.value.set(result.value.id, result.value)
    }
  }
  isCartLoading.value = false
})

watch([searchKeyword, selectedCategoryId], () => {
  loadProducts(1)
})

function changePage(page: number) {
  if (isLoading.value || page < 1 || page > totalPages.value || page === currentPage.value) {
    return
  }

  loadProducts(page)
}
const cartTotal = computed(() =>
  cartProducts.value.reduce((total, item) => total + item.price * item.quantity, 0),
)

function handleImageError(event: Event) {
  const image = event.target as HTMLImageElement

  if (!image.src.endsWith('/favicon.ico')) {
    image.src = '/favicon.ico'
  }
}
</script>

<template>
  <main class="page">
    <h1>欢迎来到我的小店</h1>
    <p class="cart-count">购物车共 {{ cart.itemCount }} 件商品</p>

    <div class="category-filter">
      <label for="category">商品分类</label>
      <select id="category" v-model="selectedCategoryId">
        <option :value="null">全部</option>
        <option v-for="category in categories" :key="category.id" :value="category.id">
          {{ category.name }}
        </option>
      </select>
      <label for="product-search">搜索商品</label>
      <input
        id="product-search"
        v-model="searchKeyword"
        type="search"
        placeholder="输入商品名称"
      />
    </div>

    <p v-if="isLoading" class="empty-state" role="status">正在加载商品…</p>
    <p v-else-if="loadError" class="empty-state" role="alert">{{ loadError }}</p>
    <p v-else-if="products.length === 0" class="empty-state" role="status">
      暂无商品
    </p>
    <p v-else-if="validProducts.length === 0" class="empty-state" role="alert">
      商品数据异常，暂时无法展示
    </p>
    <div v-else-if="validProducts.length > 0" class="product-list">
      <section v-for="product in validProducts" :key="product.id" class="product">
        <img
          class="product-image"
          :src="product.image"
          :alt="product.name"
          @error="handleImageError"
        />
        <p class="category">{{ product.category }}</p>
        <h2>
          <RouterLink :to="`/products/${product.id}`">
            {{ product.name }}
          </RouterLink>
        </h2>
        <p class="price">¥{{ product.price }}</p>
        <button class="add-to-cart" type="button" @click="cart.addProduct(product.id)">
          加入购物车
        </button>
      </section>
    </div>
    <p v-else class="empty-state" role="status">没有找到匹配的商品</p>

    <nav v-if="totalPages > 1" class="pagination" aria-label="商品列表分页">
      <button
        type="button"
        :disabled="isLoading || currentPage === 1"
        @click="changePage(currentPage - 1)"
      >
        上一页
      </button>
      <span>第 {{ currentPage }} / {{ totalPages }} 页，共 {{ totalProducts }} 件商品</span>
      <button
        type="button"
        :disabled="isLoading || currentPage === totalPages"
        @click="changePage(currentPage + 1)"
      >
        下一页
      </button>
    </nav>
    <p v-else-if="totalProducts > 0" class="pagination-summary">
      共 {{ totalProducts }} 件商品
    </p>

    <section class="cart-panel" aria-labelledby="cart-title">
      <h2 id="cart-title">购物车</h2>
      <p v-if="cart.items.length === 0" class="empty-state">购物车还是空的</p>
      <p v-else-if="isCartLoading" class="empty-state" role="status">正在加载购物车商品…</p>
      <p v-else-if="cartProducts.length < cart.items.length" class="empty-state" role="status">
        部分购物车商品暂时无法显示
      </p>
      <ul v-if="cartProducts.length > 0" class="cart-list">
        <li v-for="item in cartProducts" :key="item.id" class="cart-item">
          <div>
            <h3>{{ item.name }}</h3>
            <p>单价：¥{{ item.price }}</p>
            <p>小计：¥{{ (item.price * item.quantity).toFixed(2) }}</p>
          </div>
          <div class="cart-actions">
            <div class="quantity-controls" aria-label="调整商品数量">
              <button
                type="button"
                :disabled="item.quantity === 1"
                :aria-label="`减少${item.name}数量`"
                @click="cart.decreaseProduct(item.id)"
              >
                −
              </button>
              <span>{{ item.quantity }}</span>
              <button
                type="button"
                :aria-label="`增加${item.name}数量`"
                @click="cart.addProduct(item.id)"
              >
                +
              </button>
            </div>
            <button
              class="remove-button"
              type="button"
              @click="cart.removeProduct(item.id)"
            >
              移除
            </button>
          </div>
        </li>
      </ul>
      <p v-if="cartProducts.length > 0" class="cart-total">
        合计：¥{{ cartTotal.toFixed(2) }}
      </p>
    </section>
  </main>
</template>

<style scoped>
.page {
  min-height: 100vh;
  padding: 48px 24px;
  background: #f5f2eb;
  color: #25251f;
  font-family: Arial, sans-serif;
}

h1 {
  margin: 0 0 32px;
  color: #365b48;
}

.cart-count {
  margin: -16px 0 24px;
  color: #72766f;
}

.category-filter {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 24px;
}

.category-filter select,
.category-filter input {
  padding: 8px 12px;
  border: 1px solid #c8cec7;
  border-radius: 6px;
  background: white;
  color: inherit;
  font: inherit;
}

.product-list {
  display: grid;
  max-width: 1100px;
  grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
  gap: 24px;
}

.pagination,
.pagination-summary {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 16px;
  max-width: 1100px;
  margin-top: 24px;
}

.pagination button {
  padding: 8px 12px;
  border: 1px solid #c8cec7;
  border-radius: 6px;
  background: white;
  color: inherit;
  cursor: pointer;
  font: inherit;
}

.pagination button:disabled {
  cursor: not-allowed;
  opacity: 0.45;
}

.pagination-summary {
  color: #72766f;
}

.product {
  padding: 24px;
  border-radius: 12px;
  background: white;
}

.product-image {
  display: block;
  width: 100%;
  aspect-ratio: 4 / 3;
  margin-bottom: 16px;
  border-radius: 8px;
  object-fit: cover;
}

.category {
  margin: 0 0 8px;
  color: #72766f;
}

.product h2 {
  margin: 0 0 12px;
}

.price {
  margin: 0;
  color: #b34d32;
  font-size: 24px;
  font-weight: bold;
}

.add-to-cart {
  margin-top: 16px;
  padding: 10px 16px;
  border: 0;
  border-radius: 6px;
  background: #365b48;
  color: white;
  cursor: pointer;
  font: inherit;
}

.cart-panel {
  max-width: 1100px;
  margin-top: 40px;
  padding: 24px;
  border-radius: 12px;
  background: white;
}

.cart-panel h2 {
  margin: 0 0 16px;
}

.cart-list {
  display: grid;
  gap: 16px;
  margin: 0;
  padding: 0;
  list-style: none;
}

.cart-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 24px;
  padding-top: 16px;
  border-top: 1px solid #e4e7e2;
}

.cart-item h3,
.cart-item p {
  margin: 0;
}

.cart-item p {
  margin-top: 6px;
  color: #72766f;
}

.cart-actions,
.quantity-controls {
  display: flex;
  align-items: center;
  gap: 8px;
}

.quantity-controls button,
.remove-button {
  padding: 6px 10px;
  border: 1px solid #c8cec7;
  border-radius: 6px;
  background: white;
  color: inherit;
  cursor: pointer;
  font: inherit;
}

.quantity-controls button:disabled {
  cursor: not-allowed;
  opacity: 0.45;
}

.remove-button {
  border-color: #b34d32;
  color: #b34d32;
}

.cart-total {
  margin: 20px 0 0;
  padding-top: 16px;
  border-top: 1px solid #e4e7e2;
  color: #b34d32;
  font-size: 20px;
  font-weight: bold;
  text-align: right;
}

@media (max-width: 640px) {
  .page {
    padding: 24px 16px;
  }

  .category-filter {
    align-items: stretch;
    flex-direction: column;
  }

  .category-filter select,
  .category-filter input {
    width: 100%;
    box-sizing: border-box;
  }

  .product-list {
    grid-template-columns: 1fr;
  }

  .pagination {
    flex-wrap: wrap;
    gap: 10px;
  }

  .cart-panel {
    padding: 16px;
  }

  .cart-item {
    align-items: stretch;
    flex-direction: column;
    gap: 16px;
  }

  .cart-actions {
    justify-content: space-between;
  }
}
</style>
