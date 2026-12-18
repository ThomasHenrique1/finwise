
import { ArrowDownRight, ArrowUpRight, Minus } from "lucide-react";

interface ExpenseComparisonProps {
  currentExpenses?: number;
  previousExpenses?: number;
}

const currencyFormatter = new Intl.NumberFormat("pt-BR", {
  style: "currency",
  currency: "BRL",
});

function ExpenseComparison({
  currentExpenses = 0,
  previousExpenses = 0,
}: ExpenseComparisonProps) {
  const hasPreviousExpenses = previousExpenses > 0;

  const difference = currentExpenses - previousExpenses;

  const percentage = hasPreviousExpenses
    ? (Math.abs(difference) / previousExpenses) * 100
    : 0;

  const increased = difference > 0;
  const decreased = difference < 0;

  const comparisonColor = increased
    ? "text-expense"
    : decreased
      ? "text-income"
      : "text-muted";

  const ComparisonIcon = increased
    ? ArrowUpRight
    : decreased
      ? ArrowDownRight
      : Minus;

  return (
    <section className="rounded-xl border border-border bg-surface p-5">
      <div className="flex items-center gap-3">
        <div className="rounded-lg bg-expense/10 p-2">
          <ArrowDownRight size={20} className="text-expense" />
        </div>

        <div>
          <h2 className="font-semibold">
            Comparativo de despesas
          </h2>

          <p className="text-xs text-muted">
            Comparação com o período anterior.
          </p>
        </div>
      </div>

      <div className="mt-6 grid grid-cols-1 gap-5 sm:grid-cols-2">
        <div>
          <p className="text-sm text-muted">
            Período atual
          </p>

          <p className="mt-2 text-2xl font-bold">
            {currencyFormatter.format(currentExpenses)}
          </p>
        </div>

        <div>
          <p className="text-sm text-muted">
            Período anterior
          </p>

          <p className="mt-2 text-2xl font-bold">
            {currencyFormatter.format(previousExpenses)}
          </p>
        </div>
      </div>

      <div className="mt-6 border-t border-border pt-5">
        {!hasPreviousExpenses ? (
          <p className="text-sm text-muted">
            Ainda não existem dados suficientes do período anterior para calcular a comparação.
          </p>
        ) : (
          <div className="flex items-center gap-2">
            <ComparisonIcon
              size={20}
              className={comparisonColor}
            />

            <p className={`text-sm font-semibold ${comparisonColor}`}>
              {percentage.toFixed(1).replace(".", ",")}%{" "}
              {increased
                ? "a mais em despesas"
                : decreased
                  ? "a menos em despesas"
                  : "sem alteração nas despesas"}
            </p>
          </div>
        )}
      </div>
    </section>
  );
}

export default ExpenseComparison;
