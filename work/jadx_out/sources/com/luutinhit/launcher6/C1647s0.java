package com.luutinhit.launcher6;

import android.animation.TimeInterpolator;

/* renamed from: com.luutinhit.launcher6.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1647s0 implements TimeInterpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        C1647s0 c1647s0 = FastBitmapDrawable.f16775G;
        if (f6 < 0.05f) {
            return f6 / 0.05f;
        }
        if (f6 < 0.3f) {
            return 1.0f;
        }
        return (1.0f - f6) / 0.7f;
    }
}
