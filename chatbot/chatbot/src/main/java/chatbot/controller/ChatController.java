package chatbot.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import chatbot.model.Device;
import chatbot.service.DeviceService;

@RestController
@CrossOrigin
public class ChatController {

    private final DeviceService service;

    public ChatController(DeviceService service) {
        this.service = service;
    }

    // 🔥 Fix for homepage (no more 404)
    @GetMapping("/")
    public String home() {
        return "<h2>🤖 Mobile Device Chatbot Running ✅</h2><br>" +
               "<p>Ask me about any mobile device! Try queries like:</p>" +
               "<ul>" +
               "<li>iPhone 15</li>" +
               "<li>Samsung Galaxy S24</li>" +
               "<li>Google Pixel 8</li>" +
               "<li>OnePlus 11</li>" +
               "</ul>" +
               "<p>Use /chat?query=device_name or the web interface above.</p>";
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String query) {
        String lowerQuery = query.toLowerCase().trim();

        // Handle greetings
        if (lowerQuery.contains("hello") || lowerQuery.contains("hi") || lowerQuery.contains("hey")) {
            return "👋 Hello! I'm your mobile device assistant. Ask me about any phone or device specifications!";
        }

        // Handle help requests
        if (lowerQuery.contains("help") || lowerQuery.contains("what can you do")) {
            return "🤖 I can help you find specifications for mobile devices!\n\n" +
                   "📱 Available devices: iPhone 13/14/15, Samsung Galaxy S23/S24, Google Pixel 8, OnePlus 11, Xiaomi 13, Dell Inspiron 15, MacBook Air M2\n\n" +
                   "💡 Try asking: \"Tell me about iPhone 15\" or \"What are Samsung Galaxy S24 specs?\"";
        }

        // Handle device queries
        Device d = service.findDevice(query);

        if (d == null) {
            return "❌ Sorry, I couldn't find information about \"" + query + "\".\n\n" +
                   "📱 Here are some devices I know about:\n" +
                   "• iPhone 13, 14, 15\n" +
                   "• Samsung Galaxy S23, S24\n" +
                   "• Google Pixel 8\n" +
                   "• OnePlus 11\n" +
                   "• Xiaomi 13\n" +
                   "• Dell Inspiron 15\n" +
                   "• MacBook Air M2\n\n" +
                   "💡 Try a different spelling or ask for help!";
        }

        // Create a conversational response
        StringBuilder response = new StringBuilder();
        response.append("📱 **").append(d.name).append(" Specifications:**\n\n");
        response.append("🖥️  **Display:** ").append(d.display).append("\n");
        response.append("⚡ **Processor:** ").append(d.processor).append("\n");
        response.append("🧠 **RAM:** ").append(d.ram).append("\n");
        response.append("💾 **Storage:** ").append(d.storage).append("\n");
        response.append("📷 **Camera:** ").append(d.camera).append("\n");
        response.append("🔋 **Battery:** ").append(d.battery).append("\n");
        response.append("💻 **OS:** ").append(d.os).append("\n");
        response.append("✨ **Key Features:** ").append(d.features).append("\n\n");

        // Add some helpful follow-up suggestions
        response.append("💡 You can ask me about other devices too!");

        return response.toString();
    }
}