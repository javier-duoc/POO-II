/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author javie
 */
public class Desktop {
    private int id;
    private String Desktop1, Desktop2, Desktop3;
    private String LapTop1, LapTop2,  LapTop3;

    public Desktop(int id, String Desktop1, String Desktop2, String Desktop3, String LapTop1, String LapTop2, String LapTop3) {
        this.id = id;
        this.Desktop1 = Desktop1;
        this.Desktop2 = Desktop2;
        this.Desktop3 = Desktop3;
        this.LapTop1 = LapTop1;
        this.LapTop2 = LapTop2;
        this.LapTop3 = LapTop3;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDesktop1() {
        return Desktop1;
    }

    public void setDesktop1(String Desktop1) {
        this.Desktop1 = Desktop1;
    }

    public String getDesktop2() {
        return Desktop2;
    }

    public void setDesktop2(String Desktop2) {
        this.Desktop2 = Desktop2;
    }

    public String getDesktop3() {
        return Desktop3;
    }

    public void setDesktop3(String Desktop3) {
        this.Desktop3 = Desktop3;
    }

    public String getLapTop1() {
        return LapTop1;
    }

    public void setLapTop1(String LapTop1) {
        this.LapTop1 = LapTop1;
    }

    public String getLapTop2() {
        return LapTop2;
    }

    public void setLapTop2(String LapTop2) {
        this.LapTop2 = LapTop2;
    }

    public String getLapTop3() {
        return LapTop3;
    }

    public void setLapTop3(String LapTop3) {
        this.LapTop3 = LapTop3;
    }
    
    
            
    
}
