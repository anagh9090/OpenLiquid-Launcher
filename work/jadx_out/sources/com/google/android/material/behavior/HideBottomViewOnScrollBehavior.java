package com.google.android.material.behavior;

import B.c;
import B0.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import t2.AbstractC2127a;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends c {

    /* renamed from: a, reason: collision with root package name */
    public int f16048a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f16049b = 2;

    /* renamed from: c, reason: collision with root package name */
    public ViewPropertyAnimator f16050c;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // B.c
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i6) {
        this.f16048a = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        return false;
    }

    @Override // B.c
    public final void l(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        if (i7 > 0) {
            if (this.f16049b != 1) {
                ViewPropertyAnimator viewPropertyAnimator = this.f16050c;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    view.clearAnimation();
                }
                this.f16049b = 1;
                this.f16050c = view.animate().translationY(this.f16048a).setInterpolator(AbstractC2127a.f24109c).setDuration(175L).setListener(new l(17, this));
                return;
            }
            return;
        }
        if (i7 < 0 && this.f16049b != 2) {
            ViewPropertyAnimator viewPropertyAnimator2 = this.f16050c;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
                view.clearAnimation();
            }
            this.f16049b = 2;
            this.f16050c = view.animate().translationY(0).setInterpolator(AbstractC2127a.f24110d).setDuration(225L).setListener(new l(17, this));
        }
    }

    @Override // B.c
    public boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i7) {
        return i6 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
