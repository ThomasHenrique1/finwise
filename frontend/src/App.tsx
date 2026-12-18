
import { lazy, Suspense } from "react";
import AuthPage from "./pages/auth/AuthPage";
import { useAuth } from "./hooks/useAuth";

const DashboardLayout = lazy(
  () => import("./layouts/DashboardLayout")
);

function App() {
  const { user, loading } = useAuth();

  if (loading) {
    return (
      <main className="flex min-h-screen items-center justify-center bg-background text-foreground">
        <div className="flex flex-col items-center gap-3">
          <div className="h-8 w-8 animate-spin rounded-full border-4 border-border border-t-primary" />

          <p className="text-sm text-muted">
            Carregando Finwise...
          </p>
        </div>
      </main>
    );
  }

  if (!user) {
    return <AuthPage />;
  }

  return (
    <Suspense
      fallback={
        <main className="flex min-h-screen items-center justify-center bg-background text-foreground">
          <div className="flex flex-col items-center gap-3">
            <div className="h-8 w-8 animate-spin rounded-full border-4 border-border border-t-primary" />

            <p className="text-sm text-muted">
              Carregando seu painel...
            </p>
          </div>
        </main>
      }
    >
      <DashboardLayout />
    </Suspense>
  );
}

export default App;
