package com.example.interference.model;

public class InterferenceParams {
    private double wavelength;      // нм
    private double distance;        // м
    private double slitWidth;       // мм
    private int slitNumber;         // количество щелей
    private double sourceAngle;      // градусы
    private double resultIntensity;  // результат вычислений
    private String resultType;       // тип интерференции
    private String errorMessage;     // сообщение об ошибке

    // Конструкторы
    public InterferenceParams() {}

    public InterferenceParams(double wavelength, double distance, double slitWidth,
                              int slitNumber, double sourceAngle) {
        this.wavelength = wavelength;
        this.distance = distance;
        this.slitWidth = slitWidth;
        this.slitNumber = slitNumber;
        this.sourceAngle = sourceAngle;
    }

    // Геттеры и сеттеры (обязательно!)
    public double getWavelength() { return wavelength; }
    public void setWavelength(double wavelength) { this.wavelength = wavelength; }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }

    public double getSlitWidth() { return slitWidth; }
    public void setSlitWidth(double slitWidth) { this.slitWidth = slitWidth; }

    public int getSlitNumber() { return slitNumber; }
    public void setSlitNumber(int slitNumber) { this.slitNumber = slitNumber; }

    public double getSourceAngle() { return sourceAngle; }
    public void setSourceAngle(double sourceAngle) { this.sourceAngle = sourceAngle; }

    public double getResultIntensity() { return resultIntensity; }
    public void setResultIntensity(double resultIntensity) { this.resultIntensity = resultIntensity; }

    public String getResultType() { return resultType; }
    public void setResultType(String resultType) { this.resultType = resultType; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
}