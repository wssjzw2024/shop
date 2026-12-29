import axios from 'axios'

export interface Product {
  id: number
  name: string
  categoryId: number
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

export async function fetchProductPage(
  page: number,
  size: number,
  keyword: string,
  categoryId: number | null,
): Promise<ProductPage> {
  const response = await api.get<ProductPage>('/products', {
    params: { page, size, keyword, categoryId: categoryId ?? undefined },
  })
  return response.data
}

export interface Category {
  id: number
  name: string
}

export async function fetchCategories(): Promise<Category[]> {
  const response = await api.get<Category[]>('/categories')
  return response.data
}

export async function fetchProduct(id: number): Promise<Product> {
  const response = await api.get<Product>(`/products/${id}`)
  return response.data
}
