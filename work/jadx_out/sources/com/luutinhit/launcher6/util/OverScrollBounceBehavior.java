package com.luutinhit.launcher6.util;

import B.c;
import O.S;
import O.X;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public class OverScrollBounceBehavior extends c {

    /* renamed from: a, reason: collision with root package name */
    public int f19248a;

    public OverScrollBounceBehavior() {
    }

    @Override // B.c
    public final void k(int i6, View view) {
        if (i6 != 0) {
            this.f19248a -= i6;
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                viewGroup.getChildAt(i7).setTranslationY(this.f19248a);
            }
        }
    }

    @Override // B.c
    public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i7) {
        this.f19248a = 0;
        return true;
    }

    @Override // B.c
    public final void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i6) {
        ViewGroup viewGroup = (ViewGroup) view2;
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            X a6 = S.a(viewGroup.getChildAt(i7));
            a6.e(0.0f);
            View view3 = (View) a6.f2227a.get();
            if (view3 != null) {
                view3.animate().start();
            }
        }
    }

    public OverScrollBounceBehavior(Context context, AttributeSet attributeSet) {
    }
}
