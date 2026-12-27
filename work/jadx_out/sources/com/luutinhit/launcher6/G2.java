package com.luutinhit.launcher6;

import android.animation.TimeInterpolator;

/* loaded from: classes.dex */
public final class G2 implements TimeInterpolator {

    /* renamed from: a, reason: collision with root package name */
    public final float f16931a = 1.0f / ((0 * 1.0f) + (((float) (-Math.pow(100, -1.0f))) + 1.0f));

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        if (Float.compare(f6, 1.0f) == 0) {
            return 1.0f;
        }
        return ((0 * f6) + ((float) (-Math.pow(100, -f6))) + 1.0f) * this.f16931a;
    }
}
