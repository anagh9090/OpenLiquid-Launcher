package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes.dex */
public final class s implements AdapterView.OnItemClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f16235k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ u f16236l;

    public s(u uVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f16236l = uVar;
        this.f16235k = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
        MaterialCalendarGridView materialCalendarGridView = this.f16235k;
        r a6 = materialCalendarGridView.a();
        if (i6 >= a6.f16232k.e() && i6 <= a6.b()) {
            if (materialCalendarGridView.a().getItem(i6).longValue() < ((l) this.f16236l.f16240o.f1536l).f16193e0.f16167m.f16176k) {
            } else {
                throw null;
            }
        }
    }
}
