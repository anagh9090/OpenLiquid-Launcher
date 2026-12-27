package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.gi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0698gi implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12270k;

    /* renamed from: l, reason: collision with root package name */
    public final WeakReference f12271l;

    public /* synthetic */ RunnableC0698gi(C0742hi c0742hi, int i6) {
        this.f12270k = i6;
        switch (i6) {
            case 1:
                this.f12271l = new WeakReference(c0742hi);
                return;
            default:
                this.f12271l = new WeakReference(c0742hi);
                return;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12270k) {
            case 0:
                C0742hi c0742hi = (C0742hi) this.f12271l.get();
                if (c0742hi != null) {
                    c0742hi.g1(new Rh(13));
                    return;
                }
                return;
            default:
                C0742hi c0742hi2 = (C0742hi) this.f12271l.get();
                if (c0742hi2 != null) {
                    c0742hi2.g1(new Rh(14));
                    return;
                }
                return;
        }
    }
}
