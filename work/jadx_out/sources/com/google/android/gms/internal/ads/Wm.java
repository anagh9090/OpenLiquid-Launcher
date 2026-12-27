package com.google.android.gms.internal.ads;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class Wm implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10855k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Pr f10856l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f10857m;

    public /* synthetic */ Wm(Pr pr, View view, int i6) {
        this.f10855k = i6;
        this.f10856l = pr;
        this.f10857m = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10855k) {
            case 0:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14707z4)).booleanValue() && AbstractC0821jb.f12649O.f11932l) {
                    Rr rr = Rr.f10024k;
                    Pr pr = this.f10856l;
                    if (!pr.f9790f) {
                        pr.f9787b.a(this.f10857m, rr);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14707z4)).booleanValue() && AbstractC0821jb.f12649O.f11932l) {
                    this.f10856l.b(this.f10857m);
                    return;
                }
                return;
        }
    }
}
