public class Auto {
    private String fabricante;
    private double cilindraje;
    private Color colorAuto;
    private TipoAuto tipoAuto;
    private Combsutible combsutible;



    public Auto (){

    }


    public Auto(String fabricante, double cilindraje, Color colorAuto, TipoAuto tipoAuto, Combsutible combsutible) {
        this.fabricante = fabricante;
        this.cilindraje = cilindraje;
        this.colorAuto = colorAuto;
        this.tipoAuto = tipoAuto;
        this.combsutible =combsutible;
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

    public TipoAuto getTipoAuto() {
        return tipoAuto;
    }

    public Combsutible getCombsutible() {
        return combsutible;
    }

    public void setCombsutible(Combsutible combsutible) {
        this.combsutible = combsutible;
    }

    public void setTipoAuto(TipoAuto tipoAuto) {
        this.tipoAuto = tipoAuto;


    }
}
