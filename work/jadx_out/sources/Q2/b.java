package Q2;

import I2.C;
import O.G;
import O.I;
import O.S;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;
import java.util.WeakHashMap;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public abstract class b extends FrameLayout {

    /* renamed from: r, reason: collision with root package name */
    public static final a f2708r = new a(0);

    /* renamed from: k, reason: collision with root package name */
    public int f2709k;

    /* renamed from: l, reason: collision with root package name */
    public final float f2710l;

    /* renamed from: m, reason: collision with root package name */
    public final float f2711m;

    /* renamed from: n, reason: collision with root package name */
    public final int f2712n;

    /* renamed from: o, reason: collision with root package name */
    public final int f2713o;

    /* renamed from: p, reason: collision with root package name */
    public ColorStateList f2714p;

    /* renamed from: q, reason: collision with root package name */
    public PorterDuff.Mode f2715q;

    public b(Context context, AttributeSet attributeSet) {
        super(U2.a.a(context, attributeSet, 0, 0), attributeSet);
        Drawable R5;
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC2111a.f23999C);
        if (obtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = S.f2213a;
            I.l(this, dimensionPixelSize);
        }
        this.f2709k = obtainStyledAttributes.getInt(2, 0);
        this.f2710l = obtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(e5.b.v(context2, obtainStyledAttributes, 4));
        setBackgroundTintMode(C.h(obtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f2711m = obtainStyledAttributes.getFloat(1, 1.0f);
        this.f2712n = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f2713o = obtainStyledAttributes.getDimensionPixelSize(7, -1);
        obtainStyledAttributes.recycle();
        setOnTouchListener(f2708r);
        setFocusable(true);
        if (getBackground() == null) {
            float dimension = getResources().getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(e5.b.C(e5.b.t(R.attr.colorSurface, this), getBackgroundOverlayColorAlpha(), e5.b.t(R.attr.colorOnSurface, this)));
            if (this.f2714p != null) {
                R5 = i.R(gradientDrawable);
                R5.setTintList(this.f2714p);
            } else {
                R5 = i.R(gradientDrawable);
            }
            WeakHashMap weakHashMap2 = S.f2213a;
            setBackground(R5);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f2711m;
    }

    public int getAnimationMode() {
        return this.f2709k;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f2710l;
    }

    public int getMaxInlineActionWidth() {
        return this.f2713o;
    }

    public int getMaxWidth() {
        return this.f2712n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap weakHashMap = S.f2213a;
        G.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        int i8 = this.f2712n;
        if (i8 > 0 && getMeasuredWidth() > i8) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), i7);
        }
    }

    public void setAnimationMode(int i6) {
        this.f2709k = i6;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f2714p != null) {
            drawable = i.R(drawable.mutate());
            drawable.setTintList(this.f2714p);
            drawable.setTintMode(this.f2715q);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f2714p = colorStateList;
        if (getBackground() != null) {
            Drawable R5 = i.R(getBackground().mutate());
            R5.setTintList(colorStateList);
            R5.setTintMode(this.f2715q);
            if (R5 != getBackground()) {
                super.setBackgroundDrawable(R5);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f2715q = mode;
        if (getBackground() != null) {
            Drawable R5 = i.R(getBackground().mutate());
            R5.setTintMode(mode);
            if (R5 != getBackground()) {
                super.setBackgroundDrawable(R5);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        a aVar;
        if (onClickListener != null) {
            aVar = null;
        } else {
            aVar = f2708r;
        }
        setOnTouchListener(aVar);
        super.setOnClickListener(onClickListener);
    }

    private void setBaseTransientBottomBar(c cVar) {
    }
}
