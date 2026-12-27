package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final /* synthetic */ class Xm implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10950k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Pr f10951l;

    public /* synthetic */ Xm(Pr pr, int i6) {
        this.f10950k = i6;
        this.f10951l = pr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10950k) {
            case 0:
                this.f10951l.c();
                return;
            default:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14707z4)).booleanValue() && AbstractC0821jb.f12649O.f11932l) {
                    this.f10951l.a();
                    return;
                }
                return;
        }
    }
}
