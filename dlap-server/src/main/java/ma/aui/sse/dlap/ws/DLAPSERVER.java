package ma.aui.sse.dlap.ws;

import ma.aui.sse.dlap.ws.dto.count;
import ma.aui.sse.dlap.ws.dto.status;

import javax.jws.WebService;
import javax.xml.ws.WebServiceException;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.*;

@WebService(serviceName = "DLAPService")
public class DLAPSERVER {

    private Path resolve(String filename) {
        return Paths.get("logs").resolve(filename).normalize();
    }

    public count getRequestCount(String filename) {
        Path path = resolve(filename);
        try (BufferedReader br = Files.newBufferedReader(path)) {
            int lines = 0;
            while (br.readLine() != null) lines++;
            return new count(lines);
        } catch (IOException e) {
            throw new WebServiceException("File not found or unreadable: " + filename, e);
        }
    }

    public status getStatusDistribution(String filename) {
        Path path = resolve(filename);
        int c200 = 0, c400 = 0, c500 = 0;
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] tokens = line.trim().split("\\s+");
                if (tokens.length < 2) continue;
                String statusToken = tokens[tokens.length - 2];
                switch (statusToken) {
                    case "200": c200++; break;
                    case "400": c400++; break;
                    case "500": c500++; break;
                }
            }
            return new status(c200, c400, c500);
        } catch (IOException e) {
            throw new WebServiceException("File not found or unreadable: " + filename, e);
        }
    }
}