package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final /* synthetic */ class EF implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7890k;

    /* renamed from: l, reason: collision with root package name */
    public final JF f7891l;

    public /* synthetic */ EF(JF jf, int i6) {
        this.f7890k = i6;
        this.f7891l = jf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7890k) {
            case 0:
                this.f7891l.f8878N = true;
                return;
            case 1:
                this.f7891l.w();
                return;
            case 2:
                JF jf = this.f7891l;
                if (!jf.f8884T) {
                    InterfaceC1301uF interfaceC1301uF = jf.f8899x;
                    interfaceC1301uF.getClass();
                    interfaceC1301uF.g(jf);
                    return;
                }
                return;
            default:
                JF jf2 = this.f7891l;
                for (OF of : jf2.f8901z) {
                    of.o(true);
                    if (of.f9583A != null) {
                        of.f9583A = null;
                        of.f9588f = null;
                    }
                }
                Bt bt = jf2.f8894s;
                F f6 = (F) bt.f7415c;
                if (f6 != null) {
                    f6.c();
                    bt.f7415c = null;
                }
                bt.f7416d = null;
                return;
        }
    }
}
