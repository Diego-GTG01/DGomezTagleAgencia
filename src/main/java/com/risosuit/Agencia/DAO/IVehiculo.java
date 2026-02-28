
package com.risosuit.Agencia.DAO;

import com.risosuit.Agencia.ML.Agencia;
import com.risosuit.Agencia.ML.Result;
import com.risosuit.Agencia.ML.Vehiculo;

public interface IVehiculo {
    

    public Result Add(Vehiculo Vehiculo);
    public Result Update(Vehiculo Vehiculo);
    public Result Delete(int idVehiculo);
    
}
