package com.google.android.material.datepicker;

import android.view.View;

/* loaded from: classes.dex */
public final class i implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l f16187k;

    public i(l lVar) {
        this.f16187k = lVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        l lVar = this.f16187k;
        int i6 = lVar.f16194g0;
        if (i6 == 2) {
            lVar.V(1);
        } else if (i6 == 1) {
            lVar.V(2);
        }
    }
}
