package com.luutinhit.weather.model.openweathermodel;

import Y2.b;
import androidx.annotation.Keep;

@Keep
/* loaded from: classes.dex */
public class Weather {

    @b("description")
    private String description;

    @b("icon")
    private String icon;

    @b("id")
    private int id;

    @b("main")
    private String main;

    public String getDescription() {
        return this.description;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.id;
    }

    public String getMain() {
        return this.main;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setId(int i6) {
        this.id = i6;
    }

    public void setMain(String str) {
        this.main = str;
    }
}
