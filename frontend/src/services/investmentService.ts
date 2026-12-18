
import { apiRequest } from "../lib/api";

export interface Investment {
  id: string;
  accountId: string | null;
  assetName: string;
  ticker: string | null;
  assetType: string;
  quantity: number;
  averagePrice: number;
  currentPrice: number | null;
  currency: string;
  createdAt: string;
  updatedAt: string;
}

export type CreateInvestment = Pick<
  Investment,
  | "accountId"
  | "assetName"
  | "ticker"
  | "assetType"
  | "quantity"
  | "averagePrice"
  | "currentPrice"
  | "currency"
>;

export async function getInvestments(): Promise<Investment[]> {
  return apiRequest<Investment[]>("/api/investments");
}

export async function getInvestmentsByType(
  assetType: string
): Promise<Investment[]> {
  return apiRequest<Investment[]>(
    `/api/investments/type/${encodeURIComponent(assetType)}`
  );
}

export async function getInvestmentsByAccount(
  accountId: string
): Promise<Investment[]> {
  return apiRequest<Investment[]>(
    `/api/investments/account/${encodeURIComponent(accountId)}`
  );
}

export async function getInvestmentsByTicker(
  ticker: string
): Promise<Investment[]> {
  return apiRequest<Investment[]>(
    `/api/investments/ticker/${encodeURIComponent(ticker)}`
  );
}

export async function getInvestmentById(
  id: string
): Promise<Investment> {
  return apiRequest<Investment>(
    `/api/investments/${encodeURIComponent(id)}`
  );
}

export async function createInvestment(
  investment: CreateInvestment
): Promise<Investment> {
  return apiRequest<Investment>("/api/investments", {
    method: "POST",
    body: JSON.stringify(investment),
  });
}

export function calculateInvestmentValue(
  investment: Investment
): number {
  const price = investment.currentPrice ?? investment.averagePrice;
  return investment.quantity * price;
}

export function calculateTotalInvested(
  investments: Investment[]
): number {
  return investments.reduce(
    (total, investment) =>
      total + investment.quantity * investment.averagePrice,
    0
  );
}

export function calculateCurrentPortfolioValue(
  investments: Investment[]
): number {
  return investments.reduce(
    (total, investment) =>
      total + calculateInvestmentValue(investment),
    0
  );
}
