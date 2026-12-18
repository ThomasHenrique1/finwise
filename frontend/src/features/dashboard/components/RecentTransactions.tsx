
import {
  ArrowDownLeft,
  ArrowLeftRight,
  ArrowUpRight,
  Receipt,
} from "lucide-react";

export type TransactionType = "INCOME" | "EXPENSE" | "TRANSFER";

export interface RecentTransactionItem {
  id: string;
  description: string;
  category: string;
  account: string;
  date: string;
  amount: number;
  type: TransactionType;
}

interface RecentTransactionsProps {
  transactions?: RecentTransactionItem[];
}

const currencyFormatter = new Intl.NumberFormat("pt-BR", {
  style: "currency",
  currency: "BRL",
});

function RecentTransactions({
  transactions = [],
}: RecentTransactionsProps) {
  return (
    <section className="rounded-xl border border-border bg-surface p-5">
      <div className="mb-5 flex items-center justify-between">
        <div>
          <h2 className="text-lg font-semibold">
            Últimas movimentações
          </h2>

          <p className="mt-1 text-sm text-muted">
            Atividades recentes das suas contas.
          </p>
        </div>

        <div className="rounded-lg bg-surface-elevated p-2">
          <Receipt size={20} className="text-muted" />
        </div>
      </div>

      {transactions.length === 0 ? (
        <div className="flex min-h-40 flex-col items-center justify-center text-center">
          <div className="rounded-full bg-surface-elevated p-4">
            <Receipt size={24} className="text-muted" />
          </div>

          <h3 className="mt-4 font-medium">
            Nenhuma movimentação encontrada
          </h3>

          <p className="mt-2 max-w-sm text-sm text-muted">
            Quando você registrar movimentações, elas aparecerão aqui.
          </p>
        </div>
      ) : (
        <div className="divide-y divide-border">
          {transactions.map((transaction) => {
            const isIncome = transaction.type === "INCOME";
            const isTransfer = transaction.type === "TRANSFER";

            const Icon = isIncome
              ? ArrowDownLeft
              : isTransfer
                ? ArrowLeftRight
                : ArrowUpRight;

            const iconColor = isIncome
              ? "text-income"
              : isTransfer
                ? "text-info"
                : "text-expense";

            const iconBackground = isIncome
              ? "bg-income/10"
              : isTransfer
                ? "bg-info/10"
                : "bg-expense/10";

            const amountPrefix = isIncome
              ? "+"
              : isTransfer
                ? ""
                : "-";

            return (
              <article
                key={transaction.id}
                className="flex items-center justify-between gap-3 py-4 first:pt-0 last:pb-0"
              >
                <div className="flex min-w-0 items-center gap-3">
                  <div className={`shrink-0 rounded-lg p-2 ${iconBackground}`}>
                    <Icon size={20} className={iconColor} />
                  </div>

                  <div className="min-w-0">
                    <p className="truncate text-sm font-medium">
                      {transaction.description}
                    </p>

                    <p className="mt-1 truncate text-xs text-muted">
                      {transaction.category} · {transaction.account}
                    </p>

                    <p className="mt-1 text-xs text-muted">
                      {transaction.date}
                    </p>
                  </div>
                </div>

                <p
                  className={`shrink-0 text-sm font-semibold tabular-nums ${iconColor}`}
                >
                  {amountPrefix}
                  {currencyFormatter.format(transaction.amount)}
                </p>
              </article>
            );
          })}
        </div>
      )}
    </section>
  );
}

export default RecentTransactions;
