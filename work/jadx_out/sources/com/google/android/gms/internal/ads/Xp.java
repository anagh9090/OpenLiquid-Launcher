package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final /* synthetic */ class Xp implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10965k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Zp f10966l;

    public /* synthetic */ Xp(Zp zp, int i6) {
        this.f10965k = i6;
        this.f10966l = zp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10965k) {
            case 0:
                this.f10966l.G3(5);
                return;
            default:
                Zp zp = this.f10966l;
                zp.f11235k.a().execute(new Xp(zp, 0));
                return;
        }
    }
}
