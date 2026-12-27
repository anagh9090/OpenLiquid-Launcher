package androidx.appcompat.widget;

import O.S;
import O.X;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.renderscript.R;
import f.AbstractC1735a;
import java.util.WeakHashMap;
import k.AbstractC1845a;
import l.MenuC1884k;
import l.y;
import m.C1912f;
import m.C1922k;
import m.T0;
import m.ViewOnClickListenerC1904b;

/* loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* renamed from: A */
    public final int f5055A;

    /* renamed from: B */
    public final int f5056B;

    /* renamed from: C */
    public boolean f5057C;

    /* renamed from: D */
    public final int f5058D;

    /* renamed from: k */
    public final G2.b f5059k;

    /* renamed from: l */
    public final Context f5060l;

    /* renamed from: m */
    public ActionMenuView f5061m;

    /* renamed from: n */
    public C1922k f5062n;

    /* renamed from: o */
    public int f5063o;

    /* renamed from: p */
    public X f5064p;

    /* renamed from: q */
    public boolean f5065q;

    /* renamed from: r */
    public boolean f5066r;

    /* renamed from: s */
    public CharSequence f5067s;

    /* renamed from: t */
    public CharSequence f5068t;

    /* renamed from: u */
    public View f5069u;

    /* renamed from: v */
    public View f5070v;

    /* renamed from: w */
    public View f5071w;

    /* renamed from: x */
    public LinearLayout f5072x;

    /* renamed from: y */
    public TextView f5073y;

    /* renamed from: z */
    public TextView f5074z;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        Drawable drawable;
        int resourceId;
        this.f5059k = new G2.b(this);
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            this.f5060l = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.f5060l = context;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1735a.f21331d, R.attr.actionModeStyle, 0);
        if (obtainStyledAttributes.hasValue(0) && (resourceId = obtainStyledAttributes.getResourceId(0, 0)) != 0) {
            drawable = c2.a.q(context, resourceId);
        } else {
            drawable = obtainStyledAttributes.getDrawable(0);
        }
        WeakHashMap weakHashMap = S.f2213a;
        setBackground(drawable);
        this.f5055A = obtainStyledAttributes.getResourceId(5, 0);
        this.f5056B = obtainStyledAttributes.getResourceId(4, 0);
        this.f5063o = obtainStyledAttributes.getLayoutDimension(3, 0);
        this.f5058D = obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }

    public static int f(View view, int i6, int i7) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), i7);
        return Math.max(0, i6 - view.getMeasuredWidth());
    }

    public static int g(int i6, int i7, int i8, View view, boolean z5) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = ((i8 - measuredHeight) / 2) + i7;
        if (z5) {
            view.layout(i6 - measuredWidth, i9, i6, measuredHeight + i9);
        } else {
            view.layout(i6, i9, i6 + measuredWidth, measuredHeight + i9);
        }
        if (z5) {
            return -measuredWidth;
        }
        return measuredWidth;
    }

    public final void c(AbstractC1845a abstractC1845a) {
        View view = this.f5069u;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f5058D, (ViewGroup) this, false);
            this.f5069u = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f5069u);
        }
        View findViewById = this.f5069u.findViewById(R.id.action_mode_close_button);
        this.f5070v = findViewById;
        findViewById.setOnClickListener(new ViewOnClickListenerC1904b(abstractC1845a));
        MenuC1884k d6 = abstractC1845a.d();
        C1922k c1922k = this.f5062n;
        if (c1922k != null) {
            c1922k.c();
            C1912f c1912f = c1922k.f22532E;
            if (c1912f != null && c1912f.b()) {
                c1912f.f22254i.dismiss();
            }
        }
        C1922k c1922k2 = new C1922k(getContext());
        this.f5062n = c1922k2;
        c1922k2.f22549w = true;
        c1922k2.f22550x = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        d6.b(this.f5062n, this.f5060l);
        C1922k c1922k3 = this.f5062n;
        y yVar = c1922k3.f22544r;
        if (yVar == null) {
            y yVar2 = (y) c1922k3.f22540n.inflate(c1922k3.f22542p, (ViewGroup) this, false);
            c1922k3.f22544r = yVar2;
            yVar2.c(c1922k3.f22539m);
            c1922k3.d();
        }
        y yVar3 = c1922k3.f22544r;
        if (yVar != yVar3) {
            ((ActionMenuView) yVar3).setPresenter(c1922k3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) yVar3;
        this.f5061m = actionMenuView;
        WeakHashMap weakHashMap = S.f2213a;
        actionMenuView.setBackground(null);
        addView(this.f5061m, layoutParams);
    }

    public final void d() {
        int i6;
        if (this.f5072x == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f5072x = linearLayout;
            this.f5073y = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f5074z = (TextView) this.f5072x.findViewById(R.id.action_bar_subtitle);
            int i7 = this.f5055A;
            if (i7 != 0) {
                this.f5073y.setTextAppearance(getContext(), i7);
            }
            int i8 = this.f5056B;
            if (i8 != 0) {
                this.f5074z.setTextAppearance(getContext(), i8);
            }
        }
        this.f5073y.setText(this.f5067s);
        this.f5074z.setText(this.f5068t);
        boolean isEmpty = TextUtils.isEmpty(this.f5067s);
        boolean isEmpty2 = TextUtils.isEmpty(this.f5068t);
        TextView textView = this.f5074z;
        int i9 = 8;
        if (!isEmpty2) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        textView.setVisibility(i6);
        LinearLayout linearLayout2 = this.f5072x;
        if (!isEmpty || !isEmpty2) {
            i9 = 0;
        }
        linearLayout2.setVisibility(i9);
        if (this.f5072x.getParent() == null) {
            addView(this.f5072x);
        }
    }

    public final void e() {
        removeAllViews();
        this.f5071w = null;
        this.f5061m = null;
        this.f5062n = null;
        View view = this.f5070v;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        if (this.f5064p != null) {
            return this.f5059k.f1279l;
        }
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f5063o;
    }

    public CharSequence getSubtitle() {
        return this.f5068t;
    }

    public CharSequence getTitle() {
        return this.f5067s;
    }

    @Override // android.view.View
    /* renamed from: h */
    public final void setVisibility(int i6) {
        if (i6 != getVisibility()) {
            X x2 = this.f5064p;
            if (x2 != null) {
                x2.b();
            }
            super.setVisibility(i6);
        }
    }

    public final X i(int i6, long j6) {
        X x2 = this.f5064p;
        if (x2 != null) {
            x2.b();
        }
        G2.b bVar = this.f5059k;
        if (i6 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            X a6 = S.a(this);
            a6.a(1.0f);
            a6.c(j6);
            ((ActionBarContextView) bVar.f1280m).f5064p = a6;
            bVar.f1279l = i6;
            a6.d(bVar);
            return a6;
        }
        X a7 = S.a(this);
        a7.a(0.0f);
        a7.c(j6);
        ((ActionBarContextView) bVar.f1280m).f5064p = a7;
        bVar.f1279l = i6;
        a7.d(bVar);
        return a7;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i6;
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC1735a.f21328a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        C1922k c1922k = this.f5062n;
        if (c1922k != null) {
            Configuration configuration2 = c1922k.f22538l.getResources().getConfiguration();
            int i7 = configuration2.screenWidthDp;
            int i8 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp <= 600 && i7 <= 600 && ((i7 <= 960 || i8 <= 720) && (i7 <= 720 || i8 <= 960))) {
                if (i7 < 500 && ((i7 <= 640 || i8 <= 480) && (i7 <= 480 || i8 <= 640))) {
                    if (i7 >= 360) {
                        i6 = 3;
                    } else {
                        i6 = 2;
                    }
                } else {
                    i6 = 4;
                }
            } else {
                i6 = 5;
            }
            c1922k.f22528A = i6;
            MenuC1884k menuC1884k = c1922k.f22539m;
            if (menuC1884k != null) {
                menuC1884k.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1922k c1922k = this.f5062n;
        if (c1922k != null) {
            c1922k.c();
            C1912f c1912f = this.f5062n.f22532E;
            if (c1912f != null && c1912f.b()) {
                c1912f.f22254i.dismiss();
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f5066r = false;
        }
        if (!this.f5066r) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f5066r = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f5066r = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int paddingLeft;
        int paddingRight;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean a6 = T0.a(this);
        if (a6) {
            paddingLeft = (i8 - i6) - getPaddingRight();
        } else {
            paddingLeft = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
        View view = this.f5069u;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f5069u.getLayoutParams();
            if (a6) {
                i10 = marginLayoutParams.rightMargin;
            } else {
                i10 = marginLayoutParams.leftMargin;
            }
            if (a6) {
                i11 = marginLayoutParams.leftMargin;
            } else {
                i11 = marginLayoutParams.rightMargin;
            }
            if (a6) {
                i12 = paddingLeft - i10;
            } else {
                i12 = paddingLeft + i10;
            }
            int g = g(i12, paddingTop, paddingTop2, this.f5069u, a6) + i12;
            if (a6) {
                i13 = g - i11;
            } else {
                i13 = g + i11;
            }
            paddingLeft = i13;
        }
        LinearLayout linearLayout = this.f5072x;
        if (linearLayout != null && this.f5071w == null && linearLayout.getVisibility() != 8) {
            paddingLeft += g(paddingLeft, paddingTop, paddingTop2, this.f5072x, a6);
        }
        View view2 = this.f5071w;
        if (view2 != null) {
            g(paddingLeft, paddingTop, paddingTop2, view2, a6);
        }
        if (a6) {
            paddingRight = getPaddingLeft();
        } else {
            paddingRight = (i8 - i6) - getPaddingRight();
        }
        ActionMenuView actionMenuView = this.f5061m;
        if (actionMenuView != null) {
            g(paddingRight, paddingTop, paddingTop2, actionMenuView, !a6);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        boolean z5;
        int i9;
        int i10 = 1073741824;
        if (View.MeasureSpec.getMode(i6) == 1073741824) {
            if (View.MeasureSpec.getMode(i7) != 0) {
                int size = View.MeasureSpec.getSize(i6);
                int i11 = this.f5063o;
                if (i11 <= 0) {
                    i11 = View.MeasureSpec.getSize(i7);
                }
                int paddingBottom = getPaddingBottom() + getPaddingTop();
                int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
                int i12 = i11 - paddingBottom;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
                View view = this.f5069u;
                if (view != null) {
                    int f6 = f(view, paddingLeft, makeMeasureSpec);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f5069u.getLayoutParams();
                    paddingLeft = f6 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                }
                ActionMenuView actionMenuView = this.f5061m;
                if (actionMenuView != null && actionMenuView.getParent() == this) {
                    paddingLeft = f(this.f5061m, paddingLeft, makeMeasureSpec);
                }
                LinearLayout linearLayout = this.f5072x;
                if (linearLayout != null && this.f5071w == null) {
                    if (this.f5057C) {
                        this.f5072x.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                        int measuredWidth = this.f5072x.getMeasuredWidth();
                        if (measuredWidth <= paddingLeft) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            paddingLeft -= measuredWidth;
                        }
                        LinearLayout linearLayout2 = this.f5072x;
                        if (z5) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        linearLayout2.setVisibility(i9);
                    } else {
                        paddingLeft = f(linearLayout, paddingLeft, makeMeasureSpec);
                    }
                }
                View view2 = this.f5071w;
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    int i13 = layoutParams.width;
                    if (i13 != -2) {
                        i8 = 1073741824;
                    } else {
                        i8 = Integer.MIN_VALUE;
                    }
                    if (i13 >= 0) {
                        paddingLeft = Math.min(i13, paddingLeft);
                    }
                    int i14 = layoutParams.height;
                    if (i14 == -2) {
                        i10 = Integer.MIN_VALUE;
                    }
                    if (i14 >= 0) {
                        i12 = Math.min(i14, i12);
                    }
                    this.f5071w.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i8), View.MeasureSpec.makeMeasureSpec(i12, i10));
                }
                if (this.f5063o <= 0) {
                    int childCount = getChildCount();
                    int i15 = 0;
                    for (int i16 = 0; i16 < childCount; i16++) {
                        int measuredHeight = getChildAt(i16).getMeasuredHeight() + paddingBottom;
                        if (measuredHeight > i15) {
                            i15 = measuredHeight;
                        }
                    }
                    setMeasuredDimension(size, i15);
                    return;
                }
                setMeasuredDimension(size, i11);
                return;
            }
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5065q = false;
        }
        if (!this.f5065q) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f5065q = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f5065q = false;
        return true;
    }

    public void setContentHeight(int i6) {
        this.f5063o = i6;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f5071w;
        if (view2 != null) {
            removeView(view2);
        }
        this.f5071w = view;
        if (view != null && (linearLayout = this.f5072x) != null) {
            removeView(linearLayout);
            this.f5072x = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f5068t = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f5067s = charSequence;
        d();
        S.q(this, charSequence);
    }

    public void setTitleOptional(boolean z5) {
        if (z5 != this.f5057C) {
            requestLayout();
        }
        this.f5057C = z5;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
