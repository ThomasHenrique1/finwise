
import { apiRequest } from "../lib/api";

export interface Category {
  id: string;
  userId: string | null;
  name: string;
  categoryType: string;
  defaultCategory: boolean;
  createdAt: string;
}

export async function getCategories(): Promise<Category[]> {
  return apiRequest<Category[]>("/api/categories/available");
}

export async function getCategoriesByType(
  categoryType: string
): Promise<Category[]> {
  return apiRequest<Category[]>(
    `/api/categories/type/${encodeURIComponent(categoryType)}`
  );
}

export async function getDefaultCategories(): Promise<Category[]> {
  const categories = await getCategories();

  return categories.filter(
    (category) => category.defaultCategory
  );
}

export async function createCategory(
  category: Pick<Category, "name" | "categoryType">
): Promise<Category> {
  return apiRequest<Category>("/api/categories", {
    method: "POST",
    body: JSON.stringify(category),
  });
}
