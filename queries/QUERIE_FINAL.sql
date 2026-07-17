-- ============================================================
-- BD_Boleteria - Script FINAL COMPLETO
-- Creacion de BD, Tablas, Stored Procedures y Datos de Prueba
-- ============================================================

USE master;
GO

-- Terminar TODAS las conexiones activas y eliminar la BD si existe
IF EXISTS (SELECT name FROM sys.databases WHERE name = 'BD_Boleteria')
BEGIN
    -- Forzar cierre de todas las conexiones activas
    DECLARE @kill VARCHAR(8000) = '';
    SELECT @kill = @kill + 'KILL ' + CONVERT(VARCHAR(5), spid) + ';'
    FROM master.dbo.sysprocesses
    WHERE dbid = DB_ID('BD_Boleteria');
    EXEC(@kill);

    ALTER DATABASE BD_Boleteria SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE BD_Boleteria;
END
GO

CREATE DATABASE BD_Boleteria;
GO

USE BD_Boleteria;
GO

SET DATEFORMAT ymd;
GO

-- ============================================================
-- TABLAS
-- ============================================================

CREATE TABLE TB_Distrito (
    id      INT          NOT NULL IDENTITY(1,1),
    nombre  VARCHAR(60)  NOT NULL,
    eliminado BIT        NOT NULL DEFAULT 0,
    CONSTRAINT PK_Distrito PRIMARY KEY (id)
);

CREATE TABLE TB_Cliente (
    id               INT         NOT NULL IDENTITY(1,1),
    nombres          VARCHAR(50) NOT NULL,
    apellidos        VARCHAR(50) NOT NULL,
    tipo_documento   VARCHAR(50) NOT NULL,
    numero_documento VARCHAR(20) NOT NULL,
    eliminado        BIT         NOT NULL DEFAULT 0,
    CONSTRAINT PK_Cliente        PRIMARY KEY (id),
    CONSTRAINT CHK_TipoDocumento CHECK (tipo_documento IN ('DNI','RUC'))
);

CREATE TABLE TB_TipoEntrada (
    id          INT         NOT NULL IDENTITY(1,1),
    descripcion VARCHAR(50) NOT NULL,
    eliminado   BIT         NOT NULL DEFAULT 0,
    CONSTRAINT PK_TipoEntrada PRIMARY KEY (id)
);

CREATE TABLE TB_Categoria (
    id          INT          NOT NULL IDENTITY(1,1),
    descripcion VARCHAR(100) NOT NULL,
    eliminado   BIT          NOT NULL DEFAULT 0,
    CONSTRAINT PK_Categoria PRIMARY KEY (id)
);

CREATE TABLE TB_MetodoPago (
    id          INT         NOT NULL IDENTITY(1,1),
    descripcion VARCHAR(50) NOT NULL,
    eliminado   BIT         NOT NULL DEFAULT 0,
    CONSTRAINT PK_MetodoPago PRIMARY KEY (id)
);

CREATE TABLE TB_Empresa (
    id           INT         NOT NULL IDENTITY(1,1),
    ruc          CHAR(11)    NOT NULL,
    razon_social VARCHAR(60) NOT NULL,
    eliminado    BIT         NOT NULL DEFAULT 0,
    CONSTRAINT PK_Empresa PRIMARY KEY (id)
);

CREATE TABLE TB_Local (
    id          INT          NOT NULL IDENTITY(1,1),
    nombre      VARCHAR(100) NOT NULL,
    direccion   VARCHAR(250) NOT NULL,
    capacidad   INT          NOT NULL,
    asientos    INT          NOT NULL,
    distrito_id INT          NOT NULL,
    eliminado   BIT          NOT NULL DEFAULT 0,
    CONSTRAINT PK_Local PRIMARY KEY (id),
    CONSTRAINT FK_Local FOREIGN KEY (distrito_id) REFERENCES TB_Distrito(id)
);

CREATE TABLE TB_Zona (
    local_id  INT          NOT NULL,
    id        INT          NOT NULL,
    nombre    VARCHAR(100) NOT NULL,
    capacidad INT          NOT NULL,
    eliminado BIT          NOT NULL DEFAULT 0,
    CONSTRAINT PK_Zona PRIMARY KEY (local_id, id),
    CONSTRAINT FK_Zona FOREIGN KEY (local_id) REFERENCES TB_Local(id)
);

CREATE TABLE TB_Genero (
    id           INT         NOT NULL IDENTITY(1,1),
    descripcion  VARCHAR(30) NOT NULL,
    categoria_id INT         NOT NULL,
    eliminado    BIT         NOT NULL DEFAULT 0,
    CONSTRAINT PK_Genero PRIMARY KEY (id),
    CONSTRAINT FK_Genero FOREIGN KEY (categoria_id) REFERENCES TB_Categoria(id)
);

CREATE TABLE TB_Participante (
    id        INT          NOT NULL IDENTITY(1,1),
    nombre    VARCHAR(100) NOT NULL,
    genero_id INT          NOT NULL,
    eliminado BIT          NOT NULL DEFAULT 0,
    CONSTRAINT PK_Participante PRIMARY KEY (id),
    CONSTRAINT FK_Participante FOREIGN KEY (genero_id) REFERENCES TB_Genero(id)
);

CREATE TABLE TB_Evento (
    id                    INT           NOT NULL IDENTITY(1,1),
    nombre                VARCHAR(250)  NOT NULL,
    descripcion           VARCHAR(1000) NULL,
    fecha                 DATETIME      NOT NULL,
    entradas_totales      INT           NOT NULL,
    entradas_disponibles  INT           NOT NULL,
    estado                VARCHAR(50)   NOT NULL,
    local_id              INT           NOT NULL,
    eliminado             BIT           NOT NULL DEFAULT 0,
    CONSTRAINT PK_Evento PRIMARY KEY (id),
    CONSTRAINT FK_Evento FOREIGN KEY (local_id) REFERENCES TB_Local(id)
);

CREATE TABLE TB_Promocion (
    id              INT          NOT NULL IDENTITY(1,1),
    descripcion     VARCHAR(100) NOT NULL,
    valor           DECIMAL(6,2) NULL,
    tipo_descuento  VARCHAR(10)  NOT NULL,
    evento_id       INT          NOT NULL,
    eliminado       BIT          NOT NULL DEFAULT 0,
    CONSTRAINT PK_Promocion  PRIMARY KEY (id),
    CONSTRAINT FK_Promocion  FOREIGN KEY (evento_id) REFERENCES TB_Evento(id),
    CONSTRAINT CHK_Promocion CHECK (tipo_descuento IN ('Porcentaje','Importe'))
);

CREATE TABLE TB_Evento_Participante (
    evento_id       INT NOT NULL,
    participante_id INT NOT NULL,
    CONSTRAINT PK_Evento_Participante               PRIMARY KEY (evento_id, participante_id),
    CONSTRAINT FK_Evento_Participante_Evento        FOREIGN KEY (evento_id)       REFERENCES TB_Evento(id),
    CONSTRAINT FK_Evento_Participante_Participante  FOREIGN KEY (participante_id) REFERENCES TB_Participante(id)
);

CREATE TABLE TB_Auspicio (
    id         INT NOT NULL IDENTITY(1,1),
    cantidad   INT NOT NULL,
    empresa_id INT NOT NULL,
    evento_id  INT NOT NULL,
    eliminado  BIT NOT NULL DEFAULT 0,
    CONSTRAINT PK_Auspicio        PRIMARY KEY (id),
    CONSTRAINT FK_Auspicio_Empresa FOREIGN KEY (empresa_id) REFERENCES TB_Empresa(id),
    CONSTRAINT FK_Auspicio_Evento  FOREIGN KEY (evento_id)  REFERENCES TB_Evento(id)
);

