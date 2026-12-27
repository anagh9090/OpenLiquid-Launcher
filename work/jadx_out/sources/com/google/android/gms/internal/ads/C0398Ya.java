package com.google.android.gms.internal.ads;

import java.util.Locale;

/* renamed from: com.google.android.gms.internal.ads.Ya, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0398Ya {

    /* renamed from: d, reason: collision with root package name */
    public static final C0398Ya f11039d = new C0398Ya(1.0f, 1.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f11040a;

    /* renamed from: b, reason: collision with root package name */
    public final float f11041b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11042c;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public C0398Ya(float f6, float f7) {
        boolean z5;
        if (f6 > 0.0f) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        K.M(f7 > 0.0f);
        this.f11040a = f6;
        this.f11041b = f7;
        this.f11042c = Math.round(f6 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0398Ya.class == obj.getClass()) {
            C0398Ya c0398Ya = (C0398Ya) obj;
            if (this.f11040a == c0398Ya.f11040a && this.f11041b == c0398Ya.f11041b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f11041b) + ((Float.floatToRawIntBits(this.f11040a) + 527) * 31);
    }

    public final String toString() {
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f11040a), Float.valueOf(this.f11041b));
    }
}
