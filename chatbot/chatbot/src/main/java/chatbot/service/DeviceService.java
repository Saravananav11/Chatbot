package chatbot.service;

import chatbot.model.Device;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;

@Service
public class DeviceService {

    private List<Device> devices;

    public DeviceService() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream("/device.json");
            devices = mapper.readValue(is, new TypeReference<List<Device>>() {});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Device findDevice(String name) {
        return devices.stream()
                .filter(d -> d.name.toLowerCase().contains(name.toLowerCase()))
                .findFirst()
                .orElse(null);
    }
}