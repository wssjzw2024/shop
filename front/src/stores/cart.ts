import { computed, ref, watch } from 'vue'
import { defineStore } from 'pinia'

interface CartItem {
  productId: number
  quantity: number
}

const STORAGE_KEY = 'shop-cart-items'

function isCartItem(value: unknown): value is CartItem {
  if (typeof value !== 'object' || value === null) {
    return false
  }

  if (!('productId' in value) || !('quantity' in value)) {
    return false
  }

  return (
    typeof value.productId === 'number' &&
    Number.isInteger(value.productId) &&
    typeof value.quantity === 'number' &&
    Number.isInteger(value.quantity) &&
    value.quantity > 0
  )
}

function loadCartItems(): CartItem[] {
  try {
    const savedItems = localStorage.getItem(STORAGE_KEY)

    if (!savedItems) {
      return []
    }

    const parsedItems: unknown = JSON.parse(savedItems)

    return Array.isArray(parsedItems) ? parsedItems.filter(isCartItem) : []
  } catch {
    return []
  }
}

export const useCartStore = defineStore('cart', () => {
  const items = ref<CartItem[]>(loadCartItems())

  watch(
    items,
    (newItems) => {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(newItems))
    },
    { deep: true },
  )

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

  function decreaseProduct(productId: number) {
    const existingItem = items.value.find((item) => item.productId === productId)

    if (!existingItem || existingItem.quantity <= 1) {
      return
    }

    existingItem.quantity -= 1
  }

  function removeProduct(productId: number) {
    const itemIndex = items.value.findIndex((item) => item.productId === productId)

    if (itemIndex >= 0) {
      items.value.splice(itemIndex, 1)
    }
  }

  return { items, itemCount, addProduct, decreaseProduct, removeProduct }
})
