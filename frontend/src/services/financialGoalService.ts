
import { apiRequest } from "../lib/api";

export interface FinancialGoal {
  id: string;
  name: string;
  description: string | null;
  targetAmount: number;
  currentAmount: number;
  targetDate: string | null;
  status: string;
  createdAt: string;
  updatedAt: string;
}

export type CreateFinancialGoal = Pick<
  FinancialGoal,
  | "name"
  | "description"
  | "targetAmount"
  | "currentAmount"
  | "targetDate"
  | "status"
>;

export async function getFinancialGoals(): Promise<FinancialGoal[]> {
  return apiRequest<FinancialGoal[]>("/api/financial-goals");
}

export async function getFinancialGoalsByStatus(
  status: string
): Promise<FinancialGoal[]> {
  return apiRequest<FinancialGoal[]>(
    `/api/financial-goals/status/${encodeURIComponent(status)}`
  );
}

export async function getFinancialGoalsByStatusNot(
  status: string
): Promise<FinancialGoal[]> {
  return apiRequest<FinancialGoal[]>(
    `/api/financial-goals/status-not/${encodeURIComponent(status)}`
  );
}

export async function getFinancialGoalById(
  id: string
): Promise<FinancialGoal> {
  return apiRequest<FinancialGoal>(
    `/api/financial-goals/${encodeURIComponent(id)}`
  );
}

export async function createFinancialGoal(
  goal: CreateFinancialGoal
): Promise<FinancialGoal> {
  return apiRequest<FinancialGoal>("/api/financial-goals", {
    method: "POST",
    body: JSON.stringify(goal),
  });
}

export function calculateGoalProgress(
  goal: FinancialGoal
): number {
  if (goal.targetAmount <= 0) return 0;

  const progress = (goal.currentAmount / goal.targetAmount) * 100;

  return Math.min(Math.max(progress, 0), 100);
}

export function calculateRemainingAmount(
  goal: FinancialGoal
): number {
  return Math.max(goal.targetAmount - goal.currentAmount, 0);
}
