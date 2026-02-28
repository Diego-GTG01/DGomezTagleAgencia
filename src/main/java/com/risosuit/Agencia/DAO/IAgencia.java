
package com.risosuit.Agencia.DAO;

import com.risosuit.Agencia.ML.Agencia;
import com.risosuit.Agencia.ML.Result;

public interface IAgencia {
    
    public Result GetAll();
    public Result GetById(int idAgencia);
    public Result Add(Agencia Agencia);
    public Result AddAgenciaVehiculo(Agencia Agencia);
    public Result Update(Agencia Agencia);
    public Result Delete(int idAgencia);
    
}
