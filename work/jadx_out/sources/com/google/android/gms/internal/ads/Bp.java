package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class Bp implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final String f7392a;

    /* renamed from: b, reason: collision with root package name */
    public final C0250Ad f7393b;

    /* renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f7394c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f7395d;
    public final Iq e;

    /* renamed from: f, reason: collision with root package name */
    public final C1308uf f7396f;

    public Bp(C0250Ad c0250Ad, ScheduledExecutorService scheduledExecutorService, String str, Context context, Iq iq, C1308uf c1308uf) {
        this.f7393b = c0250Ad;
        this.f7394c = scheduledExecutorService;
        this.f7392a = str;
        this.f7395d = context;
        this.e = iq;
        this.f7396f = c1308uf;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        return 33;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.s6)).booleanValue() && !this.e.f8789r) {
            return At.V(new Yi(17, this), this.f7393b);
        }
        return At.Q(new Qo(null, 3));
    }
}
