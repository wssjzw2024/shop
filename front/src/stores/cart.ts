import { computed, ref } from 'vue'
import { defineStore } from 'pinia'

interface CartItem {
  productId: number
  quantity: number
}

export const useCartStore = defineStore('cart', () => {
  const items = ref<CartItem[]>([])

  const itemCount = computed(() =>
    items.value.reduce((total, item) => total + item.quantity, 0),
  )

  function addProduct(productId: number) {
    const existingItem = items.value.find((item) => item.productId === productId)

    if (existingItem) {
      existingItem.quantity += 1
      return
    }

    items.value.push({ productId, quantity: 1 })
  }

  return { items, itemCount, addProduct }
})
