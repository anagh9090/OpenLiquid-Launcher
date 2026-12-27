package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.Launcher;
import w3.C2194p;

/* loaded from: classes.dex */
public class ClockWidget_2x2 extends AppCompatImageView {

    /* renamed from: n, reason: collision with root package name */
    public final Context f18592n;

    /* renamed from: o, reason: collision with root package name */
    public int f18593o;

    /* renamed from: p, reason: collision with root package name */
    public int f18594p;

    /* renamed from: q, reason: collision with root package name */
    public C2194p f18595q;

    public ClockWidget_2x2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        new Rect();
        new Path();
        new RectF();
        this.f18593o = -1;
        this.f18594p = -1;
        this.f18592n = context;
        C1555b0.h(context);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2194p c2194p = new C2194p(this.f18592n, this.f18593o, this.f18594p);
        this.f18595q = c2194p;
        setBackground(c2194p);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        C2194p c2194p = this.f18595q;
        if (c2194p != null) {
            Context context = this.f18592n;
            if (context instanceof Launcher) {
                ((Launcher) context).removeOnTinyDBChangeListener(c2194p);
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        this.f18593o = getWidth();
        this.f18594p = getHeight();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i6);
    }
}
