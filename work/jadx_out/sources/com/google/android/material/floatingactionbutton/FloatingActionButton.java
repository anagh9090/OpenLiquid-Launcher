package com.google.android.material.floatingactionbutton;

import B.b;
import B.f;
import B0.l;
import D1.g;
import G2.a;
import H2.c;
import H2.i;
import H2.k;
import I2.C;
import I2.G;
import O.S;
import P2.h;
import P2.v;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import m.C1944x;
import r.C2044j;
import s2.AbstractC2111a;
import t2.C2129c;

/* loaded from: classes.dex */
public class FloatingActionButton extends G implements a, v, b {

    /* renamed from: l */
    public ColorStateList f16246l;

    /* renamed from: m */
    public PorterDuff.Mode f16247m;

    /* renamed from: n */
    public ColorStateList f16248n;

    /* renamed from: o */
    public PorterDuff.Mode f16249o;

    /* renamed from: p */
    public ColorStateList f16250p;

    /* renamed from: q */
    public int f16251q;

    /* renamed from: r */
    public int f16252r;

    /* renamed from: s */
    public int f16253s;

    /* renamed from: t */
    public int f16254t;

    /* renamed from: u */
    public boolean f16255u;

    /* renamed from: v */
    public final Rect f16256v;

    /* renamed from: w */
    public final Rect f16257w;

    /* renamed from: x */
    public final g f16258x;

    /* renamed from: y */
    public final G2.b f16259y;

    /* renamed from: z */
    public k f16260z;

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        super(U2.a.a(context, attributeSet, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton), attributeSet, R.attr.floatingActionButtonStyle);
        this.f1556k = getVisibility();
        this.f16256v = new Rect();
        this.f16257w = new Rect();
        Context context2 = getContext();
        TypedArray g = C.g(context2, attributeSet, AbstractC2111a.f24011h, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f16246l = e5.b.v(context2, g, 1);
        this.f16247m = C.h(g.getInt(2, -1), null);
        this.f16250p = e5.b.v(context2, g, 12);
        this.f16251q = g.getInt(7, -1);
        this.f16252r = g.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = g.getDimensionPixelSize(3, 0);
        float dimension = g.getDimension(4, 0.0f);
        float dimension2 = g.getDimension(9, 0.0f);
        float dimension3 = g.getDimension(11, 0.0f);
        this.f16255u = g.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(g.getDimensionPixelSize(10, 0));
        C2129c a6 = C2129c.a(context2, g, 15);
        C2129c a7 = C2129c.a(context2, g, 8);
        h hVar = P2.k.f2453m;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC2111a.f24023t, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        P2.k a8 = P2.k.a(context2, resourceId, resourceId2, hVar).a();
        boolean z5 = g.getBoolean(5, false);
        setEnabled(g.getBoolean(0, true));
        g.recycle();
        g gVar = new g(this);
        this.f16258x = gVar;
        gVar.b(attributeSet, R.attr.floatingActionButtonStyle);
        this.f16259y = new G2.b(this);
        getImpl().n(a8);
        getImpl().g(this.f16246l, this.f16247m, this.f16250p, dimensionPixelSize);
        getImpl().f1486k = dimensionPixelSize2;
        i impl = getImpl();
        if (impl.f1483h != dimension) {
            impl.f1483h = dimension;
            impl.k(dimension, impl.f1484i, impl.f1485j);
        }
        i impl2 = getImpl();
        if (impl2.f1484i != dimension2) {
            impl2.f1484i = dimension2;
            impl2.k(impl2.f1483h, dimension2, impl2.f1485j);
        }
        i impl3 = getImpl();
        if (impl3.f1485j != dimension3) {
            impl3.f1485j = dimension3;
            impl3.k(impl3.f1483h, impl3.f1484i, dimension3);
        }
        getImpl().f1488m = a6;
        getImpl().f1489n = a7;
        getImpl().f1482f = z5;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [H2.i, H2.k] */
    private i getImpl() {
        if (this.f16260z == null) {
            this.f16260z = new i(this, new f5.h(5, this));
        }
        return this.f16260z;
    }

    public final int c(int i6) {
        int i7 = this.f16252r;
        if (i7 != 0) {
            return i7;
        }
        Resources resources = getResources();
        if (i6 != -1) {
            if (i6 != 1) {
                return resources.getDimensionPixelSize(R.dimen.design_fab_size_normal);
            }
            return resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        }
        if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470) {
            return c(1);
        }
        return c(0);
    }

