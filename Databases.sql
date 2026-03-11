DO $$ 
BEGIN
    -- 1. Crear el esquema dev
    IF NOT EXISTS (SELECT 1 FROM information_schema.schemata WHERE schema_name = 'dev') THEN
        CREATE SCHEMA dev;
        RAISE NOTICE 'Esquema dev creado.';
    END IF;

    -- 2. Crear tabla rol
    IF NOT EXISTS (SELECT 1 FROM information_schema.tables WHERE table_schema = 'dev' AND table_name = 'rol') THEN
        CREATE TABLE dev.rol (
            id_rol SERIAL PRIMARY KEY,
            nombre VARCHAR(50) NOT NULL UNIQUE
        );
        RAISE NOTICE 'Tabla rol creada.';
    END IF;

    -- 3. Crear tabla usuario
    IF NOT EXISTS (SELECT 1 FROM information_schema.tables WHERE table_schema = 'dev' AND table_name = 'usuario') THEN
        CREATE TABLE dev.usuario (
            id_usuario SERIAL PRIMARY KEY,
            nombre VARCHAR(100) NOT NULL,
            correo VARCHAR(100) NOT NULL UNIQUE,
            contrasena VARCHAR(255) NOT NULL,
            estado BOOLEAN DEFAULT TRUE
        );
        RAISE NOTICE 'Tabla usuario creada.';
    END IF;

    -- 4. Crear tabla permiso
    IF NOT EXISTS (SELECT 1 FROM information_schema.tables WHERE table_schema = 'dev' AND table_name = 'permiso') THEN
        CREATE TABLE dev.permiso (
            id_permiso SERIAL PRIMARY KEY,
            nombre VARCHAR(50) NOT NULL,
            estado BOOLEAN DEFAULT TRUE,
            id_rol INTEGER
        );
        RAISE NOTICE 'Tabla permiso creada.';
    END IF;

    -- 5. Crear tabla usuario_rol
    IF NOT EXISTS (SELECT 1 FROM information_schema.tables WHERE table_schema = 'dev' AND table_name = 'usuario_rol') THEN
        CREATE TABLE dev.usuario_rol (
            id_usuario_rol SERIAL PRIMARY KEY,
            id_usuario INTEGER,
            id_rol INTEGER,
            CONSTRAINT uq_usuario_rol UNIQUE (id_usuario, id_rol)
        );
        RAISE NOTICE 'Tabla usuario_rol creada.';
    END IF;
END $$;

DO $$ 
BEGIN
    -- FK para permiso -> rol
    IF NOT EXISTS (SELECT 1 FROM information_schema.table_constraints WHERE constraint_name = 'fk_permiso_rol' AND table_schema = 'dev') THEN
        ALTER TABLE dev.permiso ADD CONSTRAINT fk_permiso_rol FOREIGN KEY (id_rol) REFERENCES dev.rol(id_rol) ON DELETE CASCADE;
    END IF;

    -- FK para usuario_rol -> usuario
    IF NOT EXISTS (SELECT 1 FROM information_schema.table_constraints WHERE constraint_name = 'fk_usuariorol_usuario' AND table_schema = 'dev') THEN
        ALTER TABLE dev.usuario_rol ADD CONSTRAINT fk_usuariorol_usuario FOREIGN KEY (id_usuario) REFERENCES dev.usuario(id_usuario) ON DELETE CASCADE;
    END IF;

    -- FK para usuario_rol -> rol
    IF NOT EXISTS (SELECT 1 FROM information_schema.table_constraints WHERE constraint_name = 'fk_usuariorol_rol' AND table_schema = 'dev') THEN
        ALTER TABLE dev.usuario_rol ADD CONSTRAINT fk_usuariorol_rol FOREIGN KEY (id_rol) REFERENCES dev.rol(id_rol) ON DELETE CASCADE;
    END IF;
    
    RAISE NOTICE 'Claves foráneas verificadas/creadas.';
END $$;

DO $$ 
DECLARE
    role_admin_id INT;
    role_editor_id INT;
    role_user_id INT;
BEGIN
    -- Limpieza con reinicio de contadores
    TRUNCATE TABLE dev.usuario_rol, dev.permiso, dev.usuario, dev.rol RESTART IDENTITY CASCADE;

    -- Insertar Roles
    INSERT INTO dev.rol (nombre) VALUES ('ADMIN') RETURNING id_rol INTO role_admin_id;
    INSERT INTO dev.rol (nombre) VALUES ('EDITOR') RETURNING id_rol INTO role_editor_id;
    INSERT INTO dev.rol (nombre) VALUES ('USER') RETURNING id_rol INTO role_user_id;

    -- Insertar Permisos
    INSERT INTO dev.permiso (nombre, estado, id_rol) VALUES 
    ('READ', TRUE, role_admin_id), ('WRITE', TRUE, role_admin_id), ('UPDATE', TRUE, role_admin_id), ('DELETE', TRUE, role_admin_id),
    ('READ', TRUE, role_editor_id), ('WRITE', TRUE, role_editor_id), ('UPDATE', TRUE, role_editor_id),
    ('READ', TRUE, role_user_id);

    RAISE NOTICE 'Datos iniciales cargados correctamente.';
END $$;