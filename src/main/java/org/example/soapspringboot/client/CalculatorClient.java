package org.example.soapspringboot.client;

import org.example.soapspringboot.Calculator.AddRequest;
import org.example.soapspringboot.Calculator.AddResponse;
import org.example.soapspringboot.Calculator.DivideRequest;
import org.example.soapspringboot.Calculator.DivideResponse;
import org.example.soapspringboot.Calculator.MultiplyRequest;
import org.example.soapspringboot.Calculator.MultiplyResponse;
import org.example.soapspringboot.Calculator.SubtractRequest;
import org.example.soapspringboot.Calculator.SubtractResponse;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

public class CalculatorClient extends WebServiceGatewaySupport {

    public AddResponse add(double a, double b) {
        AddRequest request = new AddRequest();
        request.setA(a);
        request.setB(b);
        return (AddResponse) getWebServiceTemplate().marshalSendAndReceive("http://localhost:8082/ws", request);
    }

    public SubtractResponse subtract(double a, double b) {
        SubtractRequest request = new SubtractRequest();
        request.setA(a);
        request.setB(b);
        return (SubtractResponse) getWebServiceTemplate().marshalSendAndReceive("http://localhost:8082/ws", request);
    }

    public MultiplyResponse multiply(double a, double b) {
        MultiplyRequest request = new MultiplyRequest();
        request.setA(a);
        request.setB(b);
        return (MultiplyResponse) getWebServiceTemplate().marshalSendAndReceive("http://localhost:8082/ws", request);
    }

    public DivideResponse divide(double a, double b) {
        DivideRequest request = new DivideRequest();
        request.setA(a);
        request.setB(b);
        return (DivideResponse) getWebServiceTemplate().marshalSendAndReceive("http://localhost:8082/ws", request);
    }
}