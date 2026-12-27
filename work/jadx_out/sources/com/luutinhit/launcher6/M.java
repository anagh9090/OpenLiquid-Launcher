package com.luutinhit.launcher6;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public final View f17158a;

    /* renamed from: b, reason: collision with root package name */
    public final float f17159b;

    /* renamed from: c, reason: collision with root package name */
    public final float f17160c;

    /* renamed from: d, reason: collision with root package name */
    public float f17161d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f17162f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public final int f17163h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f17164i = false;

    /* renamed from: j, reason: collision with root package name */
    public Animator f17165j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CellLayout f17166k;

    public M(CellLayout cellLayout, View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.f17166k = cellLayout;
        cellLayout.E(i7, i8, i11, i12, cellLayout.f16662u);
        int[] iArr = cellLayout.f16662u;
        int i13 = iArr[0];
        int i14 = iArr[1];
        cellLayout.E(i9, i10, i11, i12, iArr);
        int i15 = iArr[0] - i13;
        int i16 = iArr[1] - i14;
        this.f17159b = 0.0f;
        this.f17160c = 0.0f;
        int i17 = i6 == 0 ? -1 : 1;
        if (i15 != i16 || i15 != 0) {
            float f6 = cellLayout.f16641Q;
            if (i16 == 0) {
                this.f17159b = Math.signum(i15) * (-i17) * f6;
            } else if (i15 == 0) {
                this.f17160c = Math.signum(i16) * (-i17) * f6;
            } else {
                float f7 = i16;
                double atan = Math.atan(f7 / r1);
                float f8 = -i17;
                double signum = Math.signum(i15) * f8;
                double d6 = f6;
                this.f17159b = (int) (Math.abs(Math.cos(atan) * d6) * signum);
                this.f17160c = (int) (Math.abs(Math.sin(atan) * d6) * Math.signum(f7) * f8);
            }
        }
        this.f17163h = i6;
        this.f17161d = view.getTranslationX();
        this.e = view.getTranslationY();
        int width = view.getWidth();
        float childrenScale = cellLayout.getChildrenScale();
        this.f17162f = width > 0 ? childrenScale - (4.0f / width) : childrenScale;
        this.g = view.getScaleX();
        this.f17158a = view;
    }

    public final void a() {
        Animator animator = this.f17165j;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = S1.f17335a;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(S1.f17336b);
        this.f17165j = animatorSet;
        CellLayout cellLayout = this.f17166k;
        float[] fArr = {cellLayout.getChildrenScale()};
        View view = this.f17158a;
        animatorSet.playTogether(S1.a(view, "scaleX", fArr), S1.a(view, "scaleY", cellLayout.getChildrenScale()), S1.a(view, "translationX", 0.0f), S1.a(view, "translationY", 0.0f));
        animatorSet.setDuration(150L);
        animatorSet.setInterpolator(new DecelerateInterpolator(1.5f));
        animatorSet.start();
    }
}
