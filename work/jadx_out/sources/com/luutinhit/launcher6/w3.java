package com.luutinhit.launcher6;

import android.animation.TimeInterpolator;

/* loaded from: classes.dex */
public final class w3 implements TimeInterpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        return (1.0f - (0.35f / (f6 + 0.35f))) / 0.7407408f;
    }
}
