
CREATE TABLE Agencia(
    idAgencia NUMBER GENERATED ALWAYS AS IDENTITY,
    Nombre VARCHAR(50),
    NombreEncargado VARCHAR(50),
    Correo VARCHAR(50),
    Telefono VARCHAR(20),
    Celular VARCHAR(20),
    PRIMARY KEY (idAgencia)
    
);
DROP TABLE VEHICULO;
DROP TABLE Agencia;
    


CREATE TABLE Vehiculo(
    idVehiculo Number GENERATED ALWAYS AS IDENTITY,
    Modelo VARCHAR (50),
    Estado Varchar (50),
    idAgencia Number,
    
    Foreign Key(idAgencia) REFERENCES Agencia(idAgencia)
)
--AGENCIA
-- ADD
CREATE OR REPLACE PROCEDURE AgenciaAddSP(
    pNombre IN VARCHAR,
    pNombreEncargado VARCHAR,
    pCorreo IN VARCHAR,
    pTelefono IN VARCHAR,
    pCelular IN VARCHAR
    
)
AS
BEGIN
    INSERT INTO Agencia (Nombre, NombreEncargado, Correo, Telefono, Celular) VALUES(pNombre, pNombreEncargado, pCorreo, pTelefono, pCelular);

END AgenciaAddSP;

CALL AgenciaAddSP('AGENCIA OROPEZA','Pedro Perez','oropeza@gmail.com','5578081966','5578123689');
select*from Agencia;

--GET ALL

CREATE OR REPLACE PROCEDURE AgenciaGetAllSP(
    pCursor OUT SYS_REFCURSOR
    
)
AS
BEGIN
    OPEN pCursor FOR SELECT IdAgencia, Nombre, NombreEncargado,  Correo, Telefono, Celular
    FROM Agencia;
    

END AgenciaGetAllSP;

VAR pCursor REFCURSOR;
CALL AgenciaGetAllSP(:pCursor);
PRINT pCursor;

--GET BY ID

CREATE OR REPLACE PROCEDURE AgenciaGetByIdSP(
    pCursor OUT SYS_REFCURSOR,
    pIdAgencia IN NUMBER
    
)
AS
BEGIN
    OPEN pCursor FOR SELECT IdAgencia, Nombre, NombreEncargado,  Correo, Telefono, Celular
    FROM Agencia 
    WHERE IdAgencia=pIdAgencia;
    

END AgenciaGetByIdSP;

VAR pCursor REFCURSOR;
CALL AgenciaGetByIdSP(:pCursor,1);
PRINT pCursor;


--UPDATE

CREATE OR REPLACE PROCEDURE AgenciaUpdateSP(
    pIdAgencia IN NUMBER,
    pNombre IN VARCHAR,
    pNombreEncargado VARCHAR,
    pCorreo IN VARCHAR,
    pTelefono IN VARCHAR,
    pCelular IN VARCHAR
    
    
)
AS
BEGIN
    UPDATE Agencia SET  Nombre=pNombre, NombreEncargado=pNombreEncargado, Correo=pCorreo, Telefono=pTelefono, Celular=pCelular
    WHERE IdAgencia= pIdAgencia;

END AgenciaUpdateSP;

CALL AgenciaUpdateSP(1,'VEHICULOS GOMEZ TAGLE','GOMEZ TAGLE DIEGO','Diegogtg@gmail.com','7889456512','32126545');
select*from Agencia;


--DELETE
CREATE OR REPLACE PROCEDURE AgenciaDeleteSP(
    pIdAgencia IN NUMBER
    
)
AS
BEGIN
    DELETE Agencia WHERE IdAgencia=pidagencia;
    

END AgenciaDeleteSP;

CALL AgenciaDeleteSP(1);
select*from Agencia;




--Vehiculo

DROP TABLE Vehiculo;
CREATE TABLE Vehiculo(
    idVehiculo Number GENERATED ALWAYS AS IDENTITY,
    Descripcion VARCHAR(100),
    Modelo VARCHAR (50),
    Estado Varchar (50),
    idAgencia Number,
    
    Foreign Key(idAgencia) REFERENCES Agencia(idAgencia)
)
-- ADD
CREATE OR REPLACE PROCEDURE VehiculoAddSP(
    pDescripcion IN VARCHAR,
    pModelo IN VARCHAR,
    pEstado VARCHAR,
    pIdAgencia NUMBER
    
)
AS
BEGIN
    INSERT INTO VEHICULO (Descripcion, Modelo, Estado, IdAgencia) VALUES(pDescripcion, pModelo, pEstado, pIdAgencia);

END VehiculoAddSP;

CALL VehiculoAddSP('NISAN TSURU','2000','Tuneado',2);
select*from Vehiculo;

--GET ALL

CREATE OR REPLACE PROCEDURE VehiculoGetAllSP(
    pCursor OUT SYS_REFCURSOR
    
)
AS
BEGIN
    OPEN pCursor FOR SELECT IdVehiculo,Descripcion, Modelo, Estado, IdAgencia
    FROM Vehiculo;
    

END VehiculoGetAllSP;

VAR pCursor REFCURSOR;
CALL VehiculoGetAllSP(:pCursor);
PRINT pCursor;

--GET BY ID

CREATE OR REPLACE PROCEDURE VehiculoGetByIdSP(
    pCursor OUT SYS_REFCURSOR,
    pIdVehiculo IN NUMBER
    
)
AS
BEGIN
    OPEN pCursor FOR SELECT  IdVehiculo,Descripcion, Modelo, Estado, IdAgencia
    FROM Vehiculo 
    WHERE idVehiculo=pIdVehiculo;
    

