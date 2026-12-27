package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import q3.C2030b;

/* renamed from: com.google.android.gms.internal.ads.lx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0931lx implements Ex, Yx, Wx, Gx, InterfaceC0452ay {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13052k;

    public /* synthetic */ C0931lx(int i6) {
        this.f13052k = i6;
    }

    @Override // com.google.android.gms.internal.ads.Gx, com.google.android.gms.internal.ads.InterfaceC0452ay
    public C0758hy a(At at) {
        switch (this.f13052k) {
            case 3:
                Mw mw = (Mw) at;
                C0715gz y5 = C0759hz.y();
                byte[] b2 = ((C0857kA) mw.f9391d.f13715l).b();
                C1208sA s4 = AbstractC1296uA.s(b2, 0, b2.length);
                y5.e();
                ((C0759hz) y5.f8546l).zzd = s4;
                return C0758hy.a("type.googleapis.com/google.crypto.tink.AesGcmKey", ((C0759hz) y5.b()).b(), 2, AbstractC1019nx.b(mw.f9390c.f9676b), mw.f9392f);
            case 7:
                Pw pw = (Pw) at;
                C0889kz y6 = C0933lz.y();
                byte[] b6 = ((C0857kA) pw.f9799d.f13715l).b();
                C1208sA s5 = AbstractC1296uA.s(b6, 0, b6.length);
                y6.e();
                ((C0933lz) y6.f8546l).zzd = s5;
                return C0758hy.a("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((C0933lz) y6.b()).b(), 2, AbstractC1063ox.b(pw.f9798c.f10255b), pw.f9800f);
            case 11:
                Tw tw = (Tw) at;
                C1065oz y7 = C1109pz.y();
                byte[] b7 = ((C0857kA) tw.f10357d.f13715l).b();
                C1208sA s6 = AbstractC1296uA.s(b7, 0, b7.length);
                y7.e();
                ((C1109pz) y7.f8546l).zzd = s6;
                return C0758hy.a("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((C1109pz) y7.b()).b(), 2, AbstractC1151qx.b(tw.f10356c.f10745a), tw.f10358f);
            case 15:
                C0713gx c0713gx = (C0713gx) at;
                Xz y8 = Yz.y();
                byte[] b8 = ((C0857kA) c0713gx.f12312d.f13715l).b();
                C1208sA s7 = AbstractC1296uA.s(b8, 0, b8.length);
                y8.e();
                ((Yz) y8.f8546l).zzd = s7;
                return C0758hy.a("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((Yz) y8.b()).b(), 2, AbstractC1502yx.b(c0713gx.f12311c.f12558a), c0713gx.f12313f);
            case 17:
                C0758hy c0758hy = ((Jx) at).f8967c;
                int i6 = Ix.f8803b[u.f.a(c0758hy.f12416d)];
                return c0758hy;
            case 25:
                C1152qy c1152qy = (C1152qy) at;
                Jy y9 = Ky.y();
                C1239sy c1239sy = c1152qy.f13911c;
                Ny y10 = Oy.y();
                int i7 = c1239sy.f14178b;
                y10.e();
                ((Oy) y10.f8546l).zzc = i7;
                Oy oy = (Oy) y10.b();
                y9.e();
                Ky.E((Ky) y9.f8546l, oy);
                byte[] b9 = ((C0857kA) c1152qy.f13912d.f13715l).b();
                C1208sA s8 = AbstractC1296uA.s(b9, 0, b9.length);
                y9.e();
                ((Ky) y9.f8546l).zze = s8;
                return C0758hy.a("type.googleapis.com/google.crypto.tink.AesCmacKey", ((Ky) y9.b()).b(), 2, Ey.b(c1152qy.f13911c.f14179c), c1152qy.f13913f);
            default:
                C1327uy c1327uy = (C1327uy) at;
                C1240sz y11 = C1284tz.y();
                C1547zy c1547zy = c1327uy.f14915c;
                C1416wz z5 = C1460xz.z();
                int i8 = c1547zy.f16010b;
                z5.e();
                ((C1460xz) z5.f8546l).zzd = i8;
                EnumC1196rz enumC1196rz = (EnumC1196rz) Hy.f8678b.a(c1547zy.f16012d);
                z5.e();
                ((C1460xz) z5.f8546l).zzc = enumC1196rz.a();
                C1460xz c1460xz = (C1460xz) z5.b();
                y11.e();
                C1284tz.E((C1284tz) y11.f8546l, c1460xz);
                byte[] b10 = ((C0857kA) c1327uy.f14916d.f13715l).b();
                C1208sA s9 = AbstractC1296uA.s(b10, 0, b10.length);
                y11.e();
                ((C1284tz) y11.f8546l).zzf = s9;
                return C0758hy.a("type.googleapis.com/google.crypto.tink.HmacKey", ((C1284tz) y11.b()).b(), 2, (Uz) Hy.f8677a.a(c1327uy.f14915c.f16011c), c1327uy.f14917f);
        }
    }

    @Override // com.google.android.gms.internal.ads.Ex
    public At c(C0758hy c0758hy) {
        switch (this.f13052k) {
            case 0:
                if (c0758hy.f12413a.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    try {
                        AbstractC1296uA abstractC1296uA = c0758hy.f12415c;
                        CA ca = CA.f7448a;
                        C0772iB c0772iB = C0772iB.f12463c;
                        C0496bz z5 = C0496bz.z(abstractC1296uA, CA.f7449b);
                        if (z5.x() == 0) {
                            androidx.work.impl.constraints.trackers.h hVar = new androidx.work.impl.constraints.trackers.h(10);
                            hVar.u(z5.B().h());
                            hVar.s(z5.A().x());
                            hVar.x();
                            hVar.f6661n = AbstractC0975mx.a(c0758hy.e);
                            Lw z6 = hVar.z();
                            Bt bt = new Bt(2);
                            bt.f7414b = z6;
                            bt.f7415c = C1103pt.v(z5.B().c());
                            bt.f7416d = c0758hy.f12417f;
                            return bt.e();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (TA unused) {
                        throw new GeneralSecurityException("Parsing AesEaxcKey failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
            case 4:
                if (c0758hy.f12413a.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    try {
                        AbstractC1296uA abstractC1296uA2 = c0758hy.f12415c;
                        CA ca2 = CA.f7448a;
                        C0772iB c0772iB2 = C0772iB.f12463c;
                        C0759hz z7 = C0759hz.z(abstractC1296uA2, CA.f7449b);
                        if (z7.x() == 0) {
                            C0431ad c0431ad = new C0431ad(10);
                            c0431ad.d(z7.A().h());
                            c0431ad.c();
                            c0431ad.e();
                            c0431ad.f11335o = AbstractC1019nx.a(c0758hy.e);
                            Ow h6 = c0431ad.h();
                            Bt bt2 = new Bt(3);
                            bt2.f7414b = h6;
                            bt2.f7415c = C1103pt.v(z7.A().c());
                            bt2.f7416d = c0758hy.f12417f;
                            return bt2.f();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (TA unused2) {
                        throw new GeneralSecurityException("Parsing AesGcmKey failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
            case 8:
                if (c0758hy.f12413a.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    try {
                        AbstractC1296uA abstractC1296uA3 = c0758hy.f12415c;
                        CA ca3 = CA.f7448a;
                        C0772iB c0772iB3 = C0772iB.f12463c;
                        C0933lz z8 = C0933lz.z(abstractC1296uA3, CA.f7449b);
                        if (z8.x() == 0) {
                            int h7 = z8.A().h();
                            if (h7 != 16 && h7 != 32) {
                                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(h7)));
                            }
                            Sw sw = new Sw(h7, AbstractC1063ox.a(c0758hy.e));
                            Bt bt3 = new Bt(4);
                            bt3.f7414b = sw;
                            bt3.f7415c = C1103pt.v(z8.A().c());
                            bt3.f7416d = c0758hy.f12417f;
                            return bt3.g();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (TA unused3) {
                        throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
            case 12:
                if (c0758hy.f12413a.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    try {
                        AbstractC1296uA abstractC1296uA4 = c0758hy.f12415c;
                        CA ca4 = CA.f7448a;
                        C0772iB c0772iB4 = C0772iB.f12463c;
                        C1109pz z9 = C1109pz.z(abstractC1296uA4, CA.f7449b);
                        if (z9.x() == 0) {
                            return Tw.d0(AbstractC1151qx.a(c0758hy.e), C1103pt.v(z9.A().c()), c0758hy.f12417f);
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (TA unused4) {
                        throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
            case 16:
                if (c0758hy.f12413a.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    try {
                        AbstractC1296uA abstractC1296uA5 = c0758hy.f12415c;
                        CA ca5 = CA.f7448a;
                        C0772iB c0772iB5 = C0772iB.f12463c;
                        Yz z10 = Yz.z(abstractC1296uA5, CA.f7449b);
                        if (z10.x() == 0) {
                            return C0713gx.d0(AbstractC1502yx.a(c0758hy.e), C1103pt.v(z10.A().c()), c0758hy.f12417f);
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (TA unused5) {
                        throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
            default:
                if (c0758hy.f12413a.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    try {
                        AbstractC1296uA abstractC1296uA6 = c0758hy.f12415c;
                        CA ca6 = CA.f7448a;
                        C0772iB c0772iB6 = C0772iB.f12463c;
                        Ky z11 = Ky.z(abstractC1296uA6, CA.f7449b);
                        if (z11.x() == 0) {
                            Bt bt4 = new Bt();
                            bt4.a(z11.B().h());
                            bt4.d(z11.A().x());
                            bt4.f7416d = Ey.a(c0758hy.e);
                            C1239sy i6 = bt4.i();
                            Bt bt5 = new Bt(6);
                            bt5.f7414b = i6;
                            bt5.f7415c = C1103pt.v(z11.B().c());
                            bt5.f7416d = c0758hy.f12417f;
                            return bt5.h();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (TA | IllegalArgumentException unused6) {
                        throw new GeneralSecurityException("Parsing AesCmacKey failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
        }
    }

    @Override // com.google.android.gms.internal.ads.Yx
    public C0800iy d(AbstractC1193rw abstractC1193rw) {
        switch (this.f13052k) {
            case 1:
                Ow ow = (Ow) abstractC1193rw;
                Az x2 = Bz.x();
                x2.h("type.googleapis.com/google.crypto.tink.AesGcmKey");
                C0801iz z5 = C0845jz.z();
                int i6 = ow.f9675a;
                z5.e();
                ((C0845jz) z5.f8546l).zzc = i6;
                x2.i(((C0845jz) z5.b()).b());
                x2.f(AbstractC1019nx.b(ow.f9676b));
                return C0800iy.a((Bz) x2.b());
            case 5:
                Sw sw = (Sw) abstractC1193rw;
                Az x5 = Bz.x();
                x5.h("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
                C0977mz z6 = C1021nz.z();
                int i7 = sw.f10254a;
                z6.e();
                ((C1021nz) z6.f8546l).zzc = i7;
                x5.i(((C1021nz) z6.b()).b());
                x5.f(AbstractC1063ox.b(sw.f10255b));
                return C0800iy.a((Bz) x5.b());
            case 9:
                Az x6 = Bz.x();
                x6.h("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
                x6.i(C1153qz.x().b());
                x6.f(AbstractC1151qx.b(((Vw) abstractC1193rw).f10745a));
                return C0800iy.a((Bz) x6.b());
            case 13:
                Az x7 = Bz.x();
                x7.h("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
                x7.i(Zz.y().b());
                x7.f(AbstractC1502yx.b(((C0799ix) abstractC1193rw).f12558a));
                return C0800iy.a((Bz) x7.b());
            case 23:
                C1239sy c1239sy = (C1239sy) abstractC1193rw;
                Az x8 = Bz.x();
                x8.h("type.googleapis.com/google.crypto.tink.AesCmacKey");
                Ly y5 = My.y();
                Ny y6 = Oy.y();
                int i8 = c1239sy.f14178b;
                y6.e();
                ((Oy) y6.f8546l).zzc = i8;
                Oy oy = (Oy) y6.b();
                y5.e();
                My.C((My) y5.f8546l, oy);
                y5.e();
                ((My) y5.f8546l).zzd = c1239sy.f14177a;
                x8.i(((My) y5.b()).b());
                x8.f(Ey.b(c1239sy.f14179c));
                return C0800iy.a((Bz) x8.b());
            default:
                C1547zy c1547zy = (C1547zy) abstractC1193rw;
                Az x9 = Bz.x();
                x9.h("type.googleapis.com/google.crypto.tink.HmacKey");
                C1328uz z7 = C1372vz.z();
                C1416wz z8 = C1460xz.z();
                int i9 = c1547zy.f16010b;
                z8.e();
                ((C1460xz) z8.f8546l).zzd = i9;
                EnumC1196rz enumC1196rz = (EnumC1196rz) Hy.f8678b.a(c1547zy.f16012d);
                z8.e();
                ((C1460xz) z8.f8546l).zzc = enumC1196rz.a();
                C1460xz c1460xz = (C1460xz) z8.b();
                z7.e();
                C1372vz.D((C1372vz) z7.f8546l, c1460xz);
                z7.e();
                ((C1372vz) z7.f8546l).zze = c1547zy.f16009a;
                x9.i(((C1372vz) z7.b()).b());
                x9.f((Uz) Hy.f8677a.a(c1547zy.f16011c));
                return C0800iy.a((Bz) x9.b());
        }
    }

    @Override // com.google.android.gms.internal.ads.Wx
    public AbstractC1193rw e(C0800iy c0800iy) {
        switch (this.f13052k) {
            case 2:
                Bz bz = c0800iy.f12560b;
                if (bz.C().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    try {
                        AbstractC1296uA B5 = bz.B();
                        CA ca = CA.f7448a;
                        C0772iB c0772iB = C0772iB.f12463c;
                        C0845jz A5 = C0845jz.A(B5, CA.f7449b);
                        if (A5.y() == 0) {
                            C0431ad c0431ad = new C0431ad(10);
                            c0431ad.d(A5.x());
                            c0431ad.c();
                            c0431ad.e();
                            c0431ad.f11335o = AbstractC1019nx.a(bz.A());
                            return c0431ad.h();
                        }
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    } catch (TA e) {
                        throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(bz.C())));
            case 6:
                Bz bz2 = c0800iy.f12560b;
                if (bz2.C().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    try {
                        AbstractC1296uA B6 = bz2.B();
                        CA ca2 = CA.f7448a;
                        C0772iB c0772iB2 = C0772iB.f12463c;
                        C1021nz A6 = C1021nz.A(B6, CA.f7449b);
                        if (A6.y() == 0) {
                            int x2 = A6.x();
                            if (x2 != 16 && x2 != 32) {
                                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(x2)));
                            }
                            return new Sw(x2, AbstractC1063ox.a(bz2.A()));
                        }
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    } catch (TA e4) {
                        throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e4);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(bz2.C())));
            case 10:
                Bz bz3 = c0800iy.f12560b;
                if (bz3.C().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    try {
                        AbstractC1296uA B7 = bz3.B();
                        CA ca3 = CA.f7448a;
                        C0772iB c0772iB3 = C0772iB.f12463c;
                        C1153qz.y(B7, CA.f7449b);
                        return new Vw(AbstractC1151qx.a(bz3.A()));
                    } catch (TA e6) {
                        throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e6);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(bz3.C())));
            case 14:
                Bz bz4 = c0800iy.f12560b;
                if (bz4.C().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    try {
                        AbstractC1296uA B8 = bz4.B();
                        CA ca4 = CA.f7448a;
                        C0772iB c0772iB4 = C0772iB.f12463c;
                        if (Zz.z(B8, CA.f7449b).x() == 0) {
                            return new C0799ix(AbstractC1502yx.a(bz4.A()));
                        }
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    } catch (TA e7) {
                        throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e7);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(bz4.C())));
            case 24:
                Bz bz5 = c0800iy.f12560b;
                if (bz5.C().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    try {
                        AbstractC1296uA B9 = bz5.B();
                        CA ca5 = CA.f7448a;
                        C0772iB c0772iB5 = C0772iB.f12463c;
                        My z5 = My.z(B9, CA.f7449b);
                        Bt bt = new Bt();
                        bt.a(z5.x());
                        bt.d(z5.A().x());
                        bt.f7416d = Ey.a(bz5.A());
                        return bt.i();
                    } catch (TA e8) {
                        throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e8);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ".concat(String.valueOf(bz5.C())));
            default:
                Bz bz6 = c0800iy.f12560b;
                if (bz6.C().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    try {
                        AbstractC1296uA B10 = bz6.B();
                        CA ca6 = CA.f7448a;
                        C0772iB c0772iB6 = C0772iB.f12463c;
                        C1372vz B11 = C1372vz.B(B10, CA.f7449b);
                        if (B11.y() == 0) {
                            C2030b c2030b = new C2030b(10);
                            c2030b.s(B11.x());
                            c2030b.t(B11.C().x());
                            c2030b.f23489m = (C1459xy) Hy.f8678b.b(B11.C().y());
                            c2030b.f23490n = (C1503yy) Hy.f8677a.b(bz6.A());
                            return c2030b.v();
                        }
                        throw new GeneralSecurityException(Up.j(B11.y(), "Parsing HmacParameters failed: unknown Version "));
                    } catch (TA e9) {
                        throw new GeneralSecurityException("Parsing HmacParameters failed: ", e9);
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(bz6.C())));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0452ay
    public Object a(At at) {
        switch (this.f13052k) {
            case 18:
                if (((C1152qy) at).f13911c.f14177a == 32) {
                    Object obj = new Object();
                    if (At.j(1)) {
                        return obj;
                    }
                    throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
                }
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            case 19:
                C1152qy c1152qy = (C1152qy) at;
                if (c1152qy.f13911c.f14177a == 32) {
                    return new C0813jA(c1152qy);
                }
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            case 20:
                Object obj2 = new Object();
                if (At.j(2)) {
                    return obj2;
                }
                throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            case C0898l7.zzm /* 21 */:
                return new C0813jA((C1327uy) at);
            default:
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
                int ordinal = c0758hy.e.ordinal();
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            Ux.f10484a.b();
                        } else if (ordinal != 4) {
                            throw new GeneralSecurityException("unknown output prefix type");
                        }
                    }
                    Ux.a(c0758hy.f12417f.intValue()).b();
                } else {
                    Ux.b(c0758hy.f12417f.intValue()).b();
                }
                return new Object();
        }
    }
}
