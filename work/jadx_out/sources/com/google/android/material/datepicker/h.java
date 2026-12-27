package com.google.android.material.datepicker;

import android.text.format.DateUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import r0.AbstractC2062Q;

/* loaded from: classes.dex */
public final class h extends AbstractC2062Q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f16184a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f16185b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f16186c;

    public h(l lVar, u uVar, MaterialButton materialButton) {
        this.f16186c = lVar;
        this.f16184a = uVar;
        this.f16185b = materialButton;
    }

    @Override // r0.AbstractC2062Q
    public final void a(RecyclerView recyclerView, int i6) {
        if (i6 == 0) {
            recyclerView.announceForAccessibility(this.f16185b.getText());
        }
    }

    @Override // r0.AbstractC2062Q
    public final void b(RecyclerView recyclerView, int i6, int i7) {
        int O02;
        l lVar = this.f16186c;
        if (i6 < 0) {
            O02 = ((LinearLayoutManager) lVar.f16197j0.getLayoutManager()).N0();
        } else {
            O02 = ((LinearLayoutManager) lVar.f16197j0.getLayoutManager()).O0();
        }
        b bVar = this.f16184a.f16239n;
        Calendar a6 = y.a(bVar.f16165k.f16224k);
        a6.add(2, O02);
        lVar.f0 = new q(a6);
        Calendar a7 = y.a(bVar.f16165k.f16224k);
        a7.add(2, O02);
        a7.set(5, 1);
        Calendar a8 = y.a(a7);
        a8.get(2);
        a8.get(1);
        a8.getMaximum(7);
        a8.getActualMaximum(5);
        a8.getTimeInMillis();
        this.f16185b.setText(DateUtils.formatDateTime(null, a8.getTimeInMillis(), 8228));
    }
}
