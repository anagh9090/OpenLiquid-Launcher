package com.luutinhit.launcher6;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;

/* renamed from: com.luutinhit.launcher6.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1655u0 {
    NORMAL(0.0f, 0.0f, new DecelerateInterpolator()),
    PRESSED(0.0f, 0.39215687f, FastBitmapDrawable.f16775G),
    FAST_SCROLL_HIGHLIGHTED(0.0f, 0.0f, new DecelerateInterpolator()),
    FAST_SCROLL_UNHIGHLIGHTED(0.0f, 0.0f, new DecelerateInterpolator()),
    DISABLED(1.0f, 0.5f, new DecelerateInterpolator());


    /* renamed from: k, reason: collision with root package name */
    public final float f19164k;

    /* renamed from: l, reason: collision with root package name */
    public final float f19165l;

    /* renamed from: m, reason: collision with root package name */
    public final TimeInterpolator f19166m;

    EnumC1655u0(float f6, float f7, TimeInterpolator timeInterpolator) {
        this.f19164k = f6;
        this.f19165l = f7;
        this.f19166m = timeInterpolator;
    }
}
