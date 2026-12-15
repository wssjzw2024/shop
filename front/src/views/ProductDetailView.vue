<template>
  <main class="page">
    <h1>商品详情路由已匹配</h1>
    <p>当前地址中的商品编号是：{{ $route.params.id }}</p>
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
</style>
