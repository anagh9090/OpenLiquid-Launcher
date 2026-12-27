package com.bumptech.glide;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: k, reason: collision with root package name */
    public static final h f6790k;

    /* renamed from: l, reason: collision with root package name */
    public static final h f6791l;

    /* renamed from: m, reason: collision with root package name */
    public static final h f6792m;

    /* renamed from: n, reason: collision with root package name */
    public static final h f6793n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ h[] f6794o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Enum, com.bumptech.glide.h] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, com.bumptech.glide.h] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, com.bumptech.glide.h] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, com.bumptech.glide.h] */
    static {
        ?? r42 = new Enum("IMMEDIATE", 0);
        f6790k = r42;
        ?? r5 = new Enum("HIGH", 1);
        f6791l = r5;
        ?? r6 = new Enum("NORMAL", 2);
        f6792m = r6;
        ?? r7 = new Enum("LOW", 3);
        f6793n = r7;
        f6794o = new h[]{r42, r5, r6, r7};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f6794o.clone();
    }
}
