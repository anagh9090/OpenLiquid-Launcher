package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.google.android.gms.internal.ads.xw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1457xw {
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
        sx.d(Bw.f7423b);
        sx.c(Bw.f7424c);
        Ay.a();
        int i6 = Fw.e;
        if (At.j(i6)) {
            Xx xx = AbstractC0887kx.f12859a;
            Tx tx = Tx.f10359b;
            tx.h(AbstractC0887kx.f12859a);
            tx.g(AbstractC0887kx.f12860b);
            tx.f(AbstractC0887kx.f12861c);
            tx.e(AbstractC0887kx.f12862d);
            sx.c(Fw.f8230a);
            Rx rx = Rx.f10035b;
            HashMap hashMap = new HashMap();
            hashMap.put("AES128_CTR_HMAC_SHA256", AbstractC0669fx.e);
            C0679g6 c0679g6 = new C0679g6(7);
            c0679g6.c(16);
            c0679g6.i(32);
            c0679g6.n(16);
            c0679g6.l(16);
            Gw gw = Gw.f8485o;
            c0679g6.f12242o = gw;
            C0974mw c0974mw = C0974mw.f13192r;
            c0679g6.f12243p = c0974mw;
            hashMap.put("AES128_CTR_HMAC_SHA256_RAW", c0679g6.r());
            hashMap.put("AES256_CTR_HMAC_SHA256", AbstractC0669fx.f12202f);
            C0679g6 c0679g62 = new C0679g6(7);
            c0679g62.c(32);
            c0679g62.i(32);
            c0679g62.n(32);
            c0679g62.l(16);
            c0679g62.f12242o = gw;
            c0679g62.f12243p = c0974mw;
            hashMap.put("AES256_CTR_HMAC_SHA256_RAW", c0679g62.r());
            rx.c(Collections.unmodifiableMap(hashMap));
            Ox ox = Ox.f9677b;
            ox.a(Fw.f8232c, Hw.class);
            Nx nx = Nx.f9528b;
            nx.b(Fw.f8233d, Hw.class);
            Bx bx = Bx.f7429d;
            bx.b(Fw.f8231b, i6);
            int i7 = Nw.e;
            if (At.j(i7)) {
                tx.h(AbstractC1019nx.f13316a);
                tx.g(AbstractC1019nx.f13317b);
                tx.f(AbstractC1019nx.f13318c);
                tx.e(AbstractC1019nx.f13319d);
                sx.c(Nw.f9524a);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("AES128_GCM", AbstractC0669fx.f12198a);
                C0431ad c0431ad = new C0431ad(10);
                c0431ad.c();
                c0431ad.d(16);
                c0431ad.e();
                C0974mw c0974mw2 = C0974mw.f13195u;
                c0431ad.f11335o = c0974mw2;
                hashMap2.put("AES128_GCM_RAW", c0431ad.h());
                hashMap2.put("AES256_GCM", AbstractC0669fx.f12199b);
                C0431ad c0431ad2 = new C0431ad(10);
                c0431ad2.c();
                c0431ad2.d(32);
                c0431ad2.e();
                c0431ad2.f11335o = c0974mw2;
                hashMap2.put("AES256_GCM_RAW", c0431ad2.h());
                rx.c(Collections.unmodifiableMap(hashMap2));
                ox.a(Nw.f9526c, Ow.class);
                nx.b(Nw.f9527d, Ow.class);
                bx.b(Nw.f9525b, i7);
                if (!Ax.a()) {
                    Zx zx = Jw.f8964a;
                    if (At.j(1)) {
                        tx.h(AbstractC0975mx.f13203a);
                        tx.g(AbstractC0975mx.f13204b);
                        tx.f(AbstractC0975mx.f13205c);
                        tx.e(AbstractC0975mx.f13206d);
                        sx.c(Jw.f8964a);
                        HashMap hashMap3 = new HashMap();
                        hashMap3.put("AES128_EAX", AbstractC0669fx.f12200c);
                        androidx.work.impl.constraints.trackers.h hVar = new androidx.work.impl.constraints.trackers.h(10);
                        hVar.s(16);
                        hVar.u(16);
                        hVar.x();
                        Gw gw2 = Gw.f8490t;
                        hVar.f6661n = gw2;
                        hashMap3.put("AES128_EAX_RAW", hVar.z());
                        hashMap3.put("AES256_EAX", AbstractC0669fx.f12201d);
                        androidx.work.impl.constraints.trackers.h hVar2 = new androidx.work.impl.constraints.trackers.h(10);
                        hVar2.s(16);
                        hVar2.u(32);
                        hVar2.x();
                        hVar2.f6661n = gw2;
                        hashMap3.put("AES256_EAX_RAW", hVar2.z());
                        rx.c(Collections.unmodifiableMap(hashMap3));
                        nx.b(Jw.f8966c, Lw.class);
                        bx.a(Jw.f8965b);
                        Zx zx2 = Qw.f9917a;
                        if (At.j(1)) {
                            tx.h(AbstractC1063ox.f13479a);
                            tx.g(AbstractC1063ox.f13480b);
                            tx.f(AbstractC1063ox.f13481c);
                            tx.e(AbstractC1063ox.f13482d);
                            try {
                                Cipher.getInstance("AES/GCM-SIV/NoPadding");
                                sx.c(Qw.f9917a);
                                HashMap hashMap4 = new HashMap();
                                Gw gw3 = Gw.f8493w;
                                Gw gw4 = Gw.f8491u;
                                hashMap4.put("AES128_GCM_SIV", new Sw(16, gw4));
                                hashMap4.put("AES128_GCM_SIV_RAW", new Sw(16, gw3));
                                hashMap4.put("AES256_GCM_SIV", new Sw(32, gw4));
                                hashMap4.put("AES256_GCM_SIV_RAW", new Sw(32, gw3));
                                rx.c(Collections.unmodifiableMap(hashMap4));
                                ox.a(Qw.f9919c, Sw.class);
                                nx.b(Qw.f9918b, Sw.class);
                                bx.a(Qw.f9920d);
                            } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
                            }
                            Zx zx3 = Uw.f10481a;
                            if (At.j(1)) {
                                Xx xx2 = AbstractC1151qx.f13907a;
                                Tx tx2 = Tx.f10359b;
                                tx2.h(AbstractC1151qx.f13907a);
                                tx2.g(AbstractC1151qx.f13908b);
                                tx2.f(AbstractC1151qx.f13909c);
                                tx2.e(AbstractC1151qx.f13910d);
                                Sx sx2 = Sx.f10256b;
                                sx2.c(Uw.f10481a);
                                Nx nx2 = Nx.f9528b;
                                nx2.b(Uw.f10482b, Vw.class);
                                Rx rx2 = Rx.f10035b;
                                HashMap hashMap5 = new HashMap();
                                hashMap5.put("CHACHA20_POLY1305", new Vw(C0974mw.f13196v));
                                hashMap5.put("CHACHA20_POLY1305_RAW", new Vw(C0974mw.f13198x));
                                rx2.c(Collections.unmodifiableMap(hashMap5));
                                Bx bx2 = Bx.f7429d;
                                bx2.a(Uw.f10483c);
                                Zx zx4 = Ww.f10877a;
                                if (At.j(1)) {
                                    tx2.h(AbstractC0451ax.f11372a);
                                    tx2.g(AbstractC0451ax.f11373b);
                                    tx2.f(AbstractC0451ax.f11374c);
                                    tx2.e(AbstractC0451ax.f11375d);
                                    sx2.c(Ww.f10877a);
                                    nx2.b(Ww.f10879c, Zw.class);
                                    bx2.a(Ww.f10878b);
                                    Hx hx = Xw.f10979a;
                                    if (At.j(1)) {
                                        tx2.h(AbstractC0625ex.f12071a);
                                        tx2.g(AbstractC0625ex.f12072b);
                                        tx2.f(AbstractC0625ex.f12073c);
                                        tx2.e(AbstractC0625ex.f12074d);
                                        nx2.b(Xw.f10980b, C0581dx.class);
                                        sx2.c(Xw.f10981c);
                                        bx2.a(Xw.f10979a);
                                        Zx zx5 = AbstractC0757hx.f12409a;
                                        if (At.j(1)) {
                                            tx2.h(AbstractC1502yx.f15675a);
                                            tx2.g(AbstractC1502yx.f15676b);
                                            tx2.f(AbstractC1502yx.f15677c);
                                            tx2.e(AbstractC1502yx.f15678d);
                                            sx2.c(AbstractC0757hx.f12409a);
                                            HashMap hashMap6 = new HashMap();
                                            hashMap6.put("XCHACHA20_POLY1305", new C0799ix(C0974mw.f13184E));
                                            hashMap6.put("XCHACHA20_POLY1305_RAW", new C0799ix(C0974mw.f13186G));
                                            rx2.c(Collections.unmodifiableMap(hashMap6));
                                            nx2.b(AbstractC0757hx.f12412d, C0799ix.class);
                                            Ox.f9677b.a(AbstractC0757hx.f12411c, C0799ix.class);
                                            bx2.a(AbstractC0757hx.f12410b);
                                            return;
                                        }
                                        throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
                                    }
                                    throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
                                }
                                throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
                            }
                            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
                        }
                        throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
                    }
                    throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
                }
                return;
            }
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
