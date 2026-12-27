package com.google.android.material.textfield;

import B0.j;
import B3.s;
import I2.AbstractC0060d;
import I2.C;
import I2.C0059c;
import O.L;
import O.S;
import P2.c;
import P2.f;
import P2.g;
import P2.k;
import T2.A;
import T2.B;
import T2.C0119b;
import T2.h;
import T2.p;
import T2.q;
import T2.t;
import T2.x;
import T2.y;
import T2.z;
import U2.a;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.support.v4.media.session.i;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.d;
import com.google.android.gms.internal.ads.Up;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.renderscript.R;
import e5.b;
import g2.e;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import m.AbstractC1905b0;
import m.C1944x;
import m.P;
import s2.AbstractC2111a;
import t2.AbstractC2127a;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: A, reason: collision with root package name */
    public int f16345A;

    /* renamed from: A0, reason: collision with root package name */
    public ColorStateList f16346A0;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f16347B;

    /* renamed from: B0, reason: collision with root package name */
    public ColorStateList f16348B0;

    /* renamed from: C, reason: collision with root package name */
    public boolean f16349C;

    /* renamed from: C0, reason: collision with root package name */
    public int f16350C0;

    /* renamed from: D, reason: collision with root package name */
    public P f16351D;

    /* renamed from: D0, reason: collision with root package name */
    public int f16352D0;

    /* renamed from: E, reason: collision with root package name */
    public ColorStateList f16353E;

    /* renamed from: E0, reason: collision with root package name */
    public int f16354E0;

    /* renamed from: F, reason: collision with root package name */
    public int f16355F;

    /* renamed from: F0, reason: collision with root package name */
    public ColorStateList f16356F0;

    /* renamed from: G, reason: collision with root package name */
    public j f16357G;

    /* renamed from: G0, reason: collision with root package name */
    public int f16358G0;

    /* renamed from: H, reason: collision with root package name */
    public j f16359H;

    /* renamed from: H0, reason: collision with root package name */
    public int f16360H0;

    /* renamed from: I, reason: collision with root package name */
    public ColorStateList f16361I;

    /* renamed from: I0, reason: collision with root package name */
    public int f16362I0;

    /* renamed from: J, reason: collision with root package name */
    public ColorStateList f16363J;

    /* renamed from: J0, reason: collision with root package name */
    public int f16364J0;

    /* renamed from: K, reason: collision with root package name */
    public CharSequence f16365K;

    /* renamed from: K0, reason: collision with root package name */
    public int f16366K0;

    /* renamed from: L, reason: collision with root package name */
    public final P f16367L;

    /* renamed from: L0, reason: collision with root package name */
    public boolean f16368L0;

    /* renamed from: M, reason: collision with root package name */
    public boolean f16369M;

    /* renamed from: M0, reason: collision with root package name */
    public final C0059c f16370M0;

    /* renamed from: N, reason: collision with root package name */
    public CharSequence f16371N;

    /* renamed from: N0, reason: collision with root package name */
    public boolean f16372N0;

    /* renamed from: O, reason: collision with root package name */
    public boolean f16373O;

    /* renamed from: O0, reason: collision with root package name */
    public boolean f16374O0;

    /* renamed from: P, reason: collision with root package name */
    public g f16375P;

    /* renamed from: P0, reason: collision with root package name */
    public ValueAnimator f16376P0;

    /* renamed from: Q, reason: collision with root package name */
    public g f16377Q;

    /* renamed from: Q0, reason: collision with root package name */
    public boolean f16378Q0;

    /* renamed from: R, reason: collision with root package name */
    public g f16379R;

    /* renamed from: R0, reason: collision with root package name */
    public boolean f16380R0;

    /* renamed from: S, reason: collision with root package name */
    public k f16381S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f16382T;

    /* renamed from: U, reason: collision with root package name */
    public final int f16383U;

    /* renamed from: V, reason: collision with root package name */
    public int f16384V;

    /* renamed from: W, reason: collision with root package name */
    public int f16385W;

    /* renamed from: a0, reason: collision with root package name */
    public int f16386a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f16387b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f16388c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f16389d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f16390e0;
    public final Rect f0;

    /* renamed from: g0, reason: collision with root package name */
    public final Rect f16391g0;

    /* renamed from: h0, reason: collision with root package name */
    public final RectF f16392h0;

    /* renamed from: i0, reason: collision with root package name */
    public Typeface f16393i0;

    /* renamed from: j0, reason: collision with root package name */
    public ColorDrawable f16394j0;

    /* renamed from: k, reason: collision with root package name */
    public final FrameLayout f16395k;

    /* renamed from: k0, reason: collision with root package name */
    public int f16396k0;

    /* renamed from: l, reason: collision with root package name */
    public final y f16397l;

    /* renamed from: l0, reason: collision with root package name */
    public final LinkedHashSet f16398l0;

    /* renamed from: m, reason: collision with root package name */
    public final LinearLayout f16399m;

    /* renamed from: m0, reason: collision with root package name */
    public int f16400m0;

    /* renamed from: n, reason: collision with root package name */
    public final FrameLayout f16401n;

    /* renamed from: n0, reason: collision with root package name */
    public final SparseArray f16402n0;

    /* renamed from: o, reason: collision with root package name */
    public EditText f16403o;

    /* renamed from: o0, reason: collision with root package name */
    public final CheckableImageButton f16404o0;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f16405p;

    /* renamed from: p0, reason: collision with root package name */
    public final LinkedHashSet f16406p0;

    /* renamed from: q, reason: collision with root package name */
    public int f16407q;

    /* renamed from: q0, reason: collision with root package name */
    public ColorStateList f16408q0;

    /* renamed from: r, reason: collision with root package name */
    public int f16409r;

    /* renamed from: r0, reason: collision with root package name */
    public PorterDuff.Mode f16410r0;

    /* renamed from: s, reason: collision with root package name */
    public int f16411s;

    /* renamed from: s0, reason: collision with root package name */
    public ColorDrawable f16412s0;

    /* renamed from: t, reason: collision with root package name */
    public int f16413t;

    /* renamed from: t0, reason: collision with root package name */
    public int f16414t0;

    /* renamed from: u, reason: collision with root package name */
    public final t f16415u;

    /* renamed from: u0, reason: collision with root package name */
    public Drawable f16416u0;

    /* renamed from: v, reason: collision with root package name */
    public boolean f16417v;

    /* renamed from: v0, reason: collision with root package name */
    public View.OnLongClickListener f16418v0;

    /* renamed from: w, reason: collision with root package name */
    public int f16419w;

    /* renamed from: w0, reason: collision with root package name */
    public View.OnLongClickListener f16420w0;

    /* renamed from: x, reason: collision with root package name */
    public boolean f16421x;

    /* renamed from: x0, reason: collision with root package name */
    public final CheckableImageButton f16422x0;

    /* renamed from: y, reason: collision with root package name */
    public P f16423y;

    /* renamed from: y0, reason: collision with root package name */
    public ColorStateList f16424y0;

    /* renamed from: z, reason: collision with root package name */
    public int f16425z;

    /* renamed from: z0, reason: collision with root package name */
    public PorterDuff.Mode f16426z0;

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout), attributeSet, R.attr.textInputStyle);
        int i6;
        View view;
        int i7;
        this.f16407q = -1;
        this.f16409r = -1;
        this.f16411s = -1;
        this.f16413t = -1;
        this.f16415u = new t(this);
        this.f0 = new Rect();
        this.f16391g0 = new Rect();
        this.f16392h0 = new RectF();
        this.f16398l0 = new LinkedHashSet();
        this.f16400m0 = 0;
        SparseArray sparseArray = new SparseArray();
        this.f16402n0 = sparseArray;
        this.f16406p0 = new LinkedHashSet();
        C0059c c0059c = new C0059c(this);
        this.f16370M0 = c0059c;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f16395k = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f16401n = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f16399m = linearLayout;
        P p5 = new P(context2, null);
        this.f16367L = p5;
        linearLayout.setVisibility(8);
        frameLayout2.setVisibility(8);
        p5.setVisibility(8);
        LayoutInflater from = LayoutInflater.from(context2);
        CheckableImageButton checkableImageButton = (CheckableImageButton) from.inflate(R.layout.design_text_input_end_icon, (ViewGroup) linearLayout, false);
        this.f16422x0 = checkableImageButton;
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) from.inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout2, false);
        this.f16404o0 = checkableImageButton2;
        frameLayout.setAddStatesFromChildren(true);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        LinearInterpolator linearInterpolator = AbstractC2127a.f24107a;
        c0059c.f1577O = linearInterpolator;
        c0059c.i(false);
        c0059c.f1576N = linearInterpolator;
        c0059c.i(false);
        if (c0059c.f1594h != 8388659) {
            c0059c.f1594h = 8388659;
            c0059c.i(false);
        }
        int[] iArr = AbstractC2111a.f24004H;
        C.a(context2, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout);
        C.b(context2, attributeSet, iArr, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout, 22, 20, 35, 40, 44);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout);
        e eVar = new e(context2, obtainStyledAttributes);
        y yVar = new y(this, eVar);
        this.f16397l = yVar;
        this.f16369M = obtainStyledAttributes.getBoolean(43, true);
        setHint(obtainStyledAttributes.getText(4));
        this.f16374O0 = obtainStyledAttributes.getBoolean(42, true);
        this.f16372N0 = obtainStyledAttributes.getBoolean(37, true);
        if (obtainStyledAttributes.hasValue(6)) {
            i6 = -1;
            setMinEms(obtainStyledAttributes.getInt(6, -1));
        } else {
            i6 = -1;
            if (obtainStyledAttributes.hasValue(3)) {
                setMinWidth(obtainStyledAttributes.getDimensionPixelSize(3, -1));
            }
        }
        if (obtainStyledAttributes.hasValue(5)) {
            setMaxEms(obtainStyledAttributes.getInt(5, i6));
        } else if (obtainStyledAttributes.hasValue(2)) {
            setMaxWidth(obtainStyledAttributes.getDimensionPixelSize(2, i6));
        }
        this.f16381S = k.b(context2, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout).a();
        this.f16383U = context2.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f16385W = obtainStyledAttributes.getDimensionPixelOffset(9, 0);
        this.f16387b0 = obtainStyledAttributes.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f16388c0 = obtainStyledAttributes.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f16386a0 = this.f16387b0;
        float dimension = obtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = obtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = obtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = obtainStyledAttributes.getDimension(11, -1.0f);
        P2.j e = this.f16381S.e();
        if (dimension >= 0.0f) {
            view = yVar;
            e.e = new P2.a(dimension);
        } else {
            view = yVar;
        }
        if (dimension2 >= 0.0f) {
            e.f2447f = new P2.a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            e.g = new P2.a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            e.f2448h = new P2.a(dimension4);
        }
        this.f16381S = e.a();
        ColorStateList w5 = b.w(context2, eVar, 7);
        if (w5 != null) {
            int defaultColor = w5.getDefaultColor();
            this.f16358G0 = defaultColor;
            this.f16390e0 = defaultColor;
            if (w5.isStateful()) {
                this.f16360H0 = w5.getColorForState(new int[]{-16842910}, -1);
                this.f16362I0 = w5.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
                this.f16364J0 = w5.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            } else {
                this.f16362I0 = this.f16358G0;
                ColorStateList p6 = c2.a.p(context2, R.color.mtrl_filled_background_color);
                this.f16360H0 = p6.getColorForState(new int[]{-16842910}, -1);
                this.f16364J0 = p6.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
        } else {
            this.f16390e0 = 0;
            this.f16358G0 = 0;
            this.f16360H0 = 0;
            this.f16362I0 = 0;
            this.f16364J0 = 0;
        }
        if (obtainStyledAttributes.hasValue(1)) {
            ColorStateList s4 = eVar.s(1);
            this.f16348B0 = s4;
            this.f16346A0 = s4;
        }
        ColorStateList w6 = b.w(context2, eVar, 14);
        this.f16354E0 = obtainStyledAttributes.getColor(14, 0);
        this.f16350C0 = i.l(context2, R.color.mtrl_textinput_default_box_stroke_color);
        this.f16366K0 = i.l(context2, R.color.mtrl_textinput_disabled_color);
        this.f16352D0 = i.l(context2, R.color.mtrl_textinput_hovered_box_stroke_color);
        if (w6 != null) {
            setBoxStrokeColorStateList(w6);
        }
        if (obtainStyledAttributes.hasValue(15)) {
            setBoxStrokeErrorColor(b.w(context2, eVar, 15));
        }
        if (obtainStyledAttributes.getResourceId(44, -1) != -1) {
            setHintTextAppearance(obtainStyledAttributes.getResourceId(44, 0));
        }
        int resourceId = obtainStyledAttributes.getResourceId(35, 0);
        CharSequence text = obtainStyledAttributes.getText(30);
        boolean z5 = obtainStyledAttributes.getBoolean(31, false);
        checkableImageButton.setId(R.id.text_input_error_icon);
        if (b.B(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        if (obtainStyledAttributes.hasValue(33)) {
            this.f16424y0 = b.w(context2, eVar, 33);
        }
        if (obtainStyledAttributes.hasValue(34)) {
            this.f16426z0 = C.h(obtainStyledAttributes.getInt(34, -1), null);
        }
        if (obtainStyledAttributes.hasValue(32)) {
            setErrorIconDrawable(eVar.t(32));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int resourceId2 = obtainStyledAttributes.getResourceId(40, 0);
        boolean z6 = obtainStyledAttributes.getBoolean(39, false);
        CharSequence text2 = obtainStyledAttributes.getText(38);
        int resourceId3 = obtainStyledAttributes.getResourceId(52, 0);
        CharSequence text3 = obtainStyledAttributes.getText(51);
        int resourceId4 = obtainStyledAttributes.getResourceId(65, 0);
        CharSequence text4 = obtainStyledAttributes.getText(64);
        boolean z7 = obtainStyledAttributes.getBoolean(18, false);
        setCounterMaxLength(obtainStyledAttributes.getInt(19, -1));
        this.f16345A = obtainStyledAttributes.getResourceId(22, 0);
        this.f16425z = obtainStyledAttributes.getResourceId(20, 0);
        setBoxBackgroundMode(obtainStyledAttributes.getInt(8, 0));
        if (b.B(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginStart(0);
        }
        int resourceId5 = obtainStyledAttributes.getResourceId(26, 0);
        sparseArray.append(-1, new h(this, resourceId5, 0));
        sparseArray.append(0, new h(this, 0, 1));
        if (resourceId5 == 0) {
            i7 = obtainStyledAttributes.getResourceId(47, 0);
        } else {
            i7 = resourceId5;
        }
        sparseArray.append(1, new x(this, i7));
        sparseArray.append(2, new T2.g(this, resourceId5));
        sparseArray.append(3, new p(this, resourceId5));
        if (!obtainStyledAttributes.hasValue(48)) {
            if (obtainStyledAttributes.hasValue(28)) {
                this.f16408q0 = b.w(context2, eVar, 28);
            }
            if (obtainStyledAttributes.hasValue(29)) {
                this.f16410r0 = C.h(obtainStyledAttributes.getInt(29, -1), null);
            }
        }
        if (obtainStyledAttributes.hasValue(27)) {
            setEndIconMode(obtainStyledAttributes.getInt(27, 0));
            if (obtainStyledAttributes.hasValue(25)) {
                setEndIconContentDescription(obtainStyledAttributes.getText(25));
            }
            setEndIconCheckable(obtainStyledAttributes.getBoolean(24, true));
        } else if (obtainStyledAttributes.hasValue(48)) {
            if (obtainStyledAttributes.hasValue(49)) {
                this.f16408q0 = b.w(context2, eVar, 49);
            }
            if (obtainStyledAttributes.hasValue(50)) {
                this.f16410r0 = C.h(obtainStyledAttributes.getInt(50, -1), null);
            }
            setEndIconMode(obtainStyledAttributes.getBoolean(48, false) ? 1 : 0);
            setEndIconContentDescription(obtainStyledAttributes.getText(46));
        }
        p5.setId(R.id.textinput_suffix_text);
        p5.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        p5.setAccessibilityLiveRegion(1);
        setErrorContentDescription(text);
        setCounterOverflowTextAppearance(this.f16425z);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f16345A);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        setSuffixTextAppearance(resourceId4);
        if (obtainStyledAttributes.hasValue(36)) {
            setErrorTextColor(eVar.s(36));
        }
        if (obtainStyledAttributes.hasValue(41)) {
            setHelperTextColor(eVar.s(41));
        }
        if (obtainStyledAttributes.hasValue(45)) {
            setHintTextColor(eVar.s(45));
        }
        if (obtainStyledAttributes.hasValue(23)) {
            setCounterTextColor(eVar.s(23));
        }
        if (obtainStyledAttributes.hasValue(21)) {
            setCounterOverflowTextColor(eVar.s(21));
        }
        if (obtainStyledAttributes.hasValue(53)) {
            setPlaceholderTextColor(eVar.s(53));
        }
        if (obtainStyledAttributes.hasValue(66)) {
            setSuffixTextColor(eVar.s(66));
        }
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        eVar.G();
        setImportantForAccessibility(2);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26 && i8 >= 26) {
            L.b(this, 1);
        }
        frameLayout2.addView(checkableImageButton2);
        linearLayout.addView(p5);
        linearLayout.addView(checkableImageButton);
        linearLayout.addView(frameLayout2);
        frameLayout.addView(view);
        frameLayout.addView(linearLayout);
        addView(frameLayout);
        setHelperTextEnabled(z6);
        setErrorEnabled(z5);
        setCounterEnabled(z7);
        setHelperText(text2);
        setSuffixText(text4);
    }

    private q getEndIconDelegate() {
        SparseArray sparseArray = this.f16402n0;
        q qVar = (q) sparseArray.get(this.f16400m0);
        if (qVar != null) {
            return qVar;
        }
        return (q) sparseArray.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        CheckableImageButton checkableImageButton = this.f16422x0;
        if (checkableImageButton.getVisibility() == 0) {
            return checkableImageButton;
        }
        if (this.f16400m0 != 0 && g()) {
            return this.f16404o0;
        }
        return null;
    }

    public static void j(ViewGroup viewGroup, boolean z5) {
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            childAt.setEnabled(z5);
            if (childAt instanceof ViewGroup) {
                j((ViewGroup) childAt, z5);
            }
        }
    }

    public static void k(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean z5;
        WeakHashMap weakHashMap = S.f2213a;
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z6 = false;
        int i6 = 1;
        if (onLongClickListener != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (hasOnClickListeners || z5) {
            z6 = true;
        }
        checkableImageButton.setFocusable(z6);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z5);
        if (!z6) {
            i6 = 2;
        }
        checkableImageButton.setImportantForAccessibility(i6);
    }

    private void setEditText(EditText editText) {
        if (this.f16403o == null) {
            if (this.f16400m0 != 3) {
                boolean z5 = editText instanceof TextInputEditText;
            }
            this.f16403o = editText;
            int i6 = this.f16407q;
            if (i6 != -1) {
                setMinEms(i6);
            } else {
                setMinWidth(this.f16411s);
            }
            int i7 = this.f16409r;
            if (i7 != -1) {
                setMaxEms(i7);
            } else {
                setMaxWidth(this.f16413t);
            }
            h();
            setTextInputAccessibilityDelegate(new A(this));
            Typeface typeface = this.f16403o.getTypeface();
            C0059c c0059c = this.f16370M0;
            c0059c.n(typeface);
            float textSize = this.f16403o.getTextSize();
            if (c0059c.f1595i != textSize) {
                c0059c.f1595i = textSize;
                c0059c.i(false);
            }
            float letterSpacing = this.f16403o.getLetterSpacing();
            if (c0059c.f1583U != letterSpacing) {
                c0059c.f1583U = letterSpacing;
                c0059c.i(false);
            }
            int gravity = this.f16403o.getGravity();
            int i8 = (gravity & (-113)) | 48;
            if (c0059c.f1594h != i8) {
                c0059c.f1594h = i8;
                c0059c.i(false);
            }
            if (c0059c.g != gravity) {
                c0059c.g = gravity;
                c0059c.i(false);
            }
            this.f16403o.addTextChangedListener(new s(3, this));
            if (this.f16346A0 == null) {
                this.f16346A0 = this.f16403o.getHintTextColors();
            }
            if (this.f16369M) {
                if (TextUtils.isEmpty(this.f16371N)) {
                    CharSequence hint = this.f16403o.getHint();
                    this.f16405p = hint;
                    setHint(hint);
                    this.f16403o.setHint((CharSequence) null);
                }
                this.f16373O = true;
            }
            if (this.f16423y != null) {
                m(this.f16403o.getText().length());
            }
            p();
            this.f16415u.b();
            this.f16397l.bringToFront();
            this.f16399m.bringToFront();
            this.f16401n.bringToFront();
            this.f16422x0.bringToFront();
            Iterator it = this.f16398l0.iterator();
            while (it.hasNext()) {
                ((C0119b) it.next()).a(this);
            }
            w();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            t(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.f16371N)) {
            this.f16371N = charSequence;
            C0059c c0059c = this.f16370M0;
            if (charSequence == null || !TextUtils.equals(c0059c.f1563A, charSequence)) {
                c0059c.f1563A = charSequence;
                c0059c.f1564B = null;
                Bitmap bitmap = c0059c.f1566D;
                if (bitmap != null) {
                    bitmap.recycle();
                    c0059c.f1566D = null;
                }
                c0059c.i(false);
            }
            if (!this.f16368L0) {
                i();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z5) {
        if (this.f16349C == z5) {
            return;
        }
        if (z5) {
            P p5 = this.f16351D;
            if (p5 != null) {
                this.f16395k.addView(p5);
                this.f16351D.setVisibility(0);
            }
        } else {
            P p6 = this.f16351D;
            if (p6 != null) {
                p6.setVisibility(8);
            }
            this.f16351D = null;
        }
        this.f16349C = z5;
    }

    public final void a(float f6) {
        C0059c c0059c = this.f16370M0;
        if (c0059c.f1591c == f6) {
            return;
        }
        if (this.f16376P0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f16376P0 = valueAnimator;
            valueAnimator.setInterpolator(AbstractC2127a.f24108b);
            this.f16376P0.setDuration(167L);
            this.f16376P0.addUpdateListener(new I3.a(3, this));
        }
        this.f16376P0.setFloatValues(c0059c.f1591c, f6);
        this.f16376P0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            FrameLayout frameLayout = this.f16395k;
            frameLayout.addView(view, layoutParams2);
            frameLayout.setLayoutParams(layoutParams);
            s();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i6, layoutParams);
    }

    public final void b() {
        ColorStateList valueOf;
        int i6;
        int i7;
        g gVar = this.f16375P;
        if (gVar == null) {
            return;
        }
        k kVar = gVar.f2426k.f2404a;
        k kVar2 = this.f16381S;
        if (kVar != kVar2) {
            gVar.setShapeAppearanceModel(kVar2);
            if (this.f16400m0 == 3 && this.f16384V == 2) {
                p pVar = (p) this.f16402n0.get(3);
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) this.f16403o;
                pVar.getClass();
                if (!p.h(autoCompleteTextView) && pVar.f3255a.getBoxBackgroundMode() == 2 && (autoCompleteTextView.getBackground() instanceof LayerDrawable)) {
                    pVar.e(autoCompleteTextView);
                }
            }
        }
        if (this.f16384V == 2 && (i6 = this.f16386a0) > -1 && (i7 = this.f16389d0) != 0) {
            g gVar2 = this.f16375P;
            gVar2.f2426k.f2411j = i6;
            gVar2.invalidateSelf();
            ColorStateList valueOf2 = ColorStateList.valueOf(i7);
            f fVar = gVar2.f2426k;
            if (fVar.f2407d != valueOf2) {
                fVar.f2407d = valueOf2;
                gVar2.onStateChange(gVar2.getState());
            }
        }
        int i8 = this.f16390e0;
        if (this.f16384V == 1) {
            i8 = H.a.g(this.f16390e0, b.u(getContext(), R.attr.colorSurface, 0));
        }
        this.f16390e0 = i8;
        this.f16375P.k(ColorStateList.valueOf(i8));
        if (this.f16400m0 == 3) {
            this.f16403o.getBackground().invalidateSelf();
        }
        g gVar3 = this.f16377Q;
        if (gVar3 != null && this.f16379R != null) {
            if (this.f16386a0 > -1 && this.f16389d0 != 0) {
                if (this.f16403o.isFocused()) {
                    valueOf = ColorStateList.valueOf(this.f16350C0);
                } else {
                    valueOf = ColorStateList.valueOf(this.f16389d0);
                }
                gVar3.k(valueOf);
                this.f16379R.k(ColorStateList.valueOf(this.f16389d0));
            }
            invalidate();
        }
        invalidate();
    }

    public final int c() {
        float d6;
        if (!this.f16369M) {
            return 0;
        }
        int i6 = this.f16384V;
        C0059c c0059c = this.f16370M0;
        if (i6 != 0) {
            if (i6 != 2) {
                return 0;
            }
            d6 = c0059c.d() / 2.0f;
        } else {
            d6 = c0059c.d();
        }
        return (int) d6;
    }

    public final boolean d() {
        if (this.f16369M && !TextUtils.isEmpty(this.f16371N) && (this.f16375P instanceof T2.i)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i6) {
        EditText editText = this.f16403o;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i6);
            return;
        }
        if (this.f16405p != null) {
            boolean z5 = this.f16373O;
            this.f16373O = false;
            CharSequence hint = editText.getHint();
            this.f16403o.setHint(this.f16405p);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i6);
                return;
            } finally {
                this.f16403o.setHint(hint);
                this.f16373O = z5;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i6);
        onProvideAutofillVirtualStructure(viewStructure, i6);
        FrameLayout frameLayout = this.f16395k;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i7 = 0; i7 < frameLayout.getChildCount(); i7++) {
            View childAt = frameLayout.getChildAt(i7);
            ViewStructure newChild = viewStructure.newChild(i7);
            childAt.dispatchProvideAutofillStructure(newChild, i6);
            if (childAt == this.f16403o) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f16380R0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f16380R0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        g gVar;
        super.draw(canvas);
        boolean z5 = this.f16369M;
        C0059c c0059c = this.f16370M0;
        if (z5) {
            c0059c.getClass();
            int save = canvas.save();
            if (c0059c.f1564B != null && c0059c.f1590b) {
                c0059c.f1574L.setTextSize(c0059c.f1568F);
                float f6 = c0059c.f1603q;
                float f7 = c0059c.f1604r;
                float f8 = c0059c.f1567E;
                if (f8 != 1.0f) {
                    canvas.scale(f8, f8, f6, f7);
                }
                canvas.translate(f6, f7);
                c0059c.f1585W.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        if (this.f16379R != null && (gVar = this.f16377Q) != null) {
            gVar.draw(canvas);
            if (this.f16403o.isFocused()) {
                Rect bounds = this.f16379R.getBounds();
                Rect bounds2 = this.f16377Q.getBounds();
                float f9 = c0059c.f1591c;
                int centerX = bounds2.centerX();
                bounds.left = AbstractC2127a.c(centerX, f9, bounds2.left);
                bounds.right = AbstractC2127a.c(centerX, f9, bounds2.right);
                this.f16379R.draw(canvas);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void drawableStateChanged() {
        boolean z5;
        ColorStateList colorStateList;
        if (this.f16378Q0) {
            return;
        }
        boolean z6 = true;
        this.f16378Q0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C0059c c0059c = this.f16370M0;
        if (c0059c != null) {
            c0059c.f1572J = drawableState;
            ColorStateList colorStateList2 = c0059c.f1598l;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = c0059c.f1597k) != null && colorStateList.isStateful())) {
                c0059c.i(false);
                z5 = true;
                if (this.f16403o != null) {
                    WeakHashMap weakHashMap = S.f2213a;
                    if (!isLaidOut() || !isEnabled()) {
                        z6 = false;
                    }
                    t(z6, false);
                }
                p();
                y();
                if (z5) {
                    invalidate();
                }
                this.f16378Q0 = false;
            }
        }
        z5 = false;
        if (this.f16403o != null) {
        }
        p();
        y();
        if (z5) {
        }
        this.f16378Q0 = false;
    }

    public final int e(int i6, boolean z5) {
        int compoundPaddingLeft = this.f16403o.getCompoundPaddingLeft() + i6;
        if (getPrefixText() != null && !z5) {
            return getPrefixTextView().getPaddingLeft() + (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth());
        }
        return compoundPaddingLeft;
    }

    public final int f(int i6, boolean z5) {
        int compoundPaddingRight = i6 - this.f16403o.getCompoundPaddingRight();
        if (getPrefixText() != null && z5) {
            return (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight()) + compoundPaddingRight;
        }
        return compoundPaddingRight;
    }

    public final boolean g() {
        if (this.f16401n.getVisibility() == 0 && this.f16404o0.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f16403o;
        if (editText != null) {
            return c() + getPaddingTop() + editText.getBaseline();
        }
        return super.getBaseline();
    }

    public g getBoxBackground() {
        int i6 = this.f16384V;
        if (i6 != 1 && i6 != 2) {
            throw new IllegalStateException();
        }
        return this.f16375P;
    }

    public int getBoxBackgroundColor() {
        return this.f16390e0;
    }

    public int getBoxBackgroundMode() {
        return this.f16384V;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f16385W;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean f6 = C.f(this);
        RectF rectF = this.f16392h0;
        if (f6) {
            return this.f16381S.f2459h.a(rectF);
        }
        return this.f16381S.g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean f6 = C.f(this);
        RectF rectF = this.f16392h0;
        if (f6) {
            return this.f16381S.g.a(rectF);
        }
        return this.f16381S.f2459h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean f6 = C.f(this);
        RectF rectF = this.f16392h0;
        if (f6) {
            return this.f16381S.e.a(rectF);
        }
        return this.f16381S.f2458f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean f6 = C.f(this);
        RectF rectF = this.f16392h0;
        if (f6) {
            return this.f16381S.f2458f.a(rectF);
        }
        return this.f16381S.e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f16354E0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f16356F0;
    }

    public int getBoxStrokeWidth() {
        return this.f16387b0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f16388c0;
    }

    public int getCounterMaxLength() {
        return this.f16419w;
    }

    public CharSequence getCounterOverflowDescription() {
        P p5;
        if (this.f16417v && this.f16421x && (p5 = this.f16423y) != null) {
            return p5.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f16361I;
    }

    public ColorStateList getCounterTextColor() {
        return this.f16361I;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f16346A0;
    }

    public EditText getEditText() {
        return this.f16403o;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f16404o0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f16404o0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f16400m0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f16404o0;
    }

    public CharSequence getError() {
        t tVar = this.f16415u;
        if (tVar.f3273k) {
            return tVar.f3272j;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f16415u.f3275m;
    }

    public int getErrorCurrentTextColors() {
        P p5 = this.f16415u.f3274l;
        if (p5 != null) {
            return p5.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f16422x0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        P p5 = this.f16415u.f3274l;
        if (p5 != null) {
            return p5.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHelperText() {
        t tVar = this.f16415u;
        if (tVar.f3279q) {
            return tVar.f3278p;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        P p5 = this.f16415u.f3280r;
        if (p5 != null) {
            return p5.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f16369M) {
            return this.f16371N;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f16370M0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        C0059c c0059c = this.f16370M0;
        return c0059c.e(c0059c.f1598l);
    }

    public ColorStateList getHintTextColor() {
        return this.f16348B0;
    }

    public int getMaxEms() {
        return this.f16409r;
    }

    public int getMaxWidth() {
        return this.f16413t;
    }

    public int getMinEms() {
        return this.f16407q;
    }

    public int getMinWidth() {
        return this.f16411s;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f16404o0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f16404o0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f16349C) {
            return this.f16347B;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f16355F;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f16353E;
    }

    public CharSequence getPrefixText() {
        return this.f16397l.f3294m;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f16397l.f3293l.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f16397l.f3293l;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f16397l.f3295n.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f16397l.f3295n.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.f16365K;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f16367L.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f16367L;
    }

    public Typeface getTypeface() {
        return this.f16393i0;
    }

    public final void h() {
        int i6 = this.f16384V;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    if (this.f16369M && !(this.f16375P instanceof T2.i)) {
                        this.f16375P = new T2.i(this.f16381S);
                    } else {
                        this.f16375P = new g(this.f16381S);
                    }
                    this.f16377Q = null;
                    this.f16379R = null;
                } else {
                    throw new IllegalArgumentException(Up.p(new StringBuilder(), this.f16384V, " is illegal; only @BoxBackgroundMode constants are supported."));
                }
            } else {
                this.f16375P = new g(this.f16381S);
                this.f16377Q = new g();
                this.f16379R = new g();
            }
        } else {
            this.f16375P = null;
            this.f16377Q = null;
            this.f16379R = null;
        }
        EditText editText = this.f16403o;
        if (editText != null && this.f16375P != null && editText.getBackground() == null && this.f16384V != 0) {
            EditText editText2 = this.f16403o;
            g gVar = this.f16375P;
            WeakHashMap weakHashMap = S.f2213a;
            editText2.setBackground(gVar);
        }
        y();
        if (this.f16384V == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f16385W = getResources().getDimensionPixelSize(R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (b.B(getContext())) {
                this.f16385W = getResources().getDimensionPixelSize(R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f16403o != null && this.f16384V == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText3 = this.f16403o;
                WeakHashMap weakHashMap2 = S.f2213a;
                editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top), this.f16403o.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (b.B(getContext())) {
                EditText editText4 = this.f16403o;
                WeakHashMap weakHashMap3 = S.f2213a;
                editText4.setPaddingRelative(editText4.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top), this.f16403o.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f16384V != 0) {
            s();
        }
    }

    public final void i() {
        float f6;
        float f7;
        float f8;
        float f9;
        int i6;
        float f10;
        int i7;
        if (!d()) {
            return;
        }
        int width = this.f16403o.getWidth();
        int gravity = this.f16403o.getGravity();
        C0059c c0059c = this.f16370M0;
        boolean b2 = c0059c.b(c0059c.f1563A);
        c0059c.f1565C = b2;
        Rect rect = c0059c.e;
        if (gravity != 17 && (gravity & 7) != 1) {
            if ((gravity & 8388613) != 8388613 && (gravity & 5) != 5) {
                if (b2) {
                    f6 = rect.right;
                    f7 = c0059c.f1586X;
                } else {
                    i7 = rect.left;
                    f8 = i7;
                }
            } else if (b2) {
                i7 = rect.left;
                f8 = i7;
            } else {
                f6 = rect.right;
                f7 = c0059c.f1586X;
            }
            RectF rectF = this.f16392h0;
            rectF.left = f8;
            float f11 = rect.top;
            rectF.top = f11;
            if (gravity == 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) != 8388613 && (gravity & 5) != 5) {
                    if (b2) {
                        i6 = rect.right;
                        f9 = i6;
                    } else {
                        f10 = c0059c.f1586X;
                        f9 = f10 + f8;
                    }
                } else if (b2) {
                    f10 = c0059c.f1586X;
                    f9 = f10 + f8;
                } else {
                    i6 = rect.right;
                    f9 = i6;
                }
            } else {
                f9 = (width / 2.0f) + (c0059c.f1586X / 2.0f);
            }
            rectF.right = f9;
            rectF.bottom = c0059c.d() + f11;
            float f12 = rectF.left;
            float f13 = this.f16383U;
            rectF.left = f12 - f13;
            rectF.right += f13;
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f16386a0);
            T2.i iVar = (T2.i) this.f16375P;
            iVar.getClass();
            iVar.o(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        f6 = width / 2.0f;
        f7 = c0059c.f1586X / 2.0f;
        f8 = f6 - f7;
        RectF rectF2 = this.f16392h0;
        rectF2.left = f8;
        float f112 = rect.top;
        rectF2.top = f112;
        if (gravity == 17) {
        }
        f9 = (width / 2.0f) + (c0059c.f1586X / 2.0f);
        rectF2.right = f9;
        rectF2.bottom = c0059c.d() + f112;
        float f122 = rectF2.left;
        float f132 = this.f16383U;
        rectF2.left = f122 - f132;
        rectF2.right += f132;
        rectF2.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF2.height() / 2.0f)) + this.f16386a0);
        T2.i iVar2 = (T2.i) this.f16375P;
        iVar2.getClass();
        iVar2.o(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
    }

    public final void l(P p5, int i6) {
        try {
            d.S(p5, i6);
        } catch (Exception unused) {
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (p5.getTextColors().getDefaultColor() != -65281) {
                return;
            }
            d.S(p5, R.style.TextAppearance_AppCompat_Caption);
            p5.setTextColor(i.l(getContext(), R.color.design_error));
        }
    }

    public final void m(int i6) {
        boolean z5;
        int i7;
        M.b bVar;
        boolean z6 = this.f16421x;
        int i8 = this.f16419w;
        String str = null;
        if (i8 == -1) {
            this.f16423y.setText(String.valueOf(i6));
            this.f16423y.setContentDescription(null);
            this.f16421x = false;
        } else {
            if (i6 > i8) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f16421x = z5;
            Context context = getContext();
            P p5 = this.f16423y;
            int i9 = this.f16419w;
            if (this.f16421x) {
                i7 = R.string.character_counter_overflowed_content_description;
            } else {
                i7 = R.string.character_counter_content_description;
            }
            p5.setContentDescription(context.getString(i7, Integer.valueOf(i6), Integer.valueOf(i9)));
            if (z6 != this.f16421x) {
                n();
            }
            String str2 = M.b.f2079b;
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                bVar = M.b.e;
            } else {
                bVar = M.b.f2081d;
            }
            P p6 = this.f16423y;
            String string = getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i6), Integer.valueOf(this.f16419w));
            if (string == null) {
                bVar.getClass();
            } else {
                bVar.getClass();
                M.f fVar = M.g.f2090a;
                str = bVar.c(string).toString();
            }
            p6.setText(str);
        }
        if (this.f16403o != null && z6 != this.f16421x) {
            t(false, false);
            y();
            p();
        }
    }

    public final void n() {
        int i6;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        P p5 = this.f16423y;
        if (p5 != null) {
            if (this.f16421x) {
                i6 = this.f16425z;
            } else {
                i6 = this.f16345A;
            }
            l(p5, i6);
            if (!this.f16421x && (colorStateList2 = this.f16361I) != null) {
                this.f16423y.setTextColor(colorStateList2);
            }
            if (this.f16421x && (colorStateList = this.f16363J) != null) {
                this.f16423y.setTextColor(colorStateList);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o() {
        boolean z5;
        CheckableImageButton endIconToUpdateDummyDrawable;
        Drawable[] compoundDrawablesRelative;
        ColorDrawable colorDrawable;
        Drawable drawable;
        ColorDrawable colorDrawable2;
        if (this.f16403o == null) {
            return false;
        }
        boolean z6 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            y yVar = this.f16397l;
            if (yVar.getMeasuredWidth() > 0) {
                int measuredWidth = yVar.getMeasuredWidth() - this.f16403o.getPaddingLeft();
                if (this.f16394j0 == null || this.f16396k0 != measuredWidth) {
                    ColorDrawable colorDrawable3 = new ColorDrawable();
                    this.f16394j0 = colorDrawable3;
                    this.f16396k0 = measuredWidth;
                    colorDrawable3.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative2 = this.f16403o.getCompoundDrawablesRelative();
                Drawable drawable2 = compoundDrawablesRelative2[0];
                ColorDrawable colorDrawable4 = this.f16394j0;
                if (drawable2 != colorDrawable4) {
                    this.f16403o.setCompoundDrawablesRelative(colorDrawable4, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                    z5 = true;
                    if ((this.f16422x0.getVisibility() != 0 || ((this.f16400m0 != 0 && g()) || this.f16365K != null)) && this.f16399m.getMeasuredWidth() > 0) {
                        int measuredWidth2 = this.f16367L.getMeasuredWidth() - this.f16403o.getPaddingRight();
                        endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
                        if (endIconToUpdateDummyDrawable != null) {
                            measuredWidth2 = ((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()).getMarginStart() + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
                        }
                        compoundDrawablesRelative = this.f16403o.getCompoundDrawablesRelative();
                        colorDrawable = this.f16412s0;
                        if (colorDrawable == null && this.f16414t0 != measuredWidth2) {
                            this.f16414t0 = measuredWidth2;
                            colorDrawable.setBounds(0, 0, measuredWidth2, 1);
                            this.f16403o.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], this.f16412s0, compoundDrawablesRelative[3]);
                            return true;
                        }
                        if (colorDrawable == null) {
                            ColorDrawable colorDrawable5 = new ColorDrawable();
                            this.f16412s0 = colorDrawable5;
                            this.f16414t0 = measuredWidth2;
                            colorDrawable5.setBounds(0, 0, measuredWidth2, 1);
                        }
                        drawable = compoundDrawablesRelative[2];
                        colorDrawable2 = this.f16412s0;
                        if (drawable != colorDrawable2) {
                            this.f16416u0 = drawable;
                            this.f16403o.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], colorDrawable2, compoundDrawablesRelative[3]);
                            return true;
                        }
                    } else if (this.f16412s0 != null) {
                        Drawable[] compoundDrawablesRelative3 = this.f16403o.getCompoundDrawablesRelative();
                        if (compoundDrawablesRelative3[2] == this.f16412s0) {
                            this.f16403o.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.f16416u0, compoundDrawablesRelative3[3]);
                        } else {
                            z6 = z5;
                        }
                        this.f16412s0 = null;
                        return z6;
                    }
                    return z5;
                }
                z5 = false;
                if (this.f16422x0.getVisibility() != 0) {
                }
                int measuredWidth22 = this.f16367L.getMeasuredWidth() - this.f16403o.getPaddingRight();
                endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
                if (endIconToUpdateDummyDrawable != null) {
                }
                compoundDrawablesRelative = this.f16403o.getCompoundDrawablesRelative();
                colorDrawable = this.f16412s0;
                if (colorDrawable == null) {
                }
                if (colorDrawable == null) {
                }
                drawable = compoundDrawablesRelative[2];
                colorDrawable2 = this.f16412s0;
                if (drawable != colorDrawable2) {
                }
                return z5;
            }
        }
        if (this.f16394j0 != null) {
            Drawable[] compoundDrawablesRelative4 = this.f16403o.getCompoundDrawablesRelative();
            this.f16403o.setCompoundDrawablesRelative(null, compoundDrawablesRelative4[1], compoundDrawablesRelative4[2], compoundDrawablesRelative4[3]);
            this.f16394j0 = null;
            z5 = true;
            if (this.f16422x0.getVisibility() != 0) {
            }
            int measuredWidth222 = this.f16367L.getMeasuredWidth() - this.f16403o.getPaddingRight();
            endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
            }
            compoundDrawablesRelative = this.f16403o.getCompoundDrawablesRelative();
            colorDrawable = this.f16412s0;
            if (colorDrawable == null) {
            }
            if (colorDrawable == null) {
            }
            drawable = compoundDrawablesRelative[2];
            colorDrawable2 = this.f16412s0;
            if (drawable != colorDrawable2) {
            }
            return z5;
        }
        z5 = false;
        if (this.f16422x0.getVisibility() != 0) {
        }
        int measuredWidth2222 = this.f16367L.getMeasuredWidth() - this.f16403o.getPaddingRight();
        endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
        if (endIconToUpdateDummyDrawable != null) {
        }
        compoundDrawablesRelative = this.f16403o.getCompoundDrawablesRelative();
        colorDrawable = this.f16412s0;
        if (colorDrawable == null) {
        }
        if (colorDrawable == null) {
        }
        drawable = compoundDrawablesRelative[2];
        colorDrawable2 = this.f16412s0;
        if (drawable != colorDrawable2) {
        }
        return z5;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f16370M0.g(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int compoundPaddingTop;
        int compoundPaddingBottom;
        super.onLayout(z5, i6, i7, i8, i9);
        EditText editText = this.f16403o;
        if (editText != null) {
            ThreadLocal threadLocal = AbstractC0060d.f1613a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.f0;
            rect.set(0, 0, width, height);
            ThreadLocal threadLocal2 = AbstractC0060d.f1613a;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            AbstractC0060d.a(this, editText, matrix);
            ThreadLocal threadLocal3 = AbstractC0060d.f1614b;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            g gVar = this.f16377Q;
            if (gVar != null) {
                int i10 = rect.bottom;
                gVar.setBounds(rect.left, i10 - this.f16387b0, rect.right, i10);
            }
            g gVar2 = this.f16379R;
            if (gVar2 != null) {
                int i11 = rect.bottom;
                gVar2.setBounds(rect.left, i11 - this.f16388c0, rect.right, i11);
            }
            if (this.f16369M) {
                float textSize = this.f16403o.getTextSize();
                C0059c c0059c = this.f16370M0;
                if (c0059c.f1595i != textSize) {
                    c0059c.f1595i = textSize;
                    c0059c.i(false);
                }
                int gravity = this.f16403o.getGravity();
                int i12 = (gravity & (-113)) | 48;
                if (c0059c.f1594h != i12) {
                    c0059c.f1594h = i12;
                    c0059c.i(false);
                }
                if (c0059c.g != gravity) {
                    c0059c.g = gravity;
                    c0059c.i(false);
                }
                if (this.f16403o != null) {
                    boolean f6 = C.f(this);
                    int i13 = rect.bottom;
                    Rect rect2 = this.f16391g0;
                    rect2.bottom = i13;
                    int i14 = this.f16384V;
                    if (i14 != 1) {
                        if (i14 != 2) {
                            rect2.left = e(rect.left, f6);
                            rect2.top = getPaddingTop();
                            rect2.right = f(rect.right, f6);
                        } else {
                            rect2.left = this.f16403o.getPaddingLeft() + rect.left;
                            rect2.top = rect.top - c();
                            rect2.right = rect.right - this.f16403o.getPaddingRight();
                        }
                    } else {
                        rect2.left = e(rect.left, f6);
                        rect2.top = rect.top + this.f16385W;
                        rect2.right = f(rect.right, f6);
                    }
                    int i15 = rect2.left;
                    int i16 = rect2.top;
                    int i17 = rect2.right;
                    int i18 = rect2.bottom;
                    Rect rect3 = c0059c.e;
                    if (rect3.left != i15 || rect3.top != i16 || rect3.right != i17 || rect3.bottom != i18) {
                        rect3.set(i15, i16, i17, i18);
                        c0059c.f1573K = true;
                        c0059c.h();
                    }
                    if (this.f16403o != null) {
                        TextPaint textPaint = c0059c.f1575M;
                        textPaint.setTextSize(c0059c.f1595i);
                        textPaint.setTypeface(c0059c.f1608v);
                        textPaint.setLetterSpacing(c0059c.f1583U);
                        float f7 = -textPaint.ascent();
                        rect2.left = this.f16403o.getCompoundPaddingLeft() + rect.left;
                        if (this.f16384V == 1 && this.f16403o.getMinLines() <= 1) {
                            compoundPaddingTop = (int) (rect.centerY() - (f7 / 2.0f));
                        } else {
                            compoundPaddingTop = rect.top + this.f16403o.getCompoundPaddingTop();
                        }
                        rect2.top = compoundPaddingTop;
                        rect2.right = rect.right - this.f16403o.getCompoundPaddingRight();
                        if (this.f16384V == 1 && this.f16403o.getMinLines() <= 1) {
                            compoundPaddingBottom = (int) (rect2.top + f7);
                        } else {
                            compoundPaddingBottom = rect.bottom - this.f16403o.getCompoundPaddingBottom();
                        }
                        rect2.bottom = compoundPaddingBottom;
                        int i19 = rect2.left;
                        int i20 = rect2.top;
                        int i21 = rect2.right;
                        Rect rect4 = c0059c.f1592d;
                        if (rect4.left != i19 || rect4.top != i20 || rect4.right != i21 || rect4.bottom != compoundPaddingBottom) {
                            rect4.set(i19, i20, i21, compoundPaddingBottom);
                            c0059c.f1573K = true;
                            c0059c.h();
                        }
                        c0059c.i(false);
                        if (d() && !this.f16368L0) {
                            i();
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException();
                }
                throw new IllegalStateException();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        EditText editText;
        int max;
        super.onMeasure(i6, i7);
        boolean z5 = false;
        if (this.f16403o != null && this.f16403o.getMeasuredHeight() < (max = Math.max(this.f16399m.getMeasuredHeight(), this.f16397l.getMeasuredHeight()))) {
            this.f16403o.setMinimumHeight(max);
            z5 = true;
        }
        boolean o5 = o();
        if (z5 || o5) {
            this.f16403o.post(new z(this, 1));
        }
        if (this.f16351D != null && (editText = this.f16403o) != null) {
            this.f16351D.setGravity(editText.getGravity());
            this.f16351D.setPadding(this.f16403o.getCompoundPaddingLeft(), this.f16403o.getCompoundPaddingTop(), this.f16403o.getCompoundPaddingRight(), this.f16403o.getCompoundPaddingBottom());
        }
        w();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof B)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        B b2 = (B) parcelable;
        super.onRestoreInstanceState(b2.f3533k);
        setError(b2.f3212m);
        if (b2.f3213n) {
            this.f16404o0.post(new z(this, 0));
        }
        setHint(b2.f3214o);
        setHelperText(b2.f3215p);
        setPlaceholderText(b2.f3216q);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i6) {
        boolean z5;
        float f6;
        float f7;
        float f8;
        float f9;
        super.onRtlPropertiesChanged(i6);
        boolean z6 = false;
        if (i6 == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z7 = this.f16382T;
        if (z5 != z7) {
            if (z5 && !z7) {
                z6 = true;
            }
            c cVar = this.f16381S.e;
            RectF rectF = this.f16392h0;
            float a6 = cVar.a(rectF);
            float a7 = this.f16381S.f2458f.a(rectF);
            float a8 = this.f16381S.f2459h.a(rectF);
            float a9 = this.f16381S.g.a(rectF);
            if (z6) {
                f6 = a6;
            } else {
                f6 = a7;
            }
            if (z6) {
                a6 = a7;
            }
            if (z6) {
                f7 = a8;
            } else {
                f7 = a9;
            }
            if (z6) {
                a8 = a9;
            }
            boolean f10 = C.f(this);
            this.f16382T = f10;
            if (f10) {
                f8 = a6;
            } else {
                f8 = f6;
            }
            if (!f10) {
                f6 = a6;
            }
            if (f10) {
                f9 = a8;
            } else {
                f9 = f7;
            }
            if (!f10) {
                f7 = a8;
            }
            g gVar = this.f16375P;
            if (gVar != null && gVar.f2426k.f2404a.e.a(gVar.g()) == f8) {
                g gVar2 = this.f16375P;
                if (gVar2.f2426k.f2404a.f2458f.a(gVar2.g()) == f6) {
                    g gVar3 = this.f16375P;
                    if (gVar3.f2426k.f2404a.f2459h.a(gVar3.g()) == f9) {
                        g gVar4 = this.f16375P;
                        if (gVar4.f2426k.f2404a.g.a(gVar4.g()) == f7) {
                            return;
                        }
                    }
                }
            }
            P2.j e = this.f16381S.e();
            e.e = new P2.a(f8);
            e.f2447f = new P2.a(f6);
            e.f2448h = new P2.a(f9);
            e.g = new P2.a(f7);
            this.f16381S = e.a();
            b();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, T2.B, U.b] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z5;
        ?? bVar = new U.b(super.onSaveInstanceState());
        if (this.f16415u.e()) {
            bVar.f3212m = getError();
        }
        if (this.f16400m0 != 0 && this.f16404o0.f16264n) {
            z5 = true;
        } else {
            z5 = false;
        }
        bVar.f3213n = z5;
        bVar.f3214o = getHint();
        bVar.f3215p = getHelperText();
        bVar.f3216q = getPlaceholderText();
        return bVar;
    }

    public final void p() {
        Drawable background;
        P p5;
        int i6;
        EditText editText = this.f16403o;
        if (editText != null && this.f16384V == 0 && (background = editText.getBackground()) != null) {
            if (AbstractC1905b0.a(background)) {
                background = background.mutate();
            }
            t tVar = this.f16415u;
            if (tVar.e()) {
                P p6 = tVar.f3274l;
                if (p6 != null) {
                    i6 = p6.getCurrentTextColor();
                } else {
                    i6 = -1;
                }
                background.setColorFilter(C1944x.c(i6, PorterDuff.Mode.SRC_IN));
                return;
            }
            if (this.f16421x && (p5 = this.f16423y) != null) {
                background.setColorFilter(C1944x.c(p5.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            } else {
                i.h(background);
                this.f16403o.refreshDrawableState();
            }
        }
    }

    public final void q() {
        int i6;
        char c6;
        int visibility = this.f16404o0.getVisibility();
        CheckableImageButton checkableImageButton = this.f16422x0;
        int i7 = 8;
        if (visibility == 0 && checkableImageButton.getVisibility() != 0) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        this.f16401n.setVisibility(i6);
        if (this.f16365K != null && !this.f16368L0) {
            c6 = 0;
        } else {
            c6 = '\b';
        }
        if (g() || checkableImageButton.getVisibility() == 0 || c6 == 0) {
            i7 = 0;
        }
        this.f16399m.setVisibility(i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        int i6;
        if (getErrorIconDrawable() != null) {
            t tVar = this.f16415u;
            if (tVar.f3273k && tVar.e()) {
                i6 = 0;
                this.f16422x0.setVisibility(i6);
                q();
                w();
                if (this.f16400m0 == 0) {
                    return;
                }
                o();
                return;
            }
        }
        i6 = 8;
        this.f16422x0.setVisibility(i6);
        q();
        w();
        if (this.f16400m0 == 0) {
        }
    }

    public final void s() {
        if (this.f16384V != 1) {
            FrameLayout frameLayout = this.f16395k;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int c6 = c();
            if (c6 != layoutParams.topMargin) {
                layoutParams.topMargin = c6;
                frameLayout.requestLayout();
            }
        }
    }

    public void setBoxBackgroundColor(int i6) {
        if (this.f16390e0 != i6) {
            this.f16390e0 = i6;
            this.f16358G0 = i6;
            this.f16362I0 = i6;
            this.f16364J0 = i6;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i6) {
        setBoxBackgroundColor(i.l(getContext(), i6));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f16358G0 = defaultColor;
        this.f16390e0 = defaultColor;
        this.f16360H0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f16362I0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        this.f16364J0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i6) {
        if (i6 != this.f16384V) {
            this.f16384V = i6;
            if (this.f16403o != null) {
                h();
            }
        }
    }

    public void setBoxCollapsedPaddingTop(int i6) {
        this.f16385W = i6;
    }

    public void setBoxStrokeColor(int i6) {
        if (this.f16354E0 != i6) {
            this.f16354E0 = i6;
            y();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f16350C0 = colorStateList.getDefaultColor();
            this.f16366K0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f16352D0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            this.f16354E0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        } else if (this.f16354E0 != colorStateList.getDefaultColor()) {
            this.f16354E0 = colorStateList.getDefaultColor();
        }
        y();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f16356F0 != colorStateList) {
            this.f16356F0 = colorStateList;
            y();
        }
    }

    public void setBoxStrokeWidth(int i6) {
        this.f16387b0 = i6;
        y();
    }

    public void setBoxStrokeWidthFocused(int i6) {
        this.f16388c0 = i6;
        y();
    }

    public void setBoxStrokeWidthFocusedResource(int i6) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i6));
    }

    public void setBoxStrokeWidthResource(int i6) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i6));
    }

    public void setCounterEnabled(boolean z5) {
        int length;
        if (this.f16417v != z5) {
            t tVar = this.f16415u;
            if (z5) {
                P p5 = new P(getContext(), null);
                this.f16423y = p5;
                p5.setId(R.id.textinput_counter);
                Typeface typeface = this.f16393i0;
                if (typeface != null) {
                    this.f16423y.setTypeface(typeface);
                }
                this.f16423y.setMaxLines(1);
                tVar.a(this.f16423y, 2);
                ((ViewGroup.MarginLayoutParams) this.f16423y.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                n();
                if (this.f16423y != null) {
                    EditText editText = this.f16403o;
                    if (editText == null) {
                        length = 0;
                    } else {
                        length = editText.getText().length();
                    }
                    m(length);
                }
            } else {
                tVar.h(this.f16423y, 2);
                this.f16423y = null;
            }
            this.f16417v = z5;
        }
    }

    public void setCounterMaxLength(int i6) {
        int length;
        if (this.f16419w != i6) {
            if (i6 > 0) {
                this.f16419w = i6;
            } else {
                this.f16419w = -1;
            }
            if (this.f16417v && this.f16423y != null) {
                EditText editText = this.f16403o;
                if (editText == null) {
                    length = 0;
                } else {
                    length = editText.getText().length();
                }
                m(length);
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i6) {
        if (this.f16425z != i6) {
            this.f16425z = i6;
            n();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f16363J != colorStateList) {
            this.f16363J = colorStateList;
            n();
        }
    }

    public void setCounterTextAppearance(int i6) {
        if (this.f16345A != i6) {
            this.f16345A = i6;
            n();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f16361I != colorStateList) {
            this.f16361I = colorStateList;
            n();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f16346A0 = colorStateList;
        this.f16348B0 = colorStateList;
        if (this.f16403o != null) {
            t(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        j(this, z5);
        super.setEnabled(z5);
    }

    public void setEndIconActivated(boolean z5) {
        this.f16404o0.setActivated(z5);
    }

    public void setEndIconCheckable(boolean z5) {
        this.f16404o0.setCheckable(z5);
    }

    public void setEndIconContentDescription(int i6) {
        setEndIconContentDescription(i6 != 0 ? getResources().getText(i6) : null);
    }

    public void setEndIconDrawable(int i6) {
        setEndIconDrawable(i6 != 0 ? c2.a.q(getContext(), i6) : null);
    }

    public void setEndIconMode(int i6) {
        boolean z5;
        int i7 = this.f16400m0;
        if (i7 == i6) {
            return;
        }
        this.f16400m0 = i6;
        Iterator it = this.f16406p0.iterator();
        while (it.hasNext()) {
            T2.c cVar = (T2.c) it.next();
            switch (cVar.f3221a) {
                case 0:
                    EditText editText = getEditText();
                    if (editText != null && i7 == 2) {
                        editText.post(new A1.d(cVar, editText, 15, false));
                        View.OnFocusChangeListener onFocusChangeListener = editText.getOnFocusChangeListener();
                        T2.g gVar = (T2.g) cVar.f3222b;
                        if (onFocusChangeListener == gVar.f3228f) {
                            editText.setOnFocusChangeListener(null);
                        }
                        if (gVar.f3257c.getOnFocusChangeListener() != gVar.f3228f) {
                            break;
                        } else {
                            gVar.f3257c.setOnFocusChangeListener(null);
                            break;
                        }
                    }
                    break;
                case 1:
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) getEditText();
                    p pVar = (p) cVar.f3222b;
                    if (autoCompleteTextView != null && i7 == 3) {
                        autoCompleteTextView.post(new A1.d(cVar, autoCompleteTextView, 17, false));
                        if (autoCompleteTextView.getOnFocusChangeListener() == pVar.f3242f) {
                            autoCompleteTextView.setOnFocusChangeListener(null);
                        }
                        autoCompleteTextView.setOnTouchListener(null);
                        autoCompleteTextView.setOnDismissListener(null);
                    }
                    if (i7 != 3) {
                        break;
                    } else {
                        removeOnAttachStateChangeListener(pVar.f3245j);
                        AccessibilityManager accessibilityManager = pVar.f3252q;
                        if (accessibilityManager == null) {
                            break;
                        } else {
                            accessibilityManager.removeTouchExplorationStateChangeListener(new P.b(pVar.f3246k));
                            break;
                        }
                    }
                default:
                    EditText editText2 = getEditText();
                    if (editText2 != null && i7 == 1) {
                        editText2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        editText2.post(new A1.d(cVar, editText2, 18, false));
                        break;
                    }
                    break;
            }
        }
        if (i6 != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        setEndIconVisible(z5);
        if (getEndIconDelegate().b(this.f16384V)) {
            getEndIconDelegate().a();
            b.d(this, this.f16404o0, this.f16408q0, this.f16410r0);
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.f16384V + " is not supported by the end icon mode " + i6);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.f16418v0;
        CheckableImageButton checkableImageButton = this.f16404o0;
        checkableImageButton.setOnClickListener(onClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f16418v0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f16404o0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f16408q0 != colorStateList) {
            this.f16408q0 = colorStateList;
            b.d(this, this.f16404o0, colorStateList, this.f16410r0);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f16410r0 != mode) {
            this.f16410r0 = mode;
            b.d(this, this.f16404o0, this.f16408q0, mode);
        }
    }

    public void setEndIconVisible(boolean z5) {
        int i6;
        if (g() != z5) {
            if (z5) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            this.f16404o0.setVisibility(i6);
            q();
            w();
            o();
        }
    }

    public void setError(CharSequence charSequence) {
        t tVar = this.f16415u;
        if (!tVar.f3273k) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            tVar.c();
            tVar.f3272j = charSequence;
            tVar.f3274l.setText(charSequence);
            int i6 = tVar.f3270h;
            if (i6 != 1) {
                tVar.f3271i = 1;
            }
            tVar.j(i6, tVar.f3271i, tVar.i(tVar.f3274l, charSequence));
            return;
        }
        tVar.g();
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        t tVar = this.f16415u;
        tVar.f3275m = charSequence;
        P p5 = tVar.f3274l;
        if (p5 != null) {
            p5.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z5) {
        t tVar = this.f16415u;
        if (tVar.f3273k == z5) {
            return;
        }
        tVar.c();
        TextInputLayout textInputLayout = tVar.f3266b;
        if (z5) {
            P p5 = new P(tVar.f3265a, null);
            tVar.f3274l = p5;
            p5.setId(R.id.textinput_error);
            tVar.f3274l.setTextAlignment(5);
            Typeface typeface = tVar.f3283u;
            if (typeface != null) {
                tVar.f3274l.setTypeface(typeface);
            }
            int i6 = tVar.f3276n;
            tVar.f3276n = i6;
            P p6 = tVar.f3274l;
            if (p6 != null) {
                textInputLayout.l(p6, i6);
            }
            ColorStateList colorStateList = tVar.f3277o;
            tVar.f3277o = colorStateList;
            P p7 = tVar.f3274l;
            if (p7 != null && colorStateList != null) {
                p7.setTextColor(colorStateList);
            }
            CharSequence charSequence = tVar.f3275m;
            tVar.f3275m = charSequence;
            P p8 = tVar.f3274l;
            if (p8 != null) {
                p8.setContentDescription(charSequence);
            }
            tVar.f3274l.setVisibility(4);
            tVar.f3274l.setAccessibilityLiveRegion(1);
            tVar.a(tVar.f3274l, 0);
        } else {
            tVar.g();
            tVar.h(tVar.f3274l, 0);
            tVar.f3274l = null;
            textInputLayout.p();
            textInputLayout.y();
        }
        tVar.f3273k = z5;
    }

    public void setErrorIconDrawable(int i6) {
        setErrorIconDrawable(i6 != 0 ? c2.a.q(getContext(), i6) : null);
        b.L(this, this.f16422x0, this.f16424y0);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.f16420w0;
        CheckableImageButton checkableImageButton = this.f16422x0;
        checkableImageButton.setOnClickListener(onClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f16420w0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f16422x0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        if (this.f16424y0 != colorStateList) {
            this.f16424y0 = colorStateList;
            b.d(this, this.f16422x0, colorStateList, this.f16426z0);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        if (this.f16426z0 != mode) {
            this.f16426z0 = mode;
            b.d(this, this.f16422x0, this.f16424y0, mode);
        }
    }

    public void setErrorTextAppearance(int i6) {
        t tVar = this.f16415u;
        tVar.f3276n = i6;
        P p5 = tVar.f3274l;
        if (p5 != null) {
            tVar.f3266b.l(p5, i6);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        t tVar = this.f16415u;
        tVar.f3277o = colorStateList;
        P p5 = tVar.f3274l;
        if (p5 != null && colorStateList != null) {
            p5.setTextColor(colorStateList);
        }
    }

    public void setExpandedHintEnabled(boolean z5) {
        if (this.f16372N0 != z5) {
            this.f16372N0 = z5;
            t(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        t tVar = this.f16415u;
        if (isEmpty) {
            if (tVar.f3279q) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!tVar.f3279q) {
            setHelperTextEnabled(true);
        }
        tVar.c();
        tVar.f3278p = charSequence;
        tVar.f3280r.setText(charSequence);
        int i6 = tVar.f3270h;
        if (i6 != 2) {
            tVar.f3271i = 2;
        }
        tVar.j(i6, tVar.f3271i, tVar.i(tVar.f3280r, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        t tVar = this.f16415u;
        tVar.f3282t = colorStateList;
        P p5 = tVar.f3280r;
        if (p5 != null && colorStateList != null) {
            p5.setTextColor(colorStateList);
        }
    }

    public void setHelperTextEnabled(boolean z5) {
        t tVar = this.f16415u;
        if (tVar.f3279q == z5) {
            return;
        }
        tVar.c();
        if (z5) {
            P p5 = new P(tVar.f3265a, null);
            tVar.f3280r = p5;
            p5.setId(R.id.textinput_helper_text);
            tVar.f3280r.setTextAlignment(5);
            Typeface typeface = tVar.f3283u;
            if (typeface != null) {
                tVar.f3280r.setTypeface(typeface);
            }
            tVar.f3280r.setVisibility(4);
            tVar.f3280r.setAccessibilityLiveRegion(1);
            int i6 = tVar.f3281s;
            tVar.f3281s = i6;
            P p6 = tVar.f3280r;
            if (p6 != null) {
                d.S(p6, i6);
            }
            ColorStateList colorStateList = tVar.f3282t;
            tVar.f3282t = colorStateList;
            P p7 = tVar.f3280r;
            if (p7 != null && colorStateList != null) {
                p7.setTextColor(colorStateList);
            }
            tVar.a(tVar.f3280r, 1);
            tVar.f3280r.setAccessibilityDelegate(new T2.s(tVar));
        } else {
            tVar.c();
            int i7 = tVar.f3270h;
            if (i7 == 2) {
                tVar.f3271i = 0;
            }
            tVar.j(i7, tVar.f3271i, tVar.i(tVar.f3280r, ""));
            tVar.h(tVar.f3280r, 1);
            tVar.f3280r = null;
            TextInputLayout textInputLayout = tVar.f3266b;
            textInputLayout.p();
            textInputLayout.y();
        }
        tVar.f3279q = z5;
    }

    public void setHelperTextTextAppearance(int i6) {
        t tVar = this.f16415u;
        tVar.f3281s = i6;
        P p5 = tVar.f3280r;
        if (p5 != null) {
            d.S(p5, i6);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f16369M) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z5) {
        this.f16374O0 = z5;
    }

    public void setHintEnabled(boolean z5) {
        if (z5 != this.f16369M) {
            this.f16369M = z5;
            if (!z5) {
                this.f16373O = false;
                if (!TextUtils.isEmpty(this.f16371N) && TextUtils.isEmpty(this.f16403o.getHint())) {
                    this.f16403o.setHint(this.f16371N);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f16403o.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f16371N)) {
                        setHint(hint);
                    }
                    this.f16403o.setHint((CharSequence) null);
                }
                this.f16373O = true;
            }
            if (this.f16403o != null) {
                s();
            }
        }
    }

    public void setHintTextAppearance(int i6) {
        C0059c c0059c = this.f16370M0;
        TextInputLayout textInputLayout = c0059c.f1589a;
        M2.d dVar = new M2.d(textInputLayout.getContext(), i6);
        ColorStateList colorStateList = dVar.f2117j;
        if (colorStateList != null) {
            c0059c.f1598l = colorStateList;
        }
        float f6 = dVar.f2118k;
        if (f6 != 0.0f) {
            c0059c.f1596j = f6;
        }
        ColorStateList colorStateList2 = dVar.f2110a;
        if (colorStateList2 != null) {
            c0059c.f1581S = colorStateList2;
        }
        c0059c.f1579Q = dVar.e;
        c0059c.f1580R = dVar.f2114f;
        c0059c.f1578P = dVar.g;
        c0059c.f1582T = dVar.f2116i;
        M2.a aVar = c0059c.f1612z;
        if (aVar != null) {
            aVar.f2103k = true;
        }
        I0.j jVar = new I0.j(7, c0059c);
        dVar.a();
        c0059c.f1612z = new M2.a(jVar, dVar.f2121n);
        dVar.c(textInputLayout.getContext(), c0059c.f1612z);
        c0059c.i(false);
        this.f16348B0 = c0059c.f1598l;
        if (this.f16403o != null) {
            t(false, false);
            s();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f16348B0 != colorStateList) {
            if (this.f16346A0 == null) {
                this.f16370M0.j(colorStateList);
            }
            this.f16348B0 = colorStateList;
            if (this.f16403o != null) {
                t(false, false);
            }
        }
    }

    public void setMaxEms(int i6) {
        this.f16409r = i6;
        EditText editText = this.f16403o;
        if (editText != null && i6 != -1) {
            editText.setMaxEms(i6);
        }
    }

    public void setMaxWidth(int i6) {
        this.f16413t = i6;
        EditText editText = this.f16403o;
        if (editText != null && i6 != -1) {
            editText.setMaxWidth(i6);
        }
    }

    public void setMaxWidthResource(int i6) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i6));
    }

    public void setMinEms(int i6) {
        this.f16407q = i6;
        EditText editText = this.f16403o;
        if (editText != null && i6 != -1) {
            editText.setMinEms(i6);
        }
    }

    public void setMinWidth(int i6) {
        this.f16411s = i6;
        EditText editText = this.f16403o;
        if (editText != null && i6 != -1) {
            editText.setMinWidth(i6);
        }
    }

    public void setMinWidthResource(int i6) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i6));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i6) {
        setPasswordVisibilityToggleContentDescription(i6 != 0 ? getResources().getText(i6) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i6) {
        setPasswordVisibilityToggleDrawable(i6 != 0 ? c2.a.q(getContext(), i6) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z5) {
        if (z5 && this.f16400m0 != 1) {
            setEndIconMode(1);
        } else if (!z5) {
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f16408q0 = colorStateList;
        b.d(this, this.f16404o0, colorStateList, this.f16410r0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f16410r0 = mode;
        b.d(this, this.f16404o0, this.f16408q0, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f16351D == null) {
            P p5 = new P(getContext(), null);
            this.f16351D = p5;
            p5.setId(R.id.textinput_placeholder);
            this.f16351D.setImportantForAccessibility(2);
            j jVar = new j();
            jVar.f257m = 87L;
            LinearInterpolator linearInterpolator = AbstractC2127a.f24107a;
            jVar.f258n = linearInterpolator;
            this.f16357G = jVar;
            jVar.f256l = 67L;
            j jVar2 = new j();
            jVar2.f257m = 87L;
            jVar2.f258n = linearInterpolator;
            this.f16359H = jVar2;
            setPlaceholderTextAppearance(this.f16355F);
            setPlaceholderTextColor(this.f16353E);
        }
        int i6 = 0;
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f16349C) {
                setPlaceholderTextEnabled(true);
            }
            this.f16347B = charSequence;
        }
        EditText editText = this.f16403o;
        if (editText != null) {
            i6 = editText.getText().length();
        }
        u(i6);
    }

    public void setPlaceholderTextAppearance(int i6) {
        this.f16355F = i6;
        P p5 = this.f16351D;
        if (p5 != null) {
            d.S(p5, i6);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f16353E != colorStateList) {
            this.f16353E = colorStateList;
            P p5 = this.f16351D;
            if (p5 != null && colorStateList != null) {
                p5.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        CharSequence charSequence2;
        y yVar = this.f16397l;
        yVar.getClass();
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        yVar.f3294m = charSequence2;
        yVar.f3293l.setText(charSequence);
        yVar.d();
    }

    public void setPrefixTextAppearance(int i6) {
        d.S(this.f16397l.f3293l, i6);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f16397l.f3293l.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z5) {
        this.f16397l.f3295n.setCheckable(z5);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f16397l.f3295n;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i6) {
        setStartIconDrawable(i6 != 0 ? c2.a.q(getContext(), i6) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        y yVar = this.f16397l;
        View.OnLongClickListener onLongClickListener = yVar.f3298q;
        CheckableImageButton checkableImageButton = yVar.f3295n;
        checkableImageButton.setOnClickListener(onClickListener);
        b.M(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        y yVar = this.f16397l;
        yVar.f3298q = onLongClickListener;
        CheckableImageButton checkableImageButton = yVar.f3295n;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        b.M(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        y yVar = this.f16397l;
        if (yVar.f3296o != colorStateList) {
            yVar.f3296o = colorStateList;
            b.d(yVar.f3292k, yVar.f3295n, colorStateList, yVar.f3297p);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        y yVar = this.f16397l;
        if (yVar.f3297p != mode) {
            yVar.f3297p = mode;
            b.d(yVar.f3292k, yVar.f3295n, yVar.f3296o, mode);
        }
    }

    public void setStartIconVisible(boolean z5) {
        this.f16397l.b(z5);
    }

    public void setSuffixText(CharSequence charSequence) {
        CharSequence charSequence2;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        this.f16365K = charSequence2;
        this.f16367L.setText(charSequence);
        x();
    }

    public void setSuffixTextAppearance(int i6) {
        d.S(this.f16367L, i6);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f16367L.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(A a6) {
        EditText editText = this.f16403o;
        if (editText != null) {
            S.p(editText, a6);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f16393i0) {
            this.f16393i0 = typeface;
            this.f16370M0.n(typeface);
            t tVar = this.f16415u;
            if (typeface != tVar.f3283u) {
                tVar.f3283u = typeface;
                P p5 = tVar.f3274l;
                if (p5 != null) {
                    p5.setTypeface(typeface);
                }
                P p6 = tVar.f3280r;
                if (p6 != null) {
                    p6.setTypeface(typeface);
                }
            }
            P p7 = this.f16423y;
            if (p7 != null) {
                p7.setTypeface(typeface);
            }
        }
    }

    public final void t(boolean z5, boolean z6) {
        boolean z7;
        boolean z8;
        ColorStateList colorStateList;
        P p5;
        ColorStateList colorStateList2;
        int length;
        int i6;
        boolean isEnabled = isEnabled();
        EditText editText = this.f16403o;
        if (editText != null && !TextUtils.isEmpty(editText.getText())) {
            z7 = true;
        } else {
            z7 = false;
        }
        EditText editText2 = this.f16403o;
        if (editText2 != null && editText2.hasFocus()) {
            z8 = true;
        } else {
            z8 = false;
        }
        t tVar = this.f16415u;
        boolean e = tVar.e();
        ColorStateList colorStateList3 = this.f16346A0;
        C0059c c0059c = this.f16370M0;
        if (colorStateList3 != null) {
            c0059c.j(colorStateList3);
            ColorStateList colorStateList4 = this.f16346A0;
            if (c0059c.f1597k != colorStateList4) {
                c0059c.f1597k = colorStateList4;
                c0059c.i(false);
            }
        }
        if (!isEnabled) {
            ColorStateList colorStateList5 = this.f16346A0;
            if (colorStateList5 != null) {
                i6 = colorStateList5.getColorForState(new int[]{-16842910}, this.f16366K0);
            } else {
                i6 = this.f16366K0;
            }
            c0059c.j(ColorStateList.valueOf(i6));
            ColorStateList valueOf = ColorStateList.valueOf(i6);
            if (c0059c.f1597k != valueOf) {
                c0059c.f1597k = valueOf;
                c0059c.i(false);
            }
        } else if (e) {
            P p6 = tVar.f3274l;
            if (p6 != null) {
                colorStateList2 = p6.getTextColors();
            } else {
                colorStateList2 = null;
            }
            c0059c.j(colorStateList2);
        } else if (this.f16421x && (p5 = this.f16423y) != null) {
            c0059c.j(p5.getTextColors());
        } else if (z8 && (colorStateList = this.f16348B0) != null) {
            c0059c.j(colorStateList);
        }
        y yVar = this.f16397l;
        if (!z7 && this.f16372N0 && (!isEnabled() || !z8)) {
            if (z6 || !this.f16368L0) {
                ValueAnimator valueAnimator = this.f16376P0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f16376P0.cancel();
                }
                if (z5 && this.f16374O0) {
                    a(0.0f);
                } else {
                    c0059c.l(0.0f);
                }
                if (d() && !((T2.i) this.f16375P).f3232H.isEmpty() && d()) {
                    ((T2.i) this.f16375P).o(0.0f, 0.0f, 0.0f, 0.0f);
                }
                this.f16368L0 = true;
                P p7 = this.f16351D;
                if (p7 != null && this.f16349C) {
                    p7.setText((CharSequence) null);
                    B0.s.a(this.f16395k, this.f16359H);
                    this.f16351D.setVisibility(4);
                }
                yVar.f3299r = true;
                yVar.d();
                x();
                return;
            }
            return;
        }
        if (!z6 && !this.f16368L0) {
            return;
        }
        ValueAnimator valueAnimator2 = this.f16376P0;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.f16376P0.cancel();
        }
        if (z5 && this.f16374O0) {
            a(1.0f);
        } else {
            c0059c.l(1.0f);
        }
        this.f16368L0 = false;
        if (d()) {
            i();
        }
        EditText editText3 = this.f16403o;
        if (editText3 == null) {
            length = 0;
        } else {
            length = editText3.getText().length();
        }
        u(length);
        yVar.f3299r = false;
        yVar.d();
        x();
    }

    public final void u(int i6) {
        FrameLayout frameLayout = this.f16395k;
        if (i6 == 0 && !this.f16368L0) {
            if (this.f16351D != null && this.f16349C && !TextUtils.isEmpty(this.f16347B)) {
                this.f16351D.setText(this.f16347B);
                B0.s.a(frameLayout, this.f16357G);
                this.f16351D.setVisibility(0);
                this.f16351D.bringToFront();
                announceForAccessibility(this.f16347B);
                return;
            }
            return;
        }
        P p5 = this.f16351D;
        if (p5 != null && this.f16349C) {
            p5.setText((CharSequence) null);
            B0.s.a(frameLayout, this.f16359H);
            this.f16351D.setVisibility(4);
        }
    }

    public final void v(boolean z5, boolean z6) {
        int defaultColor = this.f16356F0.getDefaultColor();
        int colorForState = this.f16356F0.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f16356F0.getColorForState(new int[]{android.R.attr.state_activated, android.R.attr.state_enabled}, defaultColor);
        if (z5) {
            this.f16389d0 = colorForState2;
        } else if (z6) {
            this.f16389d0 = colorForState;
        } else {
            this.f16389d0 = defaultColor;
        }
    }

    public final void w() {
        int i6;
        if (this.f16403o == null) {
            return;
        }
        if (!g() && this.f16422x0.getVisibility() != 0) {
            EditText editText = this.f16403o;
            WeakHashMap weakHashMap = S.f2213a;
            i6 = editText.getPaddingEnd();
        } else {
            i6 = 0;
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = this.f16403o.getPaddingTop();
        int paddingBottom = this.f16403o.getPaddingBottom();
        WeakHashMap weakHashMap2 = S.f2213a;
        this.f16367L.setPaddingRelative(dimensionPixelSize, paddingTop, i6, paddingBottom);
    }

    public final void x() {
        int i6;
        P p5 = this.f16367L;
        int visibility = p5.getVisibility();
        boolean z5 = false;
        if (this.f16365K != null && !this.f16368L0) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        if (visibility != i6) {
            q endIconDelegate = getEndIconDelegate();
            if (i6 == 0) {
                z5 = true;
            }
            endIconDelegate.c(z5);
        }
        q();
        p5.setVisibility(i6);
        o();
    }

    public final void y() {
        boolean z5;
        P p5;
        int i6;
        EditText editText;
        EditText editText2;
        if (this.f16375P != null && this.f16384V != 0) {
            boolean z6 = false;
            if (!isFocused() && ((editText2 = this.f16403o) == null || !editText2.hasFocus())) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (isHovered() || ((editText = this.f16403o) != null && editText.isHovered())) {
                z6 = true;
            }
            boolean isEnabled = isEnabled();
            int i7 = -1;
            t tVar = this.f16415u;
            if (!isEnabled) {
                this.f16389d0 = this.f16366K0;
            } else if (tVar.e()) {
                if (this.f16356F0 != null) {
                    v(z5, z6);
                } else {
                    P p6 = tVar.f3274l;
                    if (p6 != null) {
                        i6 = p6.getCurrentTextColor();
                    } else {
                        i6 = -1;
                    }
                    this.f16389d0 = i6;
                }
            } else if (this.f16421x && (p5 = this.f16423y) != null) {
                if (this.f16356F0 != null) {
                    v(z5, z6);
                } else {
                    this.f16389d0 = p5.getCurrentTextColor();
                }
            } else if (z5) {
                this.f16389d0 = this.f16354E0;
            } else if (z6) {
                this.f16389d0 = this.f16352D0;
            } else {
                this.f16389d0 = this.f16350C0;
            }
            r();
            b.L(this, this.f16422x0, this.f16424y0);
            y yVar = this.f16397l;
            b.L(yVar.f3292k, yVar.f3295n, yVar.f3296o);
            ColorStateList colorStateList = this.f16408q0;
            CheckableImageButton checkableImageButton = this.f16404o0;
            b.L(this, checkableImageButton, colorStateList);
            q endIconDelegate = getEndIconDelegate();
            endIconDelegate.getClass();
            if (endIconDelegate instanceof p) {
                if (tVar.e() && getEndIconDrawable() != null) {
                    Drawable mutate = i.R(getEndIconDrawable()).mutate();
                    P p7 = tVar.f3274l;
                    if (p7 != null) {
                        i7 = p7.getCurrentTextColor();
                    }
                    mutate.setTint(i7);
                    checkableImageButton.setImageDrawable(mutate);
                } else {
                    b.d(this, checkableImageButton, this.f16408q0, this.f16410r0);
                }
            }
            if (this.f16384V == 2) {
                int i8 = this.f16386a0;
                if (z5 && isEnabled()) {
                    this.f16386a0 = this.f16388c0;
                } else {
                    this.f16386a0 = this.f16387b0;
                }
                if (this.f16386a0 != i8 && d() && !this.f16368L0) {
                    if (d()) {
                        ((T2.i) this.f16375P).o(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    i();
                }
            }
            if (this.f16384V == 1) {
                if (!isEnabled()) {
                    this.f16390e0 = this.f16360H0;
                } else if (z6 && !z5) {
                    this.f16390e0 = this.f16364J0;
                } else if (z5) {
                    this.f16390e0 = this.f16362I0;
                } else {
                    this.f16390e0 = this.f16358G0;
                }
            }
            b();
        }
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f16404o0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f16404o0;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            b.d(this, checkableImageButton, this.f16408q0, this.f16410r0);
            b.L(this, checkableImageButton, this.f16408q0);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f16397l.a(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f16422x0;
        checkableImageButton.setImageDrawable(drawable);
        r();
        b.d(this, checkableImageButton, this.f16424y0, this.f16426z0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f16404o0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f16404o0.setImageDrawable(drawable);
    }

    public void setHint(int i6) {
        setHint(i6 != 0 ? getResources().getText(i6) : null);
    }

    public void setStartIconContentDescription(int i6) {
        setStartIconContentDescription(i6 != 0 ? getResources().getText(i6) : null);
    }
}
