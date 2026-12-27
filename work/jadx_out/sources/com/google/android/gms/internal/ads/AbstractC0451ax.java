package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* renamed from: com.google.android.gms.internal.ads.ax, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0451ax {

    /* renamed from: a, reason: collision with root package name */
    public static final Xx f11372a;

    /* renamed from: b, reason: collision with root package name */
    public static final Vx f11373b;

    /* renamed from: c, reason: collision with root package name */
    public static final Fx f11374c;

    /* renamed from: d, reason: collision with root package name */
    public static final Cx f11375d;

    static {
        C0857kA b2 = AbstractC1108py.b("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        f11372a = new Xx(Zw.class, new C1189rs(14));
        f11373b = new Vx(b2, new C1189rs(15));
        f11374c = new Fx(Yw.class, new C1189rs(16));
        f11375d = new Cx(b2, new C1189rs(17));
    }

    public static Gw a(Uz uz) {
        int ordinal = uz.ordinal();
        if (ordinal != 1) {
            if (ordinal == 3) {
                return Gw.f8495y;
            }
            throw new GeneralSecurityException(Up.j(uz.a(), "Unable to parse OutputPrefixType: "));
        }
        return Gw.f8494x;
    }

    public static Uz b(Gw gw) {
        if (Gw.f8494x.equals(gw)) {
            return Uz.TINK;
        }
        if (Gw.f8495y.equals(gw)) {
            return Uz.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(gw.f8498l));
    }
}
