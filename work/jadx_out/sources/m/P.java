package m;

import T4.C0128i;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import f1.AbstractC1736a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public class P extends TextView implements R.l, R.b {

    /* renamed from: k, reason: collision with root package name */
    public final com.google.android.material.datepicker.c f22442k;

    /* renamed from: l, reason: collision with root package name */
    public final O f22443l;

    /* renamed from: m, reason: collision with root package name */
    public final C1896B f22444m;

    /* renamed from: n, reason: collision with root package name */
    public C1945y f22445n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f22446o;

    /* renamed from: p, reason: collision with root package name */
    public Future f22447p;

    public P(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private C1945y getEmojiTextViewHelper() {
        if (this.f22445n == null) {
            this.f22445n = new C1945y(this);
        }
        return this.f22445n;
    }

    public final void a() {
        Future future = this.f22447p;
        if (future != null) {
            try {
                this.f22447p = null;
                if (future.get() == null) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        throw null;
                    }
                    com.bumptech.glide.d.x(this);
                    throw null;
                }
                throw new ClassCastException();
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.datepicker.c cVar = this.f22442k;
        if (cVar != null) {
            cVar.a();
        }
        O o5 = this.f22443l;
        if (o5 != null) {
            o5.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (R.b.e) {
            return super.getAutoSizeMaxTextSize();
        }
        O o5 = this.f22443l;
        if (o5 != null) {
            return Math.round(o5.f22435i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (R.b.e) {
            return super.getAutoSizeMinTextSize();
        }
        O o5 = this.f22443l;
        if (o5 != null) {
            return Math.round(o5.f22435i.f22471d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (R.b.e) {
            return super.getAutoSizeStepGranularity();
        }
        O o5 = this.f22443l;
        if (o5 != null) {
            return Math.round(o5.f22435i.f22470c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (R.b.e) {
            return super.getAutoSizeTextAvailableSizes();
        }
        O o5 = this.f22443l;
        if (o5 != null) {
            return o5.f22435i.f22472f;
        }
        return new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (R.b.e) {
            if (super.getAutoSizeTextType() != 1) {
                return 0;
            }
            return 1;
        }
        O o5 = this.f22443l;
        if (o5 == null) {
            return 0;
        }
        return o5.f22435i.f22468a;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return com.bumptech.glide.d.i0(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        com.google.android.material.datepicker.c cVar = this.f22442k;
        if (cVar != null) {
            return cVar.i();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        com.google.android.material.datepicker.c cVar = this.f22442k;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        C0128i c0128i = this.f22443l.f22434h;
        if (c0128i != null) {
            return (ColorStateList) c0128i.f3415c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        C0128i c0128i = this.f22443l.f22434h;
        if (c0128i != null) {
            return (PorterDuff.Mode) c0128i.f3416d;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        a();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C1896B c1896b;
        Object systemService;
        TextClassifier textClassifier;
        if (Build.VERSION.SDK_INT < 28 && (c1896b = this.f22444m) != null) {
            TextClassifier textClassifier2 = (TextClassifier) c1896b.f22339c;
            if (textClassifier2 == null) {
                systemService = ((TextView) c1896b.f22338b).getContext().getSystemService((Class<Object>) AbstractC1736a.B());
                TextClassificationManager j6 = AbstractC1736a.j(systemService);
                if (j6 != null) {
                    textClassifier = j6.getTextClassifier();
                    return textClassifier;
                }
                return TextClassifier.NO_OP;
            }
            return textClassifier2;
        }
        return super.getTextClassifier();
    }

    public M.c getTextMetricsParamsCompat() {
        return com.bumptech.glide.d.x(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f22443l.getClass();
        O.f(editorInfo, onCreateInputConnection, this);
        e2.e.E(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        O o5 = this.f22443l;
        if (o5 != null && !R.b.e) {
            o5.f22435i.a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i6, int i7) {
        a();
        super.onMeasure(i6, i7);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        O o5 = this.f22443l;
        if (o5 != null && !R.b.e) {
            U u4 = o5.f22435i;
            if (u4.f()) {
                u4.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().c(z5);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i6, int i7, int i8, int i9) {
        if (R.b.e) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
            return;
        }
        O o5 = this.f22443l;
        if (o5 != null) {
            o5.g(i6, i7, i8, i9);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i6) {
        if (R.b.e) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
            return;
        }
        O o5 = this.f22443l;
        if (o5 != null) {
            o5.h(iArr, i6);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i6) {
        if (R.b.e) {
            super.setAutoSizeTextTypeWithDefaults(i6);
            return;
        }
        O o5 = this.f22443l;
        if (o5 != null) {
            o5.i(i6);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        com.google.android.material.datepicker.c cVar = this.f22442k;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        com.google.android.material.datepicker.c cVar = this.f22442k;
        if (cVar != null) {
            cVar.o(i6);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        O o5 = this.f22443l;
        if (o5 != null) {
            o5.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        O o5 = this.f22443l;
        if (o5 != null) {
            o5.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        O o5 = this.f22443l;
        if (o5 != null) {
            o5.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        O o5 = this.f22443l;
        if (o5 != null) {
            o5.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(com.bumptech.glide.d.j0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().d(z5);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i6);
        } else {
            com.bumptech.glide.d.Q(this, i6);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i6);
        } else {
            com.bumptech.glide.d.R(this, i6);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i6) {
        com.bumptech.glide.d.h(i6);
        if (i6 != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i6 - r0, 1.0f);
        }
    }

    public void setPrecomputedText(M.d dVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        com.bumptech.glide.d.x(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        com.google.android.material.datepicker.c cVar = this.f22442k;
        if (cVar != null) {
            cVar.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        com.google.android.material.datepicker.c cVar = this.f22442k;
        if (cVar != null) {
            cVar.u(mode);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, T4.i] */
    @Override // R.l
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        boolean z5;
        O o5 = this.f22443l;
        if (o5.f22434h == null) {
            o5.f22434h = new Object();
        }
        C0128i c0128i = o5.f22434h;
        c0128i.f3415c = colorStateList;
        if (colorStateList != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0128i.f3414b = z5;
        o5.f22430b = c0128i;
        o5.f22431c = c0128i;
        o5.f22432d = c0128i;
        o5.e = c0128i;
        o5.f22433f = c0128i;
        o5.g = c0128i;
        o5.b();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, T4.i] */
    @Override // R.l
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        boolean z5;
        O o5 = this.f22443l;
        if (o5.f22434h == null) {
            o5.f22434h = new Object();
        }
        C0128i c0128i = o5.f22434h;
        c0128i.f3416d = mode;
        if (mode != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0128i.f3413a = z5;
        o5.f22430b = c0128i;
        o5.f22431c = c0128i;
        o5.f22432d = c0128i;
        o5.e = c0128i;
        o5.f22433f = c0128i;
        o5.g = c0128i;
        o5.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        O o5 = this.f22443l;
        if (o5 != null) {
            o5.e(context, i6);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C1896B c1896b;
        if (Build.VERSION.SDK_INT < 28 && (c1896b = this.f22444m) != null) {
            c1896b.f22339c = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }

    public void setTextFuture(Future<M.d> future) {
        this.f22447p = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(M.c cVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = cVar.f2084b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i6 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i6 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i6 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i6 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i6 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i6 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i6 = 7;
            }
        }
        setTextDirection(i6);
        int i7 = Build.VERSION.SDK_INT;
        TextPaint textPaint = cVar.f2083a;
        if (i7 < 23) {
            float textScaleX = textPaint.getTextScaleX();
            getPaint().set(textPaint);
            if (textScaleX == getTextScaleX()) {
                setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            setTextScaleX(textScaleX);
            return;
        }
        getPaint().set(textPaint);
        D.c.l(this, cVar.f2085c);
        D.c.o(this, cVar.f2086d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i6, float f6) {
        boolean z5 = R.b.e;
        if (z5) {
            super.setTextSize(i6, f6);
            return;
        }
        O o5 = this.f22443l;
        if (o5 != null && !z5) {
            U u4 = o5.f22435i;
            if (!u4.f()) {
                u4.g(i6, f6);
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i6) {
        Typeface typeface2;
        if (this.f22446o) {
            return;
        }
        if (typeface != null && i6 > 0) {
            Context context = getContext();
            com.bumptech.glide.e eVar = H.e.f1418a;
            if (context != null) {
                typeface2 = Typeface.create(typeface, i6);
            } else {
                throw new IllegalArgumentException("Context cannot be null");
            }
        } else {
            typeface2 = null;
        }
        this.f22446o = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i6);
        } finally {
            this.f22446o = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        F0.a(context);
        this.f22446o = false;
        E0.a(getContext(), this);
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(this);
        this.f22442k = cVar;
        cVar.l(attributeSet, i6);
        O o5 = new O(this);
        this.f22443l = o5;
        o5.d(attributeSet, i6);
        o5.b();
        C1896B c1896b = new C1896B();
        c1896b.f22338b = this;
        this.f22444m = c1896b;
        getEmojiTextViewHelper().b(attributeSet, i6);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i6 != 0 ? c2.a.q(context, i6) : null, i7 != 0 ? c2.a.q(context, i7) : null, i8 != 0 ? c2.a.q(context, i8) : null, i9 != 0 ? c2.a.q(context, i9) : null);
        O o5 = this.f22443l;
        if (o5 != null) {
            o5.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i6 != 0 ? c2.a.q(context, i6) : null, i7 != 0 ? c2.a.q(context, i7) : null, i8 != 0 ? c2.a.q(context, i8) : null, i9 != 0 ? c2.a.q(context, i9) : null);
        O o5 = this.f22443l;
        if (o5 != null) {
            o5.b();
        }
    }
}
