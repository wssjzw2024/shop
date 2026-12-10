<script setup lang="ts">
const products = [
  {
    id: 1,
    name: '轻便帆布包',
    price: 89,
    image: 'https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=640',
  },
  {
    id: 2,
    name: '日常手提包',
    price: 129,
    image: 'https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=640',
  },
  {
    id: 3,
    name: '旅行收纳包',
    price: 59,
    image: 'https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=640',
  },
]
</script>

<template>
  <main class="page">
    <h1>欢迎来到我的小店</h1>

    <div class="product-list">
      <section v-for="product in products" :key="product.id" class="product">
        <img class="product-image" :src="product.image" :alt="product.name" />
        <p class="label">本周商品</p>
        <h2>{{ product.name }}</h2>
        <p class="price">¥{{ product.price }}</p>
      </section>
    </div>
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

.product-list {
  display: grid;
  max-width: 1100px;
  grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
  gap: 24px;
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

.label {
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
</style>
