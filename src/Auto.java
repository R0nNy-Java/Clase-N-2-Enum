public class Auto {
    private String fabricante;
    private double cilindraje;
    private Color colorAuto;



    public Auto (){

    }


    public Auto(String fabricante, double cilindraje, Color colorAuto) {
        this.fabricante = fabricante;
        this.cilindraje = cilindraje;
        this.colorAuto = colorAuto;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public double getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(double cilindraje) {
        this.cilindraje = cilindraje;
    }

    public Color getColorAuto() {
        return colorAuto;
    }

    public void setColorAuto(Color colorAuto) {
        this.colorAuto = colorAuto;
    }
}
