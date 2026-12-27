package com.google.android.gms.ads.internal.util;

/* renamed from: com.google.android.gms.ads.internal.util.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0232a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f7008a;

    /* renamed from: b, reason: collision with root package name */
    public float f7009b;

    public final synchronized float a() {
        if (!e()) {
            return 1.0f;
        }
        return this.f7009b;
    }

    public final synchronized void b(boolean z5) {
        this.f7008a = z5;
    }

    public final synchronized void c(float f6) {
        this.f7009b = f6;
    }

    public final synchronized boolean d() {
        return this.f7008a;
    }

    public final synchronized boolean e() {
        return this.f7009b >= 0.0f;
    }
}
