package com.google.android.material.timepicker;

import O.S;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.google.android.renderscript.R;
import java.util.Arrays;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
class ClockFaceView extends f implements d {

    /* renamed from: A, reason: collision with root package name */
    public final ColorStateList f16429A;

    /* renamed from: n, reason: collision with root package name */
    public final ClockHandView f16430n;

    /* renamed from: o, reason: collision with root package name */
    public final Rect f16431o;

    /* renamed from: p, reason: collision with root package name */
    public final RectF f16432p;

    /* renamed from: q, reason: collision with root package name */
    public final SparseArray f16433q;

    /* renamed from: r, reason: collision with root package name */
    public final c f16434r;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f16435s;

    /* renamed from: t, reason: collision with root package name */
    public final float[] f16436t;

    /* renamed from: u, reason: collision with root package name */
    public final int f16437u;

    /* renamed from: v, reason: collision with root package name */
    public final int f16438v;

    /* renamed from: w, reason: collision with root package name */
    public final int f16439w;

    /* renamed from: x, reason: collision with root package name */
    public final int f16440x;

    /* renamed from: y, reason: collision with root package name */
    public final String[] f16441y;

    /* renamed from: z, reason: collision with root package name */
    public float f16442z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16431o = new Rect();
        this.f16432p = new RectF();
        SparseArray sparseArray = new SparseArray();
        this.f16433q = sparseArray;
        this.f16436t = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2111a.e, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList v5 = e5.b.v(context, obtainStyledAttributes, 1);
        this.f16429A = v5;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f16430n = clockHandView;
        this.f16437u = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = v5.getColorForState(new int[]{android.R.attr.state_selected}, v5.getDefaultColor());
        this.f16435s = new int[]{colorForState, colorForState, v5.getDefaultColor()};
        clockHandView.f16443k.add(this);
        int defaultColor = c2.a.p(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList v6 = e5.b.v(context, obtainStyledAttributes, 0);
        setBackgroundColor(v6 != null ? v6.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f16434r = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f16441y = strArr;
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        for (int i6 = 0; i6 < Math.max(this.f16441y.length, size); i6++) {
            TextView textView = (TextView) sparseArray.get(i6);
            if (i6 >= this.f16441y.length) {
                removeView(textView);
                sparseArray.remove(i6);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i6, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f16441y[i6]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i6));
                S.p(textView, this.f16434r);
                textView.setTextColor(this.f16429A);
            }
        }
        this.f16438v = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f16439w = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f16440x = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) I0.j.i(1, this.f16441y.length, 1).f1536l);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        x();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int max = (int) (this.f16440x / Math.max(Math.max(this.f16438v / displayMetrics.heightPixels, this.f16439w / displayMetrics.widthPixels), 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        setMeasuredDimension(max, max);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public final void x() {
        RadialGradient radialGradient;
        RectF rectF = this.f16430n.f16447o;
        int i6 = 0;
        while (true) {
            SparseArray sparseArray = this.f16433q;
            if (i6 < sparseArray.size()) {
                TextView textView = (TextView) sparseArray.get(i6);
                if (textView != null) {
                    Rect rect = this.f16431o;
                    textView.getDrawingRect(rect);
                    offsetDescendantRectToMyCoords(textView, rect);
                    textView.setSelected(rectF.contains(rect.centerX(), rect.centerY()));
                    RectF rectF2 = this.f16432p;
                    rectF2.set(rect);
                    rectF2.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                    if (!RectF.intersects(rectF, rectF2)) {
                        radialGradient = null;
                    } else {
                        radialGradient = new RadialGradient(rectF.centerX() - rectF2.left, rectF.centerY() - rectF2.top, 0.5f * rectF.width(), this.f16435s, this.f16436t, Shader.TileMode.CLAMP);
                    }
                    textView.getPaint().setShader(radialGradient);
                    textView.invalidate();
                }
                i6++;
            } else {
                return;
            }
        }
    }
}