CREATE TABLE TB_Entrada (
    id          INT          NOT NULL IDENTITY(1,1),
    codigo      CHAR(12)     NOT NULL UNIQUE,
    precio      DECIMAL(6,2) NOT NULL,
    evento_id   INT          NOT NULL,
    tipo_id     INT          NOT NULL,
    local_id    INT          NOT NULL,
    zona_id     INT          NOT NULL,
    auspicio_id INT          NULL,
    eliminado   BIT          NOT NULL DEFAULT 0,
    CONSTRAINT PK_Entrada          PRIMARY KEY (id),
    CONSTRAINT FK_Entrada_Evento    FOREIGN KEY (evento_id)   REFERENCES TB_Evento(id),
    CONSTRAINT FK_Entrada_TipoEntrada FOREIGN KEY (tipo_id)   REFERENCES TB_TipoEntrada(id),
    CONSTRAINT FK_Entrada_Zona      FOREIGN KEY (local_id, zona_id) REFERENCES TB_Zona(local_id, id),
    CONSTRAINT FK_Entrada_Auspicio  FOREIGN KEY (auspicio_id) REFERENCES TB_Auspicio(id)
);

CREATE TABLE TB_Venta (
    id                  INT         NOT NULL IDENTITY(1,1),
    fecha               DATETIME    NOT NULL,
    tipo_comprobante    VARCHAR(50) NOT NULL,
    numero_comprobante  VARCHAR(20) NOT NULL,
    cliente_id          INT         NOT NULL,
    evento_id           INT         NOT NULL,
    eliminado           BIT         NOT NULL DEFAULT 0,
    CONSTRAINT PK_Venta        PRIMARY KEY (id),
    CONSTRAINT FK_Venta_Cliente FOREIGN KEY (cliente_id) REFERENCES TB_Cliente(id),
    CONSTRAINT FK_Venta_Evento  FOREIGN KEY (evento_id)  REFERENCES TB_Evento(id)
);

CREATE TABLE TB_VentaDetalle (
    venta_id   INT          NOT NULL,
    entrada_id INT          NOT NULL,
    cantidad   INT          NOT NULL,
    precio     DECIMAL(6,2) NOT NULL,
    descuento  DECIMAL(6,2) NOT NULL,
    eliminado  BIT          NOT NULL DEFAULT 0,
    CONSTRAINT PK_VentaDetalle        PRIMARY KEY (venta_id, entrada_id),
    CONSTRAINT FK_VentaDetalle_Venta  FOREIGN KEY (venta_id)   REFERENCES TB_Venta(id),
    CONSTRAINT FK_VentaDetalle_Entrada FOREIGN KEY (entrada_id) REFERENCES TB_Entrada(id)
);

CREATE TABLE TB_Pago (
    venta_id    INT           NOT NULL,
    metodo_id   INT           NOT NULL,
    monto       DECIMAL(8,2)  NOT NULL,
    fecha       DATETIME      NOT NULL,
    estado      VARCHAR(50)   NOT NULL,
    observacion VARCHAR(200)  NULL,
    eliminado   BIT           NOT NULL DEFAULT 0,
    CONSTRAINT PK_Pago       PRIMARY KEY (venta_id, metodo_id),
    CONSTRAINT FK_Pago_Venta  FOREIGN KEY (venta_id)  REFERENCES TB_Venta(id),
    CONSTRAINT FK_Pago_Metodo FOREIGN KEY (metodo_id) REFERENCES TB_MetodoPago(id)
);
GO

-- ============================================================
-- STORED PROCEDURES
-- ============================================================

