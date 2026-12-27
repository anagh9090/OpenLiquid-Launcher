package com.luutinhit.wallpaper.livewallpaper;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes.dex */
public class MyViewPager extends ViewPager {

    /* renamed from: q0, reason: collision with root package name */
    public final ArgbEvaluator f20756q0;

    public MyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z5;
        this.f20756q0 = new ArgbEvaluator();
        com.bumptech.glide.manager.e eVar = new com.bumptech.glide.manager.e(5);
        if (this.f6537g0 != null) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.f6537g0 = eVar;
        setChildrenDrawingOrderEnabled(true);
        this.f6539i0 = 2;
        this.f6538h0 = 2;
        if (z5) {
            p();
        }
        setOverScrollMode(2);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void k(int i6, float f6, int i7) {
        if (i6 < 1) {
            getRootView().setBackgroundColor(((Integer) this.f20756q0.evaluate(f6, Integer.valueOf(Color.argb(153, 35, 35, 35)), Integer.valueOf(Color.argb(200, 0, 0, 0)))).intValue());
        } else {
            getRootView().setBackgroundColor(Color.argb(200, 0, 0, 0));
        }
        super.k(i6, f6, i7);
    }
}
