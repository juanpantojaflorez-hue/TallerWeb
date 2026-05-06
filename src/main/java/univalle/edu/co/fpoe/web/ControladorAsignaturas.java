/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package univalle.edu.co.fpoe.web;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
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

    public Asignatura getAsignatura() {
        return asignatura;
    }
    
    
    
    
}
