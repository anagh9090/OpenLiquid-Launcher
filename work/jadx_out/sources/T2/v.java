package T2;

import I2.C;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.renderscript.R;
import java.util.Locale;
import m.C1923k0;
import m.C1942v;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public final class v extends C1942v {

    /* renamed from: o, reason: collision with root package name */
    public final C1923k0 f3286o;

    /* renamed from: p, reason: collision with root package name */
    public final AccessibilityManager f3287p;

    /* renamed from: q, reason: collision with root package name */
    public final Rect f3288q;

    /* renamed from: r, reason: collision with root package name */
    public final int f3289r;

    public v(Context context, AttributeSet attributeSet) {
        super(U2.a.a(context, attributeSet, R.attr.autoCompleteTextViewStyle, 0), attributeSet);
        this.f3288q = new Rect();
        Context context2 = getContext();
        TypedArray g = C.g(context2, attributeSet, AbstractC2111a.f24015l, R.attr.autoCompleteTextViewStyle, R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (g.hasValue(0) && g.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f3289r = g.getResourceId(1, R.layout.mtrl_auto_complete_simple_item);
        this.f3287p = (AccessibilityManager) context2.getSystemService("accessibility");
        C1923k0 c1923k0 = new C1923k0(context2);
        this.f3286o = c1923k0;
        c1923k0.f22563H = true;
        c1923k0.f22564I.setFocusable(true);
        c1923k0.f22579y = this;
        c1923k0.f22564I.setInputMethodMode(2);
        c1923k0.o(getAdapter());
        c1923k0.f22580z = new u(0, this);
        if (g.hasValue(2)) {
            setSimpleItems(g.getResourceId(2, 0));
        }
        g.recycle();
    }

    public static void a(v vVar, Object obj) {
        vVar.setText(vVar.convertSelectionToString(obj), false);
    }

    public final TextInputLayout b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout b2 = b();
        if (b2 != null && b2.f16373O) {
            return b2.getHint();
        }
        return super.getHint();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout b2 = b();
        if (b2 != null && b2.f16373O && super.getHint() == null && Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals("meizu")) {
            setHint("");
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i6, int i7) {
        int selectedItemPosition;
        super.onMeasure(i6, i7);
        if (View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout b2 = b();
            int i8 = 0;
            if (adapter != null && b2 != null) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                C1923k0 c1923k0 = this.f3286o;
                if (!c1923k0.f22564I.isShowing()) {
                    selectedItemPosition = -1;
                } else {
                    selectedItemPosition = c1923k0.f22567m.getSelectedItemPosition();
                }
                int min = Math.min(adapter.getCount(), Math.max(0, selectedItemPosition) + 15);
                View view = null;
                int i9 = 0;
                for (int max = Math.max(0, min - 15); max < min; max++) {
                    int itemViewType = adapter.getItemViewType(max);
                    if (itemViewType != i8) {
                        view = null;
                        i8 = itemViewType;
                    }
                    view = adapter.getView(max, view, b2);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i9 = Math.max(i9, view.getMeasuredWidth());
                }
                Drawable background = c1923k0.f22564I.getBackground();
                if (background != null) {
                    Rect rect = this.f3288q;
                    background.getPadding(rect);
                    i9 += rect.left + rect.right;
                }
                i8 = b2.getEndIconView().getMeasuredWidth() + i9;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, i8), View.MeasureSpec.getSize(i6)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t5) {
        super.setAdapter(t5);
        this.f3286o.o(getAdapter());
    }

    public void setSimpleItems(int i6) {
        setSimpleItems(getResources().getStringArray(i6));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        AccessibilityManager accessibilityManager = this.f3287p;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            this.f3286o.c();
        } else {
            super.showDropDown();
        }
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new ArrayAdapter(getContext(), this.f3289r, strArr));
    }
}
