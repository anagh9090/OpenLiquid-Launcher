package com.google.android.gms.internal.ads;

import android.os.Handler;

/* renamed from: com.google.android.gms.internal.ads.ds, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0576ds implements Yr {

    /* renamed from: d, reason: collision with root package name */
    public static C0576ds f11909d;

    /* renamed from: a, reason: collision with root package name */
    public float f11910a;

    /* renamed from: b, reason: collision with root package name */
    public Ur f11911b;

    /* renamed from: c, reason: collision with root package name */
    public Xr f11912c;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.ds, java.lang.Object] */
    public static C0576ds a() {
        if (f11909d == null) {
            ?? obj = new Object();
            obj.f11910a = 0.0f;
            f11909d = obj;
        }
        return f11909d;
    }

    @Override // com.google.android.gms.internal.ads.Yr
    public final void d(boolean z5) {
        if (z5) {
            C0926ls.g.getClass();
            C0926ls.b();
            return;
        }
        C0926ls.g.getClass();
        Handler handler = C0926ls.f13033i;
        if (handler != null) {
            handler.removeCallbacks(C0926ls.f13035k);
            C0926ls.f13033i = null;
        }
    }
}
