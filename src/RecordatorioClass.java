/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Mesa3Silla2
 */
public class RecordatorioClass {

    private int cod;
    private String mensaje;
    private Date fechaHora;
    private String tarea;

    public RecordatorioClass(int cod, String mensaje, Date fechaHora, String tarea) {
        this.cod = cod;
        this.mensaje = mensaje;
        this.fechaHora = fechaHora;
        this.tarea = tarea;

    }

    public RecordatorioClass() {
        this.cod = 0;
        this.mensaje = mensaje;
        this.fechaHora = fechaHora;
        this.tarea = tarea;

    }

    public int getCod() {
        return cod;
    }

    public void setCod(int cod) {
        this.cod = cod;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getTarea() {
        return tarea;
    }

    public void setTarea(String tarea) {
        this.tarea = tarea;

    }

    @Override
    public String toString() {
        return "RecordatorioClass{" + "cod=" + cod + ", mensaje=" + mensaje + ", fechaHora=" + fechaHora + ", tarea=" + tarea + '}';
    }
}
