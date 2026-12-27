package com.luutinhit.launcher6.appslibrary;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.luutinhit.launcher6.f3;
import r0.AbstractC2055J;

/* loaded from: classes.dex */
public final class t extends AbstractC2055J {

    /* renamed from: k, reason: collision with root package name */
    public Resources f17756k;

    /* renamed from: l, reason: collision with root package name */
    public int f17757l;

    @Override // r0.AbstractC2055J
    public final void f(Rect rect, View view, RecyclerView recyclerView) {
        recyclerView.getClass();
        int Q5 = RecyclerView.Q(view);
        int i6 = Q5 % 2;
        boolean z5 = f3.z(this.f17756k);
        int i7 = this.f17757l;
        if (z5) {
            rect.right = (i6 * i7) / 2;
            rect.left = i7 - (((i6 + 1) * i7) / 2);
        } else {
            rect.left = (i6 * i7) / 2;
            rect.right = i7 - (((i6 + 1) * i7) / 2);
        }
        if (Q5 >= 2) {
            rect.top = i7 / 2;
        }
    }
}
