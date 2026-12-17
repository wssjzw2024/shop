<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { products } from '../data/product'

const route = useRoute()
const product = computed(() =>
  products.find((item) => item.id === Number(route.params.id)),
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

    <section v-if="product" class="product">
      <img
        class="product-image"
        :src="product.image"
        :alt="product.name"
        @error="handleImageError"
      />
      <h1>{{ product.name }}</h1>
      <p class="price">¥{{ product.price }}</p>
    </section>
    <p v-else>没有找到这个商品。</p>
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
