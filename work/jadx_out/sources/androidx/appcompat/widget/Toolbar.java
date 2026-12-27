package androidx.appcompat.widget;

import B3.l;
import O.S;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.gms.ads.internal.util.G;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.activity.u;
import f.AbstractC1735a;
import g2.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k.C1852h;
import k0.AbstractC1854a;
import l.MenuC1884k;
import l.m;
import m.C1922k;
import m.C1938s0;
import m.H0;
import m.I0;
import m.J0;
import m.K0;
import m.L0;
import m.M0;
import m.N0;
import m.P;
import m.T0;
import m.Y;
import m2.h;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: A, reason: collision with root package name */
    public int f5248A;

    /* renamed from: B, reason: collision with root package name */
    public int f5249B;

    /* renamed from: C, reason: collision with root package name */
    public int f5250C;

    /* renamed from: D, reason: collision with root package name */
    public C1938s0 f5251D;

    /* renamed from: E, reason: collision with root package name */
    public int f5252E;

    /* renamed from: F, reason: collision with root package name */
    public int f5253F;

    /* renamed from: G, reason: collision with root package name */
    public final int f5254G;

    /* renamed from: H, reason: collision with root package name */
    public CharSequence f5255H;

    /* renamed from: I, reason: collision with root package name */
    public CharSequence f5256I;

    /* renamed from: J, reason: collision with root package name */
    public ColorStateList f5257J;

    /* renamed from: K, reason: collision with root package name */
    public ColorStateList f5258K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f5259L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f5260M;

    /* renamed from: N, reason: collision with root package name */
    public final ArrayList f5261N;

    /* renamed from: O, reason: collision with root package name */
    public final ArrayList f5262O;

    /* renamed from: P, reason: collision with root package name */
    public final int[] f5263P;

    /* renamed from: Q, reason: collision with root package name */
    public final h f5264Q;

    /* renamed from: R, reason: collision with root package name */
    public ArrayList f5265R;

    /* renamed from: S, reason: collision with root package name */
    public final u f5266S;

    /* renamed from: T, reason: collision with root package name */
    public N0 f5267T;

    /* renamed from: U, reason: collision with root package name */
    public C1922k f5268U;

    /* renamed from: V, reason: collision with root package name */
    public I0 f5269V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f5270W;

    /* renamed from: a0, reason: collision with root package name */
    public final G f5271a0;

    /* renamed from: k, reason: collision with root package name */
    public ActionMenuView f5272k;

    /* renamed from: l, reason: collision with root package name */
    public P f5273l;

    /* renamed from: m, reason: collision with root package name */
    public P f5274m;

    /* renamed from: n, reason: collision with root package name */
    public AppCompatImageButton f5275n;

    /* renamed from: o, reason: collision with root package name */
    public AppCompatImageView f5276o;

    /* renamed from: p, reason: collision with root package name */
    public final Drawable f5277p;

    /* renamed from: q, reason: collision with root package name */
    public final CharSequence f5278q;

    /* renamed from: r, reason: collision with root package name */
    public AppCompatImageButton f5279r;

    /* renamed from: s, reason: collision with root package name */
    public View f5280s;

    /* renamed from: t, reason: collision with root package name */
    public Context f5281t;

    /* renamed from: u, reason: collision with root package name */
    public int f5282u;

    /* renamed from: v, reason: collision with root package name */
    public int f5283v;

    /* renamed from: w, reason: collision with root package name */
    public int f5284w;

    /* renamed from: x, reason: collision with root package name */
    public final int f5285x;

    /* renamed from: y, reason: collision with root package name */
    public final int f5286y;

    /* renamed from: z, reason: collision with root package name */
    public int f5287z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i6 = 0; i6 < menu.size(); i6++) {
            arrayList.add(menu.getItem(i6));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C1852h(getContext());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [m.J0, android.view.ViewGroup$MarginLayoutParams] */
    public static J0 h() {
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.f22397b = 0;
        marginLayoutParams.f22396a = 8388627;
        return marginLayoutParams;
    }

    public static J0 i(ViewGroup.LayoutParams layoutParams) {
        boolean z5 = layoutParams instanceof J0;
        if (z5) {
            J0 j02 = (J0) layoutParams;
            J0 j03 = new J0(j02);
            j03.f22397b = 0;
            j03.f22397b = j02.f22397b;
            return j03;
        }
        if (z5) {
            J0 j04 = new J0((J0) layoutParams);
            j04.f22397b = 0;
            return j04;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            J0 j05 = new J0(marginLayoutParams);
            j05.f22397b = 0;
            ((ViewGroup.MarginLayoutParams) j05).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) j05).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) j05).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) j05).bottomMargin = marginLayoutParams.bottomMargin;
            return j05;
        }
        J0 j06 = new J0(layoutParams);
        j06.f22397b = 0;
        return j06;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i6, ArrayList arrayList) {
        boolean z5;
        WeakHashMap weakHashMap = S.f2213a;
        if (getLayoutDirection() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, getLayoutDirection());
        arrayList.clear();
        if (z5) {
            for (int i7 = childCount - 1; i7 >= 0; i7--) {
                View childAt = getChildAt(i7);
                J0 j02 = (J0) childAt.getLayoutParams();
                if (j02.f22397b == 0 && s(childAt)) {
                    int i8 = j02.f22396a;
                    WeakHashMap weakHashMap2 = S.f2213a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i8, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt2 = getChildAt(i9);
            J0 j03 = (J0) childAt2.getLayoutParams();
            if (j03.f22397b == 0 && s(childAt2)) {
                int i10 = j03.f22396a;
                WeakHashMap weakHashMap3 = S.f2213a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i10, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z5) {
        J0 j02;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            j02 = h();
        } else if (!checkLayoutParams(layoutParams)) {
            j02 = i(layoutParams);
        } else {
            j02 = (J0) layoutParams;
        }
        j02.f22397b = 1;
        if (z5 && this.f5280s != null) {
            view.setLayoutParams(j02);
            this.f5262O.add(view);
        } else {
            addView(view, j02);
        }
    }

    public final void c() {
        if (this.f5279r == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f5279r = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f5277p);
            this.f5279r.setContentDescription(this.f5278q);
            J0 h6 = h();
            h6.f22396a = (this.f5285x & 112) | 8388611;
            h6.f22397b = 2;
            this.f5279r.setLayoutParams(h6);
            this.f5279r.setOnClickListener(new H0(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (super.checkLayoutParams(layoutParams) && (layoutParams instanceof J0)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m.s0] */
    public final void d() {
        if (this.f5251D == null) {
            ?? obj = new Object();
            obj.f22620a = 0;
            obj.f22621b = 0;
            obj.f22622c = Integer.MIN_VALUE;
            obj.f22623d = Integer.MIN_VALUE;
            obj.e = 0;
            obj.f22624f = 0;
            obj.g = false;
            obj.f22625h = false;
            this.f5251D = obj;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f5272k;
        if (actionMenuView.f5112z == null) {
            MenuC1884k menuC1884k = (MenuC1884k) actionMenuView.getMenu();
            if (this.f5269V == null) {
                this.f5269V = new I0(this);
            }
            this.f5272k.setExpandedActionViewsExclusive(true);
            menuC1884k.b(this.f5269V, this.f5281t);
        }
    }

    public final void f() {
        if (this.f5272k == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f5272k = actionMenuView;
            actionMenuView.setPopupTheme(this.f5282u);
            this.f5272k.setOnMenuItemClickListener(this.f5266S);
            this.f5272k.getClass();
            J0 h6 = h();
            h6.f22396a = (this.f5285x & 112) | 8388613;
            this.f5272k.setLayoutParams(h6);
            b(this.f5272k, false);
        }
    }

    public final void g() {
        if (this.f5275n == null) {
            this.f5275n = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            J0 h6 = h();
            h6.f22396a = (this.f5285x & 112) | 8388611;
            this.f5275n.setLayoutParams(h6);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        AppCompatImageButton appCompatImageButton = this.f5279r;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        AppCompatImageButton appCompatImageButton = this.f5279r;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C1938s0 c1938s0 = this.f5251D;
        if (c1938s0 != null) {
            if (c1938s0.g) {
                return c1938s0.f22620a;
            }
            return c1938s0.f22621b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i6 = this.f5253F;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        return getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C1938s0 c1938s0 = this.f5251D;
        if (c1938s0 != null) {
            return c1938s0.f22620a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C1938s0 c1938s0 = this.f5251D;
        if (c1938s0 != null) {
            return c1938s0.f22621b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C1938s0 c1938s0 = this.f5251D;
        if (c1938s0 != null) {
            if (c1938s0.g) {
                return c1938s0.f22621b;
            }
            return c1938s0.f22620a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i6 = this.f5252E;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC1884k menuC1884k;
        ActionMenuView actionMenuView = this.f5272k;
        if (actionMenuView != null && (menuC1884k = actionMenuView.f5112z) != null && menuC1884k.hasVisibleItems()) {
            return Math.max(getContentInsetEnd(), Math.max(this.f5253F, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = S.f2213a;
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = S.f2213a;
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f5252E, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f5276o;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f5276o;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f5272k.getMenu();
    }

    public View getNavButtonView() {
        return this.f5275n;
    }

    public CharSequence getNavigationContentDescription() {
        AppCompatImageButton appCompatImageButton = this.f5275n;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        AppCompatImageButton appCompatImageButton = this.f5275n;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public C1922k getOuterActionMenuPresenter() {
        return this.f5268U;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f5272k.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f5281t;
    }

    public int getPopupTheme() {
        return this.f5282u;
    }

    public CharSequence getSubtitle() {
        return this.f5256I;
    }

    public final TextView getSubtitleTextView() {
        return this.f5274m;
    }

    public CharSequence getTitle() {
        return this.f5255H;
    }

    public int getTitleMarginBottom() {
        return this.f5250C;
    }

    public int getTitleMarginEnd() {
        return this.f5248A;
    }

    public int getTitleMarginStart() {
        return this.f5287z;
    }

    public int getTitleMarginTop() {
        return this.f5249B;
    }

    public final TextView getTitleTextView() {
        return this.f5273l;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [m.N0, java.lang.Object] */
    public Y getWrapper() {
        boolean z5;
        Drawable drawable;
        if (this.f5267T == null) {
            ?? obj = new Object();
            obj.f22427n = 0;
            obj.f22416a = this;
            obj.f22421h = getTitle();
            obj.f22422i = getSubtitle();
            if (obj.f22421h != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            obj.g = z5;
            obj.f22420f = getNavigationIcon();
            String str = null;
            e E5 = e.E(getContext(), null, AbstractC1735a.f21328a, R.attr.actionBarStyle);
            obj.f22428o = E5.t(15);
            TypedArray typedArray = (TypedArray) E5.f21498m;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                obj.g = true;
                obj.f22421h = text;
                if ((obj.f22417b & 8) != 0) {
                    Toolbar toolbar = obj.f22416a;
                    toolbar.setTitle(text);
                    if (obj.g) {
                        S.q(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                obj.f22422i = text2;
                if ((obj.f22417b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable t5 = E5.t(20);
            if (t5 != null) {
                obj.e = t5;
                obj.c();
            }
            Drawable t6 = E5.t(17);
            if (t6 != null) {
                obj.f22419d = t6;
                obj.c();
            }
            if (obj.f22420f == null && (drawable = obj.f22428o) != null) {
                obj.f22420f = drawable;
                int i6 = obj.f22417b & 4;
                Toolbar toolbar2 = obj.f22416a;
                if (i6 != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            obj.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = obj.f22418c;
                if (view != null && (obj.f22417b & 16) != 0) {
                    removeView(view);
                }
                obj.f22418c = inflate;
                if (inflate != null && (obj.f22417b & 16) != 0) {
                    addView(inflate);
                }
                obj.a(obj.f22417b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int max = Math.max(dimensionPixelOffset, 0);
                int max2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.f5251D.a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f5283v = resourceId2;
                P p5 = this.f5273l;
                if (p5 != null) {
                    p5.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f5284w = resourceId3;
                P p6 = this.f5274m;
                if (p6 != null) {
                    p6.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            E5.G();
            if (R.string.abc_action_bar_up_description != obj.f22427n) {
                obj.f22427n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i7 = obj.f22427n;
                    if (i7 != 0) {
                        str = getContext().getString(i7);
                    }
                    obj.f22423j = str;
                    obj.b();
                }
            }
            obj.f22423j = getNavigationContentDescription();
            setNavigationOnClickListener(new M0(obj));
            this.f5267T = obj;
        }
        return this.f5267T;
    }

    public final int j(int i6, View view) {
        int i7;
        J0 j02 = (J0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i6 > 0) {
            i7 = (measuredHeight - i6) / 2;
        } else {
            i7 = 0;
        }
        int i8 = j02.f22396a & 112;
        if (i8 != 16 && i8 != 48 && i8 != 80) {
            i8 = this.f5254G & 112;
        }
        if (i8 != 48) {
            if (i8 != 80) {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i9 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
                int i10 = ((ViewGroup.MarginLayoutParams) j02).topMargin;
                if (i9 < i10) {
                    i9 = i10;
                } else {
                    int i11 = (((height - paddingBottom) - measuredHeight) - i9) - paddingTop;
                    int i12 = ((ViewGroup.MarginLayoutParams) j02).bottomMargin;
                    if (i11 < i12) {
                        i9 = Math.max(0, i9 - (i12 - i11));
                    }
                }
                return paddingTop + i9;
            }
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) j02).bottomMargin) - i7;
        }
        return getPaddingTop() - i7;
    }

    public final void m() {
        ArrayList arrayList = this.f5265R;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenu();
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f5264Q.f22688m).iterator();
        if (!it.hasNext()) {
            ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
            currentMenuItems2.removeAll(currentMenuItems);
            this.f5265R = currentMenuItems2;
            return;
        }
        throw AbstractC1854a.m(it);
    }

    public final boolean n(View view) {
        if (view.getParent() != this && !this.f5262O.contains(view)) {
            return false;
        }
        return true;
    }

    public final int o(View view, int i6, int i7, int[] iArr) {
        J0 j02 = (J0) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) j02).leftMargin - iArr[0];
        int max = Math.max(0, i8) + i6;
        iArr[0] = Math.max(0, -i8);
        int j6 = j(i7, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, j6, max + measuredWidth, view.getMeasuredHeight() + j6);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) j02).rightMargin + max;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f5271a0);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f5260M = false;
        }
        if (!this.f5260M) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f5260M = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f5260M = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0295 A[LOOP:0: B:40:0x0293->B:41:0x0295, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02ad A[LOOP:1: B:44:0x02ab->B:45:0x02ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02cc A[LOOP:2: B:48:0x02ca->B:49:0x02cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0320 A[LOOP:3: B:57:0x031e->B:58:0x0320, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x021c  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        boolean z6;
        int i10;
        int i11;
        int i12;
        boolean s4;
        boolean s5;
        int i13;
        int i14;
        P p5;
        P p6;
        boolean z7;
        int i15;
        boolean z8;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int size;
        int i23;
        int i24;
        int size2;
        int i25;
        int size3;
        int i26;
        int i27;
        int size4;
        int i28;
        WeakHashMap weakHashMap = S.f2213a;
        if (getLayoutDirection() == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i29 = width - paddingRight;
        int[] iArr = this.f5263P;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight >= 0) {
            i10 = Math.min(minimumHeight, i9 - i7);
        } else {
            i10 = 0;
        }
        if (s(this.f5275n)) {
            if (z6) {
                i12 = p(this.f5275n, i29, i10, iArr);
                i11 = paddingLeft;
                if (s(this.f5279r)) {
                    if (z6) {
                        i12 = p(this.f5279r, i12, i10, iArr);
                    } else {
                        i11 = o(this.f5279r, i11, i10, iArr);
                    }
                }
                if (s(this.f5272k)) {
                    if (z6) {
                        i11 = o(this.f5272k, i11, i10, iArr);
                    } else {
                        i12 = p(this.f5272k, i12, i10, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i11);
                iArr[1] = Math.max(0, currentContentInsetRight - (i29 - i12));
                int max = Math.max(i11, currentContentInsetLeft);
                int min = Math.min(i12, i29 - currentContentInsetRight);
                if (s(this.f5280s)) {
                    if (z6) {
                        min = p(this.f5280s, min, i10, iArr);
                    } else {
                        max = o(this.f5280s, max, i10, iArr);
                    }
                }
                if (s(this.f5276o)) {
                    if (z6) {
                        min = p(this.f5276o, min, i10, iArr);
                    } else {
                        max = o(this.f5276o, max, i10, iArr);
                    }
                }
                s4 = s(this.f5273l);
                s5 = s(this.f5274m);
                if (!s4) {
                    J0 j02 = (J0) this.f5273l.getLayoutParams();
                    i13 = max;
                    i14 = this.f5273l.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) j02).topMargin + ((ViewGroup.MarginLayoutParams) j02).bottomMargin;
                } else {
                    i13 = max;
                    i14 = 0;
                }
                if (!s5) {
                    J0 j03 = (J0) this.f5274m.getLayoutParams();
                    int i30 = i14;
                    i14 = this.f5274m.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) j03).topMargin + ((ViewGroup.MarginLayoutParams) j03).bottomMargin + i30;
                }
                if (!s4 || s5) {
                    if (!s4) {
                        p5 = this.f5273l;
                    } else {
                        p5 = this.f5274m;
                    }
                    if (!s5) {
                        p6 = this.f5274m;
                    } else {
                        p6 = this.f5273l;
                    }
                    J0 j04 = (J0) p5.getLayoutParams();
                    J0 j05 = (J0) p6.getLayoutParams();
                    int i31 = i14;
                    if ((!s4 && this.f5273l.getMeasuredWidth() > 0) || (s5 && this.f5274m.getMeasuredWidth() > 0)) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    i15 = this.f5254G & 112;
                    z8 = z6;
                    if (i15 == 48) {
                        if (i15 != 80) {
                            int i32 = (((height - paddingTop2) - paddingBottom) - i31) / 2;
                            int i33 = ((ViewGroup.MarginLayoutParams) j04).topMargin + this.f5249B;
                            if (i32 < i33) {
                                i32 = i33;
                            } else {
                                int i34 = (((height - paddingBottom) - i31) - i32) - paddingTop2;
                                int i35 = ((ViewGroup.MarginLayoutParams) j04).bottomMargin;
                                int i36 = this.f5250C;
                                if (i34 < i35 + i36) {
                                    i32 = Math.max(0, i32 - ((((ViewGroup.MarginLayoutParams) j05).bottomMargin + i36) - i34));
                                }
                            }
                            paddingTop = paddingTop2 + i32;
                        } else {
                            paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) j05).bottomMargin) - this.f5250C) - i31;
                        }
                    } else {
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) j04).topMargin + this.f5249B;
                    }
                    if (!z8) {
                        if (z7) {
                            i20 = this.f5287z;
                        } else {
                            i20 = 0;
                        }
                        int i37 = i20 - iArr[1];
                        min -= Math.max(0, i37);
                        iArr[1] = Math.max(0, -i37);
                        if (s4) {
                            J0 j06 = (J0) this.f5273l.getLayoutParams();
                            int measuredWidth = min - this.f5273l.getMeasuredWidth();
                            int measuredHeight = this.f5273l.getMeasuredHeight() + paddingTop;
                            this.f5273l.layout(measuredWidth, paddingTop, min, measuredHeight);
                            i21 = measuredWidth - this.f5248A;
                            paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) j06).bottomMargin;
                        } else {
                            i21 = min;
                        }
                        if (s5) {
                            int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((J0) this.f5274m.getLayoutParams())).topMargin;
                            this.f5274m.layout(min - this.f5274m.getMeasuredWidth(), i38, min, this.f5274m.getMeasuredHeight() + i38);
                            i22 = min - this.f5248A;
                        } else {
                            i22 = min;
                        }
                        if (z7) {
                            min = Math.min(i21, i22);
                        }
                    } else {
                        if (z7) {
                            i16 = this.f5287z;
                        } else {
                            i16 = 0;
                        }
                        int i39 = i16 - iArr[0];
                        int max2 = Math.max(0, i39) + i13;
                        iArr[0] = Math.max(0, -i39);
                        if (s4) {
                            J0 j07 = (J0) this.f5273l.getLayoutParams();
                            int measuredWidth2 = this.f5273l.getMeasuredWidth() + max2;
                            int measuredHeight2 = this.f5273l.getMeasuredHeight() + paddingTop;
                            this.f5273l.layout(max2, paddingTop, measuredWidth2, measuredHeight2);
                            i17 = measuredWidth2 + this.f5248A;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) j07).bottomMargin;
                        } else {
                            i17 = max2;
                        }
                        if (s5) {
                            int i40 = paddingTop + ((ViewGroup.MarginLayoutParams) ((J0) this.f5274m.getLayoutParams())).topMargin;
                            int measuredWidth3 = this.f5274m.getMeasuredWidth() + max2;
                            this.f5274m.layout(max2, i40, measuredWidth3, this.f5274m.getMeasuredHeight() + i40);
                            i18 = measuredWidth3 + this.f5248A;
                        } else {
                            i18 = max2;
                        }
                        if (z7) {
                            i19 = Math.max(i17, i18);
                        } else {
                            i19 = max2;
                        }
                        ArrayList arrayList = this.f5261N;
                        a(3, arrayList);
                        size = arrayList.size();
                        i23 = i19;
                        for (i24 = 0; i24 < size; i24++) {
                            i23 = o((View) arrayList.get(i24), i23, i10, iArr);
                        }
                        a(5, arrayList);
                        size2 = arrayList.size();
                        for (i25 = 0; i25 < size2; i25++) {
                            min = p((View) arrayList.get(i25), min, i10, iArr);
                        }
                        a(1, arrayList);
                        int i41 = iArr[0];
                        int i42 = iArr[1];
                        size3 = arrayList.size();
                        int i43 = i41;
                        i26 = 0;
                        int i44 = 0;
                        while (i26 < size3) {
                            View view = (View) arrayList.get(i26);
                            J0 j08 = (J0) view.getLayoutParams();
                            int i45 = i42;
                            int i46 = ((ViewGroup.MarginLayoutParams) j08).leftMargin - i43;
                            int i47 = ((ViewGroup.MarginLayoutParams) j08).rightMargin - i45;
                            int max3 = Math.max(0, i46);
                            int max4 = Math.max(0, i47);
                            int max5 = Math.max(0, -i46);
                            int max6 = Math.max(0, -i47);
                            i44 += view.getMeasuredWidth() + max3 + max4;
                            i26++;
                            i43 = max5;
                            i42 = max6;
                        }
                        i27 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i44 / 2);
                        int i48 = i44 + i27;
                        if (i27 >= i23) {
                            if (i48 > min) {
                                i23 = i27 - (i48 - min);
                            } else {
                                i23 = i27;
                            }
                        }
                        size4 = arrayList.size();
                        for (i28 = 0; i28 < size4; i28++) {
                            i23 = o((View) arrayList.get(i28), i23, i10, iArr);
                        }
                        arrayList.clear();
                        return;
                    }
                }
                i19 = i13;
                ArrayList arrayList2 = this.f5261N;
                a(3, arrayList2);
                size = arrayList2.size();
                i23 = i19;
                while (i24 < size) {
                }
                a(5, arrayList2);
                size2 = arrayList2.size();
                while (i25 < size2) {
                }
                a(1, arrayList2);
                int i412 = iArr[0];
                int i422 = iArr[1];
                size3 = arrayList2.size();
                int i432 = i412;
                i26 = 0;
                int i442 = 0;
                while (i26 < size3) {
                }
                i27 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i442 / 2);
                int i482 = i442 + i27;
                if (i27 >= i23) {
                }
                size4 = arrayList2.size();
                while (i28 < size4) {
                }
                arrayList2.clear();
                return;
            }
            i11 = o(this.f5275n, paddingLeft, i10, iArr);
        } else {
            i11 = paddingLeft;
        }
        i12 = i29;
        if (s(this.f5279r)) {
        }
        if (s(this.f5272k)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i11);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i29 - i12));
        int max7 = Math.max(i11, currentContentInsetLeft2);
        int min2 = Math.min(i12, i29 - currentContentInsetRight2);
        if (s(this.f5280s)) {
        }
        if (s(this.f5276o)) {
        }
        s4 = s(this.f5273l);
        s5 = s(this.f5274m);
        if (!s4) {
        }
        if (!s5) {
        }
        if (!s4) {
        }
        if (!s4) {
        }
        if (!s5) {
        }
        J0 j042 = (J0) p5.getLayoutParams();
        J0 j052 = (J0) p6.getLayoutParams();
        int i312 = i14;
        if (!s4) {
        }
        z7 = false;
        i15 = this.f5254G & 112;
        z8 = z6;
        if (i15 == 48) {
        }
        if (!z8) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean a6 = T0.a(this);
        int i15 = !a6 ? 1 : 0;
        int i16 = 0;
        if (s(this.f5275n)) {
            r(this.f5275n, i6, 0, i7, this.f5286y);
            i8 = k(this.f5275n) + this.f5275n.getMeasuredWidth();
            i9 = Math.max(0, l(this.f5275n) + this.f5275n.getMeasuredHeight());
            i10 = View.combineMeasuredStates(0, this.f5275n.getMeasuredState());
        } else {
            i8 = 0;
            i9 = 0;
            i10 = 0;
        }
        if (s(this.f5279r)) {
            r(this.f5279r, i6, 0, i7, this.f5286y);
            i8 = k(this.f5279r) + this.f5279r.getMeasuredWidth();
            i9 = Math.max(i9, l(this.f5279r) + this.f5279r.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f5279r.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i8);
        int max2 = Math.max(0, currentContentInsetStart - i8);
        int[] iArr = this.f5263P;
        iArr[a6 ? 1 : 0] = max2;
        if (s(this.f5272k)) {
            r(this.f5272k, i6, max, i7, this.f5286y);
            i11 = k(this.f5272k) + this.f5272k.getMeasuredWidth();
            i9 = Math.max(i9, l(this.f5272k) + this.f5272k.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f5272k.getMeasuredState());
        } else {
            i11 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i11);
        iArr[i15] = Math.max(0, currentContentInsetEnd - i11);
        if (s(this.f5280s)) {
            max3 += q(this.f5280s, i6, max3, i7, 0, iArr);
            i9 = Math.max(i9, l(this.f5280s) + this.f5280s.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f5280s.getMeasuredState());
        }
        if (s(this.f5276o)) {
            max3 += q(this.f5276o, i6, max3, i7, 0, iArr);
            i9 = Math.max(i9, l(this.f5276o) + this.f5276o.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f5276o.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (((J0) childAt.getLayoutParams()).f22397b == 0 && s(childAt)) {
                max3 += q(childAt, i6, max3, i7, 0, iArr);
                int max4 = Math.max(i9, l(childAt) + childAt.getMeasuredHeight());
                i10 = View.combineMeasuredStates(i10, childAt.getMeasuredState());
                i9 = max4;
            } else {
                max3 = max3;
            }
        }
        int i18 = max3;
        int i19 = this.f5249B + this.f5250C;
        int i20 = this.f5287z + this.f5248A;
        if (s(this.f5273l)) {
            q(this.f5273l, i6, i18 + i20, i7, i19, iArr);
            int k5 = k(this.f5273l) + this.f5273l.getMeasuredWidth();
            i14 = l(this.f5273l) + this.f5273l.getMeasuredHeight();
            i12 = View.combineMeasuredStates(i10, this.f5273l.getMeasuredState());
            i13 = k5;
        } else {
            i12 = i10;
            i13 = 0;
            i14 = 0;
        }
        if (s(this.f5274m)) {
            i13 = Math.max(i13, q(this.f5274m, i6, i18 + i20, i7, i19 + i14, iArr));
            i14 += l(this.f5274m) + this.f5274m.getMeasuredHeight();
            i12 = View.combineMeasuredStates(i12, this.f5274m.getMeasuredState());
        }
        int max5 = Math.max(i9, i14);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i18 + i13;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max5;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i6, (-16777216) & i12);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i7, i12 << 16);
        if (this.f5270W) {
            int childCount2 = getChildCount();
            for (int i21 = 0; i21 < childCount2; i21++) {
                View childAt2 = getChildAt(i21);
                if (!s(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i16);
        }
        i16 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i16);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuC1884k menuC1884k;
        MenuItem findItem;
        if (!(parcelable instanceof L0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        L0 l02 = (L0) parcelable;
        super.onRestoreInstanceState(l02.f3533k);
        ActionMenuView actionMenuView = this.f5272k;
        if (actionMenuView != null) {
            menuC1884k = actionMenuView.f5112z;
        } else {
            menuC1884k = null;
        }
        int i6 = l02.f22399m;
        if (i6 != 0 && this.f5269V != null && menuC1884k != null && (findItem = menuC1884k.findItem(i6)) != null) {
            findItem.expandActionView();
        }
        if (l02.f22400n) {
            G g = this.f5271a0;
            removeCallbacks(g);
            post(g);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        d();
        C1938s0 c1938s0 = this.f5251D;
        boolean z5 = true;
        if (i6 != 1) {
            z5 = false;
        }
        if (z5 == c1938s0.g) {
            return;
        }
        c1938s0.g = z5;
        if (c1938s0.f22625h) {
            if (z5) {
                int i7 = c1938s0.f22623d;
                if (i7 == Integer.MIN_VALUE) {
                    i7 = c1938s0.e;
                }
                c1938s0.f22620a = i7;
                int i8 = c1938s0.f22622c;
                if (i8 == Integer.MIN_VALUE) {
                    i8 = c1938s0.f22624f;
                }
                c1938s0.f22621b = i8;
                return;
            }
            int i9 = c1938s0.f22622c;
            if (i9 == Integer.MIN_VALUE) {
                i9 = c1938s0.e;
            }
            c1938s0.f22620a = i9;
            int i10 = c1938s0.f22623d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = c1938s0.f22624f;
            }
            c1938s0.f22621b = i10;
            return;
        }
        c1938s0.f22620a = c1938s0.e;
        c1938s0.f22621b = c1938s0.f22624f;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, m.L0, U.b] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z5;
        C1922k c1922k;
        m mVar;
        ?? bVar = new U.b(super.onSaveInstanceState());
        I0 i02 = this.f5269V;
        if (i02 != null && (mVar = i02.f22389l) != null) {
            bVar.f22399m = mVar.f22221k;
        }
        ActionMenuView actionMenuView = this.f5272k;
        if (actionMenuView != null && (c1922k = actionMenuView.f5106D) != null && c1922k.f()) {
            z5 = true;
        } else {
            z5 = false;
        }
        bVar.f22400n = z5;
        return bVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5259L = false;
        }
        if (!this.f5259L) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f5259L = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f5259L = false;
        return true;
    }

    public final int p(View view, int i6, int i7, int[] iArr) {
        J0 j02 = (J0) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) j02).rightMargin - iArr[1];
        int max = i6 - Math.max(0, i8);
        iArr[1] = Math.max(0, -i8);
        int j6 = j(i7, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, j6, max, view.getMeasuredHeight() + j6);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) j02).leftMargin);
    }

    public final int q(View view, int i6, int i7, int i8, int i9, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i10 = marginLayoutParams.leftMargin - iArr[0];
        int i11 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i11) + Math.max(0, i10);
        iArr[0] = Math.max(0, -i10);
        iArr[1] = Math.max(0, -i11);
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + max + i7, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i8, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void r(View view, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i8, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i9 >= 0) {
            if (mode != 0) {
                i9 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i9);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean s(View view) {
        if (view != null && view.getParent() == this && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public void setCollapseContentDescription(int i6) {
        setCollapseContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setCollapseIcon(int i6) {
        setCollapseIcon(c2.a.q(getContext(), i6));
    }

    public void setCollapsible(boolean z5) {
        this.f5270W = z5;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f5253F) {
            this.f5253F = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f5252E) {
            this.f5252E = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i6) {
        setLogo(c2.a.q(getContext(), i6));
    }

    public void setLogoDescription(int i6) {
        setLogoDescription(getContext().getText(i6));
    }

    public void setNavigationContentDescription(int i6) {
        setNavigationContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setNavigationIcon(int i6) {
        setNavigationIcon(c2.a.q(getContext(), i6));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f5275n.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f5272k.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i6) {
        if (this.f5282u != i6) {
            this.f5282u = i6;
            if (i6 == 0) {
                this.f5281t = getContext();
            } else {
                this.f5281t = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setSubtitle(int i6) {
        setSubtitle(getContext().getText(i6));
    }

    public void setSubtitleTextColor(int i6) {
        setSubtitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setTitle(int i6) {
        setTitle(getContext().getText(i6));
    }

    public void setTitleMarginBottom(int i6) {
        this.f5250C = i6;
        requestLayout();
    }

    public void setTitleMarginEnd(int i6) {
        this.f5248A = i6;
        requestLayout();
    }

    public void setTitleMarginStart(int i6) {
        this.f5287z = i6;
        requestLayout();
    }

    public void setTitleMarginTop(int i6) {
        this.f5249B = i6;
        requestLayout();
    }

    public void setTitleTextColor(int i6) {
        setTitleTextColor(ColorStateList.valueOf(i6));
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f5254G = 8388627;
        this.f5261N = new ArrayList();
        this.f5262O = new ArrayList();
        this.f5263P = new int[2];
        this.f5264Q = new h((Runnable) new l(21, this));
        this.f5265R = new ArrayList();
        this.f5266S = new u(11, this);
        this.f5271a0 = new G(9, this);
        Context context2 = getContext();
        int[] iArr = AbstractC1735a.f21351z;
        e E5 = e.E(context2, attributeSet, iArr, R.attr.toolbarStyle);
        S.o(this, context, iArr, attributeSet, (TypedArray) E5.f21498m, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) E5.f21498m;
        this.f5283v = typedArray.getResourceId(28, 0);
        this.f5284w = typedArray.getResourceId(19, 0);
        this.f5254G = typedArray.getInteger(0, 8388627);
        this.f5285x = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f5250C = dimensionPixelOffset;
        this.f5249B = dimensionPixelOffset;
        this.f5248A = dimensionPixelOffset;
        this.f5287z = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f5287z = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f5248A = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f5249B = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f5250C = dimensionPixelOffset5;
        }
        this.f5286y = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        C1938s0 c1938s0 = this.f5251D;
        c1938s0.f22625h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c1938s0.e = dimensionPixelSize;
            c1938s0.f22620a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c1938s0.f22624f = dimensionPixelSize2;
            c1938s0.f22621b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c1938s0.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f5252E = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f5253F = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f5277p = E5.t(4);
        this.f5278q = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f5281t = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable t5 = E5.t(16);
        if (t5 != null) {
            setNavigationIcon(t5);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable t6 = E5.t(11);
        if (t6 != null) {
            setLogo(t6);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(E5.s(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(E5.s(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        E5.G();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [m.J0, android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.f22396a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1735a.f21329b);
        marginLayoutParams.f22396a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        marginLayoutParams.f22397b = 0;
        return marginLayoutParams;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        AppCompatImageButton appCompatImageButton = this.f5279r;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f5279r.setImageDrawable(drawable);
        } else {
            AppCompatImageButton appCompatImageButton = this.f5279r;
            if (appCompatImageButton != null) {
                appCompatImageButton.setImageDrawable(this.f5277p);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f5276o == null) {
                this.f5276o = new AppCompatImageView(getContext(), null);
            }
            if (!n(this.f5276o)) {
                b(this.f5276o, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f5276o;
            if (appCompatImageView != null && n(appCompatImageView)) {
                removeView(this.f5276o);
                this.f5262O.remove(this.f5276o);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f5276o;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f5276o == null) {
            this.f5276o = new AppCompatImageView(getContext(), null);
        }
        AppCompatImageView appCompatImageView = this.f5276o;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        AppCompatImageButton appCompatImageButton = this.f5275n;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
            e5.b.P(this.f5275n, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!n(this.f5275n)) {
                b(this.f5275n, true);
            }
        } else {
            AppCompatImageButton appCompatImageButton = this.f5275n;
            if (appCompatImageButton != null && n(appCompatImageButton)) {
                removeView(this.f5275n);
                this.f5262O.remove(this.f5275n);
            }
        }
        AppCompatImageButton appCompatImageButton2 = this.f5275n;
        if (appCompatImageButton2 != null) {
            appCompatImageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f5274m == null) {
                Context context = getContext();
                P p5 = new P(context, null);
                this.f5274m = p5;
                p5.setSingleLine();
                this.f5274m.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f5284w;
                if (i6 != 0) {
                    this.f5274m.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f5258K;
                if (colorStateList != null) {
                    this.f5274m.setTextColor(colorStateList);
                }
            }
            if (!n(this.f5274m)) {
                b(this.f5274m, true);
            }
        } else {
            P p6 = this.f5274m;
            if (p6 != null && n(p6)) {
                removeView(this.f5274m);
                this.f5262O.remove(this.f5274m);
            }
        }
        P p7 = this.f5274m;
        if (p7 != null) {
            p7.setText(charSequence);
        }
        this.f5256I = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f5258K = colorStateList;
        P p5 = this.f5274m;
        if (p5 != null) {
            p5.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f5273l == null) {
                Context context = getContext();
                P p5 = new P(context, null);
                this.f5273l = p5;
                p5.setSingleLine();
                this.f5273l.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f5283v;
                if (i6 != 0) {
                    this.f5273l.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f5257J;
                if (colorStateList != null) {
                    this.f5273l.setTextColor(colorStateList);
                }
            }
            if (!n(this.f5273l)) {
                b(this.f5273l, true);
            }
        } else {
            P p6 = this.f5273l;
            if (p6 != null && n(p6)) {
                removeView(this.f5273l);
                this.f5262O.remove(this.f5273l);
            }
        }
        P p7 = this.f5273l;
        if (p7 != null) {
            p7.setText(charSequence);
        }
        this.f5255H = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f5257J = colorStateList;
        P p5 = this.f5273l;
        if (p5 != null) {
            p5.setTextColor(colorStateList);
        }
    }

    public void setOnMenuItemClickListener(K0 k02) {
    }
}
