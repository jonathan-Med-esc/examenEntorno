/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package visitapapa;

/**
 *
 * @author Pacoep
 * @author JonathanMedina
 * @version 1.9
 */


public class CoordinadorEvento {
    /**
     * Atributos nombre donde se guarda el nombre del cordinador
     * 
     */
    private String nombre;
    /**
     * Identificador del cordinador
     * 
     */
    private int id;
    /**
     * Especialidad en la area que se especifica o se desenvuelve 
     * 
     */
    private Especialidad especialidad;

    public CoordinadorEvento(String nombre, int id, Especialidad especialidad) {
        this.nombre = nombre;
        this.id = id;
        this.especialidad = especialidad;
    }
    /**
     * Metodo para obtener id 
     * @return int numero de identificador unico 
     */
    public int getId() {
        return id;
    }
    /**
     * 
     * @return Especialidad clase basada en tipos
     */
    public Especialidad getEspecialidad() {
        return especialidad;
    }
    /**
     * 
     * @return String nombre del cordinador
     */
    public String getNombre() {
        return nombre;
    }
}

