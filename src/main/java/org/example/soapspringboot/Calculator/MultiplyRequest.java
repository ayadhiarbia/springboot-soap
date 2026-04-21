package org.example.soapspringboot.Calculator;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "MultiplyRequest", namespace = "http://example.com/calculator")
public class MultiplyRequest {

    @XmlElement(namespace = "http://example.com/calculator")
    private double a;

    @XmlElement(namespace = "http://example.com/calculator")
    private double b;

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }
}