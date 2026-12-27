package com.google.android.material.behavior;

import B.c;
import O.S;
import V.e;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.luutinhit.launcherios.activity.u;
import java.util.WeakHashMap;
import w2.C2178a;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends c {

    /* renamed from: a, reason: collision with root package name */
    public e f16051a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16052b;

    /* renamed from: c, reason: collision with root package name */
    public int f16053c = 2;

    /* renamed from: d, reason: collision with root package name */
    public float f16054d = 0.0f;
    public float e = 0.5f;

    /* renamed from: f, reason: collision with root package name */
    public final C2178a f16055f = new C2178a(this);

    @Override // B.c
    public boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z5 = this.f16052b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.f16052b = false;
            }
        } else {
            z5 = coordinatorLayout.h(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f16052b = z5;
        }
        if (!z5) {
            return false;
        }
        if (this.f16051a == null) {
            this.f16051a = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f16055f);
        }
        return this.f16051a.r(motionEvent);
    }

    @Override // B.c
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i6) {
        WeakHashMap weakHashMap = S.f2213a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            S.m(1048576, view);
            S.h(0, view);
            if (s(view)) {
                S.n(view, P.e.f2374l, new u(17, this));
            }
        }
        return false;
    }

    @Override // B.c
    public final boolean r(View view, MotionEvent motionEvent) {
        e eVar = this.f16051a;
        if (eVar != null) {
            eVar.k(motionEvent);
            return true;
        }
        return false;
    }

    public boolean s(View view) {
        return true;
    }
}
