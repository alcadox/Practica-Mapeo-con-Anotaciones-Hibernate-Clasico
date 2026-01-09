package entidades;

import jakarta.persistence.*;
import java.sql.Date;

@Entity
@Table(name = "empleados")
public class Empleado {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "emp_no")
    private int empNo;

    @Basic
    @Column(name = "nombre")
    private String nombre;

    @Basic
    @Column(name = "apellido")
    private String apellido;

    @Basic
    @Column(name = "oficio")
    private String oficio;

    @Basic
    @Column(name = "fecha_alt")
    private Date fechaAlt;

    @Basic
    @Column(name = "salario")
    private Double salario;

    /*
     * --- PUNTO CRÍTICO: EL DOBLE MAPEO ---
     * Fijaos que abajo tenemos 'deptNo' (int) y 'departamentosByDeptNo' (Objeto).
     * Ambos apuntan a la misma columna en SQL: "dept_no".
     * Hibernate prohíbe que dos atributos escriban en la misma columna a la vez.
     *
     * Por eso, a este int le ponemos insertable = false, updatable = false.
     * Esto significa: "Hibernate, usa este campo solo para LEER el número del departamento,
     * pero si quiero cambiar de departamento, usaré el objeto de abajo".
     */
    @Basic
    @Column(name = "dept_no", insertable = false, updatable = false)
    private int deptNo;

    /*
     * --- RELACIÓN MANY TO ONE (Muchos a Uno) ---
     * Muchos empleados pertenecen a Un departamento.
     * @JoinColumn: Indica cual es la Clave Foránea (FK) real en la tabla 'empleados'.
     * Esta es la propiedad "dueña" de la relación. Si queréis cambiar a un empleado de departamento,
     * tenéis que hacer setDepartamentosByDeptNo(nuevoDepartamento).
     */
    @ManyToOne
    @JoinColumn(name = "dept_no", referencedColumnName = "dept_no", nullable = false)
    private Departamento departamentosByDeptNo;

    // Constructor vacío requerido por Hibernate
    public Empleado() {
    }

    // Constructor completo
    public Empleado(String nombre, String apellido, String oficio, Date fechaAlt, Double salario, Departamento departamentosByDeptNo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.oficio = oficio;
        this.fechaAlt = fechaAlt;
        this.salario = salario;
        this.departamentosByDeptNo = departamentosByDeptNo; // Esto es lo que importa para Hibernate
    }

    // Getters y Setters
    public int getEmpNo() { return empNo; }
    public void setEmpNo(int empNo) { this.empNo = empNo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getOficio() { return oficio; }
    public void setOficio(String oficio) { this.oficio = oficio; }

    public Date getFechaAlt() { return fechaAlt; }
    public void setFechaAlt(Date fechaAlt) { this.fechaAlt = fechaAlt; }

    public Double getSalario() { return salario; }
    public void setSalario(Double salario) { this.salario = salario; }

    // Getter para el int (Solo lectura práctica)
    public int getDeptNo() { return deptNo; }
    public void setDeptNo(int deptNo) { this.deptNo = deptNo; }

    // Getter y Setter de la relación (Lo importante)
    public Departamento getDepartamentosByDeptNo() {
        return departamentosByDeptNo;
    }

    public void setDepartamentosByDeptNo(Departamento departamentosByDeptNo) {
        this.departamentosByDeptNo = departamentosByDeptNo;
    }
}