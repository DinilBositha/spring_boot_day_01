package com.dinilbositha.springboot.test_day_01.model;


public class UserModel {
    private Integer id;
    private String name;

    public UserModel() {

    }

    public UserModel(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
