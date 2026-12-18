
import {
  Wallet,
  TrendingUp,
  TrendingDown,
  PiggyBank,
  Activity,
  CalendarDays,
} from "lucide-react";

import IncomeExpenseChart from "../../components/charts/IncomeExpenseChart";
import NetWorthChart from "../../components/charts/NetWorthChart";
import SummaryCard from "../../features/dashboard/components/SummaryCard";
import RecentTransactions from "../../features/dashboard/components/RecentTransactions";
import ExpenseComparison from "../../features/dashboard/components/ExpenseComparison";

const summaryCards = [
  {
    title: "Saldo total",
    value: "—",
    description: "Saldo de todas as contas",
    icon: Wallet,
    iconColor: "text-info",
    iconBackground: "bg-info/10",
  },
  {
    title: "Receitas",
    value: "—",
    description: "Total recebido no período",
    icon: TrendingUp,
    iconColor: "text-income",
    iconBackground: "bg-income/10",
  },
  {
    title: "Despesas",
    value: "—",
    description: "Total gasto no período",
    icon: TrendingDown,
    iconColor: "text-expense",
    iconBackground: "bg-expense/10",
  },
  {
    title: "Investimentos",
    value: "—",
    description: "Patrimônio investido",
    icon: PiggyBank,
    iconColor: "text-investment",
    iconBackground: "bg-investment/10",
  },
];

function DashboardPage() {
  return (
    <div className="space-y-8">
      {/* Apresentação */}
      <section className="flex flex-col justify-between gap-4 sm:flex-row sm:items-center">
        <div>
          <h1 className="text-2xl font-bold tracking-tight">
            Visão geral
          </h1>

          <p className="mt-1 text-sm text-muted">
            Acompanhe a situação das suas finanças.
          </p>
        </div>

        <div className="flex items-center gap-2 rounded-lg border border-border bg-surface px-3 py-2 text-sm text-muted">
          <CalendarDays size={17} />
          <span>Este mês</span>
        </div>
      </section>

      {/* Indicadores financeiros */}
      <section>
        <div className="mb-4">
          <h2 className="text-lg font-semibold">
            Resumo financeiro
          </h2>

          <p className="mt-1 text-sm text-muted">
            Principais indicadores da sua vida financeira.
          </p>
        </div>

        <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 xl:grid-cols-4">
          {summaryCards.map((card) => (
            <SummaryCard
              key={card.title}
              title={card.title}
              value={card.value}
              description={card.description}
              icon={card.icon}
              iconColor={card.iconColor}
              iconBackground={card.iconBackground}
            />
          ))}
        </div>
      </section>

      {/* Gráficos */}
      <section>
        <div className="mb-4">
          <h2 className="text-lg font-semibold">
            Análise financeira
          </h2>

          <p className="mt-1 text-sm text-muted">
            Visualize a evolução das suas finanças.
          </p>
        </div>

        <div className="grid grid-cols-1 gap-4 xl:grid-cols-2">
          <article className="rounded-xl border border-border bg-surface p-5">
            <div className="mb-5 flex items-center gap-3">
              <div className="rounded-lg bg-income/10 p-2">
                <Activity size={20} className="text-income" />
              </div>

              <div>
                <h3 className="font-semibold">
                  Receitas x Despesas
                </h3>

                <p className="text-xs text-muted">
                  Comparação mensal
                </p>
              </div>
            </div>

            <IncomeExpenseChart />
          </article>

          <article className="rounded-xl border border-border bg-surface p-5">
            <div className="mb-5 flex items-center gap-3">
              <div className="rounded-lg bg-investment/10 p-2">
                <PiggyBank size={20} className="text-investment" />
              </div>

              <div>
                <h3 className="font-semibold">
                  Evolução patrimonial
                </h3>

                <p className="text-xs text-muted">
                  Histórico do patrimônio
                </p>
              </div>
            </div>

            <NetWorthChart />
          </article>
        </div>
      </section>

      {/* Últimas movimentações */}
      <RecentTransactions />

      {/* Comparação de despesas */}
      <ExpenseComparison />
    </div>
  );
}

export default DashboardPage;
