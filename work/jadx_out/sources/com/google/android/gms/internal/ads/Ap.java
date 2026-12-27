package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class Ap implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final C0250Ad f7234a;

    /* renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f7235b;

    /* renamed from: c, reason: collision with root package name */
    public final C1185ro f7236c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f7237d;
    public final Iq e;

    /* renamed from: f, reason: collision with root package name */
    public final C1098po f7238f;
    public final Yk g;

    /* renamed from: h, reason: collision with root package name */
    public final Fl f7239h;

    /* renamed from: i, reason: collision with root package name */
    public final String f7240i;

    public Ap(C0250Ad c0250Ad, ScheduledExecutorService scheduledExecutorService, String str, C1185ro c1185ro, Context context, Iq iq, C1098po c1098po, Yk yk, Fl fl) {
        this.f7234a = c0250Ad;
        this.f7235b = scheduledExecutorService;
        this.f7240i = str;
        this.f7236c = c1185ro;
        this.f7237d = context;
        this.e = iq;
        this.f7238f = c1098po;
        this.g = yk;
        this.f7239h = fl;
    }

    public final Ov a(String str, List list, Bundle bundle, boolean z5, boolean z6) {
        C1538zp c1538zp = new C1538zp(this, str, list, bundle, z5, z6);
        C0250Ad c0250Ad = this.f7234a;
        Ov r5 = Ov.r(At.V(c1538zp, c0250Ad));
        C1161r7 c1161r7 = AbstractC1293u7.f14648p1;
        B1.r rVar = B1.r.f441d;
        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            r5 = (Ov) At.a0(r5, ((Long) rVar.f444c.a(AbstractC1293u7.f14608i1)).longValue(), TimeUnit.MILLISECONDS, this.f7235b);
        }
        return At.I(r5, Throwable.class, new C0770i9(str, 3), c0250Ad);
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        return 32;
    }

    public final void c(ArrayList arrayList, Map map) {
        Bundle bundle;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            C1317uo c1317uo = (C1317uo) ((Map.Entry) it.next()).getValue();
            String str = c1317uo.f14886a;
            Bundle bundle2 = this.e.f8777d.f358w;
            if (bundle2 != null) {
                bundle = bundle2.getBundle(str);
            } else {
                bundle = null;
            }
            arrayList.add(a(str, Collections.singletonList(c1317uo.e), bundle, c1317uo.f14887b, c1317uo.f14888c));
        }
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        Iq iq = this.e;
        if (iq.f8789r) {
            if (!Arrays.asList(((String) B1.r.f441d.f444c.a(AbstractC1293u7.f14682v1)).split(",")).contains(com.bumptech.glide.d.m0(com.bumptech.glide.d.n0(iq.f8777d)))) {
                return At.Q(new C0617ep(3, new JSONArray().toString(), new Bundle()));
            }
        }
        return At.V(new Cl(9, this), this.f7234a);
    }
}
