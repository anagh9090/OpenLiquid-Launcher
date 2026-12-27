package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Nr {

    /* renamed from: a, reason: collision with root package name */
    public final Context f9503a;

    /* renamed from: b, reason: collision with root package name */
    public final Wv f9504b;

    /* renamed from: c, reason: collision with root package name */
    public final E1.m f9505c;

    /* renamed from: d, reason: collision with root package name */
    public final RunnableC1540zr f9506d;

    public Nr(Context context, Wv wv, E1.m mVar, RunnableC1540zr runnableC1540zr) {
        this.f9503a = context;
        this.f9504b = wv;
        this.f9505c = mVar;
        this.f9506d = runnableC1540zr;
    }

    public final void a(String str, RunnableC1496yr runnableC1496yr) {
        boolean a6 = RunnableC1540zr.a();
        Wv wv = this.f9504b;
        if (a6 && ((Boolean) O7.f9567d.t()).booleanValue()) {
            wv.execute(new RunnableC1022o(this, str, runnableC1496yr, 7));
        } else {
            wv.execute(new RunnableC0478bg(this, str, 1));
        }
    }

    public final void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((String) it.next(), null);
        }
    }
}
