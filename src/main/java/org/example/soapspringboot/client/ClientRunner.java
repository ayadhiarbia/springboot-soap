package org.example.soapspringboot.client;

import org.example.soapspringboot.Calculator.AddResponse;
import org.example.soapspringboot.Calculator.DivideResponse;
import org.example.soapspringboot.Calculator.MultiplyResponse;
import org.example.soapspringboot.Calculator.SubtractResponse;

import org.example.soapspringboot.temperature.CelsiusToFahrenheitRequest;
import org.example.soapspringboot.temperature.CelsiusToFahrenheitResponse;
import org.example.soapspringboot.temperature.CelsiusToKelvinRequest;
import org.example.soapspringboot.temperature.CelsiusToKelvinResponse;
import org.example.soapspringboot.temperature.FahrenheitToCelsiusRequest;
import org.example.soapspringboot.temperature.FahrenheitToCelsiusResponse;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.core.WebServiceTemplate;

@Configuration
public class ClientRunner {

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setPackagesToScan(
                "org.example.soapspringboot.calculator",
                "org.example.soapspringboot.temperature"
        );
        return marshaller;
    }

    @Bean
    public CalculatorClient calculatorClient(Jaxb2Marshaller marshaller) {
        CalculatorClient client = new CalculatorClient();
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        return client;
    }

    @Bean
    CommandLineRunner lookup(CalculatorClient client, Jaxb2Marshaller marshaller) {
        return args -> {
            try {
                // Calculator
                AddResponse add = client.add(10, 5);
                System.out.println("Addition: 10 + 5 = " + add.getResult());

                SubtractResponse sub = client.subtract(10, 3);
                System.out.println("Soustraction: 10 - 3 = " + sub.getResult());

                MultiplyResponse mul = client.multiply(4, 7);
                System.out.println("Multiplication: 4 * 7 = " + mul.getResult());

                DivideResponse div = client.divide(20, 4);
                System.out.println("Division: 20 / 4 = " + div.getResult());

                // Temperature
                WebServiceTemplate ws = new WebServiceTemplate(marshaller);

                CelsiusToFahrenheitRequest req1 = new CelsiusToFahrenheitRequest();
                req1.setCelsius(25);
                CelsiusToFahrenheitResponse res1 =
                        (CelsiusToFahrenheitResponse) ws.marshalSendAndReceive("http://localhost:8082/ws", req1);
                System.out.println("25°C = " + res1.getFahrenheit() + "°F");

                FahrenheitToCelsiusRequest req2 = new FahrenheitToCelsiusRequest();
                req2.setFahrenheit(100);
                FahrenheitToCelsiusResponse res2 =
                        (FahrenheitToCelsiusResponse) ws.marshalSendAndReceive("http://localhost:8082/ws", req2);
                System.out.println("100°F = " + res2.getCelsius() + "°C");

                CelsiusToKelvinRequest req3 = new CelsiusToKelvinRequest();
                req3.setCelsius(30);
                CelsiusToKelvinResponse res3 =
                        (CelsiusToKelvinResponse) ws.marshalSendAndReceive("http://localhost:8082/ws", req3);
                System.out.println("30°C = " + res3.getKelvin() + "K");

            } catch (Exception e) {
                System.out.println("Erreur client SOAP: " + e.getMessage());
            }
        };
    }
}