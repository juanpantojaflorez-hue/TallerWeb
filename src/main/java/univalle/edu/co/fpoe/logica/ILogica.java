/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package univalle.edu.co.fpoe.logica;

import co.edu.uvpalmira.fpoe.jpalib.NonexistentEntityException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import univalle.edu.co.fpoe.modelo.Asignatura;

/**
 *
 * @author Sala Sistemas
 */
public interface ILogica {

    //ES COMO UNA CLASE EN LA QUE LOS METOSDOS NO SE IPLEMENTAN PERO HAY QUE PONER EL NOMBRE DE LOS METODOS QUE VAN A SER IMPLEMENTADOS DESPUES
    public void crearAsignatura(Asignatura asignatura)throws SQLIntegrityConstraintViolationException, Exception;

    public void modificarAsignatura(Asignatura asignatura)throws NonexistentEntityException, Exception;

    public Asignatura buscarAsignatura(String codigo);
    
    public List<Asignatura> buscarAsignaturas();

}
