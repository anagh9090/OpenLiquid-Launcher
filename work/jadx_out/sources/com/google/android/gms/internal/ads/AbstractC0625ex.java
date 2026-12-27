package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* renamed from: com.google.android.gms.internal.ads.ex, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0625ex {

    /* renamed from: a, reason: collision with root package name */
    public static final Xx f12071a;

    /* renamed from: b, reason: collision with root package name */
    public static final Vx f12072b;

    /* renamed from: c, reason: collision with root package name */
    public static final Fx f12073c;

    /* renamed from: d, reason: collision with root package name */
    public static final Cx f12074d;

    static {
        C0857kA b2 = AbstractC1108py.b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        f12071a = new Xx(C0581dx.class, new C1189rs(18));
        f12072b = new Vx(b2, new C1189rs(19));
        f12073c = new Fx(C0495bx.class, new C1189rs(20));
        f12074d = new Cx(b2, new C1189rs(21));
    }

    public static C0581dx a(Tz tz, Uz uz) {
        C0974mw c0974mw;
        Az x2 = Bz.x();
        x2.h(tz.x().C());
        x2.i(tz.x().B());
        x2.f(Uz.RAW);
        AbstractC1193rw e = At.e(((Bz) x2.b()).d());
        boolean z5 = e instanceof Ow;
        Object obj = C0974mw.f13183D;
        C0974mw c0974mw2 = C0974mw.f13182C;
        C0974mw c0974mw3 = C0974mw.f13181B;
        C0974mw c0974mw4 = C0974mw.f13200z;
        C0974mw c0974mw5 = C0974mw.f13180A;
        C0974mw c0974mw6 = C0974mw.f13199y;
        if (z5) {
            c0974mw = c0974mw6;
        } else if (e instanceof Vw) {
            c0974mw = c0974mw5;
        } else if (e instanceof C0799ix) {
            c0974mw = c0974mw4;
        } else if (e instanceof Hw) {
            c0974mw = c0974mw3;
        } else if (e instanceof Lw) {
            c0974mw = c0974mw2;
        } else if (e instanceof Sw) {
            c0974mw = obj;
        } else {
            throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(e.toString()));
        }
        int ordinal = uz.ordinal();
        Gw gw = Gw.f8478A;
        if (ordinal != 1) {
            if (ordinal != 3) {
                throw new GeneralSecurityException(Up.j(uz.a(), "Unable to parse OutputPrefixType: "));
            }
        } else {
            gw = Gw.f8496z;
        }
        String B5 = tz.B();
        AbstractC1545zw abstractC1545zw = (AbstractC1545zw) e;
        if (B5 != null) {
            if (abstractC1545zw != null) {
                if (!abstractC1545zw.a()) {
                    if ((c0974mw.equals(c0974mw6) && (abstractC1545zw instanceof Ow)) || ((c0974mw.equals(c0974mw5) && (abstractC1545zw instanceof Vw)) || ((c0974mw.equals(c0974mw4) && (abstractC1545zw instanceof C0799ix)) || ((c0974mw.equals(c0974mw3) && (abstractC1545zw instanceof Hw)) || ((c0974mw.equals(c0974mw2) && (abstractC1545zw instanceof Lw)) || (c0974mw.equals(obj) && (abstractC1545zw instanceof Sw))))))) {
                        return new C0581dx(gw, B5, c0974mw, abstractC1545zw);
                    }
                    throw new GeneralSecurityException("Cannot use parsing strategy " + c0974mw.f13202l + " when new keys are picked according to " + String.valueOf(abstractC1545zw) + ".");
                }
                throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
            }
            throw new GeneralSecurityException("dekParametersForNewKeys must be set");
        }
        throw new GeneralSecurityException("kekUri must be set");
    }

    public static Tz b(C0581dx c0581dx) {
        byte[] d6 = ((C0800iy) Tx.f10359b.d(c0581dx.f11926d)).f12560b.d();
        try {
            CA ca = CA.f7448a;
            C0772iB c0772iB = C0772iB.f12463c;
            Bz z5 = Bz.z(d6, CA.f7449b);
            Sz y5 = Tz.y();
            String str = c0581dx.f11924b;
            y5.e();
            Tz.C((Tz) y5.f8546l, str);
            y5.e();
            Tz.D((Tz) y5.f8546l, z5);
            return (Tz) y5.b();
        } catch (TA e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
        }
    }

    public static Uz c(Gw gw) {
        if (Gw.f8496z.equals(gw)) {
            return Uz.TINK;
        }
        if (Gw.f8478A.equals(gw)) {
            return Uz.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(gw)));
    }
}
