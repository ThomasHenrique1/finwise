
import { useState } from "react";
import { LogOut, Menu } from "lucide-react";
import { supabase } from "../lib/supabase";
import Sidebar, {
  type SidebarItemId,
} from "../components/navigation/Sidebar";
import DashboardPage from "../pages/dashboard/DashboardPage";

const pageTitles: Record<SidebarItemId, string> = {
  dashboard: "Visão geral",
  transactions: "Lançamentos",
  accounts: "Contas",
  investments: "Investimentos",
  goals: "Metas financeiras",
  categories: "Categorias",
  settings: "Configurações",
};

function DashboardLayout() {
  const [collapsed, setCollapsed] = useState(false);
  const [mobileOpen, setMobileOpen] = useState(false);
  const [activeItem, setActiveItem] =
    useState<SidebarItemId>("dashboard");

  async function handleLogout() {
    const { error } = await supabase.auth.signOut();

    if (error) {
      console.error("Erro ao sair da conta:", error.message);
    }
  }

  return (
    <div className="min-h-screen bg-background text-foreground">
      <Sidebar
        collapsed={collapsed}
        mobileOpen={mobileOpen}
        activeItem={activeItem}
        onToggle={() => setCollapsed((current) => !current)}
        onClose={() => setMobileOpen(false)}
        onNavigate={setActiveItem}
      />

      <div
        className={`
          min-h-screen transition-all duration-300
          ${collapsed ? "lg:ml-20" : "lg:ml-64"}
        `}
      >
        {/* Cabeçalho */}
        <header className="sticky top-0 z-30 flex h-20 items-center justify-between border-b border-border bg-surface px-4 sm:px-6 lg:px-8">
          <div className="flex items-center gap-4">
            <button
              type="button"
              onClick={() => setMobileOpen(true)}
              aria-label="Abrir menu"
              className="rounded-lg p-2 text-muted transition hover:bg-surface-elevated hover:text-foreground lg:hidden"
            >
              <Menu size={22} />
            </button>

            <div>
              <h2 className="text-lg font-semibold">
                {pageTitles[activeItem]}
              </h2>

              <p className="hidden text-xs text-muted sm:block">
                Controle financeiro inteligente
              </p>
            </div>
          </div>

          <button
            type="button"
            onClick={handleLogout}
            className="flex items-center gap-2 rounded-lg border border-border px-3 py-2 text-sm font-medium text-muted transition hover:bg-surface-elevated hover:text-foreground"
          >
            <LogOut size={18} />
            <span className="hidden sm:inline">Sair</span>
          </button>
        </header>

        {/* Conteúdo principal */}
        <main className="p-4 sm:p-6 lg:p-8">
          {activeItem === "dashboard" ? (
            <DashboardPage />
          ) : (
            <section className="rounded-xl border border-border bg-surface p-6">
              <h1 className="text-xl font-semibold">
                {pageTitles[activeItem]}
              </h1>

              <p className="mt-2 text-sm text-muted">
                Esta área será desenvolvida nas próximas etapas do Finwise.
              </p>
            </section>
          )}
        </main>
      </div>
    </div>
  );
}

export default DashboardLayout;
