package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.util.Calendar;
import r0.AbstractC2049D;
import r0.C2058M;
import r0.e0;

/* loaded from: classes.dex */
public final class u extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final b f16239n;

    /* renamed from: o, reason: collision with root package name */
    public final I0.j f16240o;

    /* renamed from: p, reason: collision with root package name */
    public final int f16241p;

    public u(ContextThemeWrapper contextThemeWrapper, b bVar, I0.j jVar) {
        int i6;
        q qVar = bVar.f16165k;
        q qVar2 = bVar.f16168n;
        if (qVar.compareTo(qVar2) <= 0) {
            if (qVar2.compareTo(bVar.f16166l) <= 0) {
                int dimensionPixelSize = contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * r.f16231n;
                if (o.X(contextThemeWrapper, android.R.attr.windowFullscreen)) {
                    i6 = contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height);
                } else {
                    i6 = 0;
                }
                this.f16241p = dimensionPixelSize + i6;
                this.f16239n = bVar;
                this.f16240o = jVar;
                r();
                return;
            }
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        throw new IllegalArgumentException("firstPage cannot be after currentPage");
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f16239n.f16170p;
    }

    @Override // r0.AbstractC2049D
    public final long d(int i6) {
        Calendar a6 = y.a(this.f16239n.f16165k.f16224k);
        a6.add(2, i6);
        a6.set(5, 1);
        Calendar a7 = y.a(a6);
        a7.get(2);
        a7.get(1);
        a7.getMaximum(7);
        a7.getActualMaximum(5);
        a7.getTimeInMillis();
        return a7.getTimeInMillis();
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        t tVar = (t) e0Var;
        b bVar = this.f16239n;
        Calendar a6 = y.a(bVar.f16165k.f16224k);
        a6.add(2, i6);
        q qVar = new q(a6);
        tVar.f16237E.setText(qVar.f());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) tVar.f16238F.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() != null && qVar.equals(materialCalendarGridView.a().f16232k)) {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.a().getClass();
            throw null;
        }
        new r(qVar, bVar);
        throw null;
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        LinearLayout linearLayout = (LinearLayout) Up.g(viewGroup, R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (o.X(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            linearLayout.setLayoutParams(new C2058M(-1, this.f16241p));
            return new t(linearLayout, true);
        }
        return new t(linearLayout, false);
    }
}
