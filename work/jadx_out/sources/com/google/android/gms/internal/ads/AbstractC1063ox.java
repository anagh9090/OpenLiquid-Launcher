package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* renamed from: com.google.android.gms.internal.ads.ox, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1063ox {

    /* renamed from: a, reason: collision with root package name */
    public static final Xx f13479a;

    /* renamed from: b, reason: collision with root package name */
    public static final Vx f13480b;

    /* renamed from: c, reason: collision with root package name */
    public static final Fx f13481c;

    /* renamed from: d, reason: collision with root package name */
    public static final Cx f13482d;

    static {
        C0857kA b2 = AbstractC1108py.b("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        f13479a = new Xx(Sw.class, new C0931lx(5));
        f13480b = new Vx(b2, new C0931lx(6));
        f13481c = new Fx(Pw.class, new C0931lx(7));
        f13482d = new Cx(b2, new C0931lx(8));
    }

    public static Gw a(Uz uz) {
        int ordinal = uz.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        throw new GeneralSecurityException(Up.j(uz.a(), "Unable to parse OutputPrefixType: "));
                    }
                } else {
                    return Gw.f8493w;
                }
            }
            return Gw.f8492v;
        }
        return Gw.f8491u;
    }

    public static Uz b(Gw gw) {
        if (Gw.f8491u.equals(gw)) {
            return Uz.TINK;
        }
        if (Gw.f8492v.equals(gw)) {
            return Uz.CRUNCHY;
        }
        if (Gw.f8493w.equals(gw)) {
            return Uz.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(gw)));
    }
}
