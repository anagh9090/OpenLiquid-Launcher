package com.luutinhit.weather.network;

import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f20955a;

    /* renamed from: b, reason: collision with root package name */
    public final CurrentResponse f20956b;

    /* renamed from: c, reason: collision with root package name */
    public final HourlyResponse f20957c;

    /* renamed from: d, reason: collision with root package name */
    public final DailyResponse f20958d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final long f20959f;
    public final String g;

    public m(String str, CurrentResponse currentResponse, HourlyResponse hourlyResponse, DailyResponse dailyResponse, boolean z5, long j6, String str2) {
        this.f20955a = str;
        this.f20956b = currentResponse;
        this.f20957c = hourlyResponse;
        this.f20958d = dailyResponse;
        this.e = z5;
        this.f20959f = j6;
        this.g = str2;
    }
}
