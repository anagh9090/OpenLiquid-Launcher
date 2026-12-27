package com.google.android.gms.internal.ads;

import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes.dex */
public final class Sq {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedBlockingDeque f10243a = new LinkedBlockingDeque();

    /* renamed from: b, reason: collision with root package name */
    public final Bk f10244b;

    /* renamed from: c, reason: collision with root package name */
    public final C0250Ad f10245c;

    public Sq(Bk bk, C0250Ad c0250Ad) {
        this.f10244b = bk;
        this.f10245c = c0250Ad;
    }

    public final synchronized W2.a a() {
        b(1);
        return (W2.a) this.f10243a.poll();
    }

    public final synchronized void b(int i6) {
        int size = i6 - this.f10243a.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.f10243a.add(this.f10245c.c(this.f10244b));
        }
    }
}
