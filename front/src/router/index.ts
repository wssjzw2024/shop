import { createRouter, createWebHistory } from 'vue-router'
import ProductDetailView from '../views/ProductDetailView.vue'
import ProductListView from '../views/ProductListView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      component: ProductListView,
    },
    {
      path: '/products/:id',
      component: ProductDetailView,
    },
  ],
})

export default router
