package com.google.android.material.datepicker;

import android.graphics.Canvas;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import r0.AbstractC2055J;

/* loaded from: classes.dex */
public final class g extends AbstractC2055J {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l f16183k;

    public g(l lVar) {
        this.f16183k = lVar;
        y.c(null);
        y.c(null);
    }

    @Override // r0.AbstractC2055J
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        if ((recyclerView.getAdapter() instanceof A) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            this.f16183k.getClass();
            throw null;
        }
    }
}
