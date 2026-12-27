package com.google.android.gms.internal.ads;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Rr {

    /* renamed from: k, reason: collision with root package name */
    public static final Rr f10024k;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ Rr[] f10025l;

    /* JADX INFO: Fake field, exist only in values array */
    Rr EF4;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, com.google.android.gms.internal.ads.Rr] */
    static {
        Enum r42 = new Enum("VIDEO_CONTROLS", 0);
        Enum r5 = new Enum("CLOSE_AD", 1);
        ?? r6 = new Enum("NOT_VISIBLE", 2);
        f10024k = r6;
        f10025l = new Rr[]{r42, r5, r6, new Enum("OTHER", 3)};
    }

    public static Rr[] values() {
        return (Rr[]) f10025l.clone();
    }
}
