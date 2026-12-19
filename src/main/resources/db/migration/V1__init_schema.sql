-- table for organizations
CREATE TABLE organizations (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- table for guilds (branch)
CREATE TABLE guilds (
    id BIGSERIAL PRIMARY KEY,
    organization_id BIGINT NOT NULL REFERENCES organizations(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    city VARCHAR(100),
    treasury_gold INT NOT NULL DEFAULT 0 CHECK (treasury_gold >= 0),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- table for departments
CREATE TABLE departments (
    id BIGSERIAL PRIMARY KEY,
    guild_id BIGINT NOT NULL REFERENCES guilds(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    department_type VARCHAR(30) NOT NULL DEFAULT 'OTHER',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- table for permissions
CREATE TABLE permissions (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255)
);

-- table for roles
CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255)
);

-- table to join role permissions to roles
CREATE TABLE role_permissions (
    role_id BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
    permission_id BIGINT NOT NULL REFERENCES permissions(id) ON DELETE CASCADE,
    PRIMARY KEY (role_id, permission_id)
);

-- table for game classes for heroes
CREATE TABLE character_classes (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(30) NOT NULL UNIQUE,
    name VARCHAR(50) NOT NULL,
    description VARCHAR(255),
    idle_animation_key VARCHAR(100) NOT NULL
);

-- table for heroes (staff)
CREATE TABLE heroes(
    id BIGSERIAL PRIMARY KEY,
    guild_id BIGINT NOT NULL REFERENCES guilds(id) ON DELETE RESTRICT,
    department_id BIGINT REFERENCES departments(id) ON DELETE SET NULL,
    character_class_id BIGINT NOT NULL REFERENCES character_classes(id) ON DELETE RESTRICT,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    current_level INT NOT NULL DEFAULT 1 CHECK (current_level >= 1),
    gold INT NOT NULL DEFAULT 0 CHECK (gold >= 0),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- table to join roles to heroes (staff)
CREATE TABLE hero_roles (
    hero_id BIGINT NOT NULL REFERENCES heroes(id) ON DELETE CASCADE,
    role_id BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
    PRIMARY KEY (hero_id, role_id)
);

-- table for clients
CREATE TABLE clients (
    id BIGSERIAL PRIMARY KEY,
    guild_id BIGINT NOT NULL REFERENCES guilds(id) ON DELETE RESTRICT,
    full_name VARCHAR(120) NOT NULL,
    company_name VARCHAR(120),
    contact_info VARCHAR(255),
    status VARCHAR(20) NOT NULL DEFAULT 'LEAD'
        CHECK (status IN ('LEAD', 'ACTIVE', 'VIP', 'ARCHIVED')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- table for bosses
CREATE TABLE bosses (
    id BIGSERIAL PRIMARY KEY,
    organization_id BIGINT NOT NULL REFERENCES organizations(id) ON DELETE CASCADE,
    guild_id BIGINT REFERENCES guilds(id) ON DELETE CASCADE,
    department_id BIGINT REFERENCES departments(id) ON DELETE CASCADE,
    name VARCHAR(120) NOT NULL,
    description TEXT,
    max_hp INT NOT NULL CHECK (max_hp > 0),
    current_hp INT NOT NULL CHECK (current_hp >= 0),
    reward_gold INT NOT NULL DEFAULT 0 CHECK (reward_gold >= 0),
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE'
        CHECK (status IN ('ACTIVE', 'DEFEATED', 'ESCAPED')),
    deadline TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- table for quests
CREATE TABLE quests (
    id BIGSERIAL PRIMARY KEY,
    department_id BIGINT NOT NULL REFERENCES departments(id) ON DELETE CASCADE,
    hero_id BIGINT REFERENCES heroes(id) ON DELETE SET NULL,
    boss_id BIGINT REFERENCES bosses(id) ON DELETE SET NULL,
    client_id BIGINT REFERENCES clients(id) ON DELETE SET NULL,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    difficulty VARCHAR(20) NOT NULL DEFAULT 'EASY'
        CHECK (difficulty IN ('EASY', 'MEDIUM', 'HARD', 'EPIC')),
    xp_reward INT NOT NULL DEFAULT 0 CHECK (xp_reward >= 0),
    base_damage INT NOT NULL DEFAULT 0 CHECK (base_damage >= 0),
    status VARCHAR(20) NOT NULL DEFAULT 'OPEN'
        CHECK (status IN ('OPEN', 'IN_PROGRESS', 'REVIEW', 'COMPLETED')),
    due_date TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- table for requests of treasures (purchases)
CREATE TABLE treasury_requests (
    id BIGSERIAL PRIMARY KEY,
    guild_id BIGINT NOT NULL REFERENCES guilds(id) ON DELETE CASCADE,
    requested_by_hero_id BIGINT NOT NULL REFERENCES heroes(id) ON DELETE CASCADE,
    reviewed_by_hero_id BIGINT REFERENCES heroes(id) ON DELETE SET NULL,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    gold_cost INT NOT NULL CHECK (gold_cost > 0),
    real_budget_estimate NUMERIC(12, 2) CHECK (real_budget_estimate >= 0),
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING'
        CHECK (status IN ('PENDING', 'APPROVED', 'REJECTED', 'FULFILLED')),
    reviewer_comment TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    reviewed_at TIMESTAMPTZ,
    resolved_at TIMESTAMPTZ
);

-- start of connections
CREATE INDEX idx_guilds_org_id ON guilds(organization_id);
CREATE INDEX idx_departments_guild_id ON departments(guild_id);
CREATE INDEX idx_role_permissions_perm_id ON role_permissions(permission_id);
CREATE INDEX idx_heroes_guild_id ON heroes(guild_id);
CREATE INDEX idx_heroes_department_id ON heroes(department_id);
CREATE INDEX idx_heroes_class_id ON heroes(character_class_id);
CREATE INDEX idx_hero_role_id ON hero_roles(role_id);
CREATE INDEX idx_clients_guild_id ON clients(guild_id);
CREATE INDEX idx_bosses_guild_id ON bosses(guild_id);
CREATE INDEX idx_bosses_department_id ON bosses(department_id);
CREATE INDEX idx_bosses_organisation_id ON bosses(organization_id);
CREATE INDEX idx_quests_department_id ON quests(department_id);
CREATE INDEX idx_quests_hero_id ON quests(hero_id);
CREATE INDEX idx_treasury_requests_guild ON treasury_requests(guild_id);
CREATE INDEX idx_treasury_requests_status ON treasury_requests(status);
-- end of connections

-- list of character classes for character_classes.code, .name, .description, .idle_animation_key
INSERT INTO character_classes (code, name, description, idle_animation_key) VALUES
    ('WARRIOR', 'Warrior', 'Practicing sword while closing the tasks', 'warrior_sword_swing'),
    ('MAGE', 'Mage', 'Learning ancient folliants in process of work', 'mage_book_read'),
    ('ROGUE', 'Rogue', 'Lockpicking hard locks and looking for vulnerable points', 'rogue_lockpick');

-- list of permissions for permissions.code, .description
INSERT INTO permissions (code, description) VALUES
    ('ORG_MANAGE', 'Organization work, MANAGE budget of guilds'),
    ('TREASURY_APPROVE', 'ACCEPT requests to spend the budget of the team'),
    ('TREASURY_REQUEST', 'CREATE the request for purchases from budget of the team'),
    ('GUILD_MANAGE', 'MANAGE the guilds'),
    ('BOSS_SUMMON', 'CREATE and RUN the sprints and bosses for them'),
    ('QUEST_CREATE', 'CREATE new quests'),
    ('QUEST_REVIEW', 'REVIEW, CHECK the fulfillment of the quests and FINISH them'),
    ('QUEST_EXECUTE', 'ACCEPT and EXECUTE the quests');

-- list of roles for roles.name, .description
INSERT INTO roles (name, description) VALUES
    ('ROLE_ORG_ADMIN', 'OWNER / ADMINISTRATOR of the company'),
    ('ROLE_GUILD_MASTER', 'MASTER of the guild'),
    ('ROLE_DEPT_LEAD', 'LEADER of department'),
    ('ROLE_MEMBER', 'MEMBER of the guild');

-- insert permission to everything to admin role for admin accounts
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r, permissions p WHERE r.name = 'ROLE_ORG_ADMIN';

-- insert permission to request treasure, manage guild, summon boss, create quest, review quest, execute quest to guild master role for branch manager accounts
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r JOIN permissions p ON p.code IN ('TREASURY_REQUEST', 'GUILD_MANAGE', 'BOSS_SUMMON', 'QUEST_CREATE', 'QUEST_REVIEW', 'QUEST_EXECUTE')
WHERE r.name = 'ROLE_GUILD_MASTER';

-- insert permission to summon boss, create quests, review quests, execute quests to department lead role for leaders of departments accounts
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r JOIN permissions p ON p.code IN ('BOSS_SUMMON', 'QUEST_CREATE', 'QUEST_REVIEW', 'QUEST_EXECUTE')
WHERE r.name = 'ROLE_DEPT_LEAD';

-- insert permission to accept quests to member role for heroes (staff) accounts
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r JOIN permissions p ON p.code IN ('QUEST_EXECUTE')
WHERE r.name = 'ROLE_MEMBER';