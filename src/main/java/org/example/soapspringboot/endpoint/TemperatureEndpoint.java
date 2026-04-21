package org.example.soapspringboot.endpoint;

import org.example.soapspringboot.temperature.CelsiusToFahrenheitRequest;
import org.example.soapspringboot.temperature.CelsiusToFahrenheitResponse;
import org.example.soapspringboot.temperature.CelsiusToKelvinRequest;
import org.example.soapspringboot.temperature.CelsiusToKelvinResponse;
import org.example.soapspringboot.temperature.FahrenheitToCelsiusRequest;
import org.example.soapspringboot.temperature.FahrenheitToCelsiusResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class TemperatureEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/temperature";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CelsiusToFahrenheitRequest")
    @ResponsePayload
    public CelsiusToFahrenheitResponse celsiusToFahrenheit(@RequestPayload CelsiusToFahrenheitRequest request) {
        CelsiusToFahrenheitResponse response = new CelsiusToFahrenheitResponse();
        response.setFahrenheit((request.getCelsius() * 9 / 5) + 32);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "FahrenheitToCelsiusRequest")
    @ResponsePayload
    public FahrenheitToCelsiusResponse fahrenheitToCelsius(@RequestPayload FahrenheitToCelsiusRequest request) {
        FahrenheitToCelsiusResponse response = new FahrenheitToCelsiusResponse();
        response.setCelsius((request.getFahrenheit() - 32) * 5 / 9);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CelsiusToKelvinRequest")
    @ResponsePayload
    public CelsiusToKelvinResponse celsiusToKelvin(@RequestPayload CelsiusToKelvinRequest request) {
        CelsiusToKelvinResponse response = new CelsiusToKelvinResponse();
        response.setKelvin(request.getCelsius() + 273.15);
        return response;
    }
}