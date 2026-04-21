package org.example.soapspringboot.client;

import org.example.soapspringboot.temperature.*;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

public class TemperatureClient extends WebServiceGatewaySupport {

    public CelsiusToFahrenheitResponse celsiusToFahrenheit(double value) {
        CelsiusToFahrenheitRequest request = new CelsiusToFahrenheitRequest();
        request.setCelsius(value);

        return (CelsiusToFahrenheitResponse)
                getWebServiceTemplate()
                        .marshalSendAndReceive("http://localhost:8082/ws", request);
    }

    public FahrenheitToCelsiusResponse fahrenheitToCelsius(double value) {
        FahrenheitToCelsiusRequest request = new FahrenheitToCelsiusRequest();
        request.setFahrenheit(value);

        return (FahrenheitToCelsiusResponse)
                getWebServiceTemplate()
                        .marshalSendAndReceive("http://localhost:8082/ws", request);
    }

    public CelsiusToKelvinResponse celsiusToKelvin(double value) {
        CelsiusToKelvinRequest request = new CelsiusToKelvinRequest();
        request.setCelsius(value);

        return (CelsiusToKelvinResponse)
                getWebServiceTemplate()
                        .marshalSendAndReceive("http://localhost:8082/ws", request);
    }
}