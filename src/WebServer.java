import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class WebServer {
    private static final int PORT = 8080;
    private static final String WEB_DIR = "web";
    private static final String RESUMES_DIR = "resumes";
    private static final String JOB_DESC_FILE = "job_description.txt";

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        
        // Serve static files
        server.createContext("/", new StaticFileHandler());
        
        // API endpoints
        server.createContext("/api/save-resume", new SaveResumeHandler());
        server.createContext("/api/save-job-requirements", new SaveJobRequirementsHandler());
        server.createContext("/api/get-job-requirements", new GetJobRequirementsHandler());
        server.createContext("/api/run-screening", new RunScreeningHandler());
        
        server.setExecutor(null);
        server.start();
        
        System.out.println("=".repeat(60));
        System.out.println("Smart Resume Screening System - Web Interface");
        System.out.println("=".repeat(60));
        System.out.println("Server started on: http://localhost:" + PORT);
        System.out.println("Open your browser and visit: http://localhost:" + PORT);
        System.out.println("Press Ctrl+C to stop the server");
        System.out.println("=".repeat(60));
    }

    // Static file handler
    static class StaticFileHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if (path.equals("/")) {
                path = "/index.html";
            }
            
            File file = new File(WEB_DIR + path);
            
            if (file.exists() && !file.isDirectory()) {
                String contentType = getContentType(path);
                exchange.getResponseHeaders().set("Content-Type", contentType);
                
                byte[] fileContent = Files.readAllBytes(file.toPath());
                exchange.sendResponseHeaders(200, fileContent.length);
                
                OutputStream os = exchange.getResponseBody();
                os.write(fileContent);
                os.close();
            } else {
                String response = "404 - File Not Found";
                exchange.sendResponseHeaders(404, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
        }
        
        private String getContentType(String path) {
            if (path.endsWith(".html")) return "text/html";
            if (path.endsWith(".css")) return "text/css";
            if (path.endsWith(".js")) return "application/javascript";
            if (path.endsWith(".json")) return "application/json";
            return "text/plain";
        }
    }

    // Save resume handler
    static class SaveResumeHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if (!exchange.getRequestMethod().equals("POST")) {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
                return;
            }
            
            try {
                String body = new String(exchange.getRequestBody().readAllBytes());
                Map<String, String> data = parseJson(body);
                
                String fileName = data.get("fileName");
                String content = data.get("content");
                
                // Create resumes directory if it doesn't exist
                File resumesDir = new File(RESUMES_DIR);
                if (!resumesDir.exists()) {
                    resumesDir.mkdirs();
                }
                
                // Save resume file
                Path filePath = Paths.get(RESUMES_DIR, fileName);
                Files.writeString(filePath, content);
                
                sendResponse(exchange, 200, "{\"success\": true, \"message\": \"Resume saved\"}");
            } catch (Exception e) {
                sendResponse(exchange, 500, "{\"error\": \"" + e.getMessage() + "\"}");
            }
        }
    }

    // Save job requirements handler
    static class SaveJobRequirementsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if (!exchange.getRequestMethod().equals("POST")) {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
                return;
            }
            
            try {
                String body = new String(exchange.getRequestBody().readAllBytes());
                Map<String, String> data = parseJson(body);
                
                String skills = data.get("skills");
                Files.writeString(Paths.get(JOB_DESC_FILE), skills);
                
                sendResponse(exchange, 200, "{\"success\": true, \"message\": \"Job requirements saved\"}");
            } catch (Exception e) {
                sendResponse(exchange, 500, "{\"error\": \"" + e.getMessage() + "\"}");
            }
        }
    }

    // Get job requirements handler
    static class GetJobRequirementsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            try {
                File file = new File(JOB_DESC_FILE);
                String skills = "";
                
                if (file.exists()) {
                    skills = Files.readString(file.toPath());
                }
                
                String json = "{\"skills\": \"" + escapeJson(skills) + "\"}";
                sendResponse(exchange, 200, json);
            } catch (Exception e) {
                sendResponse(exchange, 500, "{\"error\": \"" + e.getMessage() + "\"}");
            }
        }
    }

    // Run screening handler
    static class RunScreeningHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            try {
                ResumeScreener screener = new ResumeScreener();
                screener.loadJobDescription(JOB_DESC_FILE);
                screener.loadResumes(RESUMES_DIR);
                
                List<Resume> resumes = screener.getResumes();
                resumes.sort((r1, r2) -> Integer.compare(r2.getScore(), r1.getScore()));
                
                StringBuilder json = new StringBuilder("{\"results\": [");
                for (int i = 0; i < resumes.size(); i++) {
                    Resume r = resumes.get(i);
                    if (i > 0) json.append(",");
                    
                    json.append("{");
                    json.append("\"fileName\": \"").append(escapeJson(r.getFileName())).append("\",");
                    json.append("\"score\": ").append(r.getScore()).append(",");
                    json.append("\"matchedSkills\": [");
                    
                    List<String> skills = r.getMatchedSkills();
                    for (int j = 0; j < skills.size(); j++) {
                        if (j > 0) json.append(",");
                        json.append("\"").append(escapeJson(skills.get(j))).append("\"");
                    }
                    
                    json.append("]}");
                }
                json.append("]}");
                
                sendResponse(exchange, 200, json.toString());
            } catch (Exception e) {
                sendResponse(exchange, 500, "{\"error\": \"" + e.getMessage() + "\"}");
            }
        }
    }

    // Helper methods
    private static void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.sendResponseHeaders(statusCode, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }

    private static Map<String, String> parseJson(String json) {
        Map<String, String> map = new HashMap<>();
        json = json.trim().replaceAll("^\\{|\\}$", "");
        
        String[] pairs = json.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (String pair : pairs) {
            String[] keyValue = pair.split(":", 2);
            if (keyValue.length == 2) {
                String key = keyValue[0].trim().replaceAll("^\"|\"$", "");
                String value = keyValue[1].trim().replaceAll("^\"|\"$", "");
                value = value.replace("\\n", "\n");
                map.put(key, value);
            }
        }
        return map;
    }

    private static String escapeJson(String str) {
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
}
