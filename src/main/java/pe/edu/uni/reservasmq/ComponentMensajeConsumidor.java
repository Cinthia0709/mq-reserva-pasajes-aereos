package pe.edu.uni.reservasmq;

import java.util.List;
import java.util.Map;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component
public class ComponentMensajeConsumidor {

    @JmsListener(destination = "cola.reservas")
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void recibirReserva(String mensaje) {
        System.out.println("\n=======================================================");
        System.out.println("<<< [CONSUMIDOR] Mensaje JSON recibido desde cola.reservas:");
        System.out.println(mensaje);

        ObjectMapper om = new ObjectMapper();
        Map map = om.readValue(mensaje, Map.class);

        System.out.println("-------------------------------------------------------");
        System.out.println("Pasajero Principal : " + map.get("pasajeroPrincipal"));
        System.out.println("Fecha de Reserva   : " + map.get("fechaReserva"));
        System.out.println("Aerolínea          : " + map.get("aerolinea"));

        List pasajes = (List) map.get("pasajes");
        if (pasajes != null) {
            System.out.println("Detalle de Pasajes (" + pasajes.size() + " tramos):");
            for (Object item : pasajes) {
                Map p = (Map) item;
                System.out.println("  - Vuelo: " + p.get("numeroVuelo")
                        + " | Ruta: " + p.get("origen") + " -> " + p.get("destino")
                        + " | Asiento: " + p.get("asiento")
                        + " | Precio: $" + p.get("precio"));
            }
        }
        System.out.println("=======================================================\n");
    }
}
