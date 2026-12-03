package pe.edu.uni.reservasmq;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;

@RestController
public class ControllerPost {

    @Autowired
    JmsTemplate jmsTemplate;

    @PostMapping("/reservas")
    public Map<String, Object> enviarReserva(@RequestBody Map<String, Object> reserva) {
        ObjectMapper om = new ObjectMapper();
        String json = om.writeValueAsString(reserva);
        jmsTemplate.convertAndSend("cola.reservas", json);
        System.out.println(">>> [PRODUCTOR] Reserva de pasajes enviada correctamente a cola.reservas");
        return reserva;
    }
}
