package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.widget.view.TimeView;

/* loaded from: classes.dex */
public class ClockWidget extends D3.y {

    /* renamed from: P0, reason: collision with root package name */
    public final Context f18589P0;

    /* renamed from: Q0, reason: collision with root package name */
    public final View f18590Q0;

    /* renamed from: R0, reason: collision with root package name */
    public final TimeView f18591R0;

    public ClockWidget(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f18589P0 = context;
        int i7 = (int) (((Launcher) context).getDeviceProfile().f17774E * 0.68d);
        View inflate = LayoutInflater.from(context).inflate(R.layout.clock_widget, (ViewGroup) this, true);
        this.f18590Q0 = inflate;
        this.f18591R0 = (TimeView) inflate.findViewById(R.id.time_view);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.clock_padding);
        setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        ((FrameLayout.LayoutParams) this.f18591R0.getLayoutParams()).setMargins(i7, i7, i7, i7);
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        TimeView timeView = this.f18591R0;
        if (timeView != null) {
            timeView.invalidate();
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float f6;
        super.onAttachedToWindow();
        View findViewById = findViewById(R.id.icon_delete_widget);
        int i6 = -((Launcher) this.f18589P0).getDeviceProfile().f17772C;
        if (((Launcher) this.f18589P0).isRTL) {
            f6 = -i6;
        } else {
            f6 = i6;
        }
        findViewById.setTranslationX(f6);
        findViewById.setTranslationY(i6);
    }

    @Override // android.view.View
    public void setTranslationX(float f6) {
    }

    public ClockWidget(Context context) {
        this(context, null);
    }

    public ClockWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
