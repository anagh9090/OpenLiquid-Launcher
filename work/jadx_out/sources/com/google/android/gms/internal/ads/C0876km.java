package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.km, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0876km implements InterfaceC0828ji {

    /* renamed from: k, reason: collision with root package name */
    public final Context f12836k;

    /* renamed from: l, reason: collision with root package name */
    public final C0562dd f12837l;

    public C0876km(Context context, C0562dd c0562dd) {
        this.f12836k = context;
        this.f12837l = c0562dd;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k(Eq eq) {
        if (!TextUtils.isEmpty(((Bq) eq.f7933b.f23488l).e)) {
            C0562dd c0562dd = this.f12837l;
            Context context = this.f12836k;
            c0562dd.getClass();
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14601h0)).booleanValue() && c0562dd.g(context) && C0562dd.h(context)) {
                synchronized (c0562dd.f11845i) {
                }
            }
            this.f12837l.l(this.f12836k, "_aq", ((Bq) eq.f7933b.f23488l).e, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k0(C0910lc c0910lc) {
    }
}
