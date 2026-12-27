package androidx.appcompat.widget;

import B0.C0002c;
import O.D;
import O.S;
import Z.h;
import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.media.session.i;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.bumptech.glide.d;
import f.AbstractC1735a;
import g2.e;
import j.C1840a;
import java.util.WeakHashMap;
import m.AbstractC1905b0;
import m.C1945y;
import m.E0;
import m.O;
import m.T0;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: d0, reason: collision with root package name */
    public static final C0002c f5204d0 = new C0002c(7, Float.class, "thumbPos");

    /* renamed from: e0, reason: collision with root package name */
    public static final int[] f5205e0 = {R.attr.state_checked};

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f5206A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f5207B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f5208C;

    /* renamed from: D, reason: collision with root package name */
    public int f5209D;

    /* renamed from: E, reason: collision with root package name */
    public final int f5210E;

    /* renamed from: F, reason: collision with root package name */
    public float f5211F;

    /* renamed from: G, reason: collision with root package name */
    public float f5212G;

    /* renamed from: H, reason: collision with root package name */
    public final VelocityTracker f5213H;

    /* renamed from: I, reason: collision with root package name */
    public final int f5214I;

    /* renamed from: J, reason: collision with root package name */
    public float f5215J;

    /* renamed from: K, reason: collision with root package name */
    public int f5216K;

    /* renamed from: L, reason: collision with root package name */
    public int f5217L;

    /* renamed from: M, reason: collision with root package name */
    public int f5218M;

    /* renamed from: N, reason: collision with root package name */
    public int f5219N;

    /* renamed from: O, reason: collision with root package name */
    public int f5220O;

    /* renamed from: P, reason: collision with root package name */
    public int f5221P;

    /* renamed from: Q, reason: collision with root package name */
    public int f5222Q;

    /* renamed from: R, reason: collision with root package name */
    public final TextPaint f5223R;

    /* renamed from: S, reason: collision with root package name */
    public final ColorStateList f5224S;

    /* renamed from: T, reason: collision with root package name */
    public StaticLayout f5225T;

    /* renamed from: U, reason: collision with root package name */
    public StaticLayout f5226U;

    /* renamed from: V, reason: collision with root package name */
    public final C1840a f5227V;

    /* renamed from: W, reason: collision with root package name */
    public ObjectAnimator f5228W;

    /* renamed from: a0, reason: collision with root package name */
    public C1945y f5229a0;

    /* renamed from: b0, reason: collision with root package name */
    public h f5230b0;

    /* renamed from: c0, reason: collision with root package name */
    public final Rect f5231c0;

    /* renamed from: k, reason: collision with root package name */
    public Drawable f5232k;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f5233l;

    /* renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f5234m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f5235n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5236o;

    /* renamed from: p, reason: collision with root package name */
    public Drawable f5237p;

    /* renamed from: q, reason: collision with root package name */
    public ColorStateList f5238q;

    /* renamed from: r, reason: collision with root package name */
    public PorterDuff.Mode f5239r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5240s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5241t;

    /* renamed from: u, reason: collision with root package name */
    public int f5242u;

    /* renamed from: v, reason: collision with root package name */
    public int f5243v;

    /* renamed from: w, reason: collision with root package name */
    public int f5244w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f5245x;

    /* renamed from: y, reason: collision with root package name */
    public CharSequence f5246y;

    /* renamed from: z, reason: collision with root package name */
    public CharSequence f5247z;

    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.Object, j.a] */
    public SwitchCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.google.android.renderscript.R.attr.switchStyle);
        Typeface typeface;
        Typeface create;
        int i6;
        int resourceId;
        this.f5233l = null;
        this.f5234m = null;
        this.f5235n = false;
        this.f5236o = false;
        this.f5238q = null;
        this.f5239r = null;
        this.f5240s = false;
        this.f5241t = false;
        this.f5213H = VelocityTracker.obtain();
        this.f5231c0 = new Rect();
        E0.a(getContext(), this);
        TextPaint textPaint = new TextPaint(1);
        this.f5223R = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = AbstractC1735a.f21349x;
        e E5 = e.E(context, attributeSet, iArr, com.google.android.renderscript.R.attr.switchStyle);
        S.o(this, context, iArr, attributeSet, (TypedArray) E5.f21498m, com.google.android.renderscript.R.attr.switchStyle);
        Drawable t5 = E5.t(2);
        this.f5232k = t5;
        if (t5 != null) {
            t5.setCallback(this);
        }
        Drawable t6 = E5.t(11);
        this.f5237p = t6;
        if (t6 != null) {
            t6.setCallback(this);
        }
        TypedArray typedArray = (TypedArray) E5.f21498m;
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f5208C = typedArray.getBoolean(3, true);
        this.f5242u = typedArray.getDimensionPixelSize(8, 0);
        this.f5243v = typedArray.getDimensionPixelSize(5, 0);
        this.f5244w = typedArray.getDimensionPixelSize(6, 0);
        this.f5245x = typedArray.getBoolean(4, false);
        ColorStateList s4 = E5.s(9);
        if (s4 != null) {
            this.f5233l = s4;
            this.f5235n = true;
        }
        PorterDuff.Mode d6 = AbstractC1905b0.d(typedArray.getInt(10, -1), null);
        if (this.f5234m != d6) {
            this.f5234m = d6;
            this.f5236o = true;
        }
        if (this.f5235n || this.f5236o) {
            a();
        }
        ColorStateList s5 = E5.s(12);
        if (s5 != null) {
            this.f5238q = s5;
            this.f5240s = true;
        }
        PorterDuff.Mode d7 = AbstractC1905b0.d(typedArray.getInt(13, -1), null);
        if (this.f5239r != d7) {
            this.f5239r = d7;
            this.f5241t = true;
        }
        if (this.f5240s || this.f5241t) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId2, AbstractC1735a.f21350y);
            ColorStateList colorStateList = (!obtainStyledAttributes.hasValue(3) || (resourceId = obtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = c2.a.p(context, resourceId)) == null) ? obtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.f5224S = colorStateList;
            } else {
                this.f5224S = getTextColors();
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f6 = dimensionPixelSize;
                if (f6 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f6);
                    requestLayout();
                }
            }
            int i7 = obtainStyledAttributes.getInt(1, -1);
            int i8 = obtainStyledAttributes.getInt(2, -1);
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        typeface = null;
                    } else {
                        typeface = Typeface.MONOSPACE;
                    }
                } else {
                    typeface = Typeface.SERIF;
                }
            } else {
                typeface = Typeface.SANS_SERIF;
            }
            if (i8 > 0) {
                if (typeface == null) {
                    create = Typeface.defaultFromStyle(i8);
                } else {
                    create = Typeface.create(typeface, i8);
                }
                setSwitchTypeface(create);
                if (create != null) {
                    i6 = create.getStyle();
                } else {
                    i6 = 0;
                }
                int i9 = (~i6) & i8;
                textPaint.setFakeBoldText((i9 & 1) != 0);
                textPaint.setTextSkewX((2 & i9) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (obtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                ?? obj = new Object();
                obj.f21869a = context2.getResources().getConfiguration().locale;
                this.f5227V = obj;
            } else {
                this.f5227V = null;
            }
            setTextOnInternal(this.f5246y);
            setTextOffInternal(this.f5206A);
            obtainStyledAttributes.recycle();
        }
        new O(this).d(attributeSet, com.google.android.renderscript.R.attr.switchStyle);
        E5.G();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f5210E = viewConfiguration.getScaledTouchSlop();
        this.f5214I = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, com.google.android.renderscript.R.attr.switchStyle);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private C1945y getEmojiTextViewHelper() {
        if (this.f5229a0 == null) {
            this.f5229a0 = new C1945y(this);
        }
        return this.f5229a0;
    }

    private boolean getTargetCheckedState() {
        if (this.f5215J > 0.5f) {
            return true;
        }
        return false;
    }

    private int getThumbOffset() {
        float f6;
        if (T0.a(this)) {
            f6 = 1.0f - this.f5215J;
        } else {
            f6 = this.f5215J;
        }
        return (int) ((f6 * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rect;
        Drawable drawable = this.f5237p;
        if (drawable != null) {
            Rect rect2 = this.f5231c0;
            drawable.getPadding(rect2);
            Drawable drawable2 = this.f5232k;
            if (drawable2 != null) {
                rect = AbstractC1905b0.c(drawable2);
            } else {
                rect = AbstractC1905b0.f22489c;
            }
            return ((((this.f5216K - this.f5218M) - rect2.left) - rect2.right) - rect.left) - rect.right;
        }
        return 0;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f5206A = charSequence;
        C1945y emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod Y5 = ((com.bumptech.glide.e) emojiTextViewHelper.f22660b.f1536l).Y(this.f5227V);
        if (Y5 != null) {
            charSequence = Y5.getTransformation(charSequence, this);
        }
        this.f5207B = charSequence;
        this.f5226U = null;
        if (this.f5208C) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f5246y = charSequence;
        C1945y emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod Y5 = ((com.bumptech.glide.e) emojiTextViewHelper.f22660b.f1536l).Y(this.f5227V);
        if (Y5 != null) {
            charSequence = Y5.getTransformation(charSequence, this);
        }
        this.f5247z = charSequence;
        this.f5225T = null;
        if (this.f5208C) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f5232k;
        if (drawable != null) {
            if (this.f5235n || this.f5236o) {
                Drawable mutate = i.R(drawable).mutate();
                this.f5232k = mutate;
                if (this.f5235n) {
                    mutate.setTintList(this.f5233l);
                }
                if (this.f5236o) {
                    this.f5232k.setTintMode(this.f5234m);
                }
                if (this.f5232k.isStateful()) {
                    this.f5232k.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f5237p;
        if (drawable != null) {
            if (this.f5240s || this.f5241t) {
                Drawable mutate = i.R(drawable).mutate();
                this.f5237p = mutate;
                if (this.f5240s) {
                    mutate.setTintList(this.f5238q);
                }
                if (this.f5241t) {
                    this.f5237p.setTintMode(this.f5239r);
                }
                if (this.f5237p.isStateful()) {
                    this.f5237p.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f5246y);
        setTextOffInternal(this.f5206A);
        requestLayout();
    }

    public final void d() {
        if (this.f5230b0 == null && ((com.bumptech.glide.e) this.f5229a0.f22660b.f1536l).N() && androidx.emoji2.text.h.f5959j != null) {
            androidx.emoji2.text.h a6 = androidx.emoji2.text.h.a();
            int b2 = a6.b();
            if (b2 == 3 || b2 == 0) {
                h hVar = new h(this);
                this.f5230b0 = hVar;
                a6.f(hVar);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Rect rect;
        int i6;
        int i7;
        int i8 = this.f5219N;
        int i9 = this.f5220O;
        int i10 = this.f5221P;
        int i11 = this.f5222Q;
        int thumbOffset = getThumbOffset() + i8;
        Drawable drawable = this.f5232k;
        if (drawable != null) {
            rect = AbstractC1905b0.c(drawable);
        } else {
            rect = AbstractC1905b0.f22489c;
        }
        Drawable drawable2 = this.f5237p;
        Rect rect2 = this.f5231c0;
        if (drawable2 != null) {
            drawable2.getPadding(rect2);
            int i12 = rect2.left;
            thumbOffset += i12;
            if (rect != null) {
                int i13 = rect.left;
                if (i13 > i12) {
                    i8 += i13 - i12;
                }
                int i14 = rect.top;
                int i15 = rect2.top;
                if (i14 > i15) {
                    i6 = (i14 - i15) + i9;
                } else {
                    i6 = i9;
                }
                int i16 = rect.right;
                int i17 = rect2.right;
                if (i16 > i17) {
                    i10 -= i16 - i17;
                }
                int i18 = rect.bottom;
                int i19 = rect2.bottom;
                if (i18 > i19) {
                    i7 = i11 - (i18 - i19);
                    this.f5237p.setBounds(i8, i6, i10, i7);
                }
            } else {
                i6 = i9;
            }
            i7 = i11;
            this.f5237p.setBounds(i8, i6, i10, i7);
        }
        Drawable drawable3 = this.f5232k;
        if (drawable3 != null) {
            drawable3.getPadding(rect2);
            int i20 = thumbOffset - rect2.left;
            int i21 = thumbOffset + this.f5218M + rect2.right;
            this.f5232k.setBounds(i20, i9, i21, i11);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i20, i9, i21, i11);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f6, float f7) {
        super.drawableHotspotChanged(f6, f7);
        Drawable drawable = this.f5232k;
        if (drawable != null) {
            drawable.setHotspot(f6, f7);
        }
        Drawable drawable2 = this.f5237p;
        if (drawable2 != null) {
            drawable2.setHotspot(f6, f7);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        boolean z5;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f5232k;
        if (drawable != null && drawable.isStateful()) {
            z5 = drawable.setState(drawableState);
        } else {
            z5 = false;
        }
        Drawable drawable2 = this.f5237p;
        if (drawable2 != null && drawable2.isStateful()) {
            z5 |= drawable2.setState(drawableState);
        }
        if (z5) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!T0.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f5216K;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingLeft + this.f5244w;
        }
        return compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (T0.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f5216K;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingRight + this.f5244w;
        }
        return compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return d.i0(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f5208C;
    }

    public boolean getSplitTrack() {
        return this.f5245x;
    }

    public int getSwitchMinWidth() {
        return this.f5243v;
    }

    public int getSwitchPadding() {
        return this.f5244w;
    }

    public CharSequence getTextOff() {
        return this.f5206A;
    }

    public CharSequence getTextOn() {
        return this.f5246y;
    }

    public Drawable getThumbDrawable() {
        return this.f5232k;
    }

    public int getThumbTextPadding() {
        return this.f5242u;
    }

    public ColorStateList getThumbTintList() {
        return this.f5233l;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f5234m;
    }

    public Drawable getTrackDrawable() {
        return this.f5237p;
    }

    public ColorStateList getTrackTintList() {
        return this.f5238q;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f5239r;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5232k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5237p;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f5228W;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.f5228W.end();
            this.f5228W = null;
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f5205e0);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f5237p;
        Rect rect = this.f5231c0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i6 = this.f5220O;
        int i7 = this.f5222Q;
        int i8 = i6 + rect.top;
        int i9 = i7 - rect.bottom;
        Drawable drawable2 = this.f5232k;
        if (drawable != null) {
            if (this.f5245x && drawable2 != null) {
                Rect c6 = AbstractC1905b0.c(drawable2);
                drawable2.copyBounds(rect);
                rect.left += c6.left;
                rect.right -= c6.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            } else {
                drawable.draw(canvas);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        if (getTargetCheckedState()) {
            staticLayout = this.f5225T;
        } else {
            staticLayout = this.f5226U;
        }
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f5224S;
            TextPaint textPaint = this.f5223R;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i8 + i9) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            if (isChecked()) {
                charSequence = this.f5246y;
            } else {
                charSequence = this.f5206A;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                CharSequence text = accessibilityNodeInfo.getText();
                if (TextUtils.isEmpty(text)) {
                    accessibilityNodeInfo.setText(charSequence);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(text);
                sb.append(' ');
                sb.append(charSequence);
                accessibilityNodeInfo.setText(sb);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        int width;
        int i11;
        int i12;
        int i13;
        super.onLayout(z5, i6, i7, i8, i9);
        int i14 = 0;
        if (this.f5232k != null) {
            Drawable drawable = this.f5237p;
            Rect rect = this.f5231c0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect c6 = AbstractC1905b0.c(this.f5232k);
            i10 = Math.max(0, c6.left - rect.left);
            i14 = Math.max(0, c6.right - rect.right);
        } else {
            i10 = 0;
        }
        if (T0.a(this)) {
            i11 = getPaddingLeft() + i10;
            width = ((this.f5216K + i11) - i10) - i14;
        } else {
            width = (getWidth() - getPaddingRight()) - i14;
            i11 = (width - this.f5216K) + i10 + i14;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                i13 = getPaddingTop();
                i12 = this.f5217L + i13;
            } else {
                i12 = getHeight() - getPaddingBottom();
                i13 = i12 - this.f5217L;
            }
        } else {
            int height = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i15 = this.f5217L;
            int i16 = height - (i15 / 2);
            i12 = i15 + i16;
            i13 = i16;
        }
        this.f5219N = i11;
        this.f5220O = i13;
        this.f5222Q = i12;
        this.f5221P = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        if (this.f5208C) {
            StaticLayout staticLayout = this.f5225T;
            TextPaint textPaint = this.f5223R;
            if (staticLayout == null) {
                CharSequence charSequence = this.f5247z;
                if (charSequence != null) {
                    i12 = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
                } else {
                    i12 = 0;
                }
                this.f5225T = new StaticLayout(charSequence, textPaint, i12, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f5226U == null) {
                CharSequence charSequence2 = this.f5207B;
                if (charSequence2 != null) {
                    i11 = (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint));
                } else {
                    i11 = 0;
                }
                this.f5226U = new StaticLayout(charSequence2, textPaint, i11, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f5232k;
        Rect rect = this.f5231c0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i8 = (this.f5232k.getIntrinsicWidth() - rect.left) - rect.right;
            i9 = this.f5232k.getIntrinsicHeight();
        } else {
            i8 = 0;
            i9 = 0;
        }
        if (this.f5208C) {
            i10 = (this.f5242u * 2) + Math.max(this.f5225T.getWidth(), this.f5226U.getWidth());
        } else {
            i10 = 0;
        }
        this.f5218M = Math.max(i10, i8);
        Drawable drawable2 = this.f5237p;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i13 = this.f5237p.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i14 = rect.left;
        int i15 = rect.right;
        Drawable drawable3 = this.f5232k;
        if (drawable3 != null) {
            Rect c6 = AbstractC1905b0.c(drawable3);
            i14 = Math.max(i14, c6.left);
            i15 = Math.max(i15, c6.right);
        }
        int max = Math.max(this.f5243v, (this.f5218M * 2) + i14 + i15);
        int max2 = Math.max(i13, i9);
        this.f5216K = max;
        this.f5217L = max2;
        super.onMeasure(i6, i7);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence charSequence;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (isChecked()) {
            charSequence = this.f5246y;
        } else {
            charSequence = this.f5206A;
        }
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r1 != 3) goto L82;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        float f6;
        VelocityTracker velocityTracker = this.f5213H;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i6 = this.f5210E;
        if (actionMasked != 0) {
            float f7 = 0.0f;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i7 = this.f5209D;
                    if (i7 != 1) {
                        if (i7 == 2) {
                            float x2 = motionEvent.getX();
                            int thumbScrollRange = getThumbScrollRange();
                            float f8 = x2 - this.f5211F;
                            if (thumbScrollRange != 0) {
                                f6 = f8 / thumbScrollRange;
                            } else if (f8 > 0.0f) {
                                f6 = 1.0f;
                            } else {
                                f6 = -1.0f;
                            }
                            if (T0.a(this)) {
                                f6 = -f6;
                            }
                            float f9 = this.f5215J;
                            float f10 = f6 + f9;
                            if (f10 >= 0.0f) {
                                if (f10 > 1.0f) {
                                    f7 = 1.0f;
                                } else {
                                    f7 = f10;
                                }
                            }
                            if (f7 != f9) {
                                this.f5211F = x2;
                                setThumbPosition(f7);
                            }
                            return true;
                        }
                    } else {
                        float x5 = motionEvent.getX();
                        float y5 = motionEvent.getY();
                        float f11 = i6;
                        if (Math.abs(x5 - this.f5211F) > f11 || Math.abs(y5 - this.f5212G) > f11) {
                            this.f5209D = 2;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            this.f5211F = x5;
                            this.f5212G = y5;
                            return true;
                        }
                    }
                }
            }
            if (this.f5209D == 2) {
                this.f5209D = 0;
                if (motionEvent.getAction() == 1 && isEnabled()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean isChecked = isChecked();
                if (z5) {
                    velocityTracker.computeCurrentVelocity(1000);
                    float xVelocity = velocityTracker.getXVelocity();
                    if (Math.abs(xVelocity) > this.f5214I) {
                        if (!T0.a(this) ? xVelocity > 0.0f : xVelocity < 0.0f) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    } else {
                        z6 = getTargetCheckedState();
                    }
                } else {
                    z6 = isChecked;
                }
                if (z6 != isChecked) {
                    playSoundEffect(0);
                }
                setChecked(z6);
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f5209D = 0;
            velocityTracker.clear();
        } else {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            if (isEnabled() && this.f5232k != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f5232k;
                Rect rect = this.f5231c0;
                drawable.getPadding(rect);
                int i8 = this.f5220O - i6;
                int i9 = (this.f5219N + thumbOffset) - i6;
                int i10 = this.f5218M + i9 + rect.left + rect.right + i6;
                int i11 = this.f5222Q + i6;
                if (x6 > i9 && x6 < i10 && y6 > i8 && y6 < i11) {
                    this.f5209D = 1;
                    this.f5211F = x6;
                    this.f5212G = y6;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().c(z5);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        super.setChecked(z5);
        boolean isChecked = isChecked();
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object obj = this.f5246y;
                if (obj == null) {
                    obj = getResources().getString(com.google.android.renderscript.R.string.abc_capital_on);
                }
                Object obj2 = obj;
                WeakHashMap weakHashMap = S.f2213a;
                new D(com.google.android.renderscript.R.id.tag_state_description, CharSequence.class, 64, 30, 2).f(this, obj2);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object obj3 = this.f5206A;
            if (obj3 == null) {
                obj3 = getResources().getString(com.google.android.renderscript.R.string.abc_capital_off);
            }
            Object obj4 = obj3;
            WeakHashMap weakHashMap2 = S.f2213a;
            new D(com.google.android.renderscript.R.id.tag_state_description, CharSequence.class, 64, 30, 2).f(this, obj4);
        }
        float f6 = 0.0f;
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap3 = S.f2213a;
            if (isLaidOut()) {
                if (isChecked) {
                    f6 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f5204d0, f6);
                this.f5228W = ofFloat;
                ofFloat.setDuration(250L);
                this.f5228W.setAutoCancel(true);
                this.f5228W.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.f5228W;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (isChecked) {
            f6 = 1.0f;
        }
        setThumbPosition(f6);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(d.j0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().d(z5);
        setTextOnInternal(this.f5246y);
        setTextOffInternal(this.f5206A);
        requestLayout();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z5) {
        if (this.f5208C != z5) {
            this.f5208C = z5;
            requestLayout();
            if (z5) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z5) {
        this.f5245x = z5;
        invalidate();
    }

    public void setSwitchMinWidth(int i6) {
        this.f5243v = i6;
        requestLayout();
    }

    public void setSwitchPadding(int i6) {
        this.f5244w = i6;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f5223R;
        if ((textPaint.getTypeface() != null && !textPaint.getTypeface().equals(typeface)) || (textPaint.getTypeface() == null && typeface != null)) {
            textPaint.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (!isChecked() && Build.VERSION.SDK_INT >= 30) {
            Object obj = this.f5206A;
            if (obj == null) {
                obj = getResources().getString(com.google.android.renderscript.R.string.abc_capital_off);
            }
            WeakHashMap weakHashMap = S.f2213a;
            new D(com.google.android.renderscript.R.id.tag_state_description, CharSequence.class, 64, 30, 2).f(this, obj);
        }
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked() && Build.VERSION.SDK_INT >= 30) {
            Object obj = this.f5246y;
            if (obj == null) {
                obj = getResources().getString(com.google.android.renderscript.R.string.abc_capital_on);
            }
            WeakHashMap weakHashMap = S.f2213a;
            new D(com.google.android.renderscript.R.id.tag_state_description, CharSequence.class, 64, 30, 2).f(this, obj);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5232k;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5232k = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f6) {
        this.f5215J = f6;
        invalidate();
    }

    public void setThumbResource(int i6) {
        setThumbDrawable(c2.a.q(getContext(), i6));
    }

    public void setThumbTextPadding(int i6) {
        this.f5242u = i6;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f5233l = colorStateList;
        this.f5235n = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f5234m = mode;
        this.f5236o = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5237p;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5237p = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i6) {
        setTrackDrawable(c2.a.q(getContext(), i6));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f5238q = colorStateList;
        this.f5240s = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f5239r = mode;
        this.f5241t = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f5232k && drawable != this.f5237p) {
            return false;
        }
        return true;
    }
}
