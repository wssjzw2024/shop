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

export async function fetchProductPage(
  page: number,
  size: number,
  keyword: string,
  category: string,
): Promise<ProductPage> {
  const response = await api.get<ProductPage>('/products', {
    params: { page, size, keyword, category: category === '全部' ? '' : category },
  })
  return response.data
}

export async function fetchProductCategories(): Promise<string[]> {
  const response = await api.get<string[]>('/products/categories')
  return response.data
}

export async function fetchProduct(id: number): Promise<Product> {
  const response = await api.get<Product>(`/products/${id}`)
  return response.data
}
