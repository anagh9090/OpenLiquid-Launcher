package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* renamed from: com.google.android.gms.internal.ads.mx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0975mx {

    /* renamed from: a, reason: collision with root package name */
    public static final Xx f13203a;

    /* renamed from: b, reason: collision with root package name */
    public static final Vx f13204b;

    /* renamed from: c, reason: collision with root package name */
    public static final Fx f13205c;

    /* renamed from: d, reason: collision with root package name */
    public static final Cx f13206d;

    static {
        C0857kA b2 = AbstractC1108py.b("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f13203a = new Xx(Lw.class, new C1189rs(27));
        f13204b = new Vx(b2, new C1189rs(28));
        f13205c = new Fx(Iw.class, new C1189rs(29));
        f13206d = new Cx(b2, new C0931lx(0));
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
                    return Gw.f8490t;
                }
            }
            return Gw.f8489s;
        }
        return Gw.f8488r;
    }

    public static Uz b(Gw gw) {
        if (Gw.f8488r.equals(gw)) {
            return Uz.TINK;
        }
        if (Gw.f8489s.equals(gw)) {
            return Uz.CRUNCHY;
        }
        if (Gw.f8490t.equals(gw)) {
            return Uz.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(gw)));
    }
}
