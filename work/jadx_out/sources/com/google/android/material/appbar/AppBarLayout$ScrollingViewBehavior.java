package com.google.android.material.appbar;

import B.c;
import B.f;
import O.S;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.ArrayList;
import s2.AbstractC2111a;
import u2.AbstractC2156a;

/* loaded from: classes.dex */
public class AppBarLayout$ScrollingViewBehavior extends AbstractC2156a {

    /* renamed from: b, reason: collision with root package name */
    public final int f16042b;

    public AppBarLayout$ScrollingViewBehavior() {
        new Rect();
        new Rect();
    }

    public static void t(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
        }
    }

    @Override // B.c
    public final boolean d(View view, View view2) {
        int i6;
        c cVar = ((f) view2.getLayoutParams()).f175a;
        if (cVar instanceof AppBarLayout$BaseBehavior) {
            int bottom = view2.getBottom() - view.getTop();
            ((AppBarLayout$BaseBehavior) cVar).getClass();
            int i7 = this.f16042b;
            if (i7 == 0 || (i6 = (int) (0.0f * i7)) < 0) {
                i7 = 0;
            } else if (i6 <= i7) {
                i7 = i6;
            }
            S.j(bottom - i7, view);
        }
        return false;
    }

    @Override // B.c
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8) {
        int i9 = view.getLayoutParams().height;
        if (i9 == -1 || i9 == -2) {
            t(coordinatorLayout.d(view));
            return false;
        }
        return false;
    }

    @Override // B.c
    public final void m(CoordinatorLayout coordinatorLayout, View view) {
        t(coordinatorLayout.d(view));
    }

    @Override // u2.AbstractC2156a
    public final void s(CoordinatorLayout coordinatorLayout, View view, int i6) {
        t(coordinatorLayout.d(view));
        coordinatorLayout.j(i6, view);
    }

    public AppBarLayout$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        new Rect();
        new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2111a.f23997A);
        this.f16042b = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
    }
}
