package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public abstract class Ey {

    /* renamed from: a, reason: collision with root package name */
    public static final Xx f7942a;

    /* renamed from: b, reason: collision with root package name */
    public static final Vx f7943b;

    /* renamed from: c, reason: collision with root package name */
    public static final Fx f7944c;

    /* renamed from: d, reason: collision with root package name */
    public static final Cx f7945d;

    static {
        C0857kA b2 = AbstractC1108py.b("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f7942a = new Xx(C1239sy.class, new C0931lx(23));
        f7943b = new Vx(b2, new C0931lx(24));
        f7944c = new Fx(C1152qy.class, new C0931lx(25));
        f7945d = new Cx(b2, new C0931lx(26));
    }

    public static Gw a(Uz uz) {
        int ordinal = uz.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal == 4) {
                        return Gw.f8480C;
                    }
                    throw new GeneralSecurityException(Up.j(uz.a(), "Unable to parse OutputPrefixType: "));
                }
                return Gw.f8482E;
            }
            return Gw.f8481D;
        }
        return Gw.f8479B;
    }

    public static Uz b(Gw gw) {
        if (Gw.f8479B.equals(gw)) {
            return Uz.TINK;
        }
        if (Gw.f8480C.equals(gw)) {
            return Uz.CRUNCHY;
        }
        if (Gw.f8482E.equals(gw)) {
            return Uz.RAW;
        }
        if (Gw.f8481D.equals(gw)) {
            return Uz.LEGACY;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(gw)));
    }
}
