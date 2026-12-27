package com.google.android.material.snackbar;

import I0.j;
import P2.e;
import Q2.b;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {
    public final e g;

    public BaseTransientBottomBar$Behavior() {
        e eVar = new e(10);
        this.f16054d = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.e = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.f16053c = 0;
        this.g = eVar;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, B.c
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.g.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (j.f1534m == null) {
                    j.f1534m = new j(14);
                }
                synchronized (j.f1534m.f1536l) {
                }
            }
        } else if (coordinatorLayout.h(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (j.f1534m == null) {
                j.f1534m = new j(14);
            }
            j.f1534m.k();
        }
        return super.f(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean s(View view) {
        this.g.getClass();
        return view instanceof b;
    }
}
