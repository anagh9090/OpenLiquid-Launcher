package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.qk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1138qk {

    /* renamed from: a, reason: collision with root package name */
    public final Iq f13870a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f13871b;

    /* renamed from: c, reason: collision with root package name */
    public final Rk f13872c;

    /* renamed from: d, reason: collision with root package name */
    public final Gk f13873d;
    public final Context e;

    /* renamed from: f, reason: collision with root package name */
    public final C0875kl f13874f;
    public final Nr g;

    /* renamed from: h, reason: collision with root package name */
    public final Qm f13875h;

    public C1138qk(Iq iq, Executor executor, Rk rk, Context context, C0875kl c0875kl, Nr nr, Qm qm, Gk gk) {
        this.f13870a = iq;
        this.f13871b = executor;
        this.f13872c = rk;
        this.e = context;
        this.f13874f = c0875kl;
        this.g = nr;
        this.f13875h = qm;
        this.f13873d = gk;
    }

    public static final void b(C0354Qe c0354Qe) {
        c0354Qe.K0("/videoClicked", AbstractC0900l9.f12897h);
        C0390We c0390We = c0354Qe.f9850k.f10198x;
        synchronized (c0390We.f10823n) {
            c0390We.f10806B = true;
        }
        c0354Qe.K0("/getNativeAdViewSignals", AbstractC0900l9.f12908s);
        c0354Qe.K0("/getNativeClickMeta", AbstractC0900l9.f12909t);
    }

    public final void a(C0354Qe c0354Qe) {
        b(c0354Qe);
        c0354Qe.K0("/video", AbstractC0900l9.f12901l);
        c0354Qe.K0("/videoMeta", AbstractC0900l9.f12902m);
        c0354Qe.K0("/precache", new C0726h9(27));
        c0354Qe.K0("/delayPageLoaded", AbstractC0900l9.f12905p);
        c0354Qe.K0("/instrument", AbstractC0900l9.f12903n);
        c0354Qe.K0("/log", AbstractC0900l9.g);
        c0354Qe.K0("/click", new C0812j9(0, null, null));
        if (this.f13870a.f8775b != null) {
            C0390We c0390We = c0354Qe.f9850k.f10198x;
            synchronized (c0390We.f10823n) {
                c0390We.f10807C = true;
            }
            c0354Qe.K0("/open", new C1251t9(null, null, null, null, null));
        } else {
            c0354Qe.f9850k.f10198x.b(false);
        }
        if (A1.r.f67A.f88w.g(c0354Qe.getContext())) {
            HashMap hashMap = new HashMap();
            C1539zq c1539zq = c0354Qe.f9850k.f10194t;
            if (c1539zq != null) {
                hashMap = c1539zq.f15985w0;
            }
            c0354Qe.K0("/logScionEvent", new C0812j9(1, c0354Qe.getContext(), hashMap));
        }
    }
}
