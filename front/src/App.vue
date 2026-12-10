<script setup lang="ts">
const productName = '轻便帆布包'
const price = 89
</script>

<template>
  <main class="page">
    <h1>欢迎来到我的小店</h1>

    <section class="product">
      <img
        class="product-image"
        src="https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=640"
        alt="轻便帆布包"
      />
      <p class="label">本周商品</p>
      <h2>{{ productName }}</h2>
      <p class="price">¥{{ price }}</p>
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

.product {
  max-width: 320px;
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
