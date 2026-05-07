public class Main {
    static void main() {
    Auto Mazda = new Auto("Mazda", 1.5, Color.ROJO);
        System.out.println("Detalle Auto| Marca: " + Mazda.getFabricante() +" | Cilindraje:" +Mazda.getCilindraje() + " | Color: " +Mazda.getColorAuto());
    Auto Ford = new Auto();
    Ford.setFabricante("Ford");
    Ford.setCilindraje(3.5);
    Ford.setColorAuto(Color.AZUL);
        System.out.println("Detalle Auto| Marca:  " + Ford.getFabricante() +" | Cilindraje:" +Ford.getCilindraje() + " | Color: " +Ford.getColorAuto());

    }
}
