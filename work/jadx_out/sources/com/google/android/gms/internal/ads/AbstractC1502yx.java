package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* renamed from: com.google.android.gms.internal.ads.yx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1502yx {

    /* renamed from: a, reason: collision with root package name */
    public static final Xx f15675a;

    /* renamed from: b, reason: collision with root package name */
    public static final Vx f15676b;

    /* renamed from: c, reason: collision with root package name */
    public static final Fx f15677c;

    /* renamed from: d, reason: collision with root package name */
    public static final Cx f15678d;

    static {
        C0857kA b2 = AbstractC1108py.b("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        f15675a = new Xx(C0799ix.class, new C0931lx(13));
        f15676b = new Vx(b2, new C0931lx(14));
        f15677c = new Fx(C0713gx.class, new C0931lx(15));
        f15678d = new Cx(b2, new C0931lx(16));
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
                    return C0974mw.f13186G;
                }
            }
            return C0974mw.f13185F;
        }
        return C0974mw.f13184E;
    }

    public static Uz b(C0974mw c0974mw) {
        if (C0974mw.f13184E.equals(c0974mw)) {
            return Uz.TINK;
        }
        if (C0974mw.f13185F.equals(c0974mw)) {
            return Uz.CRUNCHY;
        }
        if (C0974mw.f13186G.equals(c0974mw)) {
            return Uz.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(c0974mw.f13202l));
    }
}
