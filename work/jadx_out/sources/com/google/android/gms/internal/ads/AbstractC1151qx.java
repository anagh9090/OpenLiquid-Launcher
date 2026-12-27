package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* renamed from: com.google.android.gms.internal.ads.qx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1151qx {

    /* renamed from: a, reason: collision with root package name */
    public static final Xx f13907a;

    /* renamed from: b, reason: collision with root package name */
    public static final Vx f13908b;

    /* renamed from: c, reason: collision with root package name */
    public static final Fx f13909c;

    /* renamed from: d, reason: collision with root package name */
    public static final Cx f13910d;

    static {
        C0857kA b2 = AbstractC1108py.b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        f13907a = new Xx(Vw.class, new C0931lx(9));
        f13908b = new Vx(b2, new C0931lx(10));
        f13909c = new Fx(Tw.class, new C0931lx(11));
        f13910d = new Cx(b2, new C0931lx(12));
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
                    return C0974mw.f13198x;
                }
            }
            return C0974mw.f13197w;
        }
        return C0974mw.f13196v;
    }

    public static Uz b(C0974mw c0974mw) {
        if (C0974mw.f13196v.equals(c0974mw)) {
            return Uz.TINK;
        }
        if (C0974mw.f13197w.equals(c0974mw)) {
            return Uz.CRUNCHY;
        }
        if (C0974mw.f13198x.equals(c0974mw)) {
            return Uz.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(c0974mw.f13202l));
    }
}
