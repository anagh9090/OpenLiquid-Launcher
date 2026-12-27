package com.google.android.gms.internal.ads;

import androidx.fragment.app.AbstractC0189f;

/* renamed from: com.google.android.gms.internal.ads.fa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0646fa extends AbstractC0189f {

    /* renamed from: m, reason: collision with root package name */
    public final Object f12118m = new Object();

    /* renamed from: n, reason: collision with root package name */
    public final C0690ga f12119n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f12120o;

    public C0646fa(C0690ga c0690ga) {
        this.f12119n = c0690ga;
    }

    public final void l() {
        com.google.android.gms.ads.internal.util.E.k("release: Trying to acquire lock");
        synchronized (this.f12118m) {
            try {
                com.google.android.gms.ads.internal.util.E.k("release: Lock acquired");
                if (this.f12120o) {
                    com.google.android.gms.ads.internal.util.E.k("release: Lock already released");
                    return;
                }
                this.f12120o = true;
                k(new C0515ca(0), new C0515ca(15));
                k(new C0559da(this, 0), new C0602ea(this, 0));
                com.google.android.gms.ads.internal.util.E.k("release: Lock released");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
