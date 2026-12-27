package com.luutinhit.launcher6;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public class FocusIndicatorView extends View implements View.OnFocusChangeListener {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f16820s = 0;

    /* renamed from: k, reason: collision with root package name */
    public final int[] f16821k;

    /* renamed from: l, reason: collision with root package name */
    public final int[] f16822l;

    /* renamed from: m, reason: collision with root package name */
    public ObjectAnimator f16823m;

    /* renamed from: n, reason: collision with root package name */
    public C1675z0 f16824n;

    /* renamed from: o, reason: collision with root package name */
    public View f16825o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f16826p;

    /* renamed from: q, reason: collision with root package name */
    public final ViewOnFocusChangeListenerC1671y0 f16827q;

    /* renamed from: r, reason: collision with root package name */
    public Pair f16828r;

    public FocusIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16821k = new int[2];
        this.f16822l = new int[2];
        setAlpha(0.0f);
        setBackgroundColor(getResources().getColor(R.color.focused_background));
        this.f16827q = new ViewOnFocusChangeListenerC1671y0(this);
    }

    public static void a(View view, View view2, int[] iArr) {
        iArr[1] = 0;
        iArr[0] = 0;
        b(view, view2, iArr);
        iArr[0] = (int) ((((1.0f - view.getScaleX()) * view.getWidth()) / 2.0f) + iArr[0]);
        iArr[1] = (int) ((((1.0f - view.getScaleY()) * view.getHeight()) / 2.0f) + iArr[1]);
    }

    public static void b(View view, View view2, int[] iArr) {
        View view3 = (View) view.getParent();
        iArr[0] = view.getLeft() + iArr[0];
        iArr[1] = view.getTop() + iArr[1];
        if (view3 instanceof O2) {
            O2 o22 = (O2) view3;
            iArr[0] = iArr[0] - o22.O(o22.indexOfChild(view));
        }
        if (view3 != view2) {
            b(view3, view2, iArr);
        }
    }

    public final void c() {
        ObjectAnimator objectAnimator = this.f16823m;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.f16823m = null;
        }
        C1675z0 c1675z0 = this.f16824n;
        if (c1675z0 != null) {
            setTranslationX(c1675z0.f19639a);
            setTranslationY(c1675z0.f19640b);
            setScaleX(c1675z0.f19641c);
            setScaleY(c1675z0.f19642d);
            this.f16824n = null;
        }
    }

    public View.OnFocusChangeListener getHideIndicatorOnFocusListener() {
        return this.f16827q;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Pair pair = this.f16828r;
        if (pair != null) {
            onFocusChange((View) pair.first, ((Boolean) pair.second).booleanValue());
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.luutinhit.launcher6.z0, java.lang.Object] */
    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z5) {
        float f6;
        float f7;
        this.f16828r = null;
        if (!this.f16826p && getWidth() == 0) {
            this.f16828r = Pair.create(view, Boolean.valueOf(z5));
            invalidate();
            return;
        }
        boolean z6 = this.f16826p;
        int[] iArr = this.f16821k;
        if (!z6) {
            a(this, (View) getParent(), iArr);
            this.f16826p = true;
        }
        Property property = View.ALPHA;
        if (z5) {
            int width = getWidth();
            int height = getHeight();
            c();
            ?? obj = new Object();
            if (width > 0) {
                f6 = (view.getScaleX() * view.getWidth()) / width;
            } else {
                f6 = 1.0f;
            }
            obj.f19641c = f6;
            if (height > 0) {
                f7 = (view.getScaleY() * view.getHeight()) / height;
            } else {
                f7 = 1.0f;
            }
            obj.f19642d = f7;
            a(view, (View) getParent(), this.f16822l);
            obj.f19639a = (r8[0] - iArr[0]) - (((1.0f - obj.f19641c) * width) / 2.0f);
            obj.f19640b = (r8[1] - iArr[1]) - (((1.0f - obj.f19642d) * height) / 2.0f);
            if (getAlpha() > 0.2f) {
                this.f16824n = obj;
                this.f16823m = S1.c(this, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, this.f16824n.f19639a), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, this.f16824n.f19640b), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, this.f16824n.f19641c), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, this.f16824n.f19642d));
            } else {
                setTranslationX(obj.f19639a);
                setTranslationY(obj.f19640b);
                setScaleX(obj.f19641c);
                setScaleY(obj.f19642d);
                this.f16823m = S1.c(this, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 1.0f));
            }
            this.f16825o = view;
        } else if (this.f16825o == view) {
            this.f16825o = null;
            c();
            this.f16823m = S1.c(this, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f));
        }
        ObjectAnimator objectAnimator = this.f16823m;
        if (objectAnimator != null) {
            objectAnimator.setDuration(150L).start();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        View view = this.f16825o;
        if (view != null) {
            this.f16828r = Pair.create(view, Boolean.TRUE);
            invalidate();
        }
    }

    @Override // android.view.View
    public void setScaleX(float f6) {
        if (!Float.isNaN(f6) && !Float.isInfinite(f6)) {
            super.setScaleX(f6);
        }
    }

    @Override // android.view.View
    public void setScaleY(float f6) {
        if (!Float.isNaN(f6) && !Float.isInfinite(f6)) {
            super.setScaleY(f6);
        }
    }
}
