package com.google.android.material.datepicker;

import O.S;
import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import r0.C2046A;

/* loaded from: classes.dex */
public final class l<S> extends v {

    /* renamed from: d0, reason: collision with root package name */
    public int f16192d0;

    /* renamed from: e0, reason: collision with root package name */
    public b f16193e0;
    public q f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f16194g0;

    /* renamed from: h0, reason: collision with root package name */
    public g2.e f16195h0;

    /* renamed from: i0, reason: collision with root package name */
    public RecyclerView f16196i0;

    /* renamed from: j0, reason: collision with root package name */
    public RecyclerView f16197j0;

    /* renamed from: k0, reason: collision with root package name */
    public View f16198k0;

    /* renamed from: l0, reason: collision with root package name */
    public View f16199l0;

    @Override // androidx.fragment.app.o
    public final void D(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f16192d0);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f16193e0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f0);
    }

    public final void U(q qVar) {
        boolean z5;
        u uVar = (u) this.f16197j0.getAdapter();
        int g = uVar.f16239n.f16165k.g(qVar);
        int g5 = g - uVar.f16239n.f16165k.g(this.f0);
        boolean z6 = false;
        if (Math.abs(g5) > 3) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (g5 > 0) {
            z6 = true;
        }
        this.f0 = qVar;
        if (z5 && z6) {
            this.f16197j0.p0(g - 3);
            this.f16197j0.post(new G0.n(g, 9, this));
        } else if (z5) {
            this.f16197j0.p0(g + 3);
            this.f16197j0.post(new G0.n(g, 9, this));
        } else {
            this.f16197j0.post(new G0.n(g, 9, this));
        }
    }

    public final void V(int i6) {
        this.f16194g0 = i6;
        if (i6 == 2) {
            this.f16196i0.getLayoutManager().q0(this.f0.f16226m - ((A) this.f16196i0.getAdapter()).f16161n.f16193e0.f16165k.f16226m);
            this.f16198k0.setVisibility(0);
            this.f16199l0.setVisibility(8);
            return;
        }
        if (i6 == 1) {
            this.f16198k0.setVisibility(8);
            this.f16199l0.setVisibility(0);
            U(this.f0);
        }
    }

    @Override // androidx.fragment.app.o
    public final void w(Bundle bundle) {
        super.w(bundle);
        if (bundle == null) {
            bundle = this.f6203q;
        }
        this.f16192d0 = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") == null) {
            this.f16193e0 = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
            this.f0 = (q) bundle.getParcelable("CURRENT_MONTH_KEY");
            return;
        }
        throw new ClassCastException();
    }

    @Override // androidx.fragment.app.o
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i6;
        int i7;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(m(), this.f16192d0);
        this.f16195h0 = new g2.e(contextThemeWrapper, 20);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        q qVar = this.f16193e0.f16165k;
        if (o.X(contextThemeWrapper, R.attr.windowFullscreen)) {
            i6 = com.google.android.renderscript.R.layout.mtrl_calendar_vertical;
            i7 = 1;
        } else {
            i6 = com.google.android.renderscript.R.layout.mtrl_calendar_horizontal;
            i7 = 0;
        }
        View inflate = cloneInContext.inflate(i6, viewGroup, false);
        Resources resources = N().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.google.android.renderscript.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.google.android.renderscript.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.google.android.renderscript.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.google.android.renderscript.R.dimen.mtrl_calendar_days_of_week_height);
        int i8 = r.f16231n;
        int i9 = dimensionPixelOffset + dimensionPixelSize;
        inflate.setMinimumHeight(i9 + (resources.getDimensionPixelOffset(com.google.android.renderscript.R.dimen.mtrl_calendar_month_vertical_padding) * (i8 - 1)) + (resources.getDimensionPixelSize(com.google.android.renderscript.R.dimen.mtrl_calendar_day_height) * i8) + resources.getDimensionPixelOffset(com.google.android.renderscript.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) inflate.findViewById(com.google.android.renderscript.R.id.mtrl_calendar_days_of_week);
        S.p(gridView, new R.f(1));
        gridView.setAdapter((ListAdapter) new e());
        gridView.setNumColumns(qVar.f16227n);
        gridView.setEnabled(false);
        this.f16197j0 = (RecyclerView) inflate.findViewById(com.google.android.renderscript.R.id.mtrl_calendar_months);
        this.f16197j0.setLayoutManager(new f(this, i7, i7));
        this.f16197j0.setTag("MONTHS_VIEW_GROUP_TAG");
        u uVar = new u(contextThemeWrapper, this.f16193e0, new I0.j(27, this));
        this.f16197j0.setAdapter(uVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.google.android.renderscript.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(com.google.android.renderscript.R.id.mtrl_calendar_year_selector_frame);
        this.f16196i0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f16196i0.setLayoutManager(new GridLayoutManager(integer, 0));
            this.f16196i0.setAdapter(new A(this));
            this.f16196i0.l(new g(this));
        }
        if (inflate.findViewById(com.google.android.renderscript.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(com.google.android.renderscript.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            S.p(materialButton, new E0.e(3, this));
            MaterialButton materialButton2 = (MaterialButton) inflate.findViewById(com.google.android.renderscript.R.id.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) inflate.findViewById(com.google.android.renderscript.R.id.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.f16198k0 = inflate.findViewById(com.google.android.renderscript.R.id.mtrl_calendar_year_selector_frame);
            this.f16199l0 = inflate.findViewById(com.google.android.renderscript.R.id.mtrl_calendar_day_selector_frame);
            V(1);
            materialButton.setText(this.f0.f());
            this.f16197j0.m(new h(this, uVar, materialButton));
            materialButton.setOnClickListener(new i(this));
            materialButton3.setOnClickListener(new j(this, uVar));
            materialButton2.setOnClickListener(new k(this, uVar));
        }
        if (!o.X(contextThemeWrapper, R.attr.windowFullscreen)) {
            new C2046A().a(this.f16197j0);
        }
        this.f16197j0.p0(uVar.f16239n.f16165k.g(this.f0));
        return inflate;
    }
}
