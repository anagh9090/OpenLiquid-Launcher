package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* renamed from: com.google.android.gms.internal.ads.kx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0887kx {

    /* renamed from: a, reason: collision with root package name */
    public static final Xx f12859a;

    /* renamed from: b, reason: collision with root package name */
    public static final Vx f12860b;

    /* renamed from: c, reason: collision with root package name */
    public static final Fx f12861c;

    /* renamed from: d, reason: collision with root package name */
    public static final Cx f12862d;

    static {
        C0857kA b2 = AbstractC1108py.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        f12859a = new Xx(Hw.class, new C1189rs(23));
        f12860b = new Vx(b2, new C1189rs(24));
        f12861c = new Fx(Cw.class, new C1189rs(25));
        f12862d = new Cx(b2, new C1189rs(26));
    }

    public static Gw a(EnumC1196rz enumC1196rz) {
        int ordinal = enumC1196rz.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal == 5) {
                            return Gw.f8484n;
                        }
                        throw new GeneralSecurityException(Up.j(enumC1196rz.a(), "Unable to parse HashType: "));
                    }
                    return Gw.f8487q;
                }
                return Gw.f8485o;
            }
            return Gw.f8486p;
        }
        return Gw.f8483m;
    }

    public static C0974mw b(Uz uz) {
        int ordinal = uz.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        throw new GeneralSecurityException(Up.j(uz.a(), "Unable to parse OutputPrefixType: "));
                    }
                } else {
                    return C0974mw.f13192r;
                }
            }
            return C0974mw.f13191q;
        }
        return C0974mw.f13190p;
    }

    public static C1460xz c(Hw hw) {
        EnumC1196rz enumC1196rz;
        C1416wz z5 = C1460xz.z();
        int i6 = hw.f8672d;
        z5.e();
        ((C1460xz) z5.f8546l).zzd = i6;
        Gw gw = Gw.f8483m;
        Gw gw2 = hw.f8673f;
        if (gw.equals(gw2)) {
            enumC1196rz = EnumC1196rz.SHA1;
        } else if (Gw.f8484n.equals(gw2)) {
            enumC1196rz = EnumC1196rz.SHA224;
        } else if (Gw.f8485o.equals(gw2)) {
            enumC1196rz = EnumC1196rz.SHA256;
        } else if (Gw.f8486p.equals(gw2)) {
            enumC1196rz = EnumC1196rz.SHA384;
        } else if (Gw.f8487q.equals(gw2)) {
            enumC1196rz = EnumC1196rz.SHA512;
        } else {
            throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(gw2)));
        }
        z5.e();
        ((C1460xz) z5.f8546l).zzc = enumC1196rz.a();
        return (C1460xz) z5.b();
    }

    public static Uz d(C0974mw c0974mw) {
        if (C0974mw.f13190p.equals(c0974mw)) {
            return Uz.TINK;
        }
        if (C0974mw.f13191q.equals(c0974mw)) {
            return Uz.CRUNCHY;
        }
        if (C0974mw.f13192r.equals(c0974mw)) {
            return Uz.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(c0974mw)));
    }
}
