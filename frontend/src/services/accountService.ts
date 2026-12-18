
import { apiRequest } from "../lib/api";

export interface Account {
  id: string;
  name: string;
  accountType: string;
  initialBalance: number;
  currency: string;
  active: boolean;
  createdAt?: string;
  updatedAt?: string;
}

export async function getAccounts(): Promise<Account[]> {
  return apiRequest<Account[]>("/api/accounts");
}

export async function getActiveAccounts(): Promise<Account[]> {
  return apiRequest<Account[]>("/api/accounts/active");
}

export async function getAccountById(
  id: string
): Promise<Account> {
  return apiRequest<Account>(
    `/api/accounts/${encodeURIComponent(id)}`
  );
}

export async function createAccount(
  account: Pick<
    Account,
    "name" | "accountType" | "initialBalance" | "currency"
  >
): Promise<Account> {
  return apiRequest<Account>("/api/accounts", {
    method: "POST",
    body: JSON.stringify(account),
  });
}
