
import {
  CartesianGrid,
  Line,
  LineChart,
  ResponsiveContainer,
  Tooltip,
  XAxis,
  YAxis,
} from "recharts";

interface ChartData {
  month: string;
  netWorth: number;
}

const chartData: ChartData[] = [
  { month: "Jul", netWorth: 0 },
  { month: "Ago", netWorth: 0 },
  { month: "Set", netWorth: 0 },
  { month: "Out", netWorth: 0 },
  { month: "Nov", netWorth: 0 },
  { month: "Dez", netWorth: 0 },
];

const currencyFormatter = new Intl.NumberFormat("pt-BR", {
  style: "currency",
  currency: "BRL",
  maximumFractionDigits: 0,
});

function NetWorthChart() {
  return (
    <div className="h-64 w-full">
      <ResponsiveContainer width="100%" height="100%">
        <LineChart
          data={chartData}
          margin={{ top: 10, right: 15, left: 5, bottom: 0 }}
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

          <Line
            type="monotone"
            dataKey="netWorth"
            name="Patrimônio"
            stroke="var(--color-investment)"
            strokeWidth={3}
            dot={{
              r: 4,
              fill: "var(--color-investment)",
              strokeWidth: 0,
            }}
            activeDot={{ r: 6 }}
          />
        </LineChart>
      </ResponsiveContainer>
    </div>
  );
}

export default NetWorthChart;
