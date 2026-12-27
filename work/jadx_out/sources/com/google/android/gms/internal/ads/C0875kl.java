package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.ads.kl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0875kl {

    /* renamed from: a, reason: collision with root package name */
    public final C1007nl f12833a;

    /* renamed from: b, reason: collision with root package name */
    public final Wv f12834b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f12835c;

    public C0875kl(C1007nl c1007nl, Wv wv) {
        this.f12833a = c1007nl;
        c1007nl.getClass();
        this.f12835c = new HashMap(c1007nl.f13289a);
        this.f12834b = wv;
    }

    public final C1049oj a() {
        C1049oj c1049oj = new C1049oj(this);
        ((ConcurrentHashMap) c1049oj.f13419l).putAll(this.f12835c);
        return c1049oj;
    }

    public final void b() {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ha)).booleanValue()) {
            return;
        }
        C1049oj a6 = a();
        a6.p("action", "pecr");
        a6.q();
    }
}
