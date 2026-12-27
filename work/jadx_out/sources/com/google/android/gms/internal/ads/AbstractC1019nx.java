package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* renamed from: com.google.android.gms.internal.ads.nx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1019nx {

    /* renamed from: a, reason: collision with root package name */
    public static final Xx f13316a;

    /* renamed from: b, reason: collision with root package name */
    public static final Vx f13317b;

    /* renamed from: c, reason: collision with root package name */
    public static final Fx f13318c;

    /* renamed from: d, reason: collision with root package name */
    public static final Cx f13319d;

    static {
        C0857kA b2 = AbstractC1108py.b("type.googleapis.com/google.crypto.tink.AesGcmKey");
        f13316a = new Xx(Ow.class, new C0931lx(1));
        f13317b = new Vx(b2, new C0931lx(2));
        f13318c = new Fx(Mw.class, new C0931lx(3));
        f13319d = new Cx(b2, new C0931lx(4));
    }

    public static C0974mw a(Uz uz) {
        int ordinal = uz.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        throw new GeneralSecurityException(Up.j(uz.a(), "Unable to parse OutputPrefixType: "));
                    }
                } else {
                    return C0974mw.f13195u;
                }
            }
            return C0974mw.f13194t;
        }
        return C0974mw.f13193s;
    }

    public static Uz b(C0974mw c0974mw) {
        if (C0974mw.f13193s.equals(c0974mw)) {
            return Uz.TINK;
        }
        if (C0974mw.f13194t.equals(c0974mw)) {
            return Uz.CRUNCHY;
        }
        if (C0974mw.f13195u.equals(c0974mw)) {
            return Uz.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(c0974mw)));
    }
}
