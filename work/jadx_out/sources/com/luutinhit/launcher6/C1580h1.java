package com.luutinhit.launcher6;

import android.animation.TimeInterpolator;

/* renamed from: com.luutinhit.launcher6.h1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1580h1 implements TimeInterpolator {

    /* renamed from: a, reason: collision with root package name */
    public w3 f18305a;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        return 1.0f - this.f18305a.getInterpolation(1.0f - f6);
    }
}
