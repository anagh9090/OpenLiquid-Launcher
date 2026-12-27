package m;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import com.luutinhit.launcher6.B1;
import f.AbstractC1735a;
import k.C1847c;

/* loaded from: classes.dex */
public final class M extends Spinner {

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f22401s = {R.attr.spinnerMode};

    /* renamed from: k, reason: collision with root package name */
    public final com.google.android.material.datepicker.c f22402k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f22403l;

    /* renamed from: m, reason: collision with root package name */
    public final C1901G f22404m;

    /* renamed from: n, reason: collision with root package name */
    public SpinnerAdapter f22405n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f22406o;

    /* renamed from: p, reason: collision with root package name */
    public final L f22407p;

    /* renamed from: q, reason: collision with root package name */
    public int f22408q;

    /* renamed from: r, reason: collision with root package name */
    public final Rect f22409r;

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005e, code lost:
    
        if (r7 == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public M(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.google.android.renderscript.R.attr.spinnerStyle);
        TypedArray typedArray;
        this.f22409r = new Rect();
        E0.a(getContext(), this);
        int[] iArr = AbstractC1735a.f21348w;
        g2.e E5 = g2.e.E(context, attributeSet, iArr, com.google.android.renderscript.R.attr.spinnerStyle);
        this.f22402k = new com.google.android.material.datepicker.c(this);
        TypedArray typedArray2 = (TypedArray) E5.f21498m;
        int resourceId = typedArray2.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f22403l = new C1847c(context, resourceId);
        } else {
            this.f22403l = context;
        }
        int i6 = -1;
        TypedArray typedArray3 = null;
        try {
            typedArray = context.obtainStyledAttributes(attributeSet, f22401s, com.google.android.renderscript.R.attr.spinnerStyle, 0);
            try {
                if (typedArray.hasValue(0)) {
                    i6 = typedArray.getInt(0, 0);
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                th = th;
                typedArray3 = typedArray;
                if (typedArray3 != null) {
                    typedArray3.recycle();
                }
                throw th;
            }
        } catch (Exception unused2) {
            typedArray = null;
        } catch (Throwable th2) {
            th = th2;
        }
        typedArray.recycle();
        if (i6 != 0) {
            if (i6 == 1) {
                J j6 = new J(this, this.f22403l, attributeSet);
                g2.e E6 = g2.e.E(this.f22403l, attributeSet, iArr, com.google.android.renderscript.R.attr.spinnerStyle);
                this.f22408q = ((TypedArray) E6.f21498m).getLayoutDimension(3, -2);
                j6.g(E6.t(1));
                j6.f22391M = typedArray2.getString(2);
                E6.G();
                this.f22407p = j6;
                this.f22404m = new C1901G(this, this, j6);
            }
        } else {
            B1 b12 = new B1(this);
            this.f22407p = b12;
            b12.f16488n = typedArray2.getString(2);
        }
        CharSequence[] textArray = typedArray2.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter.setDropDownViewResource(com.google.android.renderscript.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter);
        }
        E5.G();
        this.f22406o = true;
        SpinnerAdapter spinnerAdapter = this.f22405n;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f22405n = null;
        }
        this.f22402k.l(attributeSet, com.google.android.renderscript.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i6 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i7 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i7 = Math.max(i7, view.getMeasuredWidth());
        }
        if (drawable != null) {
            Rect rect = this.f22409r;
            drawable.getPadding(rect);
            return rect.left + rect.right + i7;
        }
        return i7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.datepicker.c cVar = this.f22402k;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        L l2 = this.f22407p;
        if (l2 != null) {
            return l2.b();
        }
        return super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        L l2 = this.f22407p;
        if (l2 != null) {
            return l2.m();
        }
        return super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.f22407p != null) {
            return this.f22408q;
        }
        return super.getDropDownWidth();
    }

    public final L getInternalPopup() {
        return this.f22407p;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        L l2 = this.f22407p;
        if (l2 != null) {
            return l2.d();
        }
        return super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f22403l;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        L l2 = this.f22407p;
        if (l2 != null) {
            return l2.n();
        }
        return super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        com.google.android.material.datepicker.c cVar = this.f22402k;
        if (cVar != null) {
            return cVar.i();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        com.google.android.material.datepicker.c cVar = this.f22402k;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        L l2 = this.f22407p;
        if (l2 != null && l2.a()) {
            l2.dismiss();
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f22407p != null && View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i6)), getMeasuredHeight());
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        K k5 = (K) parcelable;
        super.onRestoreInstanceState(k5.getSuperState());
        if (k5.f22398k && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new K2.a(4, this));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, m.K] */
    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z5;
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        L l2 = this.f22407p;
        if (l2 != null && l2.a()) {
            z5 = true;
        } else {
            z5 = false;
        }
        baseSavedState.f22398k = z5;
        return baseSavedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1901G c1901g = this.f22404m;
        if (c1901g != null && c1901g.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        L l2 = this.f22407p;
        if (l2 != null) {
            if (!l2.a()) {
                this.f22407p.l(getTextDirection(), getTextAlignment());
                return true;
            }
            return true;
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        com.google.android.material.datepicker.c cVar = this.f22402k;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        com.google.android.material.datepicker.c cVar = this.f22402k;
        if (cVar != null) {
            cVar.o(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i6) {
        L l2 = this.f22407p;
        if (l2 != null) {
            l2.i(i6);
            l2.k(i6);
        } else {
            super.setDropDownHorizontalOffset(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i6) {
        L l2 = this.f22407p;
        if (l2 != null) {
            l2.h(i6);
        } else {
            super.setDropDownVerticalOffset(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i6) {
        if (this.f22407p != null) {
            this.f22408q = i6;
        } else {
            super.setDropDownWidth(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        L l2 = this.f22407p;
        if (l2 != null) {
            l2.g(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i6) {
        setPopupBackgroundDrawable(c2.a.q(getPopupContext(), i6));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        L l2 = this.f22407p;
        if (l2 != null) {
            l2.e(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        com.google.android.material.datepicker.c cVar = this.f22402k;
        if (cVar != null) {
            cVar.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        com.google.android.material.datepicker.c cVar = this.f22402k;
        if (cVar != null) {
            cVar.u(mode);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.widget.ListAdapter, m.H, java.lang.Object] */
    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        Resources.Theme dropDownViewTheme;
        if (!this.f22406o) {
            this.f22405n = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        L l2 = this.f22407p;
        if (l2 != 0) {
            Context context = this.f22403l;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            ?? obj = new Object();
            obj.f22383k = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                obj.f22384l = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && Build.VERSION.SDK_INT >= 23 && k.k.s(spinnerAdapter)) {
                ThemedSpinnerAdapter k5 = k.k.k(spinnerAdapter);
                dropDownViewTheme = k5.getDropDownViewTheme();
                if (dropDownViewTheme != theme) {
                    k5.setDropDownViewTheme(theme);
                }
            }
            l2.o(obj);
        }
    }
}
