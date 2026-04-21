package org.example.soapspringboot.temperature;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "CelsiusToKelvinResponse", namespace = "http://example.com/temperature")
public class CelsiusToKelvinResponse {

    @XmlElement(namespace = "http://example.com/temperature")
    private double kelvin;

    public double getKelvin() {
        return kelvin;
    }

    public void setKelvin(double kelvin) {
        this.kelvin = kelvin;
    }
}