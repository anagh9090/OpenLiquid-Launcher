package com.luutinhit.launcher6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class u3 extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ a3 f19179k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f19180l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f19181m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f19182n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ v3 f19183o;

    public u3(v3 v3Var, a3 a3Var, int i6, boolean z5, ViewGroup viewGroup) {
        this.f19183o = v3Var;
        this.f19179k = a3Var;
        this.f19180l = i6;
        this.f19181m = z5;
        this.f19182n = viewGroup;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup;
        v3 v3Var = this.f19183o;
        v3Var.f19346c = null;
        if (this.f19179k.f17579b) {
            for (int i6 = 0; i6 < this.f19180l; i6++) {
                CellLayout cellLayout = (CellLayout) v3Var.f19345b.getChildAt(i6);
                if (cellLayout != null) {
                    cellLayout.setBackgroundAlpha(0.0f);
                }
            }
        }
        if (this.f19181m && (viewGroup = this.f19182n) != null && viewGroup.getVisibility() == 0) {
            viewGroup.getChildAt(0).performAccessibilityAction(64, null);
        }
    }
}
