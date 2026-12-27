package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final /* synthetic */ class Zk implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11217k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0439al f11218l;

    public /* synthetic */ Zk(C0439al c0439al, int i6) {
        this.f11217k = i6;
        this.f11218l = c0439al;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11217k) {
            case 0:
                C0439al c0439al = this.f11218l;
                c0439al.getClass();
                c0439al.f11352c.execute(new Zk(c0439al, 2));
                return;
            case 1:
                this.f11218l.a();
                return;
            default:
                this.f11218l.a();
                return;
        }
    }
}
