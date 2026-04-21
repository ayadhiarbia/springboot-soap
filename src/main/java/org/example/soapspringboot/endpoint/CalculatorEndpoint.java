package org.example.soapspringboot.endpoint;

import org.example.soapspringboot.Calculator.AddRequest;
import org.example.soapspringboot.Calculator.AddResponse;
import org.example.soapspringboot.Calculator.DivideRequest;
import org.example.soapspringboot.Calculator.DivideResponse;
import org.example.soapspringboot.Calculator.MultiplyRequest;
import org.example.soapspringboot.Calculator.MultiplyResponse;
import org.example.soapspringboot.Calculator.SubtractRequest;
import org.example.soapspringboot.Calculator.SubtractResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class CalculatorEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/calculator";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "AddRequest")
    @ResponsePayload
    public AddResponse add(@RequestPayload AddRequest request) {
        AddResponse response = new AddResponse();
        response.setResult(request.getA() + request.getB());
        System.out.println("Add: " + request.getA() + " + " + request.getB() + " = " + response.getResult());
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "SubtractRequest")
    @ResponsePayload
    public SubtractResponse subtract(@RequestPayload SubtractRequest request) {
        SubtractResponse response = new SubtractResponse();
        response.setResult(request.getA() - request.getB());
        System.out.println("Subtract: " + request.getA() + " - " + request.getB() + " = " + response.getResult());
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "MultiplyRequest")
    @ResponsePayload
    public MultiplyResponse multiply(@RequestPayload MultiplyRequest request) {
        MultiplyResponse response = new MultiplyResponse();
        response.setResult(request.getA() * request.getB());
        System.out.println("Multiply: " + request.getA() + " * " + request.getB() + " = " + response.getResult());
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DivideRequest")
    @ResponsePayload
    public DivideResponse divide(@RequestPayload DivideRequest request) {
        if (request.getB() == 0) {
            throw new IllegalArgumentException("Division par zéro impossible");
        }

        DivideResponse response = new DivideResponse();
        response.setResult(request.getA() / request.getB());
        System.out.println("Divide: " + request.getA() + " / " + request.getB() + " = " + response.getResult());
        return response;
    }
}