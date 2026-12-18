
import { apiRequest } from "../lib/api";

export type TransactionType = "INCOME" | "EXPENSE" | "TRANSFER";

export interface Transaction {
  id: string;
  accountId: string;
  destinationAccountId: string | null;
  categoryId: string | null;
  transactionType: TransactionType;
  amount: number;
  description: string;
  transactionDate: string;
  notes: string | null;
  createdAt: string;
  updatedAt: string;
}

export type CreateTransaction = Pick<
  Transaction,
  | "accountId"
  | "destinationAccountId"
  | "categoryId"
  | "transactionType"
  | "amount"
  | "description"
  | "transactionDate"
  | "notes"
>;

export async function getTransactions(): Promise<Transaction[]> {
  return apiRequest<Transaction[]>("/api/transactions");
}

export async function getTransactionsByType(
  type: TransactionType
): Promise<Transaction[]> {
  return apiRequest<Transaction[]>(
    `/api/transactions/type/${encodeURIComponent(type)}`
  );
}

export async function getTransactionsByAccount(
  accountId: string
): Promise<Transaction[]> {
  return apiRequest<Transaction[]>(
    `/api/transactions/account/${encodeURIComponent(accountId)}`
  );
}

export async function getTransactionsByPeriod(
  startDate: string,
  endDate: string
): Promise<Transaction[]> {
  const params = new URLSearchParams({
    startDate,
    endDate,
  });

  return apiRequest<Transaction[]>(
    `/api/transactions/period?${params.toString()}`
  );
}

export async function getRecentTransactions(
  limit = 5
): Promise<Transaction[]> {
  const transactions = await getTransactions();

  return transactions
    .sort(
      (a, b) =>
        new Date(b.transactionDate).getTime() -
        new Date(a.transactionDate).getTime()
    )
    .slice(0, limit);
}

export async function getTransactionById(
  id: string
): Promise<Transaction> {
  return apiRequest<Transaction>(
    `/api/transactions/${encodeURIComponent(id)}`
  );
}

export async function createTransaction(
  transaction: CreateTransaction
): Promise<Transaction> {
  return apiRequest<Transaction>("/api/transactions", {
    method: "POST",
    body: JSON.stringify(transaction),
  });
}
