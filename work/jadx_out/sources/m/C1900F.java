package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.google.android.renderscript.R;
import f.AbstractC1735a;

/* renamed from: m.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1900F extends C1896B {
    public final AppCompatSeekBar e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f22376f;
    public ColorStateList g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f22377h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f22378i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f22379j;

    public C1900F(AppCompatSeekBar appCompatSeekBar) {
        super(appCompatSeekBar);
        this.g = null;
        this.f22377h = null;
        this.f22378i = false;
        this.f22379j = false;
        this.e = appCompatSeekBar;
    }

    @Override // m.C1896B
    public final void b(AttributeSet attributeSet, int i6) {
        super.b(attributeSet, R.attr.seekBarStyle);
        AppCompatSeekBar appCompatSeekBar = this.e;
        Context context = appCompatSeekBar.getContext();
        int[] iArr = AbstractC1735a.f21333h;
        g2.e E5 = g2.e.E(context, attributeSet, iArr, R.attr.seekBarStyle);
        O.S.o(appCompatSeekBar, appCompatSeekBar.getContext(), iArr, attributeSet, (TypedArray) E5.f21498m, R.attr.seekBarStyle);
        Drawable u4 = E5.u(0);
        if (u4 != null) {
            appCompatSeekBar.setThumb(u4);
        }
        Drawable t5 = E5.t(1);
        Drawable drawable = this.f22376f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f22376f = t5;
        if (t5 != null) {
            t5.setCallback(appCompatSeekBar);
            android.support.v4.media.session.i.J(t5, appCompatSeekBar.getLayoutDirection());
            if (t5.isStateful()) {
                t5.setState(appCompatSeekBar.getDrawableState());
            }
            f();
        }
        appCompatSeekBar.invalidate();
        TypedArray typedArray = (TypedArray) E5.f21498m;
        if (typedArray.hasValue(3)) {
            this.f22377h = AbstractC1905b0.d(typedArray.getInt(3, -1), this.f22377h);
            this.f22379j = true;
        }
        if (typedArray.hasValue(2)) {
            this.g = E5.s(2);
            this.f22378i = true;
        }
        E5.G();
        f();
    }

    public final void f() {
        Drawable drawable = this.f22376f;
        if (drawable != null) {
            if (this.f22378i || this.f22379j) {
                Drawable R5 = android.support.v4.media.session.i.R(drawable.mutate());
                this.f22376f = R5;
                if (this.f22378i) {
                    R5.setTintList(this.g);
                }
                if (this.f22379j) {
                    this.f22376f.setTintMode(this.f22377h);
                }
                if (this.f22376f.isStateful()) {
                    this.f22376f.setState(this.e.getDrawableState());
                }
            }
        }
    }

    public final void g(Canvas canvas) {
        int i6;
        if (this.f22376f != null) {
            int max = this.e.getMax();
            int i7 = 1;
            if (max > 1) {
                int intrinsicWidth = this.f22376f.getIntrinsicWidth();
                int intrinsicHeight = this.f22376f.getIntrinsicHeight();
                if (intrinsicWidth >= 0) {
                    i6 = intrinsicWidth / 2;
                } else {
                    i6 = 1;
                }
                if (intrinsicHeight >= 0) {
                    i7 = intrinsicHeight / 2;
                }
                this.f22376f.setBounds(-i6, -i7, i6, i7);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i8 = 0; i8 <= max; i8++) {
                    this.f22376f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
