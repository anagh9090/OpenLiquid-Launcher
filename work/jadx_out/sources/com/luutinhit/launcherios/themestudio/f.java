package com.luutinhit.launcherios.themestudio;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import r0.AbstractC2055J;

/* loaded from: classes.dex */
public final class f extends AbstractC2055J {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20474k;

    public f(int i6) {
        this.f20474k = i6;
    }

    @Override // r0.AbstractC2055J
    public final void f(Rect rect, View view, RecyclerView recyclerView) {
        int i6;
        recyclerView.getClass();
        int Q5 = RecyclerView.Q(view) % 2;
        int i7 = 0;
        int i8 = this.f20474k;
        if (Q5 == 0) {
            i6 = 0;
        } else {
            i6 = i8 / 2;
        }
        rect.left = i6;
        if (Q5 == 0) {
            i7 = i8 / 2;
        }
        rect.right = i7;
        rect.bottom = i8;
    }
}
