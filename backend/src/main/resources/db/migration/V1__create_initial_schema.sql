-- =====================================================
-- FINWISE - V1: Estrutura inicial do banco de dados
-- PostgreSQL / Supabase
-- =====================================================

-- 1. Perfil do usuário
-- O usuário será gerenciado pelo Supabase Auth.

CREATE TABLE profiles (
    id UUID PRIMARY KEY REFERENCES auth.users(id) ON DELETE CASCADE,
    full_name VARCHAR(150),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- 2. Contas financeiras

CREATE TABLE accounts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES auth.users(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    account_type VARCHAR(30) NOT NULL
        CHECK (account_type IN (
            'CHECKING',
            'SAVINGS',
            'CASH',
            'INVESTMENT',
            'OTHER'
        )),
    initial_balance NUMERIC(19, 2) NOT NULL DEFAULT 0,
    currency CHAR(3) NOT NULL DEFAULT 'BRL',
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- 3. Categorias de receitas e despesas

CREATE TABLE categories (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID REFERENCES auth.users(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    category_type VARCHAR(20) NOT NULL
        CHECK (category_type IN ('INCOME', 'EXPENSE')),
    is_default BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- 4. Receitas, despesas e transferências

CREATE TABLE transactions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES auth.users(id) ON DELETE CASCADE,
    account_id UUID NOT NULL REFERENCES accounts(id),
    destination_account_id UUID REFERENCES accounts(id),
    category_id UUID REFERENCES categories(id) ON DELETE SET NULL,
    transaction_type VARCHAR(20) NOT NULL
        CHECK (transaction_type IN ('INCOME', 'EXPENSE', 'TRANSFER')),
    amount NUMERIC(19, 2) NOT NULL CHECK (amount > 0),
    description VARCHAR(255) NOT NULL,
    transaction_date DATE NOT NULL,
    notes TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    CONSTRAINT valid_transfer CHECK (
        (
            transaction_type = 'TRANSFER'
            AND destination_account_id IS NOT NULL
            AND destination_account_id <> account_id
            AND category_id IS NULL
        )
        OR
        (
            transaction_type IN ('INCOME', 'EXPENSE')
            AND destination_account_id IS NULL
        )
    )
);

-- 5. Investimentos e posições financeiras

CREATE TABLE investments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES auth.users(id) ON DELETE CASCADE,
    account_id UUID REFERENCES accounts(id),
    asset_name VARCHAR(150) NOT NULL,
    ticker VARCHAR(20),
    asset_type VARCHAR(40) NOT NULL,
    quantity NUMERIC(24, 8) NOT NULL DEFAULT 0
        CHECK (quantity >= 0),
    average_price NUMERIC(19, 8) NOT NULL DEFAULT 0
        CHECK (average_price >= 0),
    current_price NUMERIC(19, 8)
        CHECK (current_price IS NULL OR current_price >= 0),
    currency CHAR(3) NOT NULL DEFAULT 'BRL',
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- 6. Histórico de operações de investimento

CREATE TABLE investment_operations (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES auth.users(id) ON DELETE CASCADE,
    investment_id UUID NOT NULL REFERENCES investments(id) ON DELETE CASCADE,
    operation_type VARCHAR(20) NOT NULL
        CHECK (operation_type IN (
            'BUY',
            'SELL',
            'DIVIDEND',
            'INTEREST',
            'FEE'
        )),
    quantity NUMERIC(24, 8) NOT NULL DEFAULT 0
        CHECK (quantity >= 0),
    unit_price NUMERIC(19, 8) NOT NULL DEFAULT 0
        CHECK (unit_price >= 0),
    total_amount NUMERIC(19, 2) NOT NULL CHECK (total_amount >= 0),
    operation_date DATE NOT NULL,
    notes TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- 7. Metas financeiras

CREATE TABLE financial_goals (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES auth.users(id) ON DELETE CASCADE,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    target_amount NUMERIC(19, 2) NOT NULL
        CHECK (target_amount > 0),
    current_amount NUMERIC(19, 2) NOT NULL DEFAULT 0
        CHECK (current_amount >= 0),
    target_date DATE,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE'
        CHECK (status IN ('ACTIVE', 'COMPLETED', 'CANCELLED')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- 8. Índices para consultas por usuário e período

CREATE INDEX idx_accounts_user
    ON accounts(user_id);

CREATE INDEX idx_categories_user
    ON categories(user_id);

CREATE INDEX idx_transactions_user_date
    ON transactions(user_id, transaction_date DESC);

CREATE INDEX idx_transactions_account
    ON transactions(account_id);

CREATE INDEX idx_investments_user
    ON investments(user_id);

CREATE INDEX idx_investment_operations_investment_date
    ON investment_operations(investment_id, operation_date DESC);  

CREATE INDEX idx_financial_goals_user
    ON financial_goals(user_id);