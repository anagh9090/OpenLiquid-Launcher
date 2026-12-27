package com.luutinhit.launcher6;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes.dex */
public final class x3 implements TimeInterpolator {

    /* renamed from: a, reason: collision with root package name */
    public final C1580h1 f19623a;

    /* renamed from: b, reason: collision with root package name */
    public final DecelerateInterpolator f19624b;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.h1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, com.luutinhit.launcher6.w3] */
    public x3() {
        ?? obj = new Object();
        obj.f18305a = new Object();
        this.f19623a = obj;
        this.f19624b = new DecelerateInterpolator(3.0f);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        return this.f19624b.getInterpolation(this.f19623a.getInterpolation(f6));
    }
}
