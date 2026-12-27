package com.luutinhit.launcher6.util;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.w;

/* loaded from: classes.dex */
public class SpeedLinearLayoutManager extends LinearLayoutManager {
    public SpeedLinearLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final void A0(RecyclerView recyclerView, int i6) {
        w wVar = new w(recyclerView.getContext(), 1);
        wVar.f23866a = i6;
        B0(wVar);
    }
}
