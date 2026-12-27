package com.google.android.material.button;

import I2.C;
import N2.c;
import O.S;
import P2.j;
import P2.k;
import P2.v;
import U2.a;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.support.v4.media.session.i;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import e5.b;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import k0.AbstractC1854a;
import s2.AbstractC2111a;
import z2.C2268b;
import z2.C2269c;
import z2.InterfaceC2267a;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, v {

    /* renamed from: A, reason: collision with root package name */
    public static final int[] f16107A = {R.attr.state_checkable};

    /* renamed from: B, reason: collision with root package name */
    public static final int[] f16108B = {R.attr.state_checked};

    /* renamed from: n, reason: collision with root package name */
    public final C2269c f16109n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedHashSet f16110o;

    /* renamed from: p, reason: collision with root package name */
    public InterfaceC2267a f16111p;

    /* renamed from: q, reason: collision with root package name */
    public PorterDuff.Mode f16112q;

    /* renamed from: r, reason: collision with root package name */
    public ColorStateList f16113r;

    /* renamed from: s, reason: collision with root package name */
    public Drawable f16114s;

    /* renamed from: t, reason: collision with root package name */
    public int f16115t;

    /* renamed from: u, reason: collision with root package name */
    public int f16116u;

    /* renamed from: v, reason: collision with root package name */
    public int f16117v;

    /* renamed from: w, reason: collision with root package name */
    public int f16118w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f16119x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f16120y;

    /* renamed from: z, reason: collision with root package name */
    public int f16121z;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, com.google.android.renderscript.R.attr.materialButtonStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Button), attributeSet, com.google.android.renderscript.R.attr.materialButtonStyle);
        this.f16110o = new LinkedHashSet();
        this.f16119x = false;
        this.f16120y = false;
        Context context2 = getContext();
        TypedArray g = C.g(context2, attributeSet, AbstractC2111a.f24016m, com.google.android.renderscript.R.attr.materialButtonStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f16118w = g.getDimensionPixelSize(12, 0);
        int i6 = g.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f16112q = C.h(i6, mode);
        this.f16113r = b.v(getContext(), g, 14);
        this.f16114s = b.z(getContext(), g, 10);
        this.f16121z = g.getInteger(11, 1);
        this.f16115t = g.getDimensionPixelSize(13, 0);
        C2269c c2269c = new C2269c(this, k.b(context2, attributeSet, com.google.android.renderscript.R.attr.materialButtonStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Button).a());
        this.f16109n = c2269c;
        c2269c.f25156c = g.getDimensionPixelOffset(1, 0);
        c2269c.f25157d = g.getDimensionPixelOffset(2, 0);
        c2269c.e = g.getDimensionPixelOffset(3, 0);
        c2269c.f25158f = g.getDimensionPixelOffset(4, 0);
        if (g.hasValue(8)) {
            int dimensionPixelSize = g.getDimensionPixelSize(8, -1);
            c2269c.g = dimensionPixelSize;
            float f6 = dimensionPixelSize;
            j e = c2269c.f25155b.e();
            e.e = new P2.a(f6);
            e.f2447f = new P2.a(f6);
            e.g = new P2.a(f6);
            e.f2448h = new P2.a(f6);
            c2269c.c(e.a());
            c2269c.f25167p = true;
        }
        c2269c.f25159h = g.getDimensionPixelSize(20, 0);
        c2269c.f25160i = C.h(g.getInt(7, -1), mode);
        c2269c.f25161j = b.v(getContext(), g, 6);
        c2269c.f25162k = b.v(getContext(), g, 19);
        c2269c.f25163l = b.v(getContext(), g, 16);
        c2269c.f25168q = g.getBoolean(5, false);
        c2269c.f25170s = g.getDimensionPixelSize(9, 0);
        WeakHashMap weakHashMap = S.f2213a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (g.hasValue(0)) {
            c2269c.f25166o = true;
            setSupportBackgroundTintList(c2269c.f25161j);
            setSupportBackgroundTintMode(c2269c.f25160i);
        } else {
            c2269c.e();
        }
        setPaddingRelative(paddingStart + c2269c.f25156c, paddingTop + c2269c.e, paddingEnd + c2269c.f25157d, paddingBottom + c2269c.f25158f);
        g.recycle();
        setCompoundDrawablePadding(this.f16118w);
        c(this.f16114s != null);
    }

    private String getA11yClassName() {
        Class cls;
        C2269c c2269c = this.f16109n;
        if (c2269c != null && c2269c.f25168q) {
            cls = CompoundButton.class;
        } else {
            cls = Button.class;
        }
        return cls.getName();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment != 1) {
            if (textAlignment != 6 && textAlignment != 3) {
                if (textAlignment != 4) {
                    return Layout.Alignment.ALIGN_NORMAL;
                }
                return Layout.Alignment.ALIGN_CENTER;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            if (gravity != 5 && gravity != 8388613) {
                return Layout.Alignment.ALIGN_NORMAL;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        return Math.min((int) paint.measureText(charSequence), getLayout().getEllipsizedWidth());
    }

    public final boolean a() {
        C2269c c2269c = this.f16109n;
        if (c2269c != null && !c2269c.f25166o) {
            return true;
        }
        return false;
    }

    public final void b() {
        int i6 = this.f16121z;
        boolean z5 = true;
        if (i6 != 1 && i6 != 2) {
            z5 = false;
        }
        if (z5) {
            setCompoundDrawablesRelative(this.f16114s, null, null, null);
            return;
        }
        if (i6 != 3 && i6 != 4) {
            if (i6 != 16 && i6 != 32) {
                return;
            }
            setCompoundDrawablesRelative(null, this.f16114s, null, null);
            return;
        }
        setCompoundDrawablesRelative(null, null, this.f16114s, null);
    }

    public final void c(boolean z5) {
        Drawable drawable = this.f16114s;
        if (drawable != null) {
            Drawable mutate = i.R(drawable).mutate();
            this.f16114s = mutate;
            mutate.setTintList(this.f16113r);
            PorterDuff.Mode mode = this.f16112q;
            if (mode != null) {
                this.f16114s.setTintMode(mode);
            }
            int i6 = this.f16115t;
            if (i6 == 0) {
                i6 = this.f16114s.getIntrinsicWidth();
            }
            int i7 = this.f16115t;
            if (i7 == 0) {
                i7 = this.f16114s.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f16114s;
            int i8 = this.f16116u;
            int i9 = this.f16117v;
            drawable2.setBounds(i8, i9, i6 + i8, i7 + i9);
            this.f16114s.setVisible(true, z5);
        }
        if (z5) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i10 = this.f16121z;
        if (((i10 != 1 && i10 != 2) || drawable3 == this.f16114s) && (((i10 != 3 && i10 != 4) || drawable5 == this.f16114s) && ((i10 != 16 && i10 != 32) || drawable4 == this.f16114s))) {
            return;
        }
        b();
    }

    public final void d(int i6, int i7) {
        boolean z5;
        boolean z6;
        if (this.f16114s != null && getLayout() != null) {
            int i8 = this.f16121z;
            boolean z7 = true;
            if (i8 != 1 && i8 != 2) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z5 && i8 != 3 && i8 != 4) {
                if (i8 != 16 && i8 != 32) {
                    return;
                }
                this.f16116u = 0;
                if (i8 == 16) {
                    this.f16117v = 0;
                    c(false);
                    return;
                }
                int i9 = this.f16115t;
                if (i9 == 0) {
                    i9 = this.f16114s.getIntrinsicHeight();
                }
                int textHeight = (((((i7 - getTextHeight()) - getPaddingTop()) - i9) - this.f16118w) - getPaddingBottom()) / 2;
                if (this.f16117v != textHeight) {
                    this.f16117v = textHeight;
                    c(false);
                    return;
                }
                return;
            }
            this.f16117v = 0;
            Layout.Alignment actualTextAlignment = getActualTextAlignment();
            int i10 = this.f16121z;
            if (i10 != 1 && i10 != 3 && ((i10 != 2 || actualTextAlignment != Layout.Alignment.ALIGN_NORMAL) && (i10 != 4 || actualTextAlignment != Layout.Alignment.ALIGN_OPPOSITE))) {
                int i11 = this.f16115t;
                if (i11 == 0) {
                    i11 = this.f16114s.getIntrinsicWidth();
                }
                int textWidth = i6 - getTextWidth();
                WeakHashMap weakHashMap = S.f2213a;
                int paddingEnd = (((textWidth - getPaddingEnd()) - i11) - this.f16118w) - getPaddingStart();
                if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
                    paddingEnd /= 2;
                }
                if (getLayoutDirection() == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (this.f16121z != 4) {
                    z7 = false;
                }
                if (z6 != z7) {
                    paddingEnd = -paddingEnd;
                }
                if (this.f16116u != paddingEnd) {
                    this.f16116u = paddingEnd;
                    c(false);
                    return;
                }
                return;
            }
            this.f16116u = 0;
            c(false);
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.f16109n.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f16114s;
    }

    public int getIconGravity() {
        return this.f16121z;
    }

    public int getIconPadding() {
        return this.f16118w;
    }

    public int getIconSize() {
        return this.f16115t;
    }

    public ColorStateList getIconTint() {
        return this.f16113r;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f16112q;
    }

    public int getInsetBottom() {
        return this.f16109n.f25158f;
    }

    public int getInsetTop() {
        return this.f16109n.e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f16109n.f25163l;
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        if (a()) {
            return this.f16109n.f25155b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f16109n.f25162k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f16109n.f25159h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        if (a()) {
            return this.f16109n.f25161j;
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (a()) {
            return this.f16109n.f25160i;
        }
        return super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f16119x;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            b.O(this, this.f16109n.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        C2269c c2269c = this.f16109n;
        if (c2269c != null && c2269c.f25168q) {
            View.mergeDrawableStates(onCreateDrawableState, f16107A);
        }
        if (this.f16119x) {
            View.mergeDrawableStates(onCreateDrawableState, f16108B);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f16119x);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z5;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        C2269c c2269c = this.f16109n;
        if (c2269c != null && c2269c.f25168q) {
            z5 = true;
        } else {
            z5 = false;
        }
        accessibilityNodeInfo.setCheckable(z5);
        accessibilityNodeInfo.setChecked(this.f16119x);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        C2269c c2269c;
        super.onLayout(z5, i6, i7, i8, i9);
        if (Build.VERSION.SDK_INT == 21 && (c2269c = this.f16109n) != null) {
            int i10 = i9 - i7;
            int i11 = i8 - i6;
            Drawable drawable = c2269c.f25164m;
            if (drawable != null) {
                drawable.setBounds(c2269c.f25156c, c2269c.e, i11 - c2269c.f25157d, i10 - c2269c.f25158f);
            }
        }
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2268b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2268b c2268b = (C2268b) parcelable;
        super.onRestoreInstanceState(c2268b.f3533k);
        setChecked(c2268b.f25151m);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, z2.b, U.b] */
    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? bVar = new U.b(super.onSaveInstanceState());
        bVar.f25151m = this.f16119x;
        return bVar;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f16114s != null) {
            if (this.f16114s.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        if (a()) {
            C2269c c2269c = this.f16109n;
            if (c2269c.b(false) != null) {
                c2269c.b(false).setTint(i6);
                return;
            }
            return;
        }
        super.setBackgroundColor(i6);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (a()) {
            if (drawable != getBackground()) {
                C2269c c2269c = this.f16109n;
                c2269c.f25166o = true;
                ColorStateList colorStateList = c2269c.f25161j;
                MaterialButton materialButton = c2269c.f25154a;
                materialButton.setSupportBackgroundTintList(colorStateList);
                materialButton.setSupportBackgroundTintMode(c2269c.f25160i);
                super.setBackgroundDrawable(drawable);
                return;
            }
            getBackground().setState(drawable.getState());
            return;
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = c2.a.q(getContext(), i6);
        } else {
            drawable = null;
        }
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z5) {
        if (a()) {
            this.f16109n.f25168q = z5;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        C2269c c2269c = this.f16109n;
        if (c2269c != null && c2269c.f25168q && isEnabled() && this.f16119x != z5) {
            this.f16119x = z5;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z6 = this.f16119x;
                if (!materialButtonToggleGroup.f16128p) {
                    materialButtonToggleGroup.b(getId(), z6);
                }
            }
            if (!this.f16120y) {
                this.f16120y = true;
                Iterator it = this.f16110o.iterator();
                if (!it.hasNext()) {
                    this.f16120y = false;
                    return;
                }
                throw AbstractC1854a.m(it);
            }
        }
    }

    public void setCornerRadius(int i6) {
        if (a()) {
            C2269c c2269c = this.f16109n;
            if (!c2269c.f25167p || c2269c.g != i6) {
                c2269c.g = i6;
                c2269c.f25167p = true;
                float f6 = i6;
                j e = c2269c.f25155b.e();
                e.e = new P2.a(f6);
                e.f2447f = new P2.a(f6);
                e.g = new P2.a(f6);
                e.f2448h = new P2.a(f6);
                c2269c.c(e.a());
            }
        }
    }

    public void setCornerRadiusResource(int i6) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i6));
        }
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        if (a()) {
            this.f16109n.b(false).j(f6);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f16114s != drawable) {
            this.f16114s = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i6) {
        if (this.f16121z != i6) {
            this.f16121z = i6;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i6) {
        if (this.f16118w != i6) {
            this.f16118w = i6;
            setCompoundDrawablePadding(i6);
        }
    }

    public void setIconResource(int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = c2.a.q(getContext(), i6);
        } else {
            drawable = null;
        }
        setIcon(drawable);
    }

    public void setIconSize(int i6) {
        if (i6 >= 0) {
            if (this.f16115t != i6) {
                this.f16115t = i6;
                c(true);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("iconSize cannot be less than 0");
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f16113r != colorStateList) {
            this.f16113r = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f16112q != mode) {
            this.f16112q = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i6) {
        setIconTint(c2.a.p(getContext(), i6));
    }

    public void setInsetBottom(int i6) {
        C2269c c2269c = this.f16109n;
        c2269c.d(c2269c.e, i6);
    }

    public void setInsetTop(int i6) {
        C2269c c2269c = this.f16109n;
        c2269c.d(i6, c2269c.f25158f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(InterfaceC2267a interfaceC2267a) {
        this.f16111p = interfaceC2267a;
    }

    @Override // android.view.View
    public void setPressed(boolean z5) {
        InterfaceC2267a interfaceC2267a = this.f16111p;
        if (interfaceC2267a != null) {
            ((MaterialButtonToggleGroup) ((androidx.media.j) interfaceC2267a).f6352l).invalidate();
        }
        super.setPressed(z5);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            C2269c c2269c = this.f16109n;
            if (c2269c.f25163l != colorStateList) {
                c2269c.f25163l = colorStateList;
                boolean z5 = C2269c.f25152t;
                MaterialButton materialButton = c2269c.f25154a;
                if (z5 && (materialButton.getBackground() instanceof RippleDrawable)) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(c.a(colorStateList));
                } else if (!z5 && (materialButton.getBackground() instanceof N2.b)) {
                    ((N2.b) materialButton.getBackground()).setTintList(c.a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i6) {
        if (a()) {
            setRippleColor(c2.a.p(getContext(), i6));
        }
    }

    @Override // P2.v
    public void setShapeAppearanceModel(k kVar) {
        if (a()) {
            this.f16109n.c(kVar);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    public void setShouldDrawSurfaceColorStroke(boolean z5) {
        if (a()) {
            C2269c c2269c = this.f16109n;
            c2269c.f25165n = z5;
            c2269c.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            C2269c c2269c = this.f16109n;
            if (c2269c.f25162k != colorStateList) {
                c2269c.f25162k = colorStateList;
                c2269c.f();
            }
        }
    }

    public void setStrokeColorResource(int i6) {
        if (a()) {
            setStrokeColor(c2.a.p(getContext(), i6));
        }
    }

    public void setStrokeWidth(int i6) {
        if (a()) {
            C2269c c2269c = this.f16109n;
            if (c2269c.f25159h != i6) {
                c2269c.f25159h = i6;
                c2269c.f();
            }
        }
    }

    public void setStrokeWidthResource(int i6) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i6));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (a()) {
            C2269c c2269c = this.f16109n;
            if (c2269c.f25161j != colorStateList) {
                c2269c.f25161j = colorStateList;
                if (c2269c.b(false) != null) {
                    c2269c.b(false).setTintList(c2269c.f25161j);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintList(colorStateList);
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (a()) {
            C2269c c2269c = this.f16109n;
            if (c2269c.f25160i != mode) {
                c2269c.f25160i = mode;
                if (c2269c.b(false) != null && c2269c.f25160i != null) {
                    c2269c.b(false).setTintMode(c2269c.f25160i);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintMode(mode);
    }

    @Override // android.view.View
    public void setTextAlignment(int i6) {
        super.setTextAlignment(i6);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f16119x);
    }
}
