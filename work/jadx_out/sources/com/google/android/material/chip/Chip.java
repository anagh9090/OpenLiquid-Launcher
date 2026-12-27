package com.google.android.material.chip;

import B2.b;
import B2.c;
import B2.d;
import B2.e;
import B2.f;
import I2.A;
import I2.C;
import I2.InterfaceC0063g;
import I2.h;
import M.g;
import O.I;
import O.S;
import P2.k;
import P2.v;
import U2.a;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.support.v4.media.session.i;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.google.android.gms.internal.ads.C0898l7;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import s2.AbstractC2111a;
import t2.C2129c;

/* loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements e, v, h {

    /* renamed from: H, reason: collision with root package name */
    public static final Rect f16133H = new Rect();

    /* renamed from: I, reason: collision with root package name */
    public static final int[] f16134I = {R.attr.state_selected};

    /* renamed from: J, reason: collision with root package name */
    public static final int[] f16135J = {R.attr.state_checkable};

    /* renamed from: A, reason: collision with root package name */
    public int f16136A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f16137B;

    /* renamed from: C, reason: collision with root package name */
    public final d f16138C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f16139D;

    /* renamed from: E, reason: collision with root package name */
    public final Rect f16140E;

    /* renamed from: F, reason: collision with root package name */
    public final RectF f16141F;

    /* renamed from: G, reason: collision with root package name */
    public final b f16142G;

    /* renamed from: o, reason: collision with root package name */
    public f f16143o;

    /* renamed from: p, reason: collision with root package name */
    public InsetDrawable f16144p;

    /* renamed from: q, reason: collision with root package name */
    public RippleDrawable f16145q;

    /* renamed from: r, reason: collision with root package name */
    public View.OnClickListener f16146r;

    /* renamed from: s, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f16147s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC0063g f16148t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f16149u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f16150v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f16151w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f16152x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f16153y;

    /* renamed from: z, reason: collision with root package name */
    public int f16154z;

    public Chip(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, com.google.android.renderscript.R.attr.chipStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.google.android.renderscript.R.attr.chipStyle);
        M2.d dVar;
        int resourceId;
        this.f16140E = new Rect();
        this.f16141F = new RectF();
        this.f16142G = new b(0, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") == null) {
                    if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") == null) {
                        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") == null) {
                            if (attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) == 1) {
                                attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
                            } else {
                                throw new UnsupportedOperationException("Chip does not support multi-line text");
                            }
                        } else {
                            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                        }
                    } else {
                        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                    }
                } else {
                    throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
                }
            } else {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
        }
        f fVar = new f(context2, attributeSet);
        int[] iArr = AbstractC2111a.f24008c;
        TypedArray g = C.g(fVar.f520o0, attributeSet, iArr, com.google.android.renderscript.R.attr.chipStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        fVar.f495O0 = g.hasValue(37);
        Context context3 = fVar.f520o0;
        ColorStateList v5 = e5.b.v(context3, g, 24);
        if (fVar.f480H != v5) {
            fVar.f480H = v5;
            fVar.onStateChange(fVar.getState());
        }
        ColorStateList v6 = e5.b.v(context3, g, 11);
        if (fVar.f482I != v6) {
            fVar.f482I = v6;
            fVar.onStateChange(fVar.getState());
        }
        float dimension = g.getDimension(19, 0.0f);
        if (fVar.f484J != dimension) {
            fVar.f484J = dimension;
            fVar.invalidateSelf();
            fVar.v();
        }
        if (g.hasValue(12)) {
            fVar.B(g.getDimension(12, 0.0f));
        }
        fVar.G(e5.b.v(context3, g, 22));
        fVar.H(g.getDimension(23, 0.0f));
        fVar.Q(e5.b.v(context3, g, 36));
        String text = g.getText(5);
        text = text == null ? "" : text;
        boolean equals = TextUtils.equals(fVar.f494O, text);
        A a6 = fVar.f526u0;
        if (!equals) {
            fVar.f494O = text;
            a6.f1546d = true;
            fVar.invalidateSelf();
            fVar.v();
        }
        if (g.hasValue(0) && (resourceId = g.getResourceId(0, 0)) != 0) {
            dVar = new M2.d(context3, resourceId);
        } else {
            dVar = null;
        }
        dVar.f2118k = g.getDimension(1, dVar.f2118k);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 23) {
            dVar.f2117j = e5.b.v(context3, g, 2);
        }
        a6.b(dVar, context3);
        int i7 = g.getInt(3, 0);
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3) {
                    fVar.f489L0 = TextUtils.TruncateAt.END;
                }
            } else {
                fVar.f489L0 = TextUtils.TruncateAt.MIDDLE;
            }
        } else {
            fVar.f489L0 = TextUtils.TruncateAt.START;
        }
        fVar.F(g.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            fVar.F(g.getBoolean(15, false));
        }
        fVar.C(e5.b.z(context3, g, 14));
        if (g.hasValue(17)) {
            fVar.E(e5.b.v(context3, g, 17));
        }
        fVar.D(g.getDimension(16, -1.0f));
        fVar.N(g.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            fVar.N(g.getBoolean(26, false));
        }
        fVar.I(e5.b.z(context3, g, 25));
        fVar.M(e5.b.v(context3, g, 30));
        fVar.K(g.getDimension(28, 0.0f));
        fVar.x(g.getBoolean(6, false));
        fVar.A(g.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            fVar.A(g.getBoolean(8, false));
        }
        fVar.y(e5.b.z(context3, g, 7));
        if (g.hasValue(9)) {
            fVar.z(e5.b.v(context3, g, 9));
        }
        fVar.f511e0 = C2129c.a(context3, g, 39);
        fVar.f0 = C2129c.a(context3, g, 33);
        float dimension2 = g.getDimension(21, 0.0f);
        if (fVar.f512g0 != dimension2) {
            fVar.f512g0 = dimension2;
            fVar.invalidateSelf();
            fVar.v();
        }
        fVar.P(g.getDimension(35, 0.0f));
        fVar.O(g.getDimension(34, 0.0f));
        float dimension3 = g.getDimension(41, 0.0f);
        if (fVar.f515j0 != dimension3) {
            fVar.f515j0 = dimension3;
            fVar.invalidateSelf();
            fVar.v();
        }
        float dimension4 = g.getDimension(40, 0.0f);
        if (fVar.f516k0 != dimension4) {
            fVar.f516k0 = dimension4;
            fVar.invalidateSelf();
            fVar.v();
        }
        fVar.L(g.getDimension(29, 0.0f));
        fVar.J(g.getDimension(27, 0.0f));
        float dimension5 = g.getDimension(13, 0.0f);
        if (fVar.f519n0 != dimension5) {
            fVar.f519n0 = dimension5;
            fVar.invalidateSelf();
            fVar.v();
        }
        fVar.f493N0 = g.getDimensionPixelSize(4, Integer.MAX_VALUE);
        g.recycle();
        C.a(context2, attributeSet, com.google.android.renderscript.R.attr.chipStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Chip_Action);
        C.b(context2, attributeSet, iArr, com.google.android.renderscript.R.attr.chipStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.google.android.renderscript.R.attr.chipStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Chip_Action);
        this.f16153y = obtainStyledAttributes.getBoolean(32, false);
        this.f16136A = (int) Math.ceil(obtainStyledAttributes.getDimension(20, (float) Math.ceil(C.d(getContext(), 48))));
        obtainStyledAttributes.recycle();
        setChipDrawable(fVar);
        fVar.j(I.e(this));
        C.a(context2, attributeSet, com.google.android.renderscript.R.attr.chipStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Chip_Action);
        C.b(context2, attributeSet, iArr, com.google.android.renderscript.R.attr.chipStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.google.android.renderscript.R.attr.chipStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Chip_Action);
        if (i6 < 23) {
            setTextColor(e5.b.v(context2, obtainStyledAttributes2, 2));
        }
        boolean hasValue = obtainStyledAttributes2.hasValue(37);
        obtainStyledAttributes2.recycle();
        this.f16138C = new d(this, this);
        e();
        if (!hasValue) {
            setOutlineProvider(new c(0, this));
        }
        setChecked(this.f16149u);
        setText(fVar.f494O);
        setEllipsize(fVar.f489L0);
        h();
        if (!this.f16143o.f491M0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.f16153y) {
            setMinHeight(this.f16136A);
        }
        this.f16154z = getLayoutDirection();
        super.setOnCheckedChangeListener(new T3.e(2, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.f16141F;
        rectF.setEmpty();
        if (d() && this.f16146r != null) {
            f fVar = this.f16143o;
            Rect bounds = fVar.getBounds();
            rectF.setEmpty();
            if (fVar.T()) {
                float f6 = fVar.f519n0 + fVar.f518m0 + fVar.f505Y + fVar.f517l0 + fVar.f516k0;
                if (i.p(fVar) == 0) {
                    float f7 = bounds.right;
                    rectF.right = f7;
                    rectF.left = f7 - f6;
                } else {
                    float f8 = bounds.left;
                    rectF.left = f8;
                    rectF.right = f8 + f6;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i6 = (int) closeIconTouchBounds.left;
        int i7 = (int) closeIconTouchBounds.top;
        int i8 = (int) closeIconTouchBounds.right;
        int i9 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f16140E;
        rect.set(i6, i7, i8, i9);
        return rect;
    }

    private M2.d getTextAppearance() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f526u0.f1547f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z5) {
        if (this.f16151w != z5) {
            this.f16151w = z5;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z5) {
        if (this.f16150v != z5) {
            this.f16150v = z5;
            refreshDrawableState();
        }
    }

    public final void c(int i6) {
        int i7;
        int i8;
        this.f16136A = i6;
        if (!this.f16153y) {
            InsetDrawable insetDrawable = this.f16144p;
            if (insetDrawable != null) {
                if (insetDrawable != null) {
                    this.f16144p = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
            f();
            return;
        }
        int max = Math.max(0, i6 - ((int) this.f16143o.f484J));
        int max2 = Math.max(0, i6 - this.f16143o.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            InsetDrawable insetDrawable2 = this.f16144p;
            if (insetDrawable2 != null) {
                if (insetDrawable2 != null) {
                    this.f16144p = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
            f();
            return;
        }
        if (max2 > 0) {
            i7 = max2 / 2;
        } else {
            i7 = 0;
        }
        if (max > 0) {
            i8 = max / 2;
        } else {
            i8 = 0;
        }
        if (this.f16144p != null) {
            Rect rect = new Rect();
            this.f16144p.getPadding(rect);
            if (rect.top == i8 && rect.bottom == i8 && rect.left == i7 && rect.right == i7) {
                f();
                return;
            }
        }
        if (getMinHeight() != i6) {
            setMinHeight(i6);
        }
        if (getMinWidth() != i6) {
            setMinWidth(i6);
        }
        this.f16144p = new InsetDrawable((Drawable) this.f16143o, i7, i8, i7, i8);
        f();
    }

    public final boolean d() {
        f fVar = this.f16143o;
        if (fVar != null) {
            Object obj = fVar.f502V;
            if (obj != null) {
                if (obj instanceof I.c) {
                    obj = ((I.d) ((I.c) obj)).f1521p;
                }
            } else {
                obj = null;
            }
            if (obj != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!this.f16139D) {
            return super.dispatchHoverEvent(motionEvent);
        }
        if (!this.f16138C.v(motionEvent) && !super.dispatchHoverEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f16139D) {
            return super.dispatchKeyEvent(keyEvent);
        }
        d dVar = this.f16138C;
        dVar.getClass();
        boolean z5 = false;
        int i6 = 0;
        z5 = false;
        z5 = false;
        z5 = false;
        z5 = false;
        z5 = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i7 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case C0898l7.zzm /* 21 */:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode != 19) {
                                    if (keyCode != 21) {
                                        if (keyCode != 22) {
                                            i7 = 130;
                                        }
                                    } else {
                                        i7 = 17;
                                    }
                                } else {
                                    i7 = 33;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z6 = false;
                                while (i6 < repeatCount && dVar.y(i7, null)) {
                                    i6++;
                                    z6 = true;
                                }
                                z5 = z6;
                                break;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i8 = dVar.f3607v;
                    if (i8 != Integer.MIN_VALUE) {
                        dVar.A(i8, 16);
                    }
                    z5 = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                z5 = dVar.y(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                z5 = dVar.y(1, null);
            }
        }
        if (z5 && dVar.f3607v != Integer.MIN_VALUE) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [int, boolean] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i6;
        super.drawableStateChanged();
        f fVar = this.f16143o;
        boolean z5 = false;
        if (fVar != null && f.u(fVar.f502V)) {
            f fVar2 = this.f16143o;
            ?? isEnabled = isEnabled();
            int i7 = isEnabled;
            if (this.f16152x) {
                i7 = isEnabled + 1;
            }
            int i8 = i7;
            if (this.f16151w) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (this.f16150v) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (isChecked()) {
                i10 = i9 + 1;
            }
            int[] iArr = new int[i10];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i6 = 1;
            } else {
                i6 = 0;
            }
            if (this.f16152x) {
                iArr[i6] = 16842908;
                i6++;
            }
            if (this.f16151w) {
                iArr[i6] = 16843623;
                i6++;
            }
            if (this.f16150v) {
                iArr[i6] = 16842919;
                i6++;
            }
            if (isChecked()) {
                iArr[i6] = 16842913;
            }
            if (!Arrays.equals(fVar2.f483I0, iArr)) {
                fVar2.f483I0 = iArr;
                if (fVar2.T()) {
                    z5 = fVar2.w(fVar2.getState(), iArr);
                }
            }
        }
        if (z5) {
            invalidate();
        }
    }

    public final void e() {
        f fVar;
        if (d() && (fVar = this.f16143o) != null && fVar.f501U && this.f16146r != null) {
            S.p(this, this.f16138C);
            this.f16139D = true;
        } else {
            S.p(this, null);
            this.f16139D = false;
        }
    }

    public final void f() {
        this.f16145q = new RippleDrawable(N2.c.a(this.f16143o.f492N), getBackgroundDrawable(), null);
        this.f16143o.getClass();
        RippleDrawable rippleDrawable = this.f16145q;
        WeakHashMap weakHashMap = S.f2213a;
        setBackground(rippleDrawable);
        g();
    }

    public final void g() {
        f fVar;
        if (!TextUtils.isEmpty(getText()) && (fVar = this.f16143o) != null) {
            int r5 = (int) (fVar.r() + fVar.f519n0 + fVar.f516k0);
            f fVar2 = this.f16143o;
            int q5 = (int) (fVar2.q() + fVar2.f512g0 + fVar2.f515j0);
            if (this.f16144p != null) {
                Rect rect = new Rect();
                this.f16144p.getPadding(rect);
                q5 += rect.left;
                r5 += rect.right;
            }
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            WeakHashMap weakHashMap = S.f2213a;
            setPaddingRelative(q5, paddingTop, r5, paddingBottom);
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f16137B)) {
            return this.f16137B;
        }
        f fVar = this.f16143o;
        if (fVar != null && fVar.f507a0) {
            ViewParent parent = getParent();
            if ((parent instanceof ChipGroup) && ((ChipGroup) parent).f16158r.f1557k) {
                return "android.widget.RadioButton";
            }
            return "android.widget.CompoundButton";
        }
        if (isClickable()) {
            return "android.widget.Button";
        }
        return "android.view.View";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f16144p;
        if (insetDrawable == null) {
            return this.f16143o;
        }
        return insetDrawable;
    }

    public Drawable getCheckedIcon() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f509c0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f510d0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f482I;
        }
        return null;
    }

    public float getChipCornerRadius() {
        f fVar = this.f16143o;
        if (fVar == null) {
            return 0.0f;
        }
        return Math.max(0.0f, fVar.s());
    }

    public Drawable getChipDrawable() {
        return this.f16143o;
    }

    public float getChipEndPadding() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f519n0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        f fVar = this.f16143o;
        if (fVar == null || (drawable = fVar.f497Q) == 0) {
            return null;
        }
        if (drawable instanceof I.c) {
            return ((I.d) ((I.c) drawable)).f1521p;
        }
        return drawable;
    }

    public float getChipIconSize() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f499S;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f498R;
        }
        return null;
    }

    public float getChipMinHeight() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f484J;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f512g0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f488L;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f490M;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        f fVar = this.f16143o;
        if (fVar == null || (drawable = fVar.f502V) == 0) {
            return null;
        }
        if (drawable instanceof I.c) {
            return ((I.d) ((I.c) drawable)).f1521p;
        }
        return drawable;
    }

    public CharSequence getCloseIconContentDescription() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f506Z;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f518m0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f505Y;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f517l0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f504X;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f489L0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f16139D) {
            d dVar = this.f16138C;
            if (dVar.f3607v == 1 || dVar.f3606u == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public C2129c getHideMotionSpec() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f0;
        }
        return null;
    }

    public float getIconEndPadding() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f514i0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f513h0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f492N;
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        return this.f16143o.f2426k.f2404a;
    }

    public C2129c getShowMotionSpec() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f511e0;
        }
        return null;
    }

    public float getTextEndPadding() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f516k0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        f fVar = this.f16143o;
        if (fVar != null) {
            return fVar.f515j0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        f fVar = this.f16143o;
        if (fVar != null) {
            paint.drawableState = fVar.getState();
        }
        M2.d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f16142G);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e5.b.O(this, this.f16143o);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f16134I);
        }
        f fVar = this.f16143o;
        if (fVar != null && fVar.f507a0) {
            View.mergeDrawableStates(onCreateDrawableState, f16135J);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z5, int i6, Rect rect) {
        super.onFocusChanged(z5, i6, rect);
        if (this.f16139D) {
            d dVar = this.f16138C;
            int i7 = dVar.f3607v;
            if (i7 != Integer.MIN_VALUE) {
                dVar.t(i7);
            }
            if (z5) {
                dVar.y(i6, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                setCloseIconHovered(false);
            }
        } else {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z5;
        int i6;
        int intValue;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        f fVar = this.f16143o;
        int i7 = 0;
        if (fVar != null && fVar.f507a0) {
            z5 = true;
        } else {
            z5 = false;
        }
        accessibilityNodeInfo.setCheckable(z5);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.f1617m) {
                int i8 = 0;
                while (true) {
                    if (i7 < chipGroup.getChildCount()) {
                        if (chipGroup.getChildAt(i7) instanceof Chip) {
                            if (((Chip) chipGroup.getChildAt(i7)) == this) {
                                break;
                            } else {
                                i8++;
                            }
                        }
                        i7++;
                    } else {
                        i8 = -1;
                        break;
                    }
                }
                i6 = i8;
            } else {
                i6 = -1;
            }
            Object tag = getTag(com.google.android.renderscript.R.id.row_index_key);
            if (!(tag instanceof Integer)) {
                intValue = -1;
            } else {
                intValue = ((Integer) tag).intValue();
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) R0.f.z(intValue, 1, i6, 1, false, isChecked()).f2873l);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i6) {
        PointerIcon systemIcon;
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            systemIcon = PointerIcon.getSystemIcon(getContext(), 1002);
            return systemIcon;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        if (this.f16154z != i6) {
            this.f16154z = i6;
            g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        int actionMasked = motionEvent.getActionMasked();
        boolean contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f16150v) {
                        if (!contains) {
                            setCloseIconPressed(false);
                        }
                        z5 = true;
                    }
                }
                z5 = false;
            } else if (this.f16150v) {
                playSoundEffect(0);
                View.OnClickListener onClickListener = this.f16146r;
                if (onClickListener != null) {
                    onClickListener.onClick(this);
                }
                if (this.f16139D) {
                    this.f16138C.G(1, 1);
                }
                z5 = true;
                setCloseIconPressed(false);
            }
            z5 = false;
            setCloseIconPressed(false);
        } else {
            if (contains) {
                setCloseIconPressed(true);
                z5 = true;
            }
            z5 = false;
        }
        if (!z5 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f16137B = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable != getBackgroundDrawable() && drawable != this.f16145q) {
            return;
        }
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != getBackgroundDrawable() && drawable != this.f16145q) {
            return;
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i6) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
    }

    public void setCheckable(boolean z5) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.x(z5);
        }
    }

    public void setCheckableResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.x(fVar.f520o0.getResources().getBoolean(i6));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        f fVar = this.f16143o;
        if (fVar == null) {
            this.f16149u = z5;
        } else if (fVar.f507a0) {
            super.setChecked(z5);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.y(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z5) {
        setCheckedIconVisible(z5);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i6) {
        setCheckedIconVisible(i6);
    }

    public void setCheckedIconResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.y(c2.a.q(fVar.f520o0, i6));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.z(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.z(c2.a.p(fVar.f520o0, i6));
        }
    }

    public void setCheckedIconVisible(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.A(fVar.f520o0.getResources().getBoolean(i6));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        f fVar = this.f16143o;
        if (fVar != null && fVar.f482I != colorStateList) {
            fVar.f482I = colorStateList;
            fVar.onStateChange(fVar.getState());
        }
    }

    public void setChipBackgroundColorResource(int i6) {
        ColorStateList p5;
        f fVar = this.f16143o;
        if (fVar != null && fVar.f482I != (p5 = c2.a.p(fVar.f520o0, i6))) {
            fVar.f482I = p5;
            fVar.onStateChange(fVar.getState());
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.B(f6);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.B(fVar.f520o0.getResources().getDimension(i6));
        }
    }

    public void setChipDrawable(f fVar) {
        f fVar2 = this.f16143o;
        if (fVar2 != fVar) {
            if (fVar2 != null) {
                fVar2.f487K0 = new WeakReference(null);
            }
            this.f16143o = fVar;
            fVar.f491M0 = false;
            fVar.f487K0 = new WeakReference(this);
            c(this.f16136A);
        }
    }

    public void setChipEndPadding(float f6) {
        f fVar = this.f16143o;
        if (fVar != null && fVar.f519n0 != f6) {
            fVar.f519n0 = f6;
            fVar.invalidateSelf();
            fVar.v();
        }
    }

    public void setChipEndPaddingResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            float dimension = fVar.f520o0.getResources().getDimension(i6);
            if (fVar.f519n0 != dimension) {
                fVar.f519n0 = dimension;
                fVar.invalidateSelf();
                fVar.v();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.C(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z5) {
        setChipIconVisible(z5);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i6) {
        setChipIconVisible(i6);
    }

    public void setChipIconResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.C(c2.a.q(fVar.f520o0, i6));
        }
    }

    public void setChipIconSize(float f6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.D(f6);
        }
    }

    public void setChipIconSizeResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.D(fVar.f520o0.getResources().getDimension(i6));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.E(colorStateList);
        }
    }

    public void setChipIconTintResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.E(c2.a.p(fVar.f520o0, i6));
        }
    }

    public void setChipIconVisible(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.F(fVar.f520o0.getResources().getBoolean(i6));
        }
    }

    public void setChipMinHeight(float f6) {
        f fVar = this.f16143o;
        if (fVar != null && fVar.f484J != f6) {
            fVar.f484J = f6;
            fVar.invalidateSelf();
            fVar.v();
        }
    }

    public void setChipMinHeightResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            float dimension = fVar.f520o0.getResources().getDimension(i6);
            if (fVar.f484J != dimension) {
                fVar.f484J = dimension;
                fVar.invalidateSelf();
                fVar.v();
            }
        }
    }

    public void setChipStartPadding(float f6) {
        f fVar = this.f16143o;
        if (fVar != null && fVar.f512g0 != f6) {
            fVar.f512g0 = f6;
            fVar.invalidateSelf();
            fVar.v();
        }
    }

    public void setChipStartPaddingResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            float dimension = fVar.f520o0.getResources().getDimension(i6);
            if (fVar.f512g0 != dimension) {
                fVar.f512g0 = dimension;
                fVar.invalidateSelf();
                fVar.v();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.G(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.G(c2.a.p(fVar.f520o0, i6));
        }
    }

    public void setChipStrokeWidth(float f6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.H(f6);
        }
    }

    public void setChipStrokeWidthResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.H(fVar.f520o0.getResources().getDimension(i6));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i6) {
        setText(getResources().getString(i6));
    }

    public void setCloseIcon(Drawable drawable) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.I(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        M.b bVar;
        f fVar = this.f16143o;
        if (fVar != null && fVar.f506Z != charSequence) {
            String str = M.b.f2079b;
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                bVar = M.b.e;
            } else {
                bVar = M.b.f2081d;
            }
            bVar.getClass();
            M.f fVar2 = g.f2090a;
            fVar.f506Z = bVar.c(charSequence);
            fVar.invalidateSelf();
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z5) {
        setCloseIconVisible(z5);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i6) {
        setCloseIconVisible(i6);
    }

    public void setCloseIconEndPadding(float f6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.J(f6);
        }
    }

    public void setCloseIconEndPaddingResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.J(fVar.f520o0.getResources().getDimension(i6));
        }
    }

    public void setCloseIconResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.I(c2.a.q(fVar.f520o0, i6));
        }
        e();
    }

    public void setCloseIconSize(float f6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.K(f6);
        }
    }

    public void setCloseIconSizeResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.K(fVar.f520o0.getResources().getDimension(i6));
        }
    }

    public void setCloseIconStartPadding(float f6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.L(f6);
        }
    }

    public void setCloseIconStartPaddingResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.L(fVar.f520o0.getResources().getDimension(i6));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.M(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.M(c2.a.p(fVar.f520o0, i6));
        }
    }

    public void setCloseIconVisible(int i6) {
        setCloseIconVisible(getResources().getBoolean(i6));
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable == null) {
            if (drawable3 == null) {
                super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
                return;
            }
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable == null) {
            if (drawable3 == null) {
                super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
                return;
            }
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i8 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i6, i7, i8, i9);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i8 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i6, i7, i8, i9);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.j(f6);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f16143o != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                f fVar = this.f16143o;
                if (fVar != null) {
                    fVar.f489L0 = truncateAt;
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z5) {
        this.f16153y = z5;
        c(this.f16136A);
    }

    @Override // android.widget.TextView
    public void setGravity(int i6) {
        if (i6 != 8388627) {
            return;
        }
        super.setGravity(i6);
    }

    public void setHideMotionSpec(C2129c c2129c) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.f0 = c2129c;
        }
    }

    public void setHideMotionSpecResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.f0 = C2129c.b(fVar.f520o0, i6);
        }
    }

    public void setIconEndPadding(float f6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.O(f6);
        }
    }

    public void setIconEndPaddingResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.O(fVar.f520o0.getResources().getDimension(i6));
        }
    }

    public void setIconStartPadding(float f6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.P(f6);
        }
    }

    public void setIconStartPaddingResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.P(fVar.f520o0.getResources().getDimension(i6));
        }
    }

    @Override // I2.h
    public void setInternalOnCheckedChangeListener(InterfaceC0063g interfaceC0063g) {
        this.f16148t = interfaceC0063g;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i6) {
        if (this.f16143o == null) {
            return;
        }
        super.setLayoutDirection(i6);
    }

    @Override // android.widget.TextView
    public void setLines(int i6) {
        if (i6 <= 1) {
            super.setLines(i6);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i6) {
        if (i6 <= 1) {
            super.setMaxLines(i6);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i6) {
        super.setMaxWidth(i6);
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.f493N0 = i6;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i6) {
        if (i6 <= 1) {
            super.setMinLines(i6);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f16147s = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f16146r = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.Q(colorStateList);
        }
        this.f16143o.getClass();
        f();
    }

    public void setRippleColorResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.Q(c2.a.p(fVar.f520o0, i6));
            this.f16143o.getClass();
            f();
        }
    }

    @Override // P2.v
    public void setShapeAppearanceModel(k kVar) {
        this.f16143o.setShapeAppearanceModel(kVar);
    }

    public void setShowMotionSpec(C2129c c2129c) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.f511e0 = c2129c;
        }
    }

    public void setShowMotionSpecResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.f511e0 = C2129c.b(fVar.f520o0, i6);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z5) {
        if (z5) {
            super.setSingleLine(z5);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        CharSequence charSequence2;
        f fVar = this.f16143o;
        if (fVar != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            if (fVar.f491M0) {
                charSequence2 = null;
            } else {
                charSequence2 = charSequence;
            }
            super.setText(charSequence2, bufferType);
            f fVar2 = this.f16143o;
            if (fVar2 != null && !TextUtils.equals(fVar2.f494O, charSequence)) {
                fVar2.f494O = charSequence;
                fVar2.f526u0.f1546d = true;
                fVar2.invalidateSelf();
                fVar2.v();
            }
        }
    }

    public void setTextAppearance(M2.d dVar) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.f526u0.b(dVar, fVar.f520o0);
        }
        h();
    }

    public void setTextAppearanceResource(int i6) {
        setTextAppearance(getContext(), i6);
    }

    public void setTextEndPadding(float f6) {
        f fVar = this.f16143o;
        if (fVar != null && fVar.f516k0 != f6) {
            fVar.f516k0 = f6;
            fVar.invalidateSelf();
            fVar.v();
        }
    }

    public void setTextEndPaddingResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            float dimension = fVar.f520o0.getResources().getDimension(i6);
            if (fVar.f516k0 != dimension) {
                fVar.f516k0 = dimension;
                fVar.invalidateSelf();
                fVar.v();
            }
        }
    }

    public void setTextStartPadding(float f6) {
        f fVar = this.f16143o;
        if (fVar != null && fVar.f515j0 != f6) {
            fVar.f515j0 = f6;
            fVar.invalidateSelf();
            fVar.v();
        }
    }

    public void setTextStartPaddingResource(int i6) {
        f fVar = this.f16143o;
        if (fVar != null) {
            float dimension = fVar.f520o0.getResources().getDimension(i6);
            if (fVar.f515j0 != dimension) {
                fVar.f515j0 = dimension;
                fVar.invalidateSelf();
                fVar.v();
            }
        }
    }

    public void setCloseIconVisible(boolean z5) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.N(z5);
        }
        e();
    }

    public void setCheckedIconVisible(boolean z5) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.A(z5);
        }
    }

    public void setChipIconVisible(boolean z5) {
        f fVar = this.f16143o;
        if (fVar != null) {
            fVar.F(z5);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        f fVar = this.f16143o;
        if (fVar != null) {
            Context context2 = fVar.f520o0;
            fVar.f526u0.b(new M2.d(context2, i6), context2);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i6) {
        super.setTextAppearance(i6);
        f fVar = this.f16143o;
        if (fVar != null) {
            Context context = fVar.f520o0;
            fVar.f526u0.b(new M2.d(context, i6), context);
        }
        h();
    }
}