-- ------------------------------------------------------------
-- DISTRITO
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_distrito', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_distrito;
GO
CREATE PROCEDURE sp_insertar_distrito
    @nombre  VARCHAR(60),
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF EXISTS (SELECT 1 FROM TB_Distrito WHERE nombre = @nombre AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe un distrito con ese nombre'; RETURN; END
        INSERT INTO TB_Distrito (nombre, eliminado) VALUES (@nombre, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_distrito', 'P') IS NOT NULL DROP PROCEDURE sp_listar_distrito;
GO
CREATE PROCEDURE sp_listar_distrito
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, nombre FROM TB_Distrito WHERE eliminado = 0 ORDER BY nombre;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_distrito', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_distrito;
GO
CREATE PROCEDURE sp_actualizar_distrito
    @id      INT,
    @nombre  VARCHAR(60),
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Distrito WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El distrito no existe o ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Distrito WHERE nombre = @nombre AND id != @id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe otro distrito con ese nombre'; RETURN; END
        UPDATE TB_Distrito SET nombre = @nombre WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_distrito', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_distrito;
GO
CREATE PROCEDURE sp_eliminar_distrito
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Distrito WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El distrito no existe o ya ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Local WHERE distrito_id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'No se puede eliminar el distrito porque tiene locales asociados'; RETURN; END
        UPDATE TB_Distrito SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- CATEGORIA
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_categoria', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_categoria;
GO
CREATE PROCEDURE sp_insertar_categoria
    @descripcion VARCHAR(100),
    @mensaje     VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF EXISTS (SELECT 1 FROM TB_Categoria WHERE descripcion = @descripcion AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe una categoria con esa descripcion'; RETURN; END
        INSERT INTO TB_Categoria (descripcion, eliminado) VALUES (@descripcion, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_categoria', 'P') IS NOT NULL DROP PROCEDURE sp_listar_categoria;
GO
CREATE PROCEDURE sp_listar_categoria
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, descripcion FROM TB_Categoria WHERE eliminado = 0 ORDER BY descripcion;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_categoria', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_categoria;
GO
CREATE PROCEDURE sp_actualizar_categoria
    @id          INT,
    @descripcion VARCHAR(100),
    @mensaje     VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Categoria WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'La categoria no existe o ha sido eliminada'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Categoria WHERE descripcion = @descripcion AND id != @id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe otra categoria con esa descripcion'; RETURN; END
        UPDATE TB_Categoria SET descripcion = @descripcion WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_categoria', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_categoria;
GO
CREATE PROCEDURE sp_eliminar_categoria
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Categoria WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'La categoria no existe o ya ha sido eliminada'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Genero WHERE categoria_id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'No se puede eliminar la categoria porque tiene generos asociados'; RETURN; END
        UPDATE TB_Categoria SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- GENERO
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_genero', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_genero;
GO
CREATE PROCEDURE sp_insertar_genero
    @descripcion  VARCHAR(30),
    @categoria_id INT,
    @mensaje      VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Categoria WHERE id = @categoria_id AND eliminado = 0)
        BEGIN SET @mensaje = 'La categoria seleccionada no existe'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Genero WHERE descripcion = @descripcion AND categoria_id = @categoria_id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe un genero con ese nombre en esta categoria'; RETURN; END
        INSERT INTO TB_Genero (descripcion, categoria_id, eliminado) VALUES (@descripcion, @categoria_id, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_genero', 'P') IS NOT NULL DROP PROCEDURE sp_listar_genero;
GO
CREATE PROCEDURE sp_listar_genero
AS
BEGIN
    SET NOCOUNT ON;
    SELECT g.id, g.descripcion, g.categoria_id, c.descripcion AS categoria_descripcion
    FROM TB_Genero g
    INNER JOIN TB_Categoria c ON g.categoria_id = c.id
    WHERE g.eliminado = 0
    ORDER BY c.descripcion, g.descripcion;
END
GO

IF OBJECT_ID('dbo.sp_listar_generos_por_categoria', 'P') IS NOT NULL DROP PROCEDURE sp_listar_generos_por_categoria;
GO
CREATE PROCEDURE sp_listar_generos_por_categoria
    @categoria_id INT
AS
BEGIN
    SET NOCOUNT ON;
    SELECT g.id, g.descripcion, g.categoria_id, c.descripcion AS categoria_descripcion
    FROM TB_Genero g
    INNER JOIN TB_Categoria c ON g.categoria_id = c.id
    WHERE g.eliminado = 0 AND g.categoria_id = @categoria_id
    ORDER BY g.descripcion;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_genero', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_genero;
GO
CREATE PROCEDURE sp_actualizar_genero
    @id           INT,
    @descripcion  VARCHAR(30),
    @categoria_id INT,
    @mensaje      VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Genero WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El genero no existe o ha sido eliminado'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Categoria WHERE id = @categoria_id AND eliminado = 0)
        BEGIN SET @mensaje = 'La categoria seleccionada no existe'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Genero WHERE descripcion = @descripcion AND categoria_id = @categoria_id AND id != @id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe otro genero con ese nombre en esta categoria'; RETURN; END
        UPDATE TB_Genero SET descripcion = @descripcion, categoria_id = @categoria_id WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_genero', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_genero;
GO
CREATE PROCEDURE sp_eliminar_genero
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Genero WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El genero no existe o ya ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Participante WHERE genero_id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'No se puede eliminar el genero porque tiene participantes asociados'; RETURN; END
        UPDATE TB_Genero SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- EMPRESA
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_empresa', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_empresa;
GO
CREATE PROCEDURE sp_insertar_empresa
    @ruc          CHAR(11),
    @razon_social VARCHAR(60),
    @mensaje      VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF EXISTS (SELECT 1 FROM TB_Empresa WHERE ruc = @ruc AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe una empresa con ese RUC'; RETURN; END
        IF @ruc NOT LIKE '20[0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9]' OR LEN(@ruc) != 11
        BEGIN SET @mensaje = 'RUC no valido. Debe comenzar con 20 y tener 11 digitos'; RETURN; END
        INSERT INTO TB_Empresa (ruc, razon_social, eliminado) VALUES (@ruc, @razon_social, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_empresa', 'P') IS NOT NULL DROP PROCEDURE sp_listar_empresa;
GO
CREATE PROCEDURE sp_listar_empresa
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, ruc, razon_social FROM TB_Empresa WHERE eliminado = 0 ORDER BY razon_social;
END
GO

IF OBJECT_ID('dbo.sp_buscar_empresa_por_ruc', 'P') IS NOT NULL DROP PROCEDURE sp_buscar_empresa_por_ruc;
GO
CREATE PROCEDURE sp_buscar_empresa_por_ruc
    @ruc CHAR(11)
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, ruc, razon_social FROM TB_Empresa WHERE eliminado = 0 AND ruc = @ruc;
END
GO

IF OBJECT_ID('dbo.sp_buscar_empresa_por_razon_social', 'P') IS NOT NULL DROP PROCEDURE sp_buscar_empresa_por_razon_social;
GO
CREATE PROCEDURE sp_buscar_empresa_por_razon_social
    @razon_social VARCHAR(60)
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, ruc, razon_social FROM TB_Empresa
    WHERE eliminado = 0 AND razon_social LIKE '%' + @razon_social + '%'
    ORDER BY razon_social;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_empresa', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_empresa;
GO
CREATE PROCEDURE sp_actualizar_empresa
    @id           INT,
    @ruc          CHAR(11),
    @razon_social VARCHAR(60),
    @mensaje      VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Empresa WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'La empresa no existe o ha sido eliminada'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Empresa WHERE ruc = @ruc AND id != @id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe otra empresa con ese RUC'; RETURN; END
        IF @ruc NOT LIKE '20[0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9]' OR LEN(@ruc) != 11
        BEGIN SET @mensaje = 'RUC no valido. Debe comenzar con 20 y tener 11 digitos'; RETURN; END
        UPDATE TB_Empresa SET ruc = @ruc, razon_social = @razon_social WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_empresa', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_empresa;
GO
CREATE PROCEDURE sp_eliminar_empresa
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Empresa WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'La empresa no existe o ya ha sido eliminada'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Auspicio WHERE empresa_id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'No se puede eliminar la empresa porque tiene auspicios asociados'; RETURN; END
        UPDATE TB_Empresa SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- CLIENTE
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_cliente', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_cliente;
GO
CREATE PROCEDURE sp_insertar_cliente
    @nombres          VARCHAR(50),
    @apellidos        VARCHAR(50),
    @tipo_documento   VARCHAR(50),
    @numero_documento VARCHAR(20),
    @mensaje          VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF EXISTS (SELECT 1 FROM TB_Cliente WHERE numero_documento = @numero_documento AND tipo_documento = @tipo_documento AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe un cliente con ese numero de documento'; RETURN; END
        IF @tipo_documento = 'DNI' AND (LEN(@numero_documento) != 8 OR @numero_documento NOT LIKE '[0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9]')
        BEGIN SET @mensaje = 'DNI debe tener 8 digitos numericos'; RETURN; END
        IF @tipo_documento = 'RUC' AND (LEN(@numero_documento) != 11 OR @numero_documento NOT LIKE '10[0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9]')
        BEGIN SET @mensaje = 'RUC debe comenzar con 10 y tener 11 digitos'; RETURN; END
        INSERT INTO TB_Cliente (nombres, apellidos, tipo_documento, numero_documento, eliminado)
        VALUES (@nombres, @apellidos, @tipo_documento, @numero_documento, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_cliente', 'P') IS NOT NULL DROP PROCEDURE sp_listar_cliente;
GO
CREATE PROCEDURE sp_listar_cliente
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, nombres, apellidos, tipo_documento, numero_documento
    FROM TB_Cliente WHERE eliminado = 0 ORDER BY apellidos, nombres;
END
GO

IF OBJECT_ID('dbo.sp_buscar_cliente_por_documento', 'P') IS NOT NULL DROP PROCEDURE sp_buscar_cliente_por_documento;
GO
CREATE PROCEDURE sp_buscar_cliente_por_documento
    @numero_documento VARCHAR(20)
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, nombres, apellidos, tipo_documento, numero_documento
    FROM TB_Cliente WHERE eliminado = 0 AND numero_documento = @numero_documento;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_cliente', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_cliente;
GO
CREATE PROCEDURE sp_actualizar_cliente
    @id               INT,
    @nombres          VARCHAR(50),
    @apellidos        VARCHAR(50),
    @tipo_documento   VARCHAR(50),
    @numero_documento VARCHAR(20),
    @mensaje          VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Cliente WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El cliente no existe o ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Cliente WHERE numero_documento = @numero_documento AND tipo_documento = @tipo_documento AND id != @id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe otro cliente con ese numero de documento'; RETURN; END
        IF @tipo_documento = 'DNI' AND (LEN(@numero_documento) != 8 OR @numero_documento NOT LIKE '[0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9]')
        BEGIN SET @mensaje = 'DNI debe tener 8 digitos numericos'; RETURN; END
        IF @tipo_documento = 'RUC' AND (LEN(@numero_documento) != 11 OR @numero_documento NOT LIKE '10[0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9]')
        BEGIN SET @mensaje = 'RUC debe comenzar con 10 y tener 11 digitos'; RETURN; END
        UPDATE TB_Cliente SET nombres = @nombres, apellidos = @apellidos,
            tipo_documento = @tipo_documento, numero_documento = @numero_documento WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_cliente', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_cliente;
GO
CREATE PROCEDURE sp_eliminar_cliente
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Cliente WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El cliente no existe o ya ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Venta WHERE cliente_id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'No se puede eliminar el cliente porque tiene ventas asociadas'; RETURN; END
        UPDATE TB_Cliente SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- LOCAL
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_local', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_local;
GO
CREATE PROCEDURE sp_insertar_local
    @nombre      VARCHAR(100),
    @direccion   VARCHAR(250),
    @capacidad   INT,
    @asientos    INT,
    @distrito_id INT,
    @mensaje     VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF EXISTS (SELECT 1 FROM TB_Local WHERE nombre = @nombre AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe un local con ese nombre'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Distrito WHERE id = @distrito_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El distrito seleccionado no existe'; RETURN; END
        IF @capacidad < 100 BEGIN SET @mensaje = 'La capacidad minima es 100'; RETURN; END
        IF @asientos < 50   BEGIN SET @mensaje = 'Los asientos minimos son 50';  RETURN; END
        IF @asientos > @capacidad BEGIN SET @mensaje = 'Los asientos no pueden superar la capacidad'; RETURN; END
        INSERT INTO TB_Local (nombre, direccion, capacidad, asientos, distrito_id, eliminado)
        VALUES (@nombre, @direccion, @capacidad, @asientos, @distrito_id, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_local', 'P') IS NOT NULL DROP PROCEDURE sp_listar_local;
GO
CREATE PROCEDURE sp_listar_local
AS
BEGIN
    SET NOCOUNT ON;
    SELECT l.id, l.nombre, l.direccion, l.capacidad, l.asientos, l.distrito_id, d.nombre AS distrito
    FROM TB_Local l INNER JOIN TB_Distrito d ON l.distrito_id = d.id
    WHERE l.eliminado = 0 ORDER BY l.nombre;
END
GO

IF OBJECT_ID('dbo.sp_listar_locales_por_distrito', 'P') IS NOT NULL DROP PROCEDURE sp_listar_locales_por_distrito;
GO
CREATE PROCEDURE sp_listar_locales_por_distrito
    @distrito_id INT
AS
BEGIN
    SET NOCOUNT ON;
    SELECT l.id, l.nombre, l.direccion, l.capacidad, l.asientos, l.distrito_id, d.nombre AS distrito
    FROM TB_Local l INNER JOIN TB_Distrito d ON l.distrito_id = d.id
    WHERE l.eliminado = 0 AND l.distrito_id = @distrito_id ORDER BY l.nombre;
END
GO

IF OBJECT_ID('dbo.sp_listar_locales_por_nombre', 'P') IS NOT NULL DROP PROCEDURE sp_listar_locales_por_nombre;
GO
CREATE PROCEDURE sp_listar_locales_por_nombre
    @nombre VARCHAR(100)
AS
BEGIN
    SET NOCOUNT ON;
    SELECT l.id, l.nombre, l.direccion, l.capacidad, l.asientos, l.distrito_id, d.nombre AS distrito
    FROM TB_Local l INNER JOIN TB_Distrito d ON l.distrito_id = d.id
    WHERE l.eliminado = 0 AND l.nombre LIKE '%' + @nombre + '%' ORDER BY l.nombre;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_local', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_local;
GO
CREATE PROCEDURE sp_actualizar_local
    @id          INT,
    @nombre      VARCHAR(100),
    @direccion   VARCHAR(250),
    @capacidad   INT,
    @asientos    INT,
    @distrito_id INT,
    @mensaje     VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Local WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El local no existe o ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Local WHERE nombre = @nombre AND id != @id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe otro local con ese nombre'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Distrito WHERE id = @distrito_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El distrito seleccionado no existe'; RETURN; END
        IF @capacidad < 100 BEGIN SET @mensaje = 'La capacidad minima es 100'; RETURN; END
        IF @asientos < 50   BEGIN SET @mensaje = 'Los asientos minimos son 50';  RETURN; END
        IF @asientos > @capacidad BEGIN SET @mensaje = 'Los asientos no pueden superar la capacidad'; RETURN; END
        UPDATE TB_Local SET nombre = @nombre, direccion = @direccion, capacidad = @capacidad,
            asientos = @asientos, distrito_id = @distrito_id WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_local', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_local;
GO
CREATE PROCEDURE sp_eliminar_local
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Local WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El local no existe o ya ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Evento WHERE local_id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'No se puede eliminar el local porque tiene eventos asociados'; RETURN; END
        UPDATE TB_Local SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- ZONA
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_zona', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_zona;
GO
CREATE PROCEDURE sp_insertar_zona
    @local_id  INT,
    @nombre    VARCHAR(100),
    @capacidad INT,
    @mensaje   VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Local WHERE id = @local_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El local no existe o ha sido eliminado.'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Zona WHERE local_id = @local_id AND nombre = @nombre AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe una zona con ese nombre en este local.'; RETURN; END
        IF @capacidad <= 0 BEGIN SET @mensaje = 'La capacidad debe ser mayor a 0.'; RETURN; END
        DECLARE @nuevo_id INT;
        SELECT @nuevo_id = ISNULL(MAX(id), 0) + 1 FROM TB_Zona WHERE local_id = @local_id;
        INSERT INTO TB_Zona (local_id, id, nombre, capacidad, eliminado)
        VALUES (@local_id, @nuevo_id, @nombre, @capacidad, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_zona', 'P') IS NOT NULL DROP PROCEDURE sp_listar_zona;
GO
CREATE PROCEDURE sp_listar_zona
AS
BEGIN
    SET NOCOUNT ON;
    SELECT z.local_id, z.id, z.nombre, z.capacidad, l.nombre AS local_nombre
    FROM TB_Zona z
    INNER JOIN TB_Local l ON z.local_id = l.id
    WHERE z.eliminado = 0
    ORDER BY z.local_id, z.id;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_zona', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_zona;
GO
CREATE PROCEDURE sp_actualizar_zona
    @local_id  INT,
    @id        INT,
    @nombre    VARCHAR(100),
    @capacidad INT,
    @mensaje   VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Zona WHERE local_id = @local_id AND id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'La zona no existe o ha sido eliminada'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Zona WHERE local_id = @local_id AND nombre = @nombre AND id != @id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe otra zona con ese nombre en este local'; RETURN; END
        IF @capacidad <= 0 BEGIN SET @mensaje = 'La capacidad debe ser mayor a 0'; RETURN; END
        UPDATE TB_Zona SET nombre = @nombre, capacidad = @capacidad WHERE local_id = @local_id AND id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_zona', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_zona;
GO
CREATE PROCEDURE sp_eliminar_zona
    @local_id INT,
    @id       INT,
    @mensaje  VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Zona WHERE local_id = @local_id AND id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'La zona no existe o ya ha sido eliminada'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Entrada WHERE local_id = @local_id AND zona_id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'No se puede eliminar la zona porque tiene entradas asociadas'; RETURN; END
        UPDATE TB_Zona SET eliminado = 1 WHERE local_id = @local_id AND id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- TIPO ENTRADA
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_tipoentrada', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_tipoentrada;
GO
CREATE PROCEDURE sp_insertar_tipoentrada
    @descripcion VARCHAR(50),
    @mensaje     VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF EXISTS (SELECT 1 FROM TB_TipoEntrada WHERE descripcion = @descripcion AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe un tipo de entrada con esa descripcion.'; RETURN; END
        INSERT INTO TB_TipoEntrada (descripcion, eliminado) VALUES (@descripcion, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_tipoentrada', 'P') IS NOT NULL DROP PROCEDURE sp_listar_tipoentrada;
GO
CREATE PROCEDURE sp_listar_tipoentrada
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, descripcion FROM TB_TipoEntrada WHERE eliminado = 0 ORDER BY descripcion;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_tipoentrada', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_tipoentrada;
GO
CREATE PROCEDURE sp_actualizar_tipoentrada
    @id          INT,
    @descripcion VARCHAR(50),
    @mensaje     VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_TipoEntrada WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El tipo de entrada no existe o ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_TipoEntrada WHERE descripcion = @descripcion AND id != @id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe otro tipo de entrada con esa descripcion'; RETURN; END
        UPDATE TB_TipoEntrada SET descripcion = @descripcion WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_tipoentrada', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_tipoentrada;
GO
CREATE PROCEDURE sp_eliminar_tipoentrada
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_TipoEntrada WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El tipo de entrada no existe o ya ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Entrada WHERE tipo_id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'No se puede eliminar porque tiene entradas asociadas'; RETURN; END
        UPDATE TB_TipoEntrada SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- METODO PAGO
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_metodopago', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_metodopago;
GO
CREATE PROCEDURE sp_insertar_metodopago
    @descripcion VARCHAR(50),
    @mensaje     VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF EXISTS (SELECT 1 FROM TB_MetodoPago WHERE descripcion = @descripcion AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe un metodo de pago con esa descripcion.'; RETURN; END
        INSERT INTO TB_MetodoPago (descripcion, eliminado) VALUES (@descripcion, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_metodopago', 'P') IS NOT NULL DROP PROCEDURE sp_listar_metodopago;
GO
CREATE PROCEDURE sp_listar_metodopago
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, descripcion FROM TB_MetodoPago WHERE eliminado = 0 ORDER BY descripcion;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_metodopago', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_metodopago;
GO
CREATE PROCEDURE sp_actualizar_metodopago
    @id          INT,
    @descripcion VARCHAR(50),
    @mensaje     VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_MetodoPago WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El metodo de pago no existe o ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_MetodoPago WHERE descripcion = @descripcion AND id != @id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe otro metodo de pago con esa descripcion'; RETURN; END
        UPDATE TB_MetodoPago SET descripcion = @descripcion WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_metodopago', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_metodopago;
GO
CREATE PROCEDURE sp_eliminar_metodopago
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_MetodoPago WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El metodo de pago no existe o ya ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Pago WHERE metodo_id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'No se puede eliminar porque tiene pagos asociados'; RETURN; END
        UPDATE TB_MetodoPago SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- PARTICIPANTE
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_participante', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_participante;
GO
CREATE PROCEDURE sp_insertar_participante
    @nombre    VARCHAR(100),
    @genero_id INT,
    @mensaje   VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Genero WHERE id = @genero_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El genero no existe o ha sido eliminado.'; RETURN; END
        INSERT INTO TB_Participante (nombre, genero_id, eliminado) VALUES (@nombre, @genero_id, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_participante', 'P') IS NOT NULL DROP PROCEDURE sp_listar_participante;
GO
CREATE PROCEDURE sp_listar_participante
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, nombre, genero_id FROM TB_Participante WHERE eliminado = 0 ORDER BY nombre;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_participante', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_participante;
GO
CREATE PROCEDURE sp_actualizar_participante
    @id        INT,
    @nombre    VARCHAR(100),
    @genero_id INT,
    @mensaje   VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Participante WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El participante no existe o ha sido eliminado'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Genero WHERE id = @genero_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El genero seleccionado no existe'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Participante WHERE nombre = @nombre AND id != @id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe otro participante con ese nombre'; RETURN; END
        UPDATE TB_Participante SET nombre = @nombre, genero_id = @genero_id WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_participante', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_participante;
GO
CREATE PROCEDURE sp_eliminar_participante
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Participante WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El participante no existe o ya ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Evento_Participante WHERE participante_id = @id)
        BEGIN SET @mensaje = 'No se puede eliminar porque esta asociado a uno o mas eventos'; RETURN; END
        UPDATE TB_Participante SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- EVENTO
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_evento', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_evento;
GO
CREATE PROCEDURE sp_insertar_evento
    @nombre               VARCHAR(250),
    @descripcion          VARCHAR(1000),
    @fecha                DATETIME,
    @entradas_totales     INT,
    @entradas_disponibles INT,
    @estado               VARCHAR(50),
    @local_id             INT,
    @mensaje              VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF EXISTS (SELECT 1 FROM TB_Evento WHERE nombre = @nombre AND fecha = @fecha AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe un evento con ese nombre en la misma fecha'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Local WHERE id = @local_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El local seleccionado no existe'; RETURN; END
        IF @entradas_totales <= 0 OR @entradas_disponibles <= 0
        BEGIN SET @mensaje = 'Las entradas deben ser mayores a 0'; RETURN; END
        IF @entradas_disponibles > @entradas_totales
        BEGIN SET @mensaje = 'Las entradas disponibles no pueden superar las totales'; RETURN; END
        DECLARE @cap INT;
        SELECT @cap = capacidad FROM TB_Local WHERE id = @local_id;
        IF @entradas_totales > @cap
        BEGIN SET @mensaje = 'Las entradas totales no pueden superar la capacidad del local (' + CAST(@cap AS VARCHAR) + ')'; RETURN; END
        INSERT INTO TB_Evento (nombre, descripcion, fecha, entradas_totales, entradas_disponibles, estado, local_id, eliminado)
        VALUES (@nombre, @descripcion, @fecha, @entradas_totales, @entradas_disponibles, @estado, @local_id, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_evento', 'P') IS NOT NULL DROP PROCEDURE sp_listar_evento;
GO
CREATE PROCEDURE sp_listar_evento
AS
BEGIN
    SET NOCOUNT ON;
    SELECT e.id, e.nombre, e.descripcion, e.fecha, e.entradas_totales, e.entradas_disponibles,
           e.estado, e.local_id, l.nombre AS local_nombre
    FROM TB_Evento e INNER JOIN TB_Local l ON e.local_id = l.id
    WHERE e.eliminado = 0 ORDER BY e.fecha DESC;
END
GO

IF OBJECT_ID('dbo.sp_listar_eventos_por_nombre', 'P') IS NOT NULL DROP PROCEDURE sp_listar_eventos_por_nombre;
GO
CREATE PROCEDURE sp_listar_eventos_por_nombre
    @nombre VARCHAR(250)
AS
BEGIN
    SET NOCOUNT ON;
    SELECT e.id, e.nombre, e.descripcion, e.fecha, e.entradas_totales, e.entradas_disponibles,
           e.estado, e.local_id, l.nombre AS local_nombre
    FROM TB_Evento e INNER JOIN TB_Local l ON e.local_id = l.id
    WHERE e.eliminado = 0 AND e.nombre LIKE '%' + @nombre + '%' ORDER BY e.fecha DESC;
END
GO

IF OBJECT_ID('dbo.sp_buscar_evento_por_id', 'P') IS NOT NULL DROP PROCEDURE sp_buscar_evento_por_id;
GO
CREATE PROCEDURE sp_buscar_evento_por_id
    @id INT
AS
BEGIN
    SET NOCOUNT ON;
    SELECT e.id, e.nombre, e.descripcion, e.fecha, e.entradas_totales, e.entradas_disponibles,
           e.estado, e.local_id, l.nombre AS local_nombre
    FROM TB_Evento e INNER JOIN TB_Local l ON e.local_id = l.id
    WHERE e.id = @id AND e.eliminado = 0;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_evento', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_evento;
GO
CREATE PROCEDURE sp_actualizar_evento
    @id                   INT,
    @nombre               VARCHAR(250),
    @descripcion          VARCHAR(1000),
    @fecha                DATETIME,
    @entradas_totales     INT,
    @entradas_disponibles INT,
    @estado               VARCHAR(50),
    @local_id             INT,
    @mensaje              VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Evento WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El evento no existe o ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Evento WHERE nombre = @nombre AND fecha = @fecha AND id != @id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe otro evento con ese nombre en la misma fecha'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Local WHERE id = @local_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El local seleccionado no existe'; RETURN; END
        DECLARE @cap2 INT;
        SELECT @cap2 = capacidad FROM TB_Local WHERE id = @local_id;
        IF @entradas_totales > @cap2
        BEGIN SET @mensaje = 'Las entradas totales no pueden superar la capacidad del local (' + CAST(@cap2 AS VARCHAR) + ')'; RETURN; END
        UPDATE TB_Evento SET nombre = @nombre, descripcion = @descripcion, fecha = @fecha,
            entradas_totales = @entradas_totales, entradas_disponibles = @entradas_disponibles,
            estado = @estado, local_id = @local_id WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_actualizar_estado_evento', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_estado_evento;
GO
CREATE PROCEDURE sp_actualizar_estado_evento
    @id      INT,
    @estado  VARCHAR(50),
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Evento WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El evento no existe o ha sido eliminado'; RETURN; END
        IF @estado NOT IN ('ACTIVO','CANCELADO','FINALIZADO')
        BEGIN SET @mensaje = 'Estado no valido. Use: ACTIVO, CANCELADO o FINALIZADO'; RETURN; END
        UPDATE TB_Evento SET estado = @estado WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_evento', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_evento;
GO
CREATE PROCEDURE sp_eliminar_evento
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Evento WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El evento no existe o ya ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Venta WHERE evento_id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'No se puede eliminar el evento porque tiene ventas asociadas'; RETURN; END
        UPDATE TB_Evento SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- EVENTO PARTICIPANTE
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_evento_participante', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_evento_participante;
GO
CREATE PROCEDURE sp_insertar_evento_participante
    @evento_id       INT,
    @participante_id INT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Evento WHERE id = @evento_id AND eliminado = 0)
            THROW 50001, 'El evento no existe o ha sido eliminado.', 1;
        IF NOT EXISTS (SELECT 1 FROM TB_Participante WHERE id = @participante_id AND eliminado = 0)
            THROW 50002, 'El participante no existe o ha sido eliminado.', 1;
        IF EXISTS (SELECT 1 FROM TB_Evento_Participante WHERE evento_id = @evento_id AND participante_id = @participante_id)
            THROW 50003, 'El participante ya esta registrado en este evento.', 1;
        INSERT INTO TB_Evento_Participante (evento_id, participante_id) VALUES (@evento_id, @participante_id);
    END TRY
    BEGIN CATCH THROW; END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_eventoparticipante', 'P') IS NOT NULL DROP PROCEDURE sp_listar_eventoparticipante;
GO
CREATE PROCEDURE sp_listar_eventoparticipante
AS
BEGIN
    SET NOCOUNT ON;
    SELECT evento_id, participante_id FROM TB_Evento_Participante ORDER BY evento_id, participante_id;
END
GO

IF OBJECT_ID('dbo.sp_eliminar_evento_participante', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_evento_participante;
GO
CREATE PROCEDURE sp_eliminar_evento_participante
    @evento_id       INT,
    @participante_id INT,
    @mensaje         VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Evento_Participante WHERE evento_id = @evento_id AND participante_id = @participante_id)
        BEGIN SET @mensaje = 'La relacion evento-participante no existe.'; RETURN; END
        DELETE FROM TB_Evento_Participante WHERE evento_id = @evento_id AND participante_id = @participante_id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- PROMOCION
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_promocion', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_promocion;
GO
CREATE PROCEDURE sp_insertar_promocion
    @descripcion    VARCHAR(100),
    @valor          DECIMAL(6,2),
    @tipo_descuento VARCHAR(10),
    @evento_id      INT,
    @mensaje        VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Evento WHERE id = @evento_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El evento seleccionado no existe'; RETURN; END
        IF @tipo_descuento = 'Importe'    AND (@valor <= 0 OR @valor > 9999.99) BEGIN SET @mensaje = 'El importe debe estar entre 0.01 y 9999.99'; RETURN; END
        IF @tipo_descuento = 'Porcentaje' AND (@valor <= 0 OR @valor > 100)     BEGIN SET @mensaje = 'El porcentaje debe estar entre 0.01 y 100'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Promocion WHERE evento_id = @evento_id AND descripcion = @descripcion AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe una promocion con esa descripcion para este evento'; RETURN; END
        INSERT INTO TB_Promocion (descripcion, valor, tipo_descuento, evento_id, eliminado)
        VALUES (@descripcion, @valor, @tipo_descuento, @evento_id, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_promocion', 'P') IS NOT NULL DROP PROCEDURE sp_listar_promocion;
GO
CREATE PROCEDURE sp_listar_promocion
AS
BEGIN
    SET NOCOUNT ON;
    SELECT p.id, p.descripcion, p.valor, p.tipo_descuento, p.evento_id, e.nombre AS evento_nombre,
           CASE WHEN p.eliminado = 0 THEN 'ACTIVO' ELSE 'INACTIVO' END AS estado
    FROM TB_Promocion p INNER JOIN TB_Evento e ON p.evento_id = e.id
    WHERE p.eliminado = 0 ORDER BY e.nombre, p.descripcion;
END
GO

IF OBJECT_ID('dbo.sp_listar_promociones_por_evento', 'P') IS NOT NULL DROP PROCEDURE sp_listar_promociones_por_evento;
GO
CREATE PROCEDURE sp_listar_promociones_por_evento
    @evento_id INT
AS
BEGIN
    SET NOCOUNT ON;
    SELECT p.id, p.descripcion, p.valor, p.tipo_descuento, p.evento_id, e.nombre AS evento_nombre,
           CASE WHEN p.eliminado = 0 THEN 'ACTIVO' ELSE 'INACTIVO' END AS estado
    FROM TB_Promocion p INNER JOIN TB_Evento e ON p.evento_id = e.id
    WHERE p.evento_id = @evento_id ORDER BY p.descripcion;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_promocion', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_promocion;
GO
CREATE PROCEDURE sp_actualizar_promocion
    @id             INT,
    @descripcion    VARCHAR(100),
    @valor          DECIMAL(6,2),
    @tipo_descuento VARCHAR(10),
    @evento_id      INT,
    @mensaje        VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Promocion WHERE id = @id)
        BEGIN SET @mensaje = 'La promocion no existe'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Evento WHERE id = @evento_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El evento seleccionado no existe'; RETURN; END
        IF @tipo_descuento = 'Importe'    AND (@valor <= 0 OR @valor > 9999.99) BEGIN SET @mensaje = 'El importe debe estar entre 0.01 y 9999.99'; RETURN; END
        IF @tipo_descuento = 'Porcentaje' AND (@valor <= 0 OR @valor > 100)     BEGIN SET @mensaje = 'El porcentaje debe estar entre 0.01 y 100'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Promocion WHERE evento_id = @evento_id AND descripcion = @descripcion AND id != @id)
        BEGIN SET @mensaje = 'Ya existe otra promocion con esa descripcion para este evento'; RETURN; END
        UPDATE TB_Promocion SET descripcion = @descripcion, valor = @valor,
            tipo_descuento = @tipo_descuento, evento_id = @evento_id WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_promocion', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_promocion;
GO
CREATE PROCEDURE sp_eliminar_promocion
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Promocion WHERE id = @id)
        BEGIN SET @mensaje = 'La promocion no existe'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Promocion WHERE id = @id AND eliminado = 1)
        BEGIN SET @mensaje = 'La promocion ya ha sido eliminada'; RETURN; END
        UPDATE TB_Promocion SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_activar_promocion', 'P') IS NOT NULL DROP PROCEDURE sp_activar_promocion;
GO
CREATE PROCEDURE sp_activar_promocion
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Promocion WHERE id = @id)
        BEGIN SET @mensaje = 'La promocion no existe'; RETURN; END
        UPDATE TB_Promocion SET eliminado = 0 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- AUSPICIO
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_auspicio', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_auspicio;
GO
CREATE PROCEDURE sp_insertar_auspicio
    @cantidad   INT,
    @empresa_id INT,
    @evento_id  INT,
    @mensaje    VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Empresa WHERE id = @empresa_id AND eliminado = 0)
        BEGIN SET @mensaje = 'La empresa no existe o ha sido eliminada.'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Evento WHERE id = @evento_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El evento no existe o ha sido eliminado.'; RETURN; END
        IF @cantidad <= 0 BEGIN SET @mensaje = 'La cantidad debe ser mayor a 0.'; RETURN; END
        INSERT INTO TB_Auspicio (cantidad, empresa_id, evento_id, eliminado)
        VALUES (@cantidad, @empresa_id, @evento_id, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_auspicio', 'P') IS NOT NULL DROP PROCEDURE sp_listar_auspicio;
GO
CREATE PROCEDURE sp_listar_auspicio
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, cantidad, empresa_id, evento_id FROM TB_Auspicio WHERE eliminado = 0 ORDER BY id;
END
GO

IF OBJECT_ID('dbo.sp_actualizar_auspicio', 'P') IS NOT NULL DROP PROCEDURE sp_actualizar_auspicio;
GO
CREATE PROCEDURE sp_actualizar_auspicio
    @id         INT,
    @cantidad   INT,
    @empresa_id INT,
    @evento_id  INT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Auspicio WHERE id = @id AND eliminado = 0)
            THROW 50001, 'El auspicio no existe o ha sido eliminado.', 1;
        UPDATE TB_Auspicio SET cantidad = @cantidad, empresa_id = @empresa_id, evento_id = @evento_id WHERE id = @id;
    END TRY
    BEGIN CATCH THROW; END CATCH
END
GO

IF OBJECT_ID('dbo.sp_eliminar_auspicio', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_auspicio;
GO
CREATE PROCEDURE sp_eliminar_auspicio
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Auspicio WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'El auspicio no existe o ya ha sido eliminado.'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Entrada WHERE auspicio_id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'No se puede eliminar porque tiene entradas asociadas.'; RETURN; END
        UPDATE TB_Auspicio SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- ENTRADA
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_entrada', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_entrada;
GO
CREATE PROCEDURE sp_insertar_entrada
    @codigo      CHAR(12),
    @precio      DECIMAL(6,2),
    @evento_id   INT,
    @tipo_id     INT,
    @local_id    INT,
    @zona_id     INT,
    @auspicio_id INT = NULL,
    @mensaje     VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF EXISTS (SELECT 1 FROM TB_Entrada WHERE codigo = @codigo AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe una entrada con ese codigo.'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Evento WHERE id = @evento_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El evento no existe o ha sido eliminado.'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_TipoEntrada WHERE id = @tipo_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El tipo de entrada no existe.'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Zona WHERE local_id = @local_id AND id = @zona_id AND eliminado = 0)
        BEGIN SET @mensaje = 'La zona indicada no existe en ese local.'; RETURN; END
        IF @auspicio_id IS NOT NULL AND NOT EXISTS (SELECT 1 FROM TB_Auspicio WHERE id = @auspicio_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El auspicio indicado no existe.'; RETURN; END
        INSERT INTO TB_Entrada (codigo, precio, evento_id, tipo_id, local_id, zona_id, auspicio_id, eliminado)
        VALUES (@codigo, @precio, @evento_id, @tipo_id, @local_id, @zona_id, @auspicio_id, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_entrada', 'P') IS NOT NULL DROP PROCEDURE sp_listar_entrada;
GO
CREATE PROCEDURE sp_listar_entrada
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, codigo, precio, evento_id, tipo_id, local_id, zona_id, auspicio_id
    FROM TB_Entrada WHERE eliminado = 0 ORDER BY id;
END
GO

-- ------------------------------------------------------------
-- VENTA
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_venta', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_venta;
GO
CREATE PROCEDURE sp_insertar_venta
    @fecha              DATETIME,
    @tipo_comprobante   VARCHAR(50),
    @numero_comprobante VARCHAR(20),
    @cliente_id         INT,
    @evento_id          INT,
    @mensaje            VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Cliente WHERE id = @cliente_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El cliente no existe o ha sido eliminado.'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Evento WHERE id = @evento_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El evento no existe o ha sido eliminado.'; RETURN; END
        INSERT INTO TB_Venta (fecha, tipo_comprobante, numero_comprobante, cliente_id, evento_id, eliminado)
        VALUES (@fecha, @tipo_comprobante, @numero_comprobante, @cliente_id, @evento_id, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_venta', 'P') IS NOT NULL DROP PROCEDURE sp_listar_venta;
GO
CREATE PROCEDURE sp_listar_venta
AS
BEGIN
    SET NOCOUNT ON;
    SELECT id, fecha, tipo_comprobante, numero_comprobante, cliente_id, evento_id
    FROM TB_Venta WHERE eliminado = 0 ORDER BY id DESC;
END
GO

IF OBJECT_ID('dbo.sp_eliminar_venta', 'P') IS NOT NULL DROP PROCEDURE sp_eliminar_venta;
GO
CREATE PROCEDURE sp_eliminar_venta
    @id      INT,
    @mensaje VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Venta WHERE id = @id AND eliminado = 0)
        BEGIN SET @mensaje = 'La venta no existe o ya ha sido eliminada'; RETURN; END
        UPDATE TB_Venta SET eliminado = 1 WHERE id = @id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ------------------------------------------------------------
-- VENTA DETALLE
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertarventa_detalle', 'P') IS NOT NULL DROP PROCEDURE sp_insertarventa_detalle;
GO
CREATE PROCEDURE sp_insertarventa_detalle
    @venta_id   INT,
    @entrada_id INT,
    @cantidad   INT,
    @precio     DECIMAL(6,2),
    @descuento  DECIMAL(6,2),
    @mensaje    VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Venta WHERE id = @venta_id AND eliminado = 0)
        BEGIN SET @mensaje = 'La venta no existe o ha sido eliminada.'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_Entrada WHERE id = @entrada_id AND eliminado = 0)
        BEGIN SET @mensaje = 'La entrada no existe o ha sido eliminada.'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_VentaDetalle WHERE venta_id = @venta_id AND entrada_id = @entrada_id AND eliminado = 0)
        BEGIN SET @mensaje = 'Esta entrada ya esta registrada en el detalle de la venta.'; RETURN; END
        INSERT INTO TB_VentaDetalle (venta_id, entrada_id, cantidad, precio, descuento, eliminado)
        VALUES (@venta_id, @entrada_id, @cantidad, @precio, @descuento, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_ventadetalle', 'P') IS NOT NULL DROP PROCEDURE sp_listar_ventadetalle;
GO
CREATE PROCEDURE sp_listar_ventadetalle
AS
BEGIN
    SET NOCOUNT ON;
    SELECT venta_id, entrada_id, cantidad, precio, descuento
    FROM TB_VentaDetalle WHERE eliminado = 0 ORDER BY venta_id, entrada_id;
END
GO

-- ------------------------------------------------------------
-- PAGO
-- ------------------------------------------------------------

IF OBJECT_ID('dbo.sp_insertar_pago', 'P') IS NOT NULL DROP PROCEDURE sp_insertar_pago;
GO
CREATE PROCEDURE sp_insertar_pago
    @venta_id    INT,
    @metodo_id   INT,
    @monto       DECIMAL(8,2),
    @fecha       DATETIME,
    @estado      VARCHAR(50),
    @observacion VARCHAR(200) = NULL,
    @mensaje     VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Venta WHERE id = @venta_id AND eliminado = 0)
        BEGIN SET @mensaje = 'La venta no existe o ha sido eliminada.'; RETURN; END
        IF NOT EXISTS (SELECT 1 FROM TB_MetodoPago WHERE id = @metodo_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El metodo de pago no existe.'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Pago WHERE venta_id = @venta_id AND metodo_id = @metodo_id AND eliminado = 0)
        BEGIN SET @mensaje = 'Ya existe un pago con ese metodo para esta venta.'; RETURN; END
        INSERT INTO TB_Pago (venta_id, metodo_id, monto, fecha, estado, observacion, eliminado)
        VALUES (@venta_id, @metodo_id, @monto, @fecha, @estado, @observacion, 0);
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

IF OBJECT_ID('dbo.sp_listar_pago', 'P') IS NOT NULL DROP PROCEDURE sp_listar_pago;
GO
CREATE PROCEDURE sp_listar_pago
AS
BEGIN
    SET NOCOUNT ON;
    SELECT venta_id, metodo_id, monto, fecha, estado, observacion
    FROM TB_Pago WHERE eliminado = 0 ORDER BY venta_id, metodo_id;
END
GO

IF OBJECT_ID('dbo.sp_anular_pago', 'P') IS NOT NULL DROP PROCEDURE sp_anular_pago;
GO
CREATE PROCEDURE sp_anular_pago
    @venta_id  INT,
    @metodo_id INT,
    @mensaje   VARCHAR(500) OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM TB_Pago WHERE venta_id = @venta_id AND metodo_id = @metodo_id AND eliminado = 0)
        BEGIN SET @mensaje = 'El pago no existe o ya ha sido eliminado'; RETURN; END
        IF EXISTS (SELECT 1 FROM TB_Pago WHERE venta_id = @venta_id AND metodo_id = @metodo_id AND estado = 'Anulado')
        BEGIN SET @mensaje = 'El pago ya esta anulado'; RETURN; END
        UPDATE TB_Pago SET estado = 'Anulado' WHERE venta_id = @venta_id AND metodo_id = @metodo_id;
        SET @mensaje = '';
    END TRY
    BEGIN CATCH SET @mensaje = ERROR_MESSAGE(); END CATCH
END
GO

-- ============================================================
-- DATOS DE PRUEBA
-- ============================================================

-- Distritos
INSERT INTO TB_Distrito (nombre) VALUES
    ('Miraflores'), ('San Isidro'), ('Barranco'), ('Surco');

-- Categorias
INSERT INTO TB_Categoria (descripcion) VALUES
    ('Musica'), ('Deporte'), ('Teatro y Danza'), ('Tecnologia');

-- Generos
INSERT INTO TB_Genero (descripcion, categoria_id) VALUES
    ('Rock',           1),
    ('Salsa',          1),
    ('Reggaeton',      1),
    ('Futbol',         2),
    ('Basquet',        2),
    ('Ballet',         3),
    ('Teatro Clasico', 3),
    ('Conferencia',    4);

-- Empresas
INSERT INTO TB_Empresa (ruc, razon_social) VALUES
    ('20100012345', 'Coca-Cola Peru S.A.C.'),
    ('20200067890', 'BCP Banco de Credito S.A.'),
    ('20300045678', 'Claro Peru S.A.C.');

-- Clientes
INSERT INTO TB_Cliente (nombres, apellidos, tipo_documento, numero_documento) VALUES
    ('Carlos',   'Mendoza Torres',  'DNI', '45123678'),
    ('Luciana',  'Quispe Flores',   'DNI', '38956412'),
    ('Andrea',   'Salinas Pacheco', 'DNI', '52034871'),
    ('Roberto',  'Gutierrez Vega',  'DNI', '61782390'),
    ('Patricia', 'Lozano Ramos',    'DNI', '47290183');

-- Metodos de Pago
INSERT INTO TB_MetodoPago (descripcion) VALUES
    ('Efectivo'), ('Tarjeta de Credito'), ('Yape'), ('Plin');

-- Tipos de Entrada
INSERT INTO TB_TipoEntrada (descripcion) VALUES
    ('General'), ('VIP'), ('Preferencial'), ('Estudiante');

-- Locales
INSERT INTO TB_Local (nombre, direccion, capacidad, asientos, distrito_id) VALUES
    ('Estadio Nacional',       'Av. Jose Diaz s/n',         45000, 45000, 1),
    ('Anfiteatro Barranco',    'Av. Pedro de Osma 112',      1500,    800, 3),
    ('Centro de Convenciones', 'Av. Javier Prado Este 2465', 3000,   2000, 2),
    ('Polideportivo Surco',    'Av. Primavera 980',          5000,   3000, 4);

-- Zonas
INSERT INTO TB_Zona (local_id, id, nombre, capacidad) VALUES
    (1, 1, 'Tribuna Norte',   11000),
    (1, 2, 'Tribuna Sur',     11000),
    (1, 3, 'Platea Este',     11500),
    (1, 4, 'Platea Oeste',    11500),
    (2, 1, 'Patio Central',     900),
    (2, 2, 'Galeria Alta',      600),
    (3, 1, 'Salon Principal',  2000),
    (3, 2, 'Salon B',          1000),
    (4, 1, 'Cancha Central',   3000),
    (4, 2, 'Graderias',        2000);

-- Participantes
INSERT INTO TB_Participante (nombre, genero_id) VALUES
    ('Grupo Noche de Bohemia',  2),
    ('Orquesta Sinfonica Lima', 6),
    ('Los Rockets',             1),
    ('Ballet Nacional Peru',    6),
    ('TechTalks Peru',          8);

-- Eventos
INSERT INTO TB_Evento (nombre, descripcion, fecha, entradas_totales, entradas_disponibles, estado, local_id) VALUES
    ('Festival de Rock Lima 2026',
     'El mejor festival de rock del anyo con bandas nacionales e internacionales.',
     '20260815 18:00:00', 40000, 40000, 'ACTIVO', 1),
    ('Noche de Salsa en Barranco',
     'Gran velada salsera con la mejor orquesta de Lima.',
     '20260720 20:00:00', 1200, 1200, 'ACTIVO', 2),
    ('Tech Summit Peru 2026',
     'Conferencia de tecnologia e innovacion con ponentes internacionales.',
     '20260905 09:00:00', 2500, 2500, 'ACTIVO', 3),
    ('Gala de Ballet Clasico',
     'Presentacion del Ballet Nacional con el Lago de los Cisnes.',
     '20261010 19:30:00', 700, 700, 'ACTIVO', 2);

-- Evento - Participante
INSERT INTO TB_Evento_Participante (evento_id, participante_id) VALUES
    (1, 3), (2, 1), (3, 5), (4, 4), (4, 2);

-- Auspicios
INSERT INTO TB_Auspicio (cantidad, empresa_id, evento_id) VALUES
    (5000, 1, 1), (3000, 2, 1), (1000, 3, 2), (2000, 2, 3), (500, 1, 4);

-- Promociones
INSERT INTO TB_Promocion (descripcion, valor, tipo_descuento, evento_id) VALUES
    ('Descuento Estudiante 20%', 20.00, 'Porcentaje', 1),
    ('Promo Madrugadora 2x1',    50.00, 'Importe',    1),
    ('Happy Hour Salsero',       15.00, 'Porcentaje', 2),
    ('Early Bird Tech',          30.00, 'Porcentaje', 3),
    ('Entrada Solidaria Ballet', 10.00, 'Importe',    4);

-- Entradas
INSERT INTO TB_Entrada (codigo, precio, evento_id, tipo_id, local_id, zona_id, auspicio_id) VALUES
    ('ROCK001GENR',  80.00, 1, 1, 1, 1, NULL),
    ('ROCK002GENR',  80.00, 1, 1, 1, 2, NULL),
    ('ROCK003VIP_', 250.00, 1, 2, 1, 3, 1),
    ('ROCK004PREF', 150.00, 1, 3, 1, 4, 2),
    ('SALS001GENR',  50.00, 2, 1, 2, 1, NULL),
    ('SALS002VIP_', 120.00, 2, 2, 2, 2, 3),
    ('TECH001GENR', 200.00, 3, 1, 3, 1, 4),
    ('TECH002ESTU', 100.00, 3, 4, 3, 2, NULL),
    ('BALE001GENR',  60.00, 4, 1, 2, 1, 5),
    ('BALE002VIP_', 180.00, 4, 2, 2, 2, NULL);

-- Ventas
INSERT INTO TB_Venta (fecha, tipo_comprobante, numero_comprobante, cliente_id, evento_id) VALUES
    ('20260601 10:30:00', 'Boleta',  'B001-000001', 1, 1),
    ('20260602 14:15:00', 'Boleta',  'B001-000002', 2, 2),
    ('20260603 09:00:00', 'Factura', 'F001-000001', 3, 3),
    ('20260605 18:45:00', 'Boleta',  'B001-000003', 4, 4),
    ('20260610 11:20:00', 'Boleta',  'B001-000004', 5, 1);

-- Detalles de Venta
INSERT INTO TB_VentaDetalle (venta_id, entrada_id, cantidad, precio, descuento) VALUES
    (1, 1, 2,  80.00,  0.00),
    (1, 3, 1, 250.00, 50.00),
    (2, 5, 2,  50.00,  7.50),
    (3, 7, 1, 200.00, 60.00),
    (4, 9, 2,  60.00, 10.00),
    (5, 2, 3,  80.00, 16.00);

-- Pagos
INSERT INTO TB_Pago (venta_id, metodo_id, monto, fecha, estado, observacion) VALUES
    (1, 2, 460.00, '20260601 10:32:00', 'Pagado', NULL),
    (2, 3,  92.50, '20260602 14:17:00', 'Pagado', NULL),
    (3, 2, 140.00, '20260603 09:05:00', 'Pagado', 'Pago corporativo'),
    (4, 1, 110.00, '20260605 18:50:00', 'Pagado', NULL),
    (5, 4, 192.00, '20260610 11:22:00', 'Pagado', NULL);

GO
-- ============================================================
-- FIN DEL SCRIPT
-- ============================================================