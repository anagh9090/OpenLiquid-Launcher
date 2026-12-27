package com.google.android.material.datepicker;

import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.util.Locale;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class A extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final l f16161n;

    public A(l lVar) {
        this.f16161n = lVar;
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f16161n.f16193e0.f16169o;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        l lVar = this.f16161n;
        int i7 = lVar.f16193e0.f16165k.f16226m + i6;
        TextView textView = ((z) e0Var).f16245E;
        String string = textView.getContext().getString(R.string.mtrl_picker_navigate_to_year_description);
        textView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i7)));
        textView.setContentDescription(String.format(string, Integer.valueOf(i7)));
        g2.e eVar = lVar.f16195h0;
        if (y.b().get(1) == i7) {
            Object obj = eVar.f21498m;
        } else {
            Object obj2 = eVar.f21497l;
        }
        throw null;
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        return new z((TextView) Up.g(viewGroup, R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
