public enum TipoAuto {
    CAMIONETA("Camioneta", "Lleva mas Carga"),
    AUTO("Auto", "Ideal para la familia"),
    CAMION("Camion", "llleva la Maxima carga");
    private String nombre;
    private String descripcion;

    TipoAuto(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }



    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion(){
        return descripcion;
    }
}
