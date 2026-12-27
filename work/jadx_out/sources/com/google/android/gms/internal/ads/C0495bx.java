package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* renamed from: com.google.android.gms.internal.ads.bx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0495bx extends AbstractC1501yw {

    /* renamed from: c, reason: collision with root package name */
    public final C0581dx f11531c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f11532d;

    public C0495bx(C0581dx c0581dx, C0857kA c0857kA, Integer num) {
        this.f11531c = c0581dx;
        this.f11532d = num;
    }

    public static C0495bx d0(C0581dx c0581dx, Integer num) {
        C0857kA b2;
        Gw gw = c0581dx.f11923a;
        if (gw == Gw.f8478A) {
            if (num == null) {
                b2 = Ux.f10484a;
            } else {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
        } else if (gw == Gw.f8496z) {
            if (num != null) {
                b2 = Ux.b(num.intValue());
            } else {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
        } else {
            throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(gw)));
        }
        return new C0495bx(c0581dx, b2, num);
    }
}
