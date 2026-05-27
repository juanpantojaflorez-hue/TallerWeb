/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package univalle.edu.co.fpoe.web;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;
import univalle.edu.co.fpoe.logica.ILogica;
import univalle.edu.co.fpoe.modelo.Asignatura;

/**
 *
 * @author Sala Sistemas
 * 
 */
@Named(value="controlAs")
@SessionScoped //para guardar la sesión y que guarde el estado
public class ControladorAsignaturas implements Serializable{  //para que guarde cada solicituda del usuario
    
    private Asignatura  asignatura = new Asignatura("7500C","FPOE",(byte)3,(byte)3);

    @Inject
    private ILogica logica;
    
    public Asignatura getAsignatura() {
        return asignatura;
    }
    
    
    //interfaz grafica y toca capturar los errores
    
    public void guardar() {
        
        try {
            this.logica.crearAsignatura(this.asignatura);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("La asignatura fue guardada"));
        } catch (Exception ex) {
            Logger.getLogger(ControladorAsignaturas.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
    
}
