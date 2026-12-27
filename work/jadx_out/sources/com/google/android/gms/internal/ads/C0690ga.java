package com.google.android.gms.internal.ads;

import androidx.fragment.app.AbstractC0189f;

/* renamed from: com.google.android.gms.internal.ads.ga, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0690ga extends AbstractC0189f {

    /* renamed from: m, reason: collision with root package name */
    public final Object f12256m = new Object();

    /* renamed from: n, reason: collision with root package name */
    public boolean f12257n = false;

    /* renamed from: o, reason: collision with root package name */
    public int f12258o = 0;

    public final C0646fa l() {
        C0646fa c0646fa = new C0646fa(this);
        com.google.android.gms.ads.internal.util.E.k("createNewReference: Trying to acquire lock");
        synchronized (this.f12256m) {
            com.google.android.gms.ads.internal.util.E.k("createNewReference: Lock acquired");
            k(new C0559da(c0646fa, 1), new C0602ea(c0646fa, 1));
            int i6 = this.f12258o;
            if (i6 >= 0) {
                this.f12258o = i6 + 1;
            } else {
                throw new IllegalStateException();
            }
        }
        com.google.android.gms.ads.internal.util.E.k("createNewReference: Lock released");
        return c0646fa;
    }

    public final void m() {
        com.google.android.gms.ads.internal.util.E.k("markAsDestroyable: Trying to acquire lock");
        synchronized (this.f12256m) {
            com.google.android.gms.ads.internal.util.E.k("markAsDestroyable: Lock acquired");
            if (this.f12258o >= 0) {
                com.google.android.gms.ads.internal.util.E.k("Releasing root reference. JS Engine will be destroyed once other references are released.");
                this.f12257n = true;
                n();
            } else {
                throw new IllegalStateException();
            }
        }
        com.google.android.gms.ads.internal.util.E.k("markAsDestroyable: Lock released");
    }

    public final void n() {
        com.google.android.gms.ads.internal.util.E.k("maybeDestroy: Trying to acquire lock");
        synchronized (this.f12256m) {
            try {
                com.google.android.gms.ads.internal.util.E.k("maybeDestroy: Lock acquired");
                int i6 = this.f12258o;
                if (i6 >= 0) {
                    if (this.f12257n && i6 == 0) {
                        com.google.android.gms.ads.internal.util.E.k("No reference is left (including root). Cleaning up engine.");
                        k(new C0515ca(1), new C0515ca(15));
                    } else {
                        com.google.android.gms.ads.internal.util.E.k("There are still references to the engine. Not destroying.");
                    }
                } else {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.E.k("maybeDestroy: Lock released");
    }

    public final void o() {
        com.google.android.gms.ads.internal.util.E.k("releaseOneReference: Trying to acquire lock");
        synchronized (this.f12256m) {
            com.google.android.gms.ads.internal.util.E.k("releaseOneReference: Lock acquired");
            if (this.f12258o > 0) {
                com.google.android.gms.ads.internal.util.E.k("Releasing 1 reference for JS Engine");
                this.f12258o--;
                n();
            } else {
                throw new IllegalStateException();
            }
        }
        com.google.android.gms.ads.internal.util.E.k("releaseOneReference: Lock released");
    }
}
