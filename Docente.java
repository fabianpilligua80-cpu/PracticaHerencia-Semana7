public class Docente extends Persona {
    private String area;

    public Docente(String nombre, int edad, String area) {
        super(nombre, edad);
        this.area = area;
    }

    public String getArea() {
        return area;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("  -> Rol: Docente | area: " + area);
    }
}