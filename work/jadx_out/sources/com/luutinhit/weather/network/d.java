package com.luutinhit.weather.network;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: k, reason: collision with root package name */
    public static final d f20908k;

    /* renamed from: l, reason: collision with root package name */
    public static final d f20909l;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ d[] f20910m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.luutinhit.weather.network.d, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.luutinhit.weather.network.d, java.lang.Enum] */
    static {
        ?? r22 = new Enum("FAHRENHEIT", 0);
        f20908k = r22;
        ?? r32 = new Enum("CELSIUS", 1);
        f20909l = r32;
        f20910m = new d[]{r22, r32};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f20910m.clone();
    }
}
