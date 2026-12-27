package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import q3.C2030b;
import r2.InterfaceC2092a;

/* renamed from: com.google.android.gms.internal.ads.rs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1189rs implements InterfaceC2092a, Lt, Kt, InterfaceC0452ay, Yx, Wx, Gx, Ex {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f14026k;

    public /* synthetic */ C1189rs(int i6) {
        this.f14026k = i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0452ay
    public C0758hy a(At at) {
        switch (this.f14026k) {
            case 16:
                Yw yw = (Yw) at;
                Mz y5 = Nz.y();
                Oz x2 = Pz.x();
                Zw zw = yw.f11100c;
                x2.e();
                Pz.B((Pz) x2.f8546l, zw.f11272a);
                Pz pz = (Pz) x2.b();
                y5.e();
                Nz.C((Nz) y5.f8546l, pz);
                return C0758hy.a("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((Nz) y5.b()).b(), 5, AbstractC0451ax.b(yw.f11100c.f11273b), yw.f11101d);
            case 20:
                C0495bx c0495bx = (C0495bx) at;
                Qz y6 = Rz.y();
                Tz b2 = AbstractC0625ex.b(c0495bx.f11531c);
                y6.e();
                Rz.C((Rz) y6.f8546l, b2);
                return C0758hy.a("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((Rz) y6.b()).b(), 5, AbstractC0625ex.c(c0495bx.f11531c.f11923a), c0495bx.f11532d);
            case 25:
                Cw cw = (Cw) at;
                Py y7 = Qy.y();
                Ty y8 = Vy.y();
                Yy y9 = Zy.y();
                int i6 = cw.f7566c.f8671c;
                y9.e();
                Zy.A((Zy) y9.f8546l, i6);
                Zy zy = (Zy) y9.b();
                y8.e();
                Vy.C((Vy) y8.f8546l, zy);
                byte[] b6 = ((C0857kA) cw.f7567d.f13715l).b();
                C1208sA s4 = AbstractC1296uA.s(b6, 0, b6.length);
                y8.e();
                Vy.D((Vy) y8.f8546l, s4);
                Vy vy = (Vy) y8.b();
                y7.e();
                Qy.D((Qy) y7.f8546l, vy);
                C1240sz y10 = C1284tz.y();
                Hw hw = cw.f7566c;
                C1460xz c6 = AbstractC0887kx.c(hw);
                y10.e();
                C1284tz.E((C1284tz) y10.f8546l, c6);
                byte[] b7 = ((C0857kA) cw.e.f13715l).b();
                C1208sA s5 = AbstractC1296uA.s(b7, 0, b7.length);
                y10.e();
                C1284tz.F((C1284tz) y10.f8546l, s5);
                C1284tz c1284tz = (C1284tz) y10.b();
                y7.e();
                Qy.E((Qy) y7.f8546l, c1284tz);
                return C0758hy.a("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((Qy) y7.b()).b(), 2, AbstractC0887kx.d(hw.e), cw.g);
            default:
                Iw iw = (Iw) at;
                C0453az y11 = C0496bz.y();
                Lw lw = iw.f8799c;
                C0627ez y12 = C0671fz.y();
                int i7 = lw.f9263b;
                y12.e();
                C0671fz.A((C0671fz) y12.f8546l, i7);
                C0671fz c0671fz = (C0671fz) y12.b();
                y11.e();
                C0496bz.D((C0496bz) y11.f8546l, c0671fz);
                byte[] b8 = ((C0857kA) iw.f8800d.f13715l).b();
                C1208sA s6 = AbstractC1296uA.s(b8, 0, b8.length);
                y11.e();
                C0496bz.E((C0496bz) y11.f8546l, s6);
                return C0758hy.a("type.googleapis.com/google.crypto.tink.AesEaxKey", ((C0496bz) y11.b()).b(), 2, AbstractC0975mx.b(iw.f8799c.f9264c), iw.f8801f);
        }
    }

    @Override // com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public Object mo5b() {
        switch (this.f14026k) {
            case 1:
                return -1;
            case 2:
                return -1;
            case 3:
                HandlerThread handlerThread = new HandlerThread("OverlayDisplayService", 10);
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.android.gms.internal.ads.Ex
    public At c(C0758hy c0758hy) {
        switch (this.f14026k) {
            case 17:
                if (c0758hy.f12413a.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    try {
                        AbstractC1296uA abstractC1296uA = c0758hy.f12415c;
                        CA ca = CA.f7448a;
                        C0772iB c0772iB = C0772iB.f12463c;
                        Nz z5 = Nz.z(abstractC1296uA, CA.f7449b);
                        if (z5.x() == 0) {
                            return Yw.d0(new Zw(z5.A().A(), AbstractC0451ax.a(c0758hy.e)), c0758hy.f12417f);
                        }
                        throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got ".concat(String.valueOf(z5)));
                    } catch (TA e) {
                        throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
            case C0898l7.zzm /* 21 */:
                if (c0758hy.f12413a.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    try {
                        AbstractC1296uA abstractC1296uA2 = c0758hy.f12415c;
                        CA ca2 = CA.f7448a;
                        C0772iB c0772iB2 = C0772iB.f12463c;
                        Rz z6 = Rz.z(abstractC1296uA2, CA.f7449b);
                        if (z6.x() == 0) {
                            return C0495bx.d0(AbstractC0625ex.a(z6.A(), c0758hy.e), c0758hy.f12417f);
                        }
                        throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got ".concat(String.valueOf(z6)));
                    } catch (TA e4) {
                        throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e4);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
            default:
                if (c0758hy.f12413a.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    try {
                        AbstractC1296uA abstractC1296uA3 = c0758hy.f12415c;
                        CA ca3 = CA.f7448a;
                        C0772iB c0772iB3 = C0772iB.f12463c;
                        Qy z7 = Qy.z(abstractC1296uA3, CA.f7449b);
                        if (z7.x() == 0) {
                            if (z7.A().x() == 0) {
                                if (z7.B().x() == 0) {
                                    C0679g6 c0679g6 = new C0679g6(7);
                                    c0679g6.c(z7.A().B().h());
                                    c0679g6.i(z7.B().C().h());
                                    c0679g6.l(z7.A().A().x());
                                    c0679g6.n(z7.B().B().x());
                                    c0679g6.f12242o = AbstractC0887kx.a(z7.B().B().y());
                                    c0679g6.f12243p = AbstractC0887kx.b(c0758hy.e);
                                    Hw r5 = c0679g6.r();
                                    C2030b c2030b = new C2030b(9);
                                    c2030b.f23487k = r5;
                                    c2030b.f23488l = C1103pt.v(z7.A().B().c());
                                    c2030b.f23489m = C1103pt.v(z7.B().C().c());
                                    c2030b.f23490n = c0758hy.f12417f;
                                    return c2030b.u();
                                }
                                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
                            }
                            throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (TA unused) {
                        throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
        }
    }

    @Override // com.google.android.gms.internal.ads.Yx
    public C0800iy d(AbstractC1193rw abstractC1193rw) {
        switch (this.f14026k) {
            case 14:
                Zw zw = (Zw) abstractC1193rw;
                Az x2 = Bz.x();
                x2.h("type.googleapis.com/google.crypto.tink.KmsAeadKey");
                Oz x5 = Pz.x();
                String str = zw.f11272a;
                x5.e();
                Pz.B((Pz) x5.f8546l, str);
                x2.i(((Pz) x5.b()).b());
                x2.f(AbstractC0451ax.b(zw.f11273b));
                return C0800iy.a((Bz) x2.b());
            case 18:
                C0581dx c0581dx = (C0581dx) abstractC1193rw;
                Az x6 = Bz.x();
                x6.h("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
                x6.i(AbstractC0625ex.b(c0581dx).b());
                x6.f(AbstractC0625ex.c(c0581dx.f11923a));
                return C0800iy.a((Bz) x6.b());
            case 23:
                Hw hw = (Hw) abstractC1193rw;
                Az x7 = Bz.x();
                x7.h("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
                Ry x8 = Sy.x();
                Wy y5 = Xy.y();
                Yy y6 = Zy.y();
                int i6 = hw.f8671c;
                y6.e();
                Zy.A((Zy) y6.f8546l, i6);
                Zy zy = (Zy) y6.b();
                y5.e();
                Xy.B((Xy) y5.f8546l, zy);
                y5.e();
                Xy.C((Xy) y5.f8546l, hw.f8669a);
                Xy xy = (Xy) y5.b();
                x8.e();
                Sy.B((Sy) x8.f8546l, xy);
                C1328uz z5 = C1372vz.z();
                C1460xz c6 = AbstractC0887kx.c(hw);
                z5.e();
                C1372vz.D((C1372vz) z5.f8546l, c6);
                z5.e();
                C1372vz.E((C1372vz) z5.f8546l, hw.f8670b);
                C1372vz c1372vz = (C1372vz) z5.b();
                x8.e();
                Sy.C((Sy) x8.f8546l, c1372vz);
                x7.i(((Sy) x8.b()).b());
                x7.f(AbstractC0887kx.d(hw.e));
                return C0800iy.a((Bz) x7.b());
            default:
                Lw lw = (Lw) abstractC1193rw;
                Az x9 = Bz.x();
                x9.h("type.googleapis.com/google.crypto.tink.AesEaxKey");
                C0540cz y7 = C0583dz.y();
                C0627ez y8 = C0671fz.y();
                int i7 = lw.f9263b;
                y8.e();
                C0671fz.A((C0671fz) y8.f8546l, i7);
                C0671fz c0671fz = (C0671fz) y8.b();
                y7.e();
                C0583dz.B((C0583dz) y7.f8546l, c0671fz);
                y7.e();
                C0583dz.C((C0583dz) y7.f8546l, lw.f9262a);
                x9.i(((C0583dz) y7.b()).b());
                x9.f(AbstractC0975mx.b(lw.f9264c));
                return C0800iy.a((Bz) x9.b());
        }
    }

    @Override // com.google.android.gms.internal.ads.Wx
    public AbstractC1193rw e(C0800iy c0800iy) {
        switch (this.f14026k) {
            case 15:
                Bz bz = c0800iy.f12560b;
                if (bz.C().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    try {
                        AbstractC1296uA B5 = bz.B();
                        CA ca = CA.f7448a;
                        C0772iB c0772iB = C0772iB.f12463c;
                        return new Zw(Pz.z(B5, CA.f7449b).A(), AbstractC0451ax.a(bz.A()));
                    } catch (TA e) {
                        throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(bz.C())));
            case 19:
                Bz bz2 = c0800iy.f12560b;
                if (bz2.C().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    try {
                        AbstractC1296uA B6 = bz2.B();
                        CA ca2 = CA.f7448a;
                        C0772iB c0772iB2 = C0772iB.f12463c;
                        return AbstractC0625ex.a(Tz.A(B6, CA.f7449b), bz2.A());
                    } catch (TA e4) {
                        throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e4);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ".concat(String.valueOf(bz2.C())));
            case 24:
                Bz bz3 = c0800iy.f12560b;
                if (bz3.C().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    try {
                        AbstractC1296uA B7 = bz3.B();
                        CA ca3 = CA.f7448a;
                        C0772iB c0772iB3 = C0772iB.f12463c;
                        Sy y5 = Sy.y(B7, CA.f7449b);
                        if (y5.A().y() == 0) {
                            C0679g6 c0679g6 = new C0679g6(7);
                            c0679g6.c(y5.z().x());
                            c0679g6.i(y5.A().x());
                            c0679g6.l(y5.z().A().x());
                            c0679g6.n(y5.A().C().x());
                            c0679g6.f12242o = AbstractC0887kx.a(y5.A().C().y());
                            c0679g6.f12243p = AbstractC0887kx.b(bz3.A());
                            return c0679g6.r();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (TA e6) {
                        throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e6);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(bz3.C())));
            default:
                Bz bz4 = c0800iy.f12560b;
                if (bz4.C().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    try {
                        AbstractC1296uA B8 = bz4.B();
                        CA ca4 = CA.f7448a;
                        C0772iB c0772iB4 = C0772iB.f12463c;
                        C0583dz z5 = C0583dz.z(B8, CA.f7449b);
                        androidx.work.impl.constraints.trackers.h hVar = new androidx.work.impl.constraints.trackers.h(10);
                        hVar.u(z5.x());
                        hVar.s(z5.A().x());
                        hVar.x();
                        hVar.f6661n = AbstractC0975mx.a(bz4.A());
                        return hVar.z();
                    } catch (TA e7) {
                        throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e7);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ".concat(String.valueOf(bz4.C())));
        }
    }

    @Override // com.google.android.gms.internal.ads.Kt
    public Iterator m(Cl cl, CharSequence charSequence) {
        return new Jt(charSequence);
    }

    @Override // r2.InterfaceC2092a
    public Object p(r2.l lVar) {
        return Boolean.valueOf(lVar.f());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0452ay
    public Object a(At at) {
        byte[] b2;
        switch (this.f14026k) {
            case 6:
                int[] iArr = Ix.f8803b;
                C0758hy c0758hy = ((Jx) at).f8967c;
                int i6 = iArr[u.f.a(c0758hy.f12416d)];
                C1504yz x2 = C1548zz.x();
                x2.e();
                C1548zz.C((C1548zz) x2.f8546l, c0758hy.f12413a);
                x2.e();
                C1548zz.D((C1548zz) x2.f8546l, c0758hy.f12415c);
                x2.e();
                C1548zz.E((C1548zz) x2.f8546l, c0758hy.f12416d);
                InterfaceC0756hw interfaceC0756hw = (InterfaceC0756hw) AbstractC1325uw.a((C1548zz) x2.b(), InterfaceC0756hw.class);
                Uz uz = c0758hy.e;
                int ordinal = uz.ordinal();
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            b2 = Ux.f10484a.b();
                        } else if (ordinal != 4) {
                            throw new GeneralSecurityException("unknown output prefix type ".concat(String.valueOf(uz)));
                        }
                    }
                    b2 = Ux.a(c0758hy.f12417f.intValue()).b();
                } else {
                    b2 = Ux.b(c0758hy.f12417f.intValue()).b();
                }
                return new C1458xx(interfaceC0756hw, b2);
            case 7:
                Cw cw = (Cw) at;
                byte[] b6 = ((C0857kA) cw.f7567d.f13715l).b();
                Hw hw = cw.f7566c;
                C0421aA c0421aA = new C0421aA(hw.f8671c, b6);
                String valueOf = String.valueOf(hw.f8673f);
                Mn mn = new Mn("HMAC".concat(valueOf), new SecretKeySpec(((C0857kA) cw.e.f13715l).b(), "HMAC"));
                int i7 = hw.f8672d;
                return new C0508cA(c0421aA, new C0813jA(mn, i7), i7, cw.f7568f.b());
            case 8:
                Iw iw = (Iw) at;
                J4.b bVar = C0465bA.f11455f;
                if (At.j(1)) {
                    return new C0465bA(iw.f8799c.f9263b, ((C0857kA) iw.f8800d.f13715l).b(), iw.e.b());
                }
                throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
            case 9:
                Mw mw = (Mw) at;
                return new C1458xx(((C0857kA) mw.f9391d.f13715l).b(), mw.e);
            case 10:
                Pw pw = (Pw) at;
                return new C1546zx(((C0857kA) pw.f9799d.f13715l).b(), pw.e.b());
            case 11:
                Tw tw = (Tw) at;
                Zx zx = Uw.f10481a;
                Object obj = C1107px.f13722f.get();
                C0857kA c0857kA = tw.e;
                C1103pt c1103pt = tw.f10357d;
                if (obj != null) {
                    return new C1107px(((C0857kA) c1103pt.f13715l).b(), c0857kA.b());
                }
                return new C1458xx(3, ((C0857kA) c1103pt.f13715l).b(), c0857kA.b());
            case 12:
                Zx zx2 = Ww.f10877a;
                AbstractC1106pw.a(((Yw) at).f11100c.f11272a);
                throw null;
            case 13:
                Hx hx = Xw.f10979a;
                AbstractC1106pw.a(((C0495bx) at).f11531c.f11924b);
                throw null;
            default:
                C0713gx c0713gx = (C0713gx) at;
                Zx zx3 = AbstractC0757hx.f12409a;
                Cipher cipher = (Cipher) C1107px.f13722f.get();
                C0857kA c0857kA2 = c0713gx.e;
                C1103pt c1103pt2 = c0713gx.f12312d;
                if (cipher != null) {
                    return new C1458xx(1, ((C0857kA) c1103pt2.f13715l).b(), c0857kA2.b());
                }
                return new C1458xx(4, ((C0857kA) c1103pt2.f13715l).b(), c0857kA2.b());
        }
    }
}
