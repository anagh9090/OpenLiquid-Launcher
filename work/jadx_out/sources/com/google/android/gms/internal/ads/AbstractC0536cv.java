package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.cv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0536cv {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f11672a = 0;

    static {
        Math.log(2.0d);
    }

    public static boolean a(double d6) {
        boolean z5;
        boolean z6;
        long j6;
        if (Math.getExponent(d6) <= 1023) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            if (d6 != 0.0d) {
                if (Math.getExponent(d6) <= 1023) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Ct.Q("not a normal value", z6);
                int exponent = Math.getExponent(d6);
                long doubleToRawLongBits = Double.doubleToRawLongBits(d6) & 4503599627370495L;
                if (exponent == -1023) {
                    j6 = doubleToRawLongBits + doubleToRawLongBits;
                } else {
                    j6 = doubleToRawLongBits | 4503599627370496L;
                }
                if (52 - Long.numberOfTrailingZeros(j6) > Math.getExponent(d6)) {
                }
            }
            return true;
        }
        return false;
    }
}
