package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import r0.a0;

/* loaded from: classes.dex */
public final class f extends LinearLayoutManager {

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ int f16181E;

    /* renamed from: F, reason: collision with root package name */
    public final /* synthetic */ l f16182F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar, int i6, int i7) {
        super(i6);
        this.f16182F = lVar;
        this.f16181E = i7;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final void A0(RecyclerView recyclerView, int i6) {
        w wVar = new w(recyclerView.getContext(), 0);
        wVar.f23866a = i6;
        B0(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void D0(a0 a0Var, int[] iArr) {
        int i6 = this.f16181E;
        l lVar = this.f16182F;
        if (i6 == 0) {
            iArr[0] = lVar.f16197j0.getWidth();
            iArr[1] = lVar.f16197j0.getWidth();
        } else {
            iArr[0] = lVar.f16197j0.getHeight();
            iArr[1] = lVar.f16197j0.getHeight();
        }
    }
}
