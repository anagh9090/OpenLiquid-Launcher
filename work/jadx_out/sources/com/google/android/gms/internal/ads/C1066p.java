package com.google.android.gms.internal.ads;

import android.os.Handler;

/* renamed from: com.google.android.gms.internal.ads.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1066p {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f13485a;

    /* renamed from: b, reason: collision with root package name */
    public final WC f13486b;

    public /* synthetic */ C1066p(Handler handler, WC wc) {
        this.f13485a = handler;
        this.f13486b = wc;
    }

    public void a(KC kc) {
        synchronized (kc) {
        }
        Handler handler = this.f13485a;
        if (handler != null) {
            handler.post(new Rv(2, this, kc));
        }
    }

    public void b(KC kc) {
        synchronized (kc) {
        }
        Handler handler = this.f13485a;
        if (handler != null) {
            handler.post(new Ym(15, this, kc));
        }
    }

    public void c(C1265tg c1265tg) {
        Handler handler = this.f13485a;
        if (handler != null) {
            handler.post(new Rv(1, this, c1265tg));
        }
    }
}
