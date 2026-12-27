package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.gx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0713gx extends AbstractC1501yw {

    /* renamed from: c, reason: collision with root package name */
    public final C0799ix f12311c;

    /* renamed from: d, reason: collision with root package name */
    public final C1103pt f12312d;
    public final C0857kA e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f12313f;

    public C0713gx(C0799ix c0799ix, C1103pt c1103pt, C0857kA c0857kA, Integer num) {
        this.f12311c = c0799ix;
        this.f12312d = c1103pt;
        this.e = c0857kA;
        this.f12313f = num;
    }

    public static C0713gx d0(C0974mw c0974mw, C1103pt c1103pt, Integer num) {
        C0857kA b2;
        C0974mw c0974mw2 = C0974mw.f13186G;
        String str = c0974mw.f13202l;
        if (c0974mw != c0974mw2 && num == null) {
            throw new GeneralSecurityException(AbstractC1854a.o("For given Variant ", str, " the value of idRequirement must be non-null"));
        }
        if (c0974mw == c0974mw2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        C0857kA c0857kA = (C0857kA) c1103pt.f13715l;
        if (c0857kA.f12761a.length == 32) {
            C0799ix c0799ix = new C0799ix(c0974mw);
            if (c0974mw == c0974mw2) {
                b2 = Ux.f10484a;
            } else if (c0974mw == C0974mw.f13185F) {
                b2 = Ux.a(num.intValue());
            } else if (c0974mw == C0974mw.f13184E) {
                b2 = Ux.b(num.intValue());
            } else {
                throw new IllegalStateException("Unknown Variant: ".concat(str));
            }
            return new C0713gx(c0799ix, c1103pt, b2, num);
        }
        throw new GeneralSecurityException(Up.j(c0857kA.f12761a.length, "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
    }
}
