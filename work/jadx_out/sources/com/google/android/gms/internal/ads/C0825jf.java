package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.Context;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.jf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0825jf implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12677a;

    /* renamed from: b, reason: collision with root package name */
    public final C0739hf f12678b;

    public /* synthetic */ C0825jf(C0739hf c0739hf, int i6) {
        this.f12677a = i6;
        this.f12678b = c0739hf;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.gm, com.google.android.gms.internal.ads.jm] */
    public C0832jm a() {
        Context a6 = this.f12678b.a();
        ?? abstractC0702gm = new AbstractC0702gm();
        abstractC0702gm.f12705r = 1;
        abstractC0702gm.f12285p = new C0767i6(a6, A1.r.f67A.f83r.e(), (AbstractC0702gm) abstractC0702gm, (AbstractC0702gm) abstractC0702gm);
        return abstractC0702gm;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String b() {
        B1.H0 liteSdkVersion;
        B1.X x2 = (B1.X) Qq.A(this.f12678b.a()).f9901m;
        if (x2 != null) {
            try {
                liteSdkVersion = x2.getLiteSdkVersion();
            } catch (RemoteException unused) {
            }
            if (liteSdkVersion != null) {
                return null;
            }
            return liteSdkVersion.f319m;
        }
        liteSdkVersion = null;
        if (liteSdkVersion != null) {
        }
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f12677a) {
            case 0:
                return b();
            case 1:
                C0431ad f6 = C0431ad.f(this.f12678b.a());
                return new C1049oj(8, (C0162a) f6.f11332l, (C0394Xc) ((C1430xC) f6.f11334n).e());
            case 2:
                return new C1321us(this.f12678b.a(), A1.r.f67A.f83r.e());
            case 3:
                return new com.google.android.gms.ads.internal.util.t(this.f12678b.a());
            case 4:
                return Qq.A(this.f12678b.a());
            case 5:
                return new C0403Yf(this.f12678b.a());
            case 6:
                return new Gl(this.f12678b.a());
            case 7:
                return new Wl(this.f12678b.a());
            case 8:
                Context a6 = this.f12678b.a();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new C0571dm(a6, c0250Ad, 1);
            case 9:
                return a();
            case 10:
                return new Gm(this.f12678b.a());
            case 11:
                Context a7 = this.f12678b.a();
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                return new Qm(a7, c0250Ad2);
            case 12:
                return new C0572dn(this.f12678b.a());
            case 13:
                return new C0533cs(this.f12678b.a(), 6);
            case 14:
                return new Io(0, this.f12678b.a());
            case 15:
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad3);
                return new Zo(c0250Ad3, this.f12678b.a(), 0);
            case 16:
                C0250Ad c0250Ad4 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad4);
                return new Zo(c0250Ad4, this.f12678b.a(), 1);
            case 17:
                C0250Ad c0250Ad5 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad5);
                return new Zo(c0250Ad5, this.f12678b.a(), 2);
            case 18:
                Context a8 = this.f12678b.a();
                C0250Ad c0250Ad6 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad6);
                return new Zo(a8, c0250Ad6, 3);
            case 19:
                C0250Ad c0250Ad7 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad7);
                return new Zo(c0250Ad7, this.f12678b.a(), 4);
            case 20:
                C0250Ad c0250Ad8 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad8);
                return new Zo(c0250Ad8, this.f12678b.a(), 5);
            case C0898l7.zzm /* 21 */:
                Context a9 = this.f12678b.a();
                C0250Ad c0250Ad9 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad9);
                return new Zo(a9, c0250Ad9, 6);
            case 22:
                C0250Ad c0250Ad10 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad10);
                return new Zo(c0250Ad10, this.f12678b.a(), 7);
            case 23:
                C0250Ad c0250Ad11 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad11);
                return new Zo(c0250Ad11, this.f12678b.a(), 8);
            case 24:
                C0250Ad c0250Ad12 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad12);
                this.f12678b.a();
                return new C0967mp(c0250Ad12, 4);
            default:
                return new Qp(this.f12678b.a());
        }
    }
}
