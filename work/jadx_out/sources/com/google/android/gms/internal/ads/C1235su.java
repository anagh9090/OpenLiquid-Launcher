package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.su, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1235su {

    /* renamed from: a, reason: collision with root package name */
    public final Object f14174a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f14175b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f14176c;

    public C1235su(Object obj, Object obj2, Object obj3) {
        this.f14174a = obj;
        this.f14175b = obj2;
        this.f14176c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f14174a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj) + "=" + String.valueOf(this.f14175b) + " and " + String.valueOf(obj) + "=" + String.valueOf(this.f14176c));
    }
}
