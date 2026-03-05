package com.alp250.third.models;

public class ContactoModel {
    private String telefonoMovil;
    private String telefonoFijo;
    private String email;

    public void setTelefonoMovil(String telefonoMovil) {
        this.telefonoMovil = telefonoMovil;
    }

    public void setTelefonoFijo(String telefonoFijo) {
        this.telefonoFijo = telefonoFijo;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefonoMovil() {
        return telefonoMovil;
    }

    public String getTelefonoFijo() {
        return telefonoFijo;
    }

    public String getEmail() {
        return email;
    }
}
