
import {
  BarChart,
  Bar,
  CartesianGrid,
  Legend,
  ResponsiveContainer,
  Tooltip,
  XAxis,
  YAxis,
} from "recharts";

interface ChartData {
  month: string;
  income: number;
  expenses: number;
}

const chartData: ChartData[] = [
  { month: "Jul", income: 0, expenses: 0 },
  { month: "Ago", income: 0, expenses: 0 },
  { month: "Set", income: 0, expenses: 0 },
  { month: "Out", income: 0, expenses: 0 },
  { month: "Nov", income: 0, expenses: 0 },
  { month: "Dez", income: 0, expenses: 0 },
];

const currencyFormatter = new Intl.NumberFormat("pt-BR", {
  style: "currency",
  currency: "BRL",
  maximumFractionDigits: 0,
});

function IncomeExpenseChart() {
  return (
    <div className="h-64 w-full">
      <ResponsiveContainer width="100%" height="100%">
        <BarChart
          data={chartData}
          margin={{ top: 10, right: 10, left: 5, bottom: 0 }}
        >
          <CartesianGrid
            stroke="var(--color-border)"
            strokeDasharray="3 3"
            vertical={false}
          />

          <XAxis
            dataKey="month"
            stroke="var(--color-muted)"
            tick={{ fill: "var(--color-muted)", fontSize: 12 }}
            axisLine={false}
            tickLine={false}
          />

          <YAxis
            stroke="var(--color-muted)"
            tick={{ fill: "var(--color-muted)", fontSize: 11 }}
            axisLine={false}
            tickLine={false}
            tickFormatter={(value: number) =>
              currencyFormatter.format(value)
            }
            width={75}
          />

          <Tooltip
            formatter={(value) =>
              currencyFormatter.format(Number(value))
            }
            contentStyle={{
              backgroundColor: "var(--color-surface-elevated)",
              border: "1px solid var(--color-border)",
              borderRadius: "8px",
              color: "var(--color-foreground)",
            }}
            labelStyle={{ color: "var(--color-foreground)" }}
          />

          <Legend
            wrapperStyle={{
              fontSize: "12px",
              color: "var(--color-muted)",
            }}
          />

          <Bar
            dataKey="income"
            name="Receitas"
            fill="var(--color-income)"
            radius={[4, 4, 0, 0]}
          />

          <Bar
            dataKey="expenses"
            name="Despesas"
            fill="var(--color-expense)"
            radius={[4, 4, 0, 0]}
          />
        </BarChart>
      </ResponsiveContainer>
    </div>
  );
}

export default IncomeExpenseChart;
