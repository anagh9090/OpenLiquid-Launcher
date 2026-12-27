package com.luutinhit.launcherios.activity;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes.dex */
public final class y extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f20097a;

    public y(float f6) {
        this.f20097a = f6;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (width > 0 && height > 0) {
            outline.setRoundRect(0, 0, width, height, this.f20097a);
        }
    }
}
