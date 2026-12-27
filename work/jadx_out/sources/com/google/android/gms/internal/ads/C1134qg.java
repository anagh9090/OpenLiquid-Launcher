package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.qg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1134qg implements E5 {

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC0306Ie f13841k;

    /* renamed from: l, reason: collision with root package name */
    public final Executor f13842l;

    /* renamed from: m, reason: collision with root package name */
    public final C0958mg f13843m;

    /* renamed from: n, reason: collision with root package name */
    public final C0162a f13844n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f13845o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f13846p = false;

    /* renamed from: q, reason: collision with root package name */
    public final C1002ng f13847q = new C1002ng();

    public C1134qg(Executor executor, C0958mg c0958mg, C0162a c0162a) {
        this.f13842l = executor;
        this.f13843m = c0958mg;
        this.f13844n = c0162a;
    }

    @Override // com.google.android.gms.internal.ads.E5
    public final void C0(D5 d52) {
        boolean z5;
        if (this.f13846p) {
            z5 = false;
        } else {
            z5 = d52.f7601j;
        }
        C1002ng c1002ng = this.f13847q;
        c1002ng.f13271a = z5;
        this.f13844n.getClass();
        c1002ng.f13273c = SystemClock.elapsedRealtime();
        c1002ng.e = d52;
        if (this.f13845o) {
            a();
        }
    }

    public final void a() {
        try {
            JSONObject l2 = this.f13843m.l(this.f13847q);
            if (this.f13841k != null) {
                this.f13842l.execute(new Rv(20, this, l2));
            }
        } catch (JSONException unused) {
            com.google.android.gms.ads.internal.util.E.l();
        }
    }
}
