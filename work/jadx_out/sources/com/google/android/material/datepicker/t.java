package com.google.android.material.datepicker;

import O.D;
import O.S;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.renderscript.R;
import java.util.WeakHashMap;
import r0.e0;

/* loaded from: classes.dex */
public final class t extends e0 {

    /* renamed from: E, reason: collision with root package name */
    public final TextView f16237E;

    /* renamed from: F, reason: collision with root package name */
    public final MaterialCalendarGridView f16238F;

    public t(LinearLayout linearLayout, boolean z5) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f16237E = textView;
        WeakHashMap weakHashMap = S.f2213a;
        new D(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).f(textView, Boolean.TRUE);
        this.f16238F = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (!z5) {
            textView.setVisibility(8);
        }
    }
}
