
import { useState } from "react";
import { supabase } from "../../lib/supabase";

function AuthPage() {
  const [isLogin, setIsLogin] = useState(true);
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState("");

  async function handleSubmit(event: React.FormEvent<HTMLFormElement>) {
    event.preventDefault();

    setLoading(true);
    setMessage("");

    try {
      if (isLogin) {
        const { error } = await supabase.auth.signInWithPassword({
          email,
          password,
        });

        if (error) throw error;

        setMessage("Login realizado com sucesso!");
      } else {
        const { error } = await supabase.auth.signUp({
          email,
          password,
        });

        if (error) throw error;

        setMessage(
          "Cadastro realizado! Verifique seu e-mail para confirmar a conta."
        );
      }
    } catch (error) {
      setMessage(
        error instanceof Error
          ? error.message
          : "Ocorreu um erro inesperado."
      );
    } finally {
      setLoading(false);
    }
  }

  return (
    <main className="flex min-h-screen items-center justify-center bg-background px-4 py-10 text-foreground">
      <section className="w-full max-w-md rounded-2xl border border-border bg-surface p-8 shadow-2xl">
        <div className="mb-8 text-center">
          <h1 className="text-4xl font-bold tracking-tight text-primary">
            Finwise
          </h1>

          <p className="mt-3 text-sm text-muted">
            Controle financeiro inteligente
          </p>
        </div>

        <div className="mb-8 grid grid-cols-2 rounded-lg bg-background p-1">
          <button
            type="button"
            onClick={() => {
              setIsLogin(true);
              setMessage("");
            }}
            className={`rounded-md py-2 text-sm font-medium transition ${
              isLogin
                ? "bg-primary text-background"
                : "text-muted hover:text-foreground"
            }`}
          >
            Entrar
          </button>

          <button
            type="button"
            onClick={() => {
              setIsLogin(false);
              setMessage("");
            }}
            className={`rounded-md py-2 text-sm font-medium transition ${
              !isLogin
                ? "bg-primary text-background"
                : "text-muted hover:text-foreground"
            }`}
          >
            Criar conta
          </button>
        </div>

        <h2 className="mb-2 text-2xl font-semibold">
          {isLogin ? "Bem-vindo de volta" : "Crie sua conta"}
        </h2>

        <p className="mb-6 text-sm text-muted">
          {isLogin
            ? "Entre para acessar seu controle financeiro."
            : "Preencha os dados para começar."}
        </p>

        <form onSubmit={handleSubmit} className="space-y-5">
          <div>
            <label
              htmlFor="email"
              className="mb-2 block text-sm font-medium text-foreground"
            >
              E-mail
            </label>

            <input
              id="email"
              type="email"
              value={email}
              onChange={(event) => setEmail(event.target.value)}
              placeholder="seu@email.com"
              required
              autoComplete="email"
              className="w-full rounded-lg border border-border bg-background px-4 py-3 text-foreground outline-none transition placeholder:text-muted focus:border-primary"
            />
          </div>

          <div>
            <label
              htmlFor="password"
              className="mb-2 block text-sm font-medium text-foreground"
            >
              Senha
            </label>

            <input
              id="password"
              type="password"
              value={password}
              onChange={(event) => setPassword(event.target.value)}
              placeholder="Digite sua senha"
              required
              minLength={6}
              autoComplete={isLogin ? "current-password" : "new-password"}
              className="w-full rounded-lg border border-border bg-background px-4 py-3 text-foreground outline-none transition placeholder:text-muted focus:border-primary"
            />
          </div>

          <button
            type="submit"
            disabled={loading}
            className="w-full rounded-lg bg-primary py-3 font-semibold text-background transition hover:bg-primary-hover disabled:cursor-not-allowed disabled:opacity-50"
          >
            {loading
              ? "Aguarde..."
              : isLogin
                ? "Entrar"
                : "Criar minha conta"}
          </button>
        </form>

        {message && (
          <div
            role="status"
            className="mt-5 rounded-lg border border-border bg-surface-elevated p-3 text-sm text-foreground"
          >
            {message}
          </div>
        )}

        <p className="mt-8 text-center text-xs text-muted">
          Finwise © 2026 - Seu dinheiro sob controle.
        </p>
      </section>
    </main>
  );
}

export default AuthPage;
