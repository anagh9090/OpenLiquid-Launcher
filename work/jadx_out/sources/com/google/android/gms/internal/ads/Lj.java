package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.UUID;

/* loaded from: classes.dex */
public final class Lj implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9217a;

    public /* synthetic */ Lj(int i6) {
        this.f9217a = i6;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f9217a) {
            case 0:
                return null;
            case 1:
                return new Bo();
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return new Gk();
            case 6:
                return new Object();
            case 7:
                return new Wk();
            case 8:
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new C0439al(c0250Ad);
            case 9:
                return new C0526cl(11, 12, 1007);
            case 10:
                return new C0526cl(19, 20, 1008);
            case 11:
                return new C0526cl(13, 14, 1004);
            case 12:
                return new C0526cl(1001, 1002, 1003);
            case 13:
                return new C0526cl(15, 16, 1005);
            case 14:
                return new C0526cl(17, 18, 1006);
            case 15:
                return new C0919ll(EnumC1057or.f13456l, "ttc");
            case 16:
                return new C0919ll(EnumC1057or.f13454J, "t_load_as");
            case 17:
                return new Fl();
            case 18:
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                String uuid = UUID.randomUUID().toString();
                Ct.C(uuid);
                return uuid;
            case 19:
                return new Km();
            case 20:
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                return new C1185ro(c0250Ad2);
            case C0898l7.zzm /* 21 */:
                return new Object();
            case 22:
                return new Yo();
            case 23:
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad3);
                return new C0967mp(c0250Ad3, 0);
            case 24:
                C0250Ad c0250Ad4 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad4);
                return new C0967mp(c0250Ad4, 2);
            case 25:
                C0250Ad c0250Ad5 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad5);
                return new C0967mp(c0250Ad5, 3);
            case 26:
                C0250Ad c0250Ad6 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad6);
                return new C0967mp(c0250Ad6, 5);
            case 27:
                return new Object();
            case 28:
                return new Object();
            default:
                Object obj = new Object();
                try {
                    AbstractC1457xw.a();
                } catch (GeneralSecurityException e) {
                    com.google.android.gms.ads.internal.util.E.k("Failed to Configure Aead. ".concat(e.toString()));
                    A1.r.f67A.g.i("CryptoUtils.registerAead", e);
                }
                return obj;
        }
    }
}
