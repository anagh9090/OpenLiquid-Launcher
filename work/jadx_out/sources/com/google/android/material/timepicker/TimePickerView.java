package com.google.android.material.timepicker;

import O.S;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.k;
import androidx.constraintlayout.widget.l;
import androidx.constraintlayout.widget.p;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.google.android.renderscript.R;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class TimePickerView extends ConstraintLayout {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f16453l = 0;

    /* renamed from: k, reason: collision with root package name */
    public final MaterialButtonToggleGroup f16454k;

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        g gVar = new g(this);
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        this.f16454k = materialButtonToggleGroup;
        materialButtonToggleGroup.f16125m.add(new Object());
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        j jVar = new j(new GestureDetector(getContext(), new i(this)));
        chip.setOnTouchListener(jVar);
        chip2.setOnTouchListener(jVar);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(gVar);
        chip2.setOnClickListener(gVar);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i6) {
        super.onVisibilityChanged(view, i6);
        if (view == this && i6 == 0) {
            w();
        }
    }

    public final void w() {
        char c6;
        k kVar;
        if (this.f16454k.getVisibility() == 0) {
            p pVar = new p();
            pVar.e(this);
            WeakHashMap weakHashMap = S.f2213a;
            if (getLayoutDirection() == 0) {
                c6 = 2;
            } else {
                c6 = 1;
            }
            HashMap hashMap = pVar.g;
            if (hashMap.containsKey(Integer.valueOf(R.id.material_clock_display)) && (kVar = (k) hashMap.get(Integer.valueOf(R.id.material_clock_display))) != null) {
                l lVar = kVar.e;
                switch (c6) {
                    case 1:
                        lVar.f5759j = -1;
                        lVar.f5757i = -1;
                        lVar.f5724G = -1;
                        lVar.f5731N = Integer.MIN_VALUE;
                        break;
                    case 2:
                        lVar.f5763l = -1;
                        lVar.f5761k = -1;
                        lVar.f5725H = -1;
                        lVar.f5733P = Integer.MIN_VALUE;
                        break;
                    case 3:
                        lVar.f5767n = -1;
                        lVar.f5765m = -1;
                        lVar.f5726I = 0;
                        lVar.f5732O = Integer.MIN_VALUE;
                        break;
                    case 4:
                        lVar.f5769o = -1;
                        lVar.f5771p = -1;
                        lVar.f5727J = 0;
                        lVar.f5734Q = Integer.MIN_VALUE;
                        break;
                    case 5:
                        lVar.f5773q = -1;
                        lVar.f5774r = -1;
                        lVar.f5775s = -1;
                        lVar.f5730M = 0;
                        lVar.f5737T = Integer.MIN_VALUE;
                        break;
                    case 6:
                        lVar.f5776t = -1;
                        lVar.f5777u = -1;
                        lVar.f5729L = 0;
                        lVar.f5736S = Integer.MIN_VALUE;
                        break;
                    case 7:
                        lVar.f5778v = -1;
                        lVar.f5779w = -1;
                        lVar.f5728K = 0;
                        lVar.f5735R = Integer.MIN_VALUE;
                        break;
                    case '\b':
                        lVar.f5720C = -1.0f;
                        lVar.f5719B = -1;
                        lVar.f5718A = -1;
                        break;
                    default:
                        throw new IllegalArgumentException("unknown constraint");
                }
            }
            pVar.b(this);
        }
    }
}