    public final void d() {
        AnimatorSet c6;
        i impl = getImpl();
        FloatingActionButton floatingActionButton = impl.f1494s;
        if (floatingActionButton.getVisibility() == 0) {
            if (impl.f1493r == 1) {
                return;
            }
        } else if (impl.f1493r != 2) {
            return;
        }
        Animator animator = impl.f1487l;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = S.f2213a;
        FloatingActionButton floatingActionButton2 = impl.f1494s;
        if (floatingActionButton2.isLaidOut() && !floatingActionButton2.isInEditMode()) {
            C2129c c2129c = impl.f1489n;
            if (c2129c != null) {
                c6 = impl.b(c2129c, 0.0f, 0.0f, 0.0f);
            } else {
                c6 = impl.c(0.0f, 0.4f, 0.4f);
            }
            c6.addListener(new c(impl));
            c6.start();
            return;
        }
        floatingActionButton.a(4, false);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().j(getDrawableState());
    }

    public final void e() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f16248n;
        if (colorStateList == null) {
            android.support.v4.media.session.i.h(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f16249o;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C1944x.c(colorForState, mode));
    }

    public final void f() {
        boolean z5;
        AnimatorSet c6;
        float f6;
        float f7;
        i impl = getImpl();
        boolean z6 = true;
        if (impl.f1494s.getVisibility() != 0) {
            if (impl.f1493r == 2) {
                return;
            }
        } else if (impl.f1493r != 1) {
            return;
        }
        Animator animator = impl.f1487l;
        if (animator != null) {
            animator.cancel();
        }
        if (impl.f1488m == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        WeakHashMap weakHashMap = S.f2213a;
        FloatingActionButton floatingActionButton = impl.f1494s;
        if (!floatingActionButton.isLaidOut() || floatingActionButton.isInEditMode()) {
            z6 = false;
        }
        Matrix matrix = impl.f1499x;
        if (z6) {
            if (floatingActionButton.getVisibility() != 0) {
                float f8 = 0.0f;
                floatingActionButton.setAlpha(0.0f);
                if (z5) {
                    f6 = 0.4f;
                } else {
                    f6 = 0.0f;
                }
                floatingActionButton.setScaleY(f6);
                if (z5) {
                    f7 = 0.4f;
                } else {
                    f7 = 0.0f;
                }
                floatingActionButton.setScaleX(f7);
                if (z5) {
                    f8 = 0.4f;
                }
                impl.f1491p = f8;
                impl.a(f8, matrix);
                floatingActionButton.setImageMatrix(matrix);
            }
            C2129c c2129c = impl.f1488m;
            if (c2129c != null) {
                c6 = impl.b(c2129c, 1.0f, 1.0f, 1.0f);
            } else {
                c6 = impl.c(1.0f, 1.0f, 1.0f);
            }
            c6.addListener(new l(2, impl));
            c6.start();
            return;
        }
        floatingActionButton.a(0, false);
        floatingActionButton.setAlpha(1.0f);
        floatingActionButton.setScaleY(1.0f);
        floatingActionButton.setScaleX(1.0f);
        impl.f1491p = 1.0f;
        impl.a(1.0f, matrix);
        floatingActionButton.setImageMatrix(matrix);
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f16246l;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f16247m;
    }

    @Override // B.b
    public B.c getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f1484i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f1485j;
    }

    public Drawable getContentBackground() {
        return getImpl().e;
    }

    public int getCustomSize() {
        return this.f16252r;
    }

    public int getExpandedComponentIdHint() {
        return this.f16259y.f1279l;
    }

    public C2129c getHideMotionSpec() {
        return getImpl().f1489n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f16250p;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f16250p;
    }

    public P2.k getShapeAppearanceModel() {
        P2.k kVar = getImpl().f1478a;
        kVar.getClass();
        return kVar;
    }

    public C2129c getShowMotionSpec() {
        return getImpl().f1488m;
    }

    public int getSize() {
        return this.f16251q;
    }

    public int getSizeDimension() {
        return c(this.f16251q);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f16248n;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f16249o;
    }

