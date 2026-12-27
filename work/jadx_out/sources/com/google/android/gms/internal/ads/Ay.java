package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import q3.C2030b;

/* loaded from: classes.dex */
public abstract class Ay {
    static {
        int i6 = Wz.zza;
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() {
        Sx sx = Sx.f10256b;
        sx.d(Bw.e);
        sx.c(Bw.f7426f);
        sx.d(Bw.f7425d);
        int i6 = AbstractC1415wy.f15249f;
        if (At.j(i6)) {
            C0337Nf c0337Nf = Hy.f8677a;
            Tx tx = Tx.f10359b;
            tx.h(Hy.f8679c);
            tx.g(Hy.f8680d);
            tx.f(Hy.e);
            tx.e(Hy.f8681f);
            sx.c(AbstractC1415wy.f15245a);
            sx.c(AbstractC1415wy.f15246b);
            Rx rx = Rx.f10035b;
            HashMap hashMap = new HashMap();
            hashMap.put("HMAC_SHA256_128BITTAG", Dy.f7847a);
            C2030b c2030b = new C2030b(10);
            c2030b.s(32);
            c2030b.t(16);
            C1503yy c1503yy = C1503yy.e;
            c2030b.f23490n = c1503yy;
            C1459xy c1459xy = C1459xy.f15472d;
            c2030b.f23489m = c1459xy;
            hashMap.put("HMAC_SHA256_128BITTAG_RAW", c2030b.v());
            C2030b c2030b2 = new C2030b(10);
            c2030b2.s(32);
            c2030b2.t(32);
            C1503yy c1503yy2 = C1503yy.f15679b;
            c2030b2.f23490n = c1503yy2;
            c2030b2.f23489m = c1459xy;
            hashMap.put("HMAC_SHA256_256BITTAG", c2030b2.v());
            C2030b c2030b3 = new C2030b(10);
            c2030b3.s(32);
            c2030b3.t(32);
            c2030b3.f23490n = c1503yy;
            c2030b3.f23489m = c1459xy;
            hashMap.put("HMAC_SHA256_256BITTAG_RAW", c2030b3.v());
            C2030b c2030b4 = new C2030b(10);
            c2030b4.s(64);
            c2030b4.t(16);
            c2030b4.f23490n = c1503yy2;
            C1459xy c1459xy2 = C1459xy.f15473f;
            c2030b4.f23489m = c1459xy2;
            hashMap.put("HMAC_SHA512_128BITTAG", c2030b4.v());
            C2030b c2030b5 = new C2030b(10);
            c2030b5.s(64);
            c2030b5.t(16);
            c2030b5.f23490n = c1503yy;
            c2030b5.f23489m = c1459xy2;
            hashMap.put("HMAC_SHA512_128BITTAG_RAW", c2030b5.v());
            C2030b c2030b6 = new C2030b(10);
            c2030b6.s(64);
            c2030b6.t(32);
            c2030b6.f23490n = c1503yy2;
            c2030b6.f23489m = c1459xy2;
            hashMap.put("HMAC_SHA512_256BITTAG", c2030b6.v());
            C2030b c2030b7 = new C2030b(10);
            c2030b7.s(64);
            c2030b7.t(32);
            c2030b7.f23490n = c1503yy;
            c2030b7.f23489m = c1459xy2;
            hashMap.put("HMAC_SHA512_256BITTAG_RAW", c2030b7.v());
            hashMap.put("HMAC_SHA512_512BITTAG", Dy.f7848b);
            C2030b c2030b8 = new C2030b(10);
            c2030b8.s(64);
            c2030b8.t(64);
            c2030b8.f23490n = c1503yy;
            c2030b8.f23489m = c1459xy2;
            hashMap.put("HMAC_SHA512_512BITTAG_RAW", c2030b8.v());
            rx.c(Collections.unmodifiableMap(hashMap));
            Nx nx = Nx.f9528b;
            nx.b(AbstractC1415wy.e, C1547zy.class);
            Ox.f9677b.a(AbstractC1415wy.f15248d, C1547zy.class);
            Bx bx = Bx.f7429d;
            bx.b(AbstractC1415wy.f15247c, i6);
            if (Ax.a()) {
                return;
            }
            Ew ew = AbstractC1195ry.f14033a;
            if (At.j(1)) {
                tx.h(Ey.f7942a);
                tx.g(Ey.f7943b);
                tx.f(Ey.f7944c);
                tx.e(Ey.f7945d);
                nx.b(AbstractC1195ry.f14033a, C1239sy.class);
                sx.c(AbstractC1195ry.f14034b);
                sx.c(AbstractC1195ry.f14035c);
                HashMap hashMap2 = new HashMap();
                C1239sy c1239sy = Dy.f7849c;
                hashMap2.put("AES_CMAC", c1239sy);
                hashMap2.put("AES256_CMAC", c1239sy);
                Bt bt = new Bt();
                bt.a(32);
                bt.d(16);
                bt.f7416d = Gw.f8482E;
                hashMap2.put("AES256_CMAC_RAW", bt.i());
                rx.c(Collections.unmodifiableMap(hashMap2));
                bx.a(AbstractC1195ry.f14036d);
                return;
            }
            throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
        }
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
