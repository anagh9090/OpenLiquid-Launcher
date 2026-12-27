package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.p9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1076p9 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f13516a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13517b = false;

    /* renamed from: c, reason: collision with root package name */
    public float f13518c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f13519d = new AtomicBoolean(false);

    public final synchronized float a() {
        return this.f13518c;
    }

    public final synchronized void b(float f6, boolean z5) {
        this.f13517b = z5;
        this.f13518c = f6;
    }

    public final synchronized boolean c(boolean z5) {
        if (this.f13519d.get()) {
            return this.f13516a;
        }
        return z5;
    }
}
