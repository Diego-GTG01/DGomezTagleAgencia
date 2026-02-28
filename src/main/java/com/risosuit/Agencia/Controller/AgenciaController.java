
package com.risosuit.Agencia.Controller;

import com.risosuit.Agencia.DAO.AgenciaDAOImplementation;
import com.risosuit.Agencia.ML.Agencia;
import com.risosuit.Agencia.ML.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author ALIEN62
 */
@Controller

public class AgenciaController {
    @Autowired
    private AgenciaDAOImplementation AgenciaDAOImplementation;
    @RequestMapping("")
    public String GetAll(Model model){
        Result Result = AgenciaDAOImplementation.GetAll();
        model.addAttribute("Agencias", Result.Objects);
        
        return "index";
    
    }


    @RequestMapping("AgregarAgencia")
    public String AddAgencia(Model model){
        
        model.addAttribute("Agencia", new Agencia());
        
        return "Formulario";
    
    }
    
    @PostMapping("AgregarAgencia")
    public String AddAgencia(@ModelAttribute("Agencia") Agencia Agencia,Model model){
        Result Result= null;
        if (Agencia.Vehiculos.get(0).getDescripcion().equals("")) {
            Result = AgenciaDAOImplementation.Add(Agencia);
        }else{
            Result = AgenciaDAOImplementation.AddAgenciaVehiculo(Agencia);

        }
        
        return "redirect:/";
    
    }
    
    @GetMapping("DeleteAgencia/{idAgencia}")
    public String DeleteAgencia(@PathVariable("idAgencia") int idAgencia){
        Result Result = AgenciaDAOImplementation.Delete(idAgencia);

        return "redirect:/";
    }
    
    @GetMapping("Detalle/{idAgencia}")
    public String GetById(@PathVariable("idAgencia") int idAgencia, Model model){
        Result Result = AgenciaDAOImplementation.GetById(idAgencia);
        model.addAttribute("Agencia", (Agencia) Result.Object);

        return "Detalle";
    }
    
}
