package com.luutinhit.launcher6;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class K2 implements LayoutTransition.TransitionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O2 f17098a;

    public K2(O2 o22) {
        this.f17098a = o22;
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i6) {
        if (!layoutTransition.isRunning()) {
            layoutTransition.removeTransitionListener(this);
            O2 o22 = this.f17098a;
            int childCount = o22.getChildCount();
            int i7 = 0;
            if (childCount > 0) {
                if (!o22.f17257t0) {
                    i7 = childCount - 1;
                }
                o22.f17260w = o22.O(i7);
                return;
            }
            o22.f17260w = 0;
        }
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i6) {
    }
}
