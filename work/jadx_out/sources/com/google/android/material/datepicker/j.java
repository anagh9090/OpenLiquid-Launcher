package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ u f16188k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ l f16189l;

    public j(l lVar, u uVar) {
        this.f16189l = lVar;
        this.f16188k = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        l lVar = this.f16189l;
        int N02 = ((LinearLayoutManager) lVar.f16197j0.getLayoutManager()).N0() + 1;
        if (N02 < lVar.f16197j0.getAdapter().c()) {
            Calendar a6 = y.a(this.f16188k.f16239n.f16165k.f16224k);
            a6.add(2, N02);
            lVar.U(new q(a6));
        }
    }
}
