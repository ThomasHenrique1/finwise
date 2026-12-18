
import {
  LayoutDashboard,
  ArrowLeftRight,
  Wallet,
  TrendingUp,
  Target,
  Tags,
  Settings,
  ChevronLeft,
  ChevronRight,
  X,
} from "lucide-react";

export type SidebarItemId =
  | "dashboard"
  | "transactions"
  | "accounts"
  | "investments"
  | "goals"
  | "categories"
  | "settings";

interface SidebarProps {
  collapsed: boolean;
  mobileOpen: boolean;
  activeItem: SidebarItemId;
  onToggle: () => void;
  onClose: () => void;
  onNavigate: (item: SidebarItemId) => void;
}

const navigationItems = [
  {
    id: "dashboard",
    label: "Visão geral",
    icon: LayoutDashboard,
  },
  {
    id: "transactions",
    label: "Lançamentos",
    icon: ArrowLeftRight,
  },
  {
    id: "accounts",
    label: "Contas",
    icon: Wallet,
  },
  {
    id: "investments",
    label: "Investimentos",
    icon: TrendingUp,
  },
  {
    id: "goals",
    label: "Metas financeiras",
    icon: Target,
  },
  {
    id: "categories",
    label: "Categorias",
    icon: Tags,
  },
] as const;

function Sidebar({
  collapsed,
  mobileOpen,
  activeItem,
  onToggle,
  onClose,
  onNavigate,
}: SidebarProps) {
  const sidebarWidth = collapsed ? "w-20" : "w-64";

  function handleNavigation(item: SidebarItemId) {
    onNavigate(item);
    onClose();
  }

  return (
    <>
      {mobileOpen && (
        <button
          type="button"
          aria-label="Fechar menu"
          onClick={onClose}
          className="fixed inset-0 z-40 bg-black/60 lg:hidden"
        />
      )}

      <aside
        className={`
          fixed inset-y-0 left-0 z-50
          flex h-screen flex-col
          border-r border-border
          bg-surface
          transition-all duration-300
          ${sidebarWidth}
          ${mobileOpen ? "translate-x-0" : "-translate-x-full"}
          lg:translate-x-0
        `}
      >
        {/* Logo */}
        <div className="flex h-20 items-center justify-between border-b border-border px-5">
          {!collapsed && (
            <h1 className="text-2xl font-bold tracking-tight text-primary">
              Finwise
            </h1>
          )}

          {collapsed && (
            <span className="text-2xl font-bold text-primary">
              F
            </span>
          )}

          <button
            type="button"
            onClick={onClose}
            aria-label="Fechar menu"
            className="rounded-lg p-2 text-muted transition hover:bg-surface-elevated hover:text-foreground lg:hidden"
          >
            <X size={20} />
          </button>
        </div>

        {/* Navegação */}
        <nav className="flex-1 space-y-2 overflow-y-auto px-3 py-6">
          <p
            className={`
              mb-4 px-3 text-xs font-semibold uppercase
              tracking-wider text-muted
              ${collapsed ? "hidden" : ""}
            `}
          >
            Menu principal
          </p>

          {navigationItems.map((item) => {
            const Icon = item.icon;
            const isActive = activeItem === item.id;

            return (
              <button
                key={item.id}
                type="button"
                title={collapsed ? item.label : undefined}
                onClick={() => handleNavigation(item.id)}
                className={`
                  flex w-full items-center gap-3 rounded-lg
                  px-3 py-3 text-sm font-medium
                  transition-colors
                  ${
                    isActive
                      ? "bg-primary/10 text-primary"
                      : "text-muted hover:bg-surface-elevated hover:text-foreground"
                  }
                  ${collapsed ? "justify-center" : ""}
                `}
              >
                <Icon size={20} className="shrink-0" />

                {!collapsed && (
                  <span>{item.label}</span>
                )}
              </button>
            );
          })}
        </nav>

        {/* Configurações */}
        <div className="border-t border-border p-3">
          <button
            type="button"
            title={collapsed ? "Configurações" : undefined}
            onClick={() => handleNavigation("settings")}
            className={`
              flex w-full items-center gap-3 rounded-lg
              px-3 py-3 text-sm font-medium transition-colors
              ${
                activeItem === "settings"
                  ? "bg-primary/10 text-primary"
                  : "text-muted hover:bg-surface-elevated hover:text-foreground"
              }
              ${collapsed ? "justify-center" : ""}
            `}
          >
            <Settings size={20} className="shrink-0" />

            {!collapsed && <span>Configurações</span>}
          </button>

          {/* Recolher / Expandir */}
          <button
            type="button"
            onClick={onToggle}
            className="
              mt-3 hidden w-full items-center gap-3
              rounded-lg px-3 py-3 text-sm font-medium
              text-muted transition-colors
              hover:bg-surface-elevated hover:text-foreground
              lg:flex
            "
          >
            {collapsed ? (
              <ChevronRight size={20} />
            ) : (
              <ChevronLeft size={20} />
            )}

            {!collapsed && <span>Recolher menu</span>}
          </button>
        </div>
      </aside>
    </>
  );
}

export default Sidebar;
