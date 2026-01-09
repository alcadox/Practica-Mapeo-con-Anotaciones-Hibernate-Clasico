package entidades;

import jakarta.persistence.*;

/*
 * Esta clase representa la tabla 'departamentos'.
 * Al usar @Entity, le decimos a Hibernate que trate esta clase como un espejo de una tabla.
 */
@Entity
@Table(name = "departamentos")
public class Departamento {

    /*
     * @Id: Indica que este atributo es la Clave Primaria (PK).
     * @GeneratedValue(strategy = GenerationType.IDENTITY):
     * Importante: Esto significa que la base de datos (MySQL/MariaDB) es quien inventa el número
     * (es un campo AUTO_INCREMENT). Si fuera Oracle, usaríamos SEQUENCE.
     */
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "dept_no")
    private int deptNo;

    @Basic
    @Column(name = "dnombre")
    private String dnombre;

    @Basic
    @Column(name = "loc")
    private String loc;

    // Constructor vacío: OBLIGATORIO en Hibernate.
    // Hibernate usa reflexión (newInstance()) para crear objetos, y necesita este constructor sin argumentos.
    public Departamento() {
    }

    // Constructor con parámetros para facilitaros crear objetos nuevos en el Main.
    public Departamento(String dnombre, String loc) {
        this.dnombre = dnombre;
        this.loc = loc;
    }

    // Getters y Setters... (necesarios para que Hibernate lea y escriba las propiedades)
    public int getDeptNo() {
        return deptNo;
    }

    public void setDeptNo(int deptNo) {
        this.deptNo = deptNo;
    }

    public String getDnombre() {
        return dnombre;
    }

    public void setDnombre(String dnombre) {
        this.dnombre = dnombre;
    }

    public String getLoc() {
        return loc;
    }

    public void setLoc(String loc) {
        this.loc = loc;
    }

    // hashCode y equals son recomendables cuando trabajamos con colecciones (Sets),
    // para que Java sepa distinguir si dos departamentos son el mismo.
}