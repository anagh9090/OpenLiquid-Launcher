package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class Yw extends AbstractC1501yw {

    /* renamed from: c, reason: collision with root package name */
    public final Zw f11100c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f11101d;

    public Yw(Zw zw, C0857kA c0857kA, Integer num) {
        this.f11100c = zw;
        this.f11101d = num;
    }

    public static Yw d0(Zw zw, Integer num) {
        C0857kA a6;
        Gw gw = zw.f11273b;
        if (gw == Gw.f8494x) {
            if (num != null) {
                a6 = C0857kA.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
            } else {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
        } else if (gw == Gw.f8495y) {
            if (num == null) {
                a6 = C0857kA.a(new byte[0]);
            } else {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
        } else {
            throw new GeneralSecurityException("Unknown Variant: ".concat(gw.f8498l));
        }
        return new Yw(zw, a6, num);
    }
}
