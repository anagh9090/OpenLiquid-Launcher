package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.google.android.gms.internal.ads.q5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1116q5 {

    /* renamed from: a, reason: collision with root package name */
    public final X4 f13752a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13753b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13754c;
    public final Class[] e;

    /* renamed from: d, reason: collision with root package name */
    public volatile Method f13755d = null;

    /* renamed from: f, reason: collision with root package name */
    public final CountDownLatch f13756f = new CountDownLatch(1);

    public C1116q5(X4 x42, String str, String str2, Class... clsArr) {
        this.f13752a = x42;
        this.f13753b = str;
        this.f13754c = str2;
        this.e = clsArr;
        x42.f10900b.submit(new G4(3, this));
    }
}
