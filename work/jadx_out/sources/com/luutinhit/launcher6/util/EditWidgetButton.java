package com.luutinhit.launcher6.util;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.core.LiquidGlassView;
import m.P;
import m3.o;
import m3.p;
import w3.j0;
import w3.m0;

/* loaded from: classes.dex */
public class EditWidgetButton extends LiquidGlassView {

    /* renamed from: P0, reason: collision with root package name */
    public final P f19246P0;

    public EditWidgetButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setCornerRadiusFraction(1.0f);
        setHighlightBlendMode(o.f22912l);
        setHighlightStyle(p.f22916k);
        P p5 = new P(context, null);
        this.f19246P0 = p5;
        p5.setTypeface(m0.a(context, "fonts/TextSemiBold.ttf"));
        int i6 = (int) (getResources().getDisplayMetrics().density * 18.0f);
        int i7 = (int) (getResources().getDisplayMetrics().density * 5.0f);
        this.f19246P0.setPadding(i6, i7, i6, i7);
        this.f19246P0.setGravity(17);
        this.f19246P0.setText(R.string.edit);
        this.f19246P0.setTextSize(2, 12.0f);
        this.f19246P0.setClickable(false);
        this.f19246P0.setFocusable(false);
        addView(this.f19246P0, new FrameLayout.LayoutParams(-2, -2, 17));
        setClickable(true);
        setFocusable(true);
        i0(context instanceof Launcher ? ((Launcher) context).isDarkMode : false, Launcher.isUseLiquidGlass);
    }

    public final void i0(boolean z5, boolean z6) {
        int i6;
        Launcher l2;
        int i7 = -1;
        if (z6) {
            setGlassEnabled(true);
            setBackground(null);
            P p5 = this.f19246P0;
            if (p5 != null) {
                p5.setTextColor(-1);
            }
            if (getBackdropManager() == null && (l2 = j0.l(getContext())) != null && l2.getLiquidGlassBackdropManager() != null) {
                setBackdropManager(l2.getLiquidGlassBackdropManager());
            }
            invalidate();
            return;
        }
        setGlassEnabled(false);
        P p6 = this.f19246P0;
        if (p6 != null) {
            if (!z5) {
                i7 = -16777216;
            }
            p6.setTextColor(i7);
        }
        if (z5) {
            i6 = R.drawable.circle_bg_dark;
        } else {
            i6 = R.drawable.circle_bg_light;
        }
        setBackgroundResource(i6);
        invalidate();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z5;
        super.onAttachedToWindow();
        Launcher l2 = j0.l(getContext());
        if (Launcher.isUseLiquidGlass && getBackdropManager() == null && l2 != null && l2.getLiquidGlassBackdropManager() != null) {
            setBackdropManager(l2.getLiquidGlassBackdropManager());
        }
        if (l2 != null && l2.isDarkMode) {
            z5 = true;
        } else {
            z5 = false;
        }
        i0(z5, Launcher.isUseLiquidGlass);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (B()) {
            b0();
        }
    }

    public void setText(CharSequence charSequence) {
        P p5 = this.f19246P0;
        if (p5 != null) {
            p5.setText(charSequence);
        }
    }

    public void setText(int i6) {
        P p5 = this.f19246P0;
        if (p5 != null) {
            p5.setText(i6);
        }
    }
}
