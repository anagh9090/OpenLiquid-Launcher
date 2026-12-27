package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class k implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ u f16190k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ l f16191l;

    public k(l lVar, u uVar) {
        this.f16191l = lVar;
        this.f16190k = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        l lVar = this.f16191l;
        int O02 = ((LinearLayoutManager) lVar.f16197j0.getLayoutManager()).O0() - 1;
        if (O02 >= 0) {
            Calendar a6 = y.a(this.f16190k.f16239n.f16165k.f16224k);
            a6.add(2, O02);
            lVar.U(new q(a6));
        }
    }
}
