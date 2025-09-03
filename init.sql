-- Tạo schema forever_learn
CREATE SCHEMA IF NOT EXISTS forever_learn;

-- Cấp quyền cho user
GRANT ALL PRIVILEGES ON SCHEMA forever_learn TO forever_learn_develop;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA forever_learn TO forever_learn_develop;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA forever_learn TO forever_learn_develop;
ALTER DEFAULT PRIVILEGES IN SCHEMA forever_learn GRANT ALL ON TABLES TO forever_learn_develop;
ALTER DEFAULT PRIVILEGES IN SCHEMA forever_learn GRANT ALL ON SEQUENCES TO forever_learn_develop;