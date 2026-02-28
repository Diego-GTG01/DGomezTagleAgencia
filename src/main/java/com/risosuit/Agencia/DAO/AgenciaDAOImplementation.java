/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.risosuit.Agencia.DAO;

import com.risosuit.Agencia.ML.Agencia;
import com.risosuit.Agencia.ML.Result;
import com.risosuit.Agencia.ML.Vehiculo;
import java.sql.ResultSet;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author ALIEN62
 */
@Repository
public class AgenciaDAOImplementation implements IAgencia {

    @Autowired
    private JdbcTemplate jdbctemplate;

    @Override
    public Result GetAll() {
        Result Result = new Result();
        Result.Objects = new ArrayList<>();
        try {
            jdbctemplate.execute("{CALL AgenciaVehiculosGetAllSP(?)}",
                    (CallableStatementCallback<Boolean>) callablestatement -> {
                        callablestatement.registerOutParameter(1, java.sql.Types.REF_CURSOR);
                        callablestatement.execute();
                        ResultSet resultset = (ResultSet) callablestatement.getObject(1);

                        while (resultset.next()) {
                            Agencia Agencia = new Agencia();
                            Agencia.Vehiculos = new ArrayList<>();
                            Vehiculo Vehiculo = new Vehiculo();
                            Agencia.setIdAgencia(resultset.getInt("idAgencia"));
                            Agencia.setNombre(resultset.getString("Nombre"));
                            Agencia.setNombreEncargado(resultset.getString("NombreEncargado"));
                            Agencia.setCorreo(resultset.getString("Correo"));
                            Agencia.setTelefono(resultset.getString("Telefono"));
                            Agencia.setCeluar(resultset.getString("Celular"));
                            Vehiculo.setIdVehiculo(resultset.getInt("idvehiculo"));
                            Vehiculo.setDescripcion(resultset.getString("Descripcion"));
                            Vehiculo.setModelo(resultset.getString("Modelo"));
                            Vehiculo.setEstado(resultset.getString("Estado"));

                            Agencia.Vehiculos.add(Vehiculo);
                            Result.Objects.add(Agencia);

                        }
                        resultset.close();
                        Result.Correct = true;

                        return true;
                    });

        } catch (Exception e) {
            Result.Correct = false;
            Result.ex = e;
            Result.MessageError = e.getLocalizedMessage();

        }

        return Result;
    }

    @Override
    public Result GetById(int idAgencia) {
        Result Result = new Result();
        jdbctemplate.execute("{CALL AgenciaVehiculosGetByIdSP(?,?) }",
                (CallableStatementCallback<Boolean>) callablestatement -> {

                    callablestatement.registerOutParameter(1, java.sql.Types.REF_CURSOR);
                    callablestatement.setInt(2, idAgencia);
                    callablestatement.execute();
                    ResultSet resultset = (ResultSet) callablestatement.getObject(1);
                    if (resultset.next()) {
                        Agencia Agencia = new Agencia();
                        Agencia.Vehiculos = new ArrayList<>();
                        Vehiculo Vehiculo = new Vehiculo();
                        Agencia.setIdAgencia(resultset.getInt("idAgencia"));
                        Agencia.setNombre(resultset.getString("Nombre"));
                        Agencia.setNombreEncargado(resultset.getString("NombreEncargado"));
                        Agencia.setCorreo(resultset.getString("Correo"));
                        Agencia.setTelefono(resultset.getString("Telefono"));
                        Agencia.setCeluar(resultset.getString("Celular"));
                        Vehiculo.setIdVehiculo(resultset.getInt("idvehiculo"));
                        Vehiculo.setDescripcion(resultset.getString("Descripcion"));
                        Vehiculo.setModelo(resultset.getString("Modelo"));
                        Vehiculo.setEstado(resultset.getString("Estado"));
                        Agencia.Vehiculos.add(Vehiculo);
                        Result.Object = Agencia;
                        Result.Correct=true;
                    }

                    resultset.close();

                    return true;
                });
        return Result;// nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Result Add(Agencia Agencia) {
        Result Result = new Result();
        try {
            jdbctemplate.execute("{CALL AgenciaAddSP(?,?,?,?,?)}",
                    (CallableStatementCallback<Boolean>) callablestatement -> {
                        callablestatement.setString(1, Agencia.getNombre());
                        callablestatement.setString(2, Agencia.getNombreEncargado());
                        callablestatement.setString(3, Agencia.getCorreo());
                        callablestatement.setString(4, Agencia.getTelefono());
                        callablestatement.setString(5, Agencia.getCeluar());
                        if (callablestatement.executeUpdate() != 0) {
                            Result.Correct = true;

                        } else {
                            Result.Correct = false;
                        }
                        return true;
                    });
        } catch (Exception e) {
            Result.Correct = false;
            Result.MessageError = e.getLocalizedMessage();
            Result.ex = e;
        }

        return Result;
    }

    @Override
    public Result AddAgenciaVehiculo(Agencia Agencia) {
        Result Result = new Result();
        try {
            jdbctemplate.execute("{CALL AgenciaVehiculoAdd(?,?,?,?,?,?,?,?)}",
                    (CallableStatementCallback<Boolean>) callablestatement -> {
                        callablestatement.setString(1, Agencia.getNombre());
                        callablestatement.setString(2, Agencia.getNombreEncargado());
                        callablestatement.setString(3, Agencia.getCorreo());
                        callablestatement.setString(4, Agencia.getTelefono());
                        callablestatement.setString(5, Agencia.getCeluar());
                        callablestatement.setString(6, Agencia.Vehiculos.get(0).getDescripcion());
                        callablestatement.setString(7, Agencia.Vehiculos.get(0).getModelo());
                        callablestatement.setString(8, Agencia.Vehiculos.get(0).getEstado());
                        if (callablestatement.executeUpdate() != 0) {
                            Result.Correct = true;

                        } else {
                            Result.Correct = false;
                        }
                        return true;
                    });
        } catch (Exception e) {
            Result.Correct = false;
            Result.MessageError = e.getLocalizedMessage();
            Result.ex = e;
        }

        return Result;
    }

    @Override
    public Result Update(Agencia Agencia) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from
                                                                       // nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Result Delete(int idAgencia) {
        Result Result = new Result();
        try {
            jdbctemplate.execute("{CALL AgenciaVehiculoDelete(?)}",
                    (CallableStatementCallback<Boolean>) callablestatement -> {
                        callablestatement.setInt(1, idAgencia);

                        if (callablestatement.executeUpdate() != 0) {
                            Result.Correct = true;
                        } else {
                            Result.Correct = false;
                            Result.MessageError = "Algo salio mal";
                        }
                        return true;
                    });
        } catch (Exception e) {
            Result.Correct = false;
            Result.MessageError = e.getLocalizedMessage();
            Result.ex = e;
        }

        return Result;

    }

}
