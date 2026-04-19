package com.example.session09_it210_bai4.model.dto;

import jakarta.validation.constraints.NotNull;

public class ShopDTO {
    @NotNull(message = "ten khach hang khong duoc de trong")
    private String username;
    @NotNull(message = "email khong duoc de trong")
    private String email;
    @NotNull(message = "ten shop khong duoc de trong")
    private String shopName;
    @NotNull(message = "dia chi khong duoc de trong")
    private String address;

    public ShopDTO() {
    }

    public ShopDTO(String username, String email, String shopName, String address) {
        this.username = username;
        this.email = email;
        this.shopName = shopName;
        this.address = address;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}