    public boolean getUseCompatPadding() {
        return this.f16255u;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().h();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i impl = getImpl();
        P2.g gVar = impl.f1479b;
        FloatingActionButton floatingActionButton = impl.f1494s;
        if (gVar != null) {
            e5.b.O(floatingActionButton, gVar);
        }
        if (!(impl instanceof k)) {
            ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
            if (impl.f1500y == null) {
                impl.f1500y = new B.g(1, impl);
            }
            viewTreeObserver.addOnPreDrawListener(impl.f1500y);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f1494s.getViewTreeObserver();
        B.g gVar = impl.f1500y;
        if (gVar != null) {
            viewTreeObserver.removeOnPreDrawListener(gVar);
            impl.f1500y = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i6, int i7) {
        int sizeDimension = getSizeDimension();
        this.f16253s = (sizeDimension - this.f16254t) / 2;
        getImpl().q();
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    throw new IllegalArgumentException();
                }
            } else {
                size = sizeDimension;
            }
        } else {
            size = Math.min(sizeDimension, size);
        }
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                if (mode2 == 1073741824) {
                    sizeDimension = size2;
                } else {
                    throw new IllegalArgumentException();
                }
            }
        } else {
            sizeDimension = Math.min(sizeDimension, size2);
        }
        int min = Math.min(size, sizeDimension);
        Rect rect = this.f16256v;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        List list;
        if (!(parcelable instanceof R2.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        R2.a aVar = (R2.a) parcelable;
        super.onRestoreInstanceState(aVar.f3533k);
        Object obj = aVar.f2911m.get("expandableWidgetHelper");
        obj.getClass();
        Bundle bundle = (Bundle) obj;
        G2.b bVar = this.f16259y;
        bVar.getClass();
        bVar.f1278k = bundle.getBoolean("expanded", false);
        bVar.f1279l = bundle.getInt("expandedComponentIdHint", 0);
        if (bVar.f1278k) {
            View view = bVar.f1280m;
            ViewParent parent = view.getParent();
            if ((parent instanceof CoordinatorLayout) && (list = (List) ((C2044j) ((CoordinatorLayout) parent).f5859l.f6659l).get(view)) != null && !list.isEmpty()) {
                for (int i6 = 0; i6 < list.size(); i6++) {
                    View view2 = (View) list.get(i6);
                    B.c cVar = ((f) view2.getLayoutParams()).f175a;
                    if (cVar != null) {
                        cVar.d(view2, view);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        R2.a aVar = new R2.a(onSaveInstanceState);
        C2044j c2044j = aVar.f2911m;
        G2.b bVar = this.f16259y;
        bVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", bVar.f1278k);
        bundle.putInt("expandedComponentIdHint", bVar.f1279l);
        c2044j.put("expandableWidgetHelper", bundle);
        return aVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            WeakHashMap weakHashMap = S.f2213a;
            if (isLaidOut()) {
                int width = getWidth();
                int height = getHeight();
                Rect rect = this.f16257w;
                rect.set(0, 0, width, height);
                int i6 = rect.left;
                Rect rect2 = this.f16256v;
                rect.left = i6 + rect2.left;
                rect.top += rect2.top;
                rect.right -= rect2.right;
                rect.bottom -= rect2.bottom;
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return false;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f16246l != colorStateList) {
            this.f16246l = colorStateList;
            i impl = getImpl();
            P2.g gVar = impl.f1479b;
            if (gVar != null) {
                gVar.setTintList(colorStateList);
            }
            H2.a aVar = impl.f1481d;
            if (aVar != null) {
                if (colorStateList != null) {
                    aVar.f1445m = colorStateList.getColorForState(aVar.getState(), aVar.f1445m);
                }
                aVar.f1448p = colorStateList;
                aVar.f1446n = true;
                aVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f16247m != mode) {
            this.f16247m = mode;
            P2.g gVar = getImpl().f1479b;
            if (gVar != null) {
                gVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f6) {
        i impl = getImpl();
        if (impl.f1483h != f6) {
            impl.f1483h = f6;
            impl.k(f6, impl.f1484i, impl.f1485j);
        }
    }

    public void setCompatElevationResource(int i6) {
        setCompatElevation(getResources().getDimension(i6));
    }

    public void setCompatHoveredFocusedTranslationZ(float f6) {
        i impl = getImpl();
        if (impl.f1484i != f6) {
            impl.f1484i = f6;
            impl.k(impl.f1483h, f6, impl.f1485j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i6) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i6));
    }

    public void setCompatPressedTranslationZ(float f6) {
        i impl = getImpl();
        if (impl.f1485j != f6) {
            impl.f1485j = f6;
            impl.k(impl.f1483h, impl.f1484i, f6);
        }
    }

    public void setCompatPressedTranslationZResource(int i6) {
        setCompatPressedTranslationZ(getResources().getDimension(i6));
    }

    public void setCustomSize(int i6) {
        if (i6 >= 0) {
            if (i6 != this.f16252r) {
                this.f16252r = i6;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Custom size must be non-negative");
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        P2.g gVar = getImpl().f1479b;
        if (gVar != null) {
            gVar.j(f6);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z5) {
        if (z5 != getImpl().f1482f) {
            getImpl().f1482f = z5;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i6) {
        this.f16259y.f1279l = i6;
    }

    public void setHideMotionSpec(C2129c c2129c) {
        getImpl().f1489n = c2129c;
    }

    public void setHideMotionSpecResource(int i6) {
        setHideMotionSpec(C2129c.b(getContext(), i6));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            i impl = getImpl();
            float f6 = impl.f1491p;
            impl.f1491p = f6;
            Matrix matrix = impl.f1499x;
            impl.a(f6, matrix);
            impl.f1494s.setImageMatrix(matrix);
            if (this.f16248n != null) {
                e();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i6) {
        this.f16258x.c(i6);
        e();
    }

    public void setMaxImageSize(int i6) {
        this.f16254t = i6;
        i impl = getImpl();
        if (impl.f1492q != i6) {
            impl.f1492q = i6;
            float f6 = impl.f1491p;
            impl.f1491p = f6;
            Matrix matrix = impl.f1499x;
            impl.a(f6, matrix);
            impl.f1494s.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i6) {
        setRippleColor(ColorStateList.valueOf(i6));
    }

    @Override // android.view.View
    public void setScaleX(float f6) {
        super.setScaleX(f6);
        getImpl().getClass();
    }

    @Override // android.view.View
    public void setScaleY(float f6) {
        super.setScaleY(f6);
        getImpl().getClass();
    }

    public void setShadowPaddingEnabled(boolean z5) {
        i impl = getImpl();
        impl.g = z5;
        impl.q();
    }

    @Override // P2.v
    public void setShapeAppearanceModel(P2.k kVar) {
        getImpl().n(kVar);
    }

    public void setShowMotionSpec(C2129c c2129c) {
        getImpl().f1488m = c2129c;
    }

    public void setShowMotionSpecResource(int i6) {
        setShowMotionSpec(C2129c.b(getContext(), i6));
    }

    public void setSize(int i6) {
        this.f16252r = 0;
        if (i6 != this.f16251q) {
            this.f16251q = i6;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f16248n != colorStateList) {
            this.f16248n = colorStateList;
            e();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f16249o != mode) {
            this.f16249o = mode;
            e();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f6) {
        super.setTranslationX(f6);
        getImpl().l();
    }

    @Override // android.view.View
    public void setTranslationY(float f6) {
        super.setTranslationY(f6);
        getImpl().l();
    }

    @Override // android.view.View
    public void setTranslationZ(float f6) {
        super.setTranslationZ(f6);
        getImpl().l();
    }

    public void setUseCompatPadding(boolean z5) {
        if (this.f16255u != z5) {
            this.f16255u = z5;
            getImpl().i();
        }
    }

    @Override // I2.G, android.widget.ImageView, android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
    }

    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends FloatingActionButton> extends B.c {

        /* renamed from: a */
        public final boolean f16261a;

        public BaseBehavior() {
            this.f16261a = true;
        }

        @Override // B.c
        public final boolean a(View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int left = floatingActionButton.getLeft();
            Rect rect2 = floatingActionButton.f16256v;
            rect.set(left + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // B.c
        public final void c(f fVar) {
            if (fVar.f180h == 0) {
                fVar.f180h = 80;
            }
        }

        @Override // B.c
        public final boolean d(View view, View view2) {
            boolean z5;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams instanceof f) {
                z5 = ((f) layoutParams).f175a instanceof BottomSheetBehavior;
            } else {
                z5 = false;
            }
            if (z5) {
                s(view2, floatingActionButton);
            }
            return false;
        }

        @Override // B.c
        public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i6) {
            int i7;
            boolean z5;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList d6 = coordinatorLayout.d(floatingActionButton);
            int size = d6.size();
            int i8 = 0;
            for (int i9 = 0; i9 < size; i9++) {
                View view2 = (View) d6.get(i9);
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof f) {
                    z5 = ((f) layoutParams).f175a instanceof BottomSheetBehavior;
                } else {
                    z5 = false;
                }
                if (z5 && s(view2, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.j(i6, floatingActionButton);
            Rect rect = floatingActionButton.f16256v;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                f fVar = (f) floatingActionButton.getLayoutParams();
                if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) {
                    i7 = rect.right;
                } else if (floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) fVar).leftMargin) {
                    i7 = -rect.left;
                } else {
                    i7 = 0;
                }
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) {
                    i8 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) fVar).topMargin) {
                    i8 = -rect.top;
                }
                if (i8 != 0) {
                    S.j(i8, floatingActionButton);
                }
                if (i7 != 0) {
                    S.i(i7, floatingActionButton);
                    return true;
                }
                return true;
            }
            return true;
        }

        public final boolean s(View view, FloatingActionButton floatingActionButton) {
            boolean z5;
            f fVar = (f) floatingActionButton.getLayoutParams();
            if (!this.f16261a || fVar.f179f != view.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z5) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.d();
            } else {
                floatingActionButton.f();
            }
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2111a.f24012i);
            this.f16261a = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f16250p != colorStateList) {
            this.f16250p = colorStateList;
            getImpl().m(this.f16250p);
        }
    }
}
