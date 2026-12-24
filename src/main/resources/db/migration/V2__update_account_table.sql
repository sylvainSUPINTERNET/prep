ALTER TABLE account
    ALTER COLUMN owner TYPE UUID USING owner::uuid;
