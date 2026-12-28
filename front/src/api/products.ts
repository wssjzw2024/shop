import axios from 'axios'

export interface Product {
  id: number
  name: string
  category: string
  price: number
  image: string
}

export interface ProductPage {
  items: Product[]
  total: number
  page: number
  size: number
  totalPages: number
}

const api = axios.create({
  baseURL: 'http://localhost:8080/api',
})

export async function fetchProducts(): Promise<Product[]> {
  const response = await api.get<Product[]>('/products')
  return response.data
}

export async function fetchProductPage(page: number, size: number): Promise<ProductPage> {
  const response = await api.get<ProductPage>('/products', {
    params: { page, size },
  })
  return response.data
}

export async function fetchProduct(id: number): Promise<Product> {
  const response = await api.get<Product>(`/products/${id}`)
  return response.data
}
