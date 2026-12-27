package com.luutinhit.launcher6.leftpage.adapter;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import r0.C2065U;
import r0.a0;

/* loaded from: classes.dex */
public class WrapStaggeredGridLayoutManager extends StaggeredGridLayoutManager {
    public WrapStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, r0.AbstractC2057L
    public final void d0(C2065U c2065u, a0 a0Var) {
        try {
            U0(c2065u, a0Var, true);
        } catch (Throwable unused) {
        }
    }
}
