package com.luutinhit.launcher6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* loaded from: classes.dex */
public final class H extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16932k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f16933l = false;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ L f16934m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f16935n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ CellLayout f16936o;

    public /* synthetic */ H(CellLayout cellLayout, L l2, View view, int i6) {
        this.f16932k = i6;
        this.f16936o = cellLayout;
        this.f16934m = l2;
        this.f16935n = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f16932k) {
            case 0:
                this.f16933l = true;
                return;
            default:
                this.f16933l = true;
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f16932k) {
            case 0:
                boolean z5 = this.f16933l;
                L l2 = this.f16934m;
                if (!z5) {
                    l2.f17104h = true;
                    this.f16935n.requestLayout();
                }
                this.f16936o.f16632H.remove(l2);
                return;
            default:
                boolean z6 = this.f16933l;
                L l5 = this.f16934m;
                if (!z6) {
                    l5.f17104h = true;
                    this.f16935n.requestLayout();
                }
                this.f16936o.f16632H.remove(l5);
                return;
        }
    }
}
