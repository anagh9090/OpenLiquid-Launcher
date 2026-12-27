package com.luutinhit.weather.network;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: k, reason: collision with root package name */
    public static final i f20919k;

    /* renamed from: l, reason: collision with root package name */
    public static final i f20920l;

    /* renamed from: m, reason: collision with root package name */
    public static final i f20921m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ i[] f20922n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Enum, com.luutinhit.weather.network.i] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, com.luutinhit.weather.network.i] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, com.luutinhit.weather.network.i] */
    static {
        ?? r42 = new Enum("FIND_LOCATION_NOT_PERMITTED", 0);
        f20919k = r42;
        ?? r5 = new Enum("LOCATION_SERVICE_IS_NOT_AVAILABLE", 1);
        f20920l = r5;
        Enum r6 = new Enum("NO_LOCATION_FOUND", 2);
        ?? r7 = new Enum("Unknown", 3);
        f20921m = r7;
        f20922n = new i[]{r42, r5, r6, r7};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f20922n.clone();
    }
}
