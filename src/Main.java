public class Main {
    static void main() {
    Auto Mazda = new Auto("Mazda", 1.5, Color.ROJO, TipoAuto.AUTO, Combsutible.ELECTRICIDAD);
        System.out.println("Detalle Auto| Marca: " + Mazda.getFabricante() +" | Cilindraje:" +Mazda.getCilindraje() + " | Color: " +Mazda.getColorAuto());
    Auto Ford = new Auto();
    Ford.setFabricante("Ford");
    Ford.setCilindraje(3.5);
    Ford.setColorAuto(Color.AZUL);
        System.out.println("Detalle Auto| Marca:  " + Ford.getFabricante() +" | Cilindraje:" +Ford.getCilindraje() + " | Color: " +Ford.getColorAuto());
    Auto Chevrolet = new Auto("Chevrolet", 2.4,Color.NEGRO, TipoAuto.CAMIONETA,Combsutible.DIESEL);
        System.out.println("Detalle Auto| Marca:  " + Chevrolet.getFabricante() +" | Cilindraje:" +Chevrolet.getCilindraje() + " | Color: " +Chevrolet.getColorAuto() +" | Tipo: " + TipoAuto.CAMIONETA +" | Combustible:" +Chevrolet.getCombsutible());
    Auto Toyota = new Auto ();
    Toyota.setFabricante("Toyota");
    Toyota.setCilindraje(3.4);
    Toyota.setTipoAuto(TipoAuto.CAMION);
    Toyota.setCombsutible(Combsutible.GASOLINA);
        System.out.println("Detalle Auto| Marca:  " + Toyota.getFabricante() +" | Cilindraje:" +Toyota.getCilindraje() + "| Color: " +Toyota.getColorAuto() +" | Tipo: " + TipoAuto.CAMIONETA +" | Combustible:" +Toyota.getCombsutible());
    Auto Nissan= new Auto("NIssan", 2.5, Color.AZUL, TipoAuto.CAMIONETA,Combsutible.HIBIRDOS);
        System.out.println("Detalle Auto| Marca:  " + Nissan.getFabricante() +" | Cilindraje:" +Nissan.getCilindraje() + "| Color: " +Nissan.getColorAuto() +" | Tipo: " + TipoAuto.CAMIONETA + " | Combustible:" +Nissan.getCombsutible());
    }
}
