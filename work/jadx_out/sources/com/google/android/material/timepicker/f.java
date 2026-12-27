package com.google.android.material.timepicker;

import O.S;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.l;
import androidx.constraintlayout.widget.p;
import com.google.android.renderscript.R;
import java.util.WeakHashMap;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public abstract class f extends ConstraintLayout {

    /* renamed from: k, reason: collision with root package name */
    public final e f16459k;

    /* renamed from: l, reason: collision with root package name */
    public int f16460l;

    /* renamed from: m, reason: collision with root package name */
    public final P2.g f16461m;

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        P2.g gVar = new P2.g();
        this.f16461m = gVar;
        P2.h hVar = new P2.h(0.5f);
        P2.j e = gVar.f2426k.f2404a.e();
        e.e = hVar;
        e.f2447f = hVar;
        e.g = hVar;
        e.f2448h = hVar;
        gVar.setShapeAppearanceModel(e.a());
        this.f16461m.k(ColorStateList.valueOf(-1));
        P2.g gVar2 = this.f16461m;
        WeakHashMap weakHashMap = S.f2213a;
        setBackground(gVar2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2111a.f24028y, R.attr.materialClockStyle, 0);
        this.f16460l = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f16459k = new e(this);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = S.f2213a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.f16459k;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.f16459k;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i6) {
        this.f16461m.k(ColorStateList.valueOf(i6));
    }

    public final void w() {
        int childCount = getChildCount();
        int i6 = 1;
        for (int i7 = 0; i7 < childCount; i7++) {
            if ("skip".equals(getChildAt(i7).getTag())) {
                i6++;
            }
        }
        p pVar = new p();
        pVar.e(this);
        float f6 = 0.0f;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int id = childAt.getId();
                int i9 = this.f16460l;
                l lVar = pVar.j(id).e;
                lVar.f5718A = R.id.circle_center;
                lVar.f5719B = i9;
                lVar.f5720C = f6;
                f6 = (360.0f / (childCount - i6)) + f6;
            }
        }
        pVar.b(this);
    }
}
