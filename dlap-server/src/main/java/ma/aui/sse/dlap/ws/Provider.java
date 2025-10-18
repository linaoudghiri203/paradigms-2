package ma.aui.sse.dlap.ws;

import javax.xml.ws.Endpoint;

public class Provider {
    private static final String URL = "http://localhost:9000/dlap";

    public static void main(String[] args) {
        System.out.println("Publishing DLAPService at " + URL);
        Endpoint.publish(URL, new DLAPSERVER());
        System.out.println("DLAPService published. WSDL available at " + URL + "?wsdl");
    }
}