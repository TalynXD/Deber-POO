package Principio_O;


    public class ViajeInternacional implements IViaje {

        private double precio;

        public ViajeInternacional(double precio) {
            this.precio = precio;
        }

        @Override
        public double calcularPrecio() {
            return precio + 150;
        }

        @Override
        public String destino() {
            return "Viaje Internacional";
        }

    }
