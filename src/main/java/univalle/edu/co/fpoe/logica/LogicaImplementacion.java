/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package univalle.edu.co.fpoe.logica;

import co.edu.uvpalmira.fpoe.jpalib.NonexistentEntityException;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import univalle.edu.co.fpoe.modelo.Asignatura;
import univalle.edu.co.fpoe.persistencia.AsignaturaDAO;

/**
 *
 * @author Sala Sistemas
 */

@ApplicationScoped
public class LogicaImplementacion implements ILogica {

    @PersistenceUnit(name = "ProjectPU")
    private EntityManagerFactory emf;
    
    private AsignaturaDAO asignaturaDAO;

    public LogicaImplementacion(EntityManagerFactory emf, AsignaturaDAO asignaturaDAO) {
        this.emf = emf;
        this.asignaturaDAO = asignaturaDAO;
    }
    
    @PostConstruct
    public void init(){
        
        this.asignaturaDAO =  new AsignaturaDAO(this.emf);
    }
    
    @Override
    public void crearAsignatura(Asignatura asignatura) throws SQLIntegrityConstraintViolationException, Exception{
        
        this.asignaturaDAO.create(asignatura);
        
    }

    @Override
    public void modificarAsignatura(Asignatura asignatura) throws NonexistentEntityException, Exception {
        
        this.asignaturaDAO.edit(asignatura);
    }

    @Override
    public Asignatura buscarAsignatura(String codigo) {
        
        return this.asignaturaDAO.buscarPorCodigo(codigo);
        
        
    }

    @Override
    public List<Asignatura> buscarAsignaturas() {
        
        return this.asignaturaDAO.findEntities();
    }
    
}
