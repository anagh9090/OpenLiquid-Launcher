package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;

/* renamed from: com.google.android.gms.internal.ads.ih, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0784ih implements InterfaceC0005a {

    /* renamed from: k, reason: collision with root package name */
    public final C0959mh f12527k;

    /* renamed from: l, reason: collision with root package name */
    public final Iq f12528l;

    public C0784ih(C0959mh c0959mh, Iq iq) {
        this.f12527k = c0959mh;
        this.f12528l = iq;
    }

    @Override // B1.InterfaceC0005a
    public final void y() {
        int valueOf;
        Iq iq = this.f12528l;
        C0959mh c0959mh = this.f12527k;
        String str = iq.f8778f;
        synchronized (c0959mh.f13140a) {
            try {
                Integer num = (Integer) c0959mh.f13141b.get(str);
                if (num == null) {
                    valueOf = 1;
                } else {
                    valueOf = Integer.valueOf(num.intValue() + 1);
                }
                c0959mh.f13141b.put(str, valueOf);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
