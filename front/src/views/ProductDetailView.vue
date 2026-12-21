<script setup lang="ts">
import { ref, watch } from 'vue'
import { useRoute } from 'vue-router'
import { fetchProduct, type Product } from '../api/products'

const route = useRoute()
const product = ref<Product | null>(null)
const isLoading = ref(true)
const loadError = ref('')

watch(
  () => route.params.id,
  async (id) => {
    product.value = null
    loadError.value = ''
    isLoading.value = true

    try {
      product.value = await fetchProduct(Number(id))
    } catch {
      loadError.value = '没有找到这个商品，或商品服务暂时不可用。'
    } finally {
      isLoading.value = false
    }
  },
  { immediate: true },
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
    <RouterLink class="back-link" to="/">返回商品列表</RouterLink>

    <p v-if="isLoading" role="status">正在加载商品…</p>
    <p v-else-if="loadError" role="alert">{{ loadError }}</p>
    <section v-else-if="product" class="product">
      <img
        class="product-image"
        :src="product.image"
        :alt="product.name"
        @error="handleImageError"
      />
      <h1>{{ product.name }}</h1>
      <p class="price">¥{{ product.price }}</p>
    </section>
    <p v-else role="alert">商品数据暂时不可用。</p>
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

.back-link {
  display: inline-block;
  margin-bottom: 24px;
  color: #365b48;
}

.product {
  max-width: 640px;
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

.price {
  margin: 0;
  color: #b34d32;
  font-size: 24px;
  font-weight: bold;
}
</style>