END VehiculoGetByIdSP;

VAR pCursor REFCURSOR;
CALL VehiculoGetByIdSP(:pCursor,1);
PRINT pCursor;

--GET BY IDAgencia

CREATE OR REPLACE PROCEDURE VehiculoGetByIdAgenciaSP(
    pCursor OUT SYS_REFCURSOR,
    pIdAgencia IN NUMBER
    
)
AS
BEGIN
    OPEN pCursor FOR SELECT  IdVehiculo,Descripcion, Modelo, Estado, IdAgencia
    FROM Vehiculo 
    WHERE idAgencia=pIdAgencia;
    

END VehiculoGetByIdAgenciaSP;

VAR pCursor REFCURSOR;
CALL VehiculoGetByIdAgenciaSP(:pCursor,2);
PRINT pCursor;


--UPDATE

CREATE OR REPLACE PROCEDURE VehiculoUpdateSP(
    pIdVehiculo IN NUMBER,
    pDescripcion IN VARCHAR,
    pModelo IN VARCHAR,
    pEstado VARCHAR,
    pIdAgencia NUMBER
    
    
)
AS
BEGIN
    UPDATE Vehiculo SET  Descripcion=pDescripcion, Modelo=pModelo,Estado= pEstado, IdAgencia=pIdAgencia
    WHERE IdVehiculo= pIdVehiculo;

END VehiculoUpdateSP;

CALL VehiculoUpdateSP(1,'CHEVY POP','2000', 'Buen Estado',2);
select*from Vehiculo;


--DELETE
CREATE OR REPLACE PROCEDURE VehiculoDeleteSP(
    pIdVehiculo IN NUMBER
    
)
AS
BEGIN
    DELETE Vehiculo WHERE idVehiculo=pIdVehiculo;
    

END VehiculoDeleteSP;

CALL VehiculoDeleteSP(1);
select*from Vehiculo;



--GET ALL AGENCIAS Y Veiculos


CREATE OR REPLACE PROCEDURE AgenciaVehiculosGetAllSP(
    pCursor OUT SYS_REFCURSOR

)
AS
BEGIN
    OPEN pCursor FOR SELECT Agencia.IdAgencia, Agencia.Nombre, Agencia.NombreEncargado,  Agencia.Correo, Agencia.Telefono, Agencia.Celular,
     Vehiculo.IdVehiculo,Vehiculo.Descripcion, Vehiculo.Modelo, Vehiculo.Estado
     FROM Agencia
     LEFT JOIN Vehiculo ON Agencia.IdAgencia= Vehiculo.IdAgencia
     
    ; 
END AgenciaVehiculosGetAllSP;

VAR pCursor REFCURSOR;
CALL AgenciaVehiculosGetAllSP(:pCursor);
PRINT pCursor;


CREATE OR REPLACE PROCEDURE AgenciaVehiculosGetByIdSP(
    pCursor OUT SYS_REFCURSOR,
    pIdAgencia NUMBER

)
AS
BEGIN
    OPEN pCursor FOR SELECT Agencia.IdAgencia, Agencia.Nombre, Agencia.NombreEncargado,  Agencia.Correo, Agencia.Telefono, Agencia.Celular,
     Vehiculo.IdVehiculo,Vehiculo.Descripcion, Vehiculo.Modelo, Vehiculo.Estado
     FROM Agencia
     LEFT JOIN Vehiculo ON Agencia.IdAgencia= Vehiculo.IdAgencia
     WHERE Agencia.idAgencia =pIdAgencia
     
    ; 
END AgenciaVehiculosGetByIdSP;

VAR pCursor REFCURSOR;
CALL AgenciaVehiculosGetByIdSP(:pCursor, 8);
PRINT pCursor;

select*from Agencia;
CREATE OR REPLACE PROCEDURE AgenciaVehiculoAdd(
    pNombre IN VARCHAR,
    pNombreEncargado VARCHAR,
    pCorreo IN VARCHAR,
    pTelefono IN VARCHAR,
    pCelular IN VARCHAR,
    pDescripcion IN VARCHAR,
    pModelo IN VARCHAR,
    pEstado VARCHAR

)
AS
    vIdAgencia Number;
BEGIN
    INSERT INTO Agencia (Nombre, NombreEncargado, Correo, Telefono, Celular) VALUES(pNombre, pNombreEncargado, pCorreo, pTelefono, pCelular)
    Returning (IdAgencia) INTO vIdAgencia;
    INSERT INTO VEHICULO (Descripcion, Modelo, Estado, IdAgencia) VALUES(pDescripcion, pModelo, pEstado, vIdAgencia);
    COMMIT;
    EXCEPTION
    WHEN OTHERS THEN
        ROLLBACK; 
        RAISE;
    
    
END AgenciaVehiculoAdd;



CREATE OR REPLACE PROCEDURE AgenciaVehiculoDelete(
    pIdAgencia IN VARCHAR
    

)
AS
    vIdAgencia Number;
BEGIN
    Delete Vehiculo WHERE IdAgencia=pIdAgencia;
    Delete Agencia WHERE IdAgencia=pIdAgencia;
    COMMIT;
    EXCEPTION
    WHEN OTHERS THEN
        ROLLBACK; 
        RAISE;
    
    
END AgenciaVehiculoDelete;

CALL AgenciaVehiculoDelete(5)
SELECT*FROM Agencia;