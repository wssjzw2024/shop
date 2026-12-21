import axios from 'axios'

export interface Product {
  id: number
  name: string
  category: string
  price: number
  image: string
}

const api = axios.create({
  baseURL: 'http://localhost:8080/api',
})

export async function fetchProducts(): Promise<Product[]> {
  const response = await api.get<Product[]>('/products')
  return response.data
}

export async function fetchProduct(id: number): Promise<Product> {
  const response = await api.get<Product>(`/products/${id}`)
  return response.data
}
