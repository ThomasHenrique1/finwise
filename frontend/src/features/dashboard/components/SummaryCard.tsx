
import type { LucideIcon } from "lucide-react";

interface SummaryCardProps {
  title: string;
  value: string;
  description: string;
  icon: LucideIcon;
  iconColor: string;
  iconBackground: string;
}

function SummaryCard({
  title,
  value,
  description,
  icon: Icon,
  iconColor,
  iconBackground,
}: SummaryCardProps) {
  return (
    <article className="rounded-xl border border-border bg-surface p-5">
      <div className="flex items-center justify-between">
        <p className="text-sm font-medium text-muted">
          {title}
        </p>

        <div className={`rounded-lg p-2 ${iconBackground}`}>
          <Icon size={20} className={iconColor} />
        </div>
      </div>

      <p className="mt-5 text-2xl font-bold tracking-tight">
        {value}
      </p>

      <p className="mt-2 text-xs text-muted">
        {description}
      </p>
    </article>
  );
}

export default SummaryCard;
