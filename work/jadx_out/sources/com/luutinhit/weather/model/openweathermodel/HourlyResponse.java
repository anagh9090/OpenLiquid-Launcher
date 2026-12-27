package com.luutinhit.weather.model.openweathermodel;

import Y2.b;
import java.util.List;

/* loaded from: classes.dex */
public class HourlyResponse {

    @b("city")
    private HourlyCity city;

    @b("cnt")
    private long cnt;

    @b("cod")
    private long cod;

    @b("list")
    private List<Hourly> list;

    @b("message")
    private long message;

    public HourlyCity getCity() {
        return this.city;
    }

    public long getCnt() {
        return this.cnt;
    }

    public long getCod() {
        return this.cod;
    }

    public List<Hourly> getList() {
        return this.list;
    }

    public long getMessage() {
        return this.message;
    }

    public void setCity(HourlyCity hourlyCity) {
        this.city = hourlyCity;
    }

    public void setCnt(long j6) {
        this.cnt = j6;
    }

    public void setCod(long j6) {
        this.cod = j6;
    }

    public void setList(List<Hourly> list) {
        this.list = list;
    }

    public void setMessage(long j6) {
        this.message = j6;
    }
}
