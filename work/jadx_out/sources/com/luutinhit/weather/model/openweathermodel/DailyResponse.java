package com.luutinhit.weather.model.openweathermodel;

import Y2.b;
import java.util.List;

/* loaded from: classes.dex */
public class DailyResponse {

    @b("city")
    private DailyCity city;

    @b("cnt")
    private long cnt;

    @b("cod")
    private String cod;

    @b("list")
    private List<Daily> list;

    @b("message")
    private double message;

    public DailyCity getCity() {
        return this.city;
    }

    public long getCnt() {
        return this.cnt;
    }

    public String getCod() {
        return this.cod;
    }

    public List<Daily> getList() {
        return this.list;
    }

    public double getMessage() {
        return this.message;
    }

    public void setCity(DailyCity dailyCity) {
        this.city = dailyCity;
    }

    public void setCnt(long j6) {
        this.cnt = j6;
    }

    public void setCod(String str) {
        this.cod = str;
    }

    public void setList(List<Daily> list) {
        this.list = list;
    }

    public void setMessage(double d6) {
        this.message = d6;
    }
}
