package com.google.android.material.navigation;

import I0.j;
import I2.C;
import I2.i;
import I2.l;
import I2.q;
import I2.t;
import I2.w;
import K2.a;
import K2.b;
import N2.c;
import O.I;
import O.S;
import P2.g;
import P2.k;
import P2.m;
import R0.f;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.NavigationMenuView;
import g2.e;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k.C1852h;
import l.MenuC1884k;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public class NavigationView extends w {

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f16278C = {R.attr.state_checked};

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f16279D = {-16842910};

    /* renamed from: A, reason: collision with root package name */
    public Path f16280A;

    /* renamed from: B, reason: collision with root package name */
    public final RectF f16281B;

    /* renamed from: p, reason: collision with root package name */
    public final i f16282p;

    /* renamed from: q, reason: collision with root package name */
    public final t f16283q;

    /* renamed from: r, reason: collision with root package name */
    public b f16284r;

    /* renamed from: s, reason: collision with root package name */
    public final int f16285s;

    /* renamed from: t, reason: collision with root package name */
    public final int[] f16286t;

    /* renamed from: u, reason: collision with root package name */
    public C1852h f16287u;

    /* renamed from: v, reason: collision with root package name */
    public final a f16288v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f16289w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f16290x;

    /* renamed from: y, reason: collision with root package name */
    public final int f16291y;

    /* renamed from: z, reason: collision with root package name */
    public final int f16292z;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [I2.i, l.k, android.view.Menu] */
    /* JADX WARN: Type inference failed for: r7v10, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NavigationView(Context context, AttributeSet attributeSet) {
        super(r1, attributeSet, com.google.android.renderscript.R.attr.navigationViewStyle);
        ColorStateList colorStateList;
        int i6;
        ColorStateList a6;
        int i7;
        ColorStateList colorStateList2;
        int i8;
        boolean z5;
        Context a7 = U2.a.a(context, attributeSet, com.google.android.renderscript.R.attr.navigationViewStyle, com.google.android.renderscript.R.style.Widget_Design_NavigationView);
        this.f1664m = new Rect();
        this.f1665n = true;
        this.f1666o = true;
        int[] iArr = AbstractC2111a.f24029z;
        C.a(a7, attributeSet, com.google.android.renderscript.R.attr.navigationViewStyle, com.google.android.renderscript.R.style.Widget_Design_ScrimInsetsFrameLayout);
        C.b(a7, attributeSet, iArr, com.google.android.renderscript.R.attr.navigationViewStyle, com.google.android.renderscript.R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        TypedArray obtainStyledAttributes = a7.obtainStyledAttributes(attributeSet, iArr, com.google.android.renderscript.R.attr.navigationViewStyle, com.google.android.renderscript.R.style.Widget_Design_ScrimInsetsFrameLayout);
        this.f1662k = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        setWillNotDraw(true);
        f fVar = new f(7, this);
        WeakHashMap weakHashMap = S.f2213a;
        I.m(this, fVar);
        t tVar = new t();
        this.f16283q = tVar;
        this.f16286t = new int[2];
        this.f16289w = true;
        this.f16290x = true;
        this.f16291y = 0;
        this.f16292z = 0;
        this.f16281B = new RectF();
        Context context2 = getContext();
        ?? menuC1884k = new MenuC1884k(context2);
        this.f16282p = menuC1884k;
        int[] iArr2 = AbstractC2111a.f24027x;
        C.a(context2, attributeSet, com.google.android.renderscript.R.attr.navigationViewStyle, com.google.android.renderscript.R.style.Widget_Design_NavigationView);
        C.b(context2, attributeSet, iArr2, com.google.android.renderscript.R.attr.navigationViewStyle, com.google.android.renderscript.R.style.Widget_Design_NavigationView, new int[0]);
        TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr2, com.google.android.renderscript.R.attr.navigationViewStyle, com.google.android.renderscript.R.style.Widget_Design_NavigationView);
        e eVar = new e(context2, obtainStyledAttributes2);
        if (obtainStyledAttributes2.hasValue(1)) {
            setBackground(eVar.t(1));
        }
        this.f16292z = obtainStyledAttributes2.getDimensionPixelSize(7, 0);
        this.f16291y = obtainStyledAttributes2.getInt(0, 0);
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            k a8 = k.b(context2, attributeSet, com.google.android.renderscript.R.attr.navigationViewStyle, com.google.android.renderscript.R.style.Widget_Design_NavigationView).a();
            Drawable background = getBackground();
            g gVar = new g(a8);
            if (background instanceof ColorDrawable) {
                gVar.k(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            gVar.i(context2);
            setBackground(gVar);
        }
        if (obtainStyledAttributes2.hasValue(8)) {
            setElevation(obtainStyledAttributes2.getDimensionPixelSize(8, 0));
        }
        setFitsSystemWindows(obtainStyledAttributes2.getBoolean(2, false));
        this.f16285s = obtainStyledAttributes2.getDimensionPixelSize(3, 0);
        if (obtainStyledAttributes2.hasValue(30)) {
            colorStateList = eVar.s(30);
        } else {
            colorStateList = null;
        }
        if (obtainStyledAttributes2.hasValue(33)) {
            i6 = obtainStyledAttributes2.getResourceId(33, 0);
        } else {
            i6 = 0;
        }
        if (i6 == 0 && colorStateList == null) {
            colorStateList = a(R.attr.textColorSecondary);
        }
        if (obtainStyledAttributes2.hasValue(14)) {
            a6 = eVar.s(14);
        } else {
            a6 = a(R.attr.textColorSecondary);
        }
        if (obtainStyledAttributes2.hasValue(24)) {
            i7 = obtainStyledAttributes2.getResourceId(24, 0);
        } else {
            i7 = 0;
        }
        if (obtainStyledAttributes2.hasValue(13)) {
            setItemIconSize(obtainStyledAttributes2.getDimensionPixelSize(13, 0));
        }
        if (obtainStyledAttributes2.hasValue(25)) {
            colorStateList2 = eVar.s(25);
        } else {
            colorStateList2 = null;
        }
        if (i7 == 0 && colorStateList2 == null) {
            colorStateList2 = a(R.attr.textColorPrimary);
        }
        Drawable t5 = eVar.t(10);
        if (t5 == null && (obtainStyledAttributes2.hasValue(17) || obtainStyledAttributes2.hasValue(18))) {
            t5 = b(eVar, e5.b.w(getContext(), eVar, 19));
            ColorStateList w5 = e5.b.w(context2, eVar, 16);
            if (w5 != null) {
                tVar.f1658w = new RippleDrawable(c.a(w5), null, b(eVar, null));
                tVar.d();
            }
        }
        if (obtainStyledAttributes2.hasValue(11)) {
            i8 = 0;
            setItemHorizontalPadding(obtainStyledAttributes2.getDimensionPixelSize(11, 0));
        } else {
            i8 = 0;
        }
        if (obtainStyledAttributes2.hasValue(26)) {
            setItemVerticalPadding(obtainStyledAttributes2.getDimensionPixelSize(26, i8));
        }
        setDividerInsetStart(obtainStyledAttributes2.getDimensionPixelSize(6, i8));
        setDividerInsetEnd(obtainStyledAttributes2.getDimensionPixelSize(5, i8));
        setSubheaderInsetStart(obtainStyledAttributes2.getDimensionPixelSize(32, i8));
        setSubheaderInsetEnd(obtainStyledAttributes2.getDimensionPixelSize(31, i8));
        setTopInsetScrimEnabled(obtainStyledAttributes2.getBoolean(34, this.f16289w));
        setBottomInsetScrimEnabled(obtainStyledAttributes2.getBoolean(4, this.f16290x));
        int dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(12, 0);
        setItemMaxLines(obtainStyledAttributes2.getInt(15, 1));
        menuC1884k.f22193o = new j(9, this);
        tVar.f1649n = 1;
        tVar.i(context2, menuC1884k);
        if (i6 != 0) {
            tVar.f1652q = i6;
            tVar.d();
        }
        tVar.f1653r = colorStateList;
        tVar.d();
        tVar.f1656u = a6;
        tVar.d();
        int overScrollMode = getOverScrollMode();
        tVar.f1644J = overScrollMode;
        NavigationMenuView navigationMenuView = tVar.f1646k;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (i7 != 0) {
            tVar.f1654s = i7;
            tVar.d();
        }
        tVar.f1655t = colorStateList2;
        tVar.d();
        tVar.f1657v = t5;
        tVar.d();
        tVar.f1661z = dimensionPixelSize;
        tVar.d();
        menuC1884k.b(tVar, menuC1884k.f22189k);
        if (tVar.f1646k == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) tVar.f1651p.inflate(com.google.android.renderscript.R.layout.design_navigation_menu, (ViewGroup) this, false);
            tVar.f1646k = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(new q(tVar, tVar.f1646k));
            if (tVar.f1650o == null) {
                tVar.f1650o = new l(tVar);
            }
            int i9 = tVar.f1644J;
            if (i9 != -1) {
                tVar.f1646k.setOverScrollMode(i9);
            }
            tVar.f1647l = (LinearLayout) tVar.f1651p.inflate(com.google.android.renderscript.R.layout.design_navigation_item_header, (ViewGroup) tVar.f1646k, false);
            tVar.f1646k.setAdapter(tVar.f1650o);
        }
        addView(tVar.f1646k);
        ?? r7 = 0;
        if (obtainStyledAttributes2.hasValue(27)) {
            int resourceId = obtainStyledAttributes2.getResourceId(27, 0);
            l lVar = tVar.f1650o;
            if (lVar != null) {
                lVar.f1628p = true;
            }
            getMenuInflater().inflate(resourceId, menuC1884k);
            l lVar2 = tVar.f1650o;
            if (lVar2 != null) {
                z5 = false;
                lVar2.f1628p = false;
            } else {
                z5 = false;
            }
            tVar.d();
            r7 = z5;
        }
        if (obtainStyledAttributes2.hasValue(9)) {
            tVar.f1647l.addView(tVar.f1651p.inflate(obtainStyledAttributes2.getResourceId(9, r7), tVar.f1647l, (boolean) r7));
            NavigationMenuView navigationMenuView3 = tVar.f1646k;
            navigationMenuView3.setPadding(r7, r7, r7, navigationMenuView3.getPaddingBottom());
        }
        eVar.G();
        this.f16288v = new a(r7, this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f16288v);
    }

    private MenuInflater getMenuInflater() {
        if (this.f16287u == null) {
            this.f16287u = new C1852h(getContext());
        }
        return this.f16287u;
    }

    public final ColorStateList a(int i6) {
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(i6, typedValue, true)) {
            ColorStateList p5 = c2.a.p(getContext(), typedValue.resourceId);
            if (!getContext().getTheme().resolveAttribute(com.google.android.renderscript.R.attr.colorPrimary, typedValue, true)) {
                return null;
            }
            int i7 = typedValue.data;
            int defaultColor = p5.getDefaultColor();
            int[] iArr = f16279D;
            return new ColorStateList(new int[][]{iArr, f16278C, FrameLayout.EMPTY_STATE_SET}, new int[]{p5.getColorForState(iArr, defaultColor), i7, defaultColor});
        }
        return null;
    }

    public final InsetDrawable b(e eVar, ColorStateList colorStateList) {
        TypedArray typedArray = (TypedArray) eVar.f21498m;
        g gVar = new g(k.a(getContext(), typedArray.getResourceId(17, 0), typedArray.getResourceId(18, 0), new P2.a(0)).a());
        gVar.k(colorStateList);
        return new InsetDrawable((Drawable) gVar, typedArray.getDimensionPixelSize(22, 0), typedArray.getDimensionPixelSize(23, 0), typedArray.getDimensionPixelSize(21, 0), typedArray.getDimensionPixelSize(20, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f16280A == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipPath(this.f16280A);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(save);
    }

    public MenuItem getCheckedItem() {
        return this.f16283q.f1650o.f1627o;
    }

    public int getDividerInsetEnd() {
        return this.f16283q.f1637C;
    }

    public int getDividerInsetStart() {
        return this.f16283q.f1636B;
    }

    public int getHeaderCount() {
        return this.f16283q.f1647l.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.f16283q.f1657v;
    }

    public int getItemHorizontalPadding() {
        return this.f16283q.f1659x;
    }

    public int getItemIconPadding() {
        return this.f16283q.f1661z;
    }

    public ColorStateList getItemIconTintList() {
        return this.f16283q.f1656u;
    }

    public int getItemMaxLines() {
        return this.f16283q.f1641G;
    }

    public ColorStateList getItemTextColor() {
        return this.f16283q.f1655t;
    }

    public int getItemVerticalPadding() {
        return this.f16283q.f1660y;
    }

    public Menu getMenu() {
        return this.f16282p;
    }

    public int getSubheaderInsetEnd() {
        this.f16283q.getClass();
        return 0;
    }

    public int getSubheaderInsetStart() {
        return this.f16283q.f1638D;
    }

    @Override // I2.w, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof g) {
            e5.b.O(this, (g) background);
        }
    }

    @Override // I2.w, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f16288v);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int i8 = this.f16285s;
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i6 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
            }
        } else {
            i6 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i6), i8), 1073741824);
        }
        super.onMeasure(i6, i7);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof K2.c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        K2.c cVar = (K2.c) parcelable;
        super.onRestoreInstanceState(cVar.f3533k);
        Bundle bundle = cVar.f2007m;
        i iVar = this.f16282p;
        iVar.getClass();
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = iVar.f22185E;
            if (!copyOnWriteArrayList.isEmpty()) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    l.w wVar = (l.w) weakReference.get();
                    if (wVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else {
                        int id = wVar.getId();
                        if (id > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(id)) != null) {
                            wVar.b(parcelable2);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, U.b, K2.c] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable k5;
        ?? bVar = new U.b(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        bVar.f2007m = bundle;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f16282p.f22185E;
        if (copyOnWriteArrayList.isEmpty()) {
            return bVar;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            l.w wVar = (l.w) weakReference.get();
            if (wVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = wVar.getId();
                if (id > 0 && (k5 = wVar.k()) != null) {
                    sparseArray.put(id, k5);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        return bVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        int i10;
        super.onSizeChanged(i6, i7, i8, i9);
        boolean z5 = getParent() instanceof DrawerLayout;
        RectF rectF = this.f16281B;
        if (z5 && (i10 = this.f16292z) > 0 && (getBackground() instanceof g)) {
            g gVar = (g) getBackground();
            P2.j e = gVar.f2426k.f2404a.e();
            WeakHashMap weakHashMap = S.f2213a;
            if (Gravity.getAbsoluteGravity(this.f16291y, getLayoutDirection()) == 3) {
                float f6 = i10;
                e.f2447f = new P2.a(f6);
                e.g = new P2.a(f6);
            } else {
                float f7 = i10;
                e.e = new P2.a(f7);
                e.f2448h = new P2.a(f7);
            }
            gVar.setShapeAppearanceModel(e.a());
            if (this.f16280A == null) {
                this.f16280A = new Path();
            }
            this.f16280A.reset();
            rectF.set(0.0f, 0.0f, i6, i7);
            m mVar = P2.l.f2464a;
            P2.f fVar = gVar.f2426k;
            mVar.a(fVar.f2404a, fVar.f2410i, rectF, null, this.f16280A);
            invalidate();
            return;
        }
        this.f16280A = null;
        rectF.setEmpty();
    }

    public void setBottomInsetScrimEnabled(boolean z5) {
        this.f16290x = z5;
    }

    public void setCheckedItem(int i6) {
        MenuItem findItem = this.f16282p.findItem(i6);
        if (findItem != null) {
            this.f16283q.f1650o.t((l.m) findItem);
        }
    }

    public void setDividerInsetEnd(int i6) {
        t tVar = this.f16283q;
        tVar.f1637C = i6;
        tVar.d();
    }

    public void setDividerInsetStart(int i6) {
        t tVar = this.f16283q;
        tVar.f1636B = i6;
        tVar.d();
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        Drawable background = getBackground();
        if (background instanceof g) {
            ((g) background).j(f6);
        }
    }

    public void setItemBackground(Drawable drawable) {
        t tVar = this.f16283q;
        tVar.f1657v = drawable;
        tVar.d();
    }

    public void setItemBackgroundResource(int i6) {
        setItemBackground(getContext().getDrawable(i6));
    }

    public void setItemHorizontalPadding(int i6) {
        t tVar = this.f16283q;
        tVar.f1659x = i6;
        tVar.d();
    }

    public void setItemHorizontalPaddingResource(int i6) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i6);
        t tVar = this.f16283q;
        tVar.f1659x = dimensionPixelSize;
        tVar.d();
    }

    public void setItemIconPadding(int i6) {
        t tVar = this.f16283q;
        tVar.f1661z = i6;
        tVar.d();
    }

    public void setItemIconPaddingResource(int i6) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i6);
        t tVar = this.f16283q;
        tVar.f1661z = dimensionPixelSize;
        tVar.d();
    }

    public void setItemIconSize(int i6) {
        t tVar = this.f16283q;
        if (tVar.f1635A != i6) {
            tVar.f1635A = i6;
            tVar.f1639E = true;
            tVar.d();
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        t tVar = this.f16283q;
        tVar.f1656u = colorStateList;
        tVar.d();
    }

    public void setItemMaxLines(int i6) {
        t tVar = this.f16283q;
        tVar.f1641G = i6;
        tVar.d();
    }

    public void setItemTextAppearance(int i6) {
        t tVar = this.f16283q;
        tVar.f1654s = i6;
        tVar.d();
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        t tVar = this.f16283q;
        tVar.f1655t = colorStateList;
        tVar.d();
    }

    public void setItemVerticalPadding(int i6) {
        t tVar = this.f16283q;
        tVar.f1660y = i6;
        tVar.d();
    }

    public void setItemVerticalPaddingResource(int i6) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i6);
        t tVar = this.f16283q;
        tVar.f1660y = dimensionPixelSize;
        tVar.d();
    }

    public void setNavigationItemSelectedListener(b bVar) {
        this.f16284r = bVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i6) {
        super.setOverScrollMode(i6);
        t tVar = this.f16283q;
        if (tVar != null) {
            tVar.f1644J = i6;
            NavigationMenuView navigationMenuView = tVar.f1646k;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i6);
            }
        }
    }

    public void setSubheaderInsetEnd(int i6) {
        t tVar = this.f16283q;
        tVar.f1638D = i6;
        tVar.d();
    }

    public void setSubheaderInsetStart(int i6) {
        t tVar = this.f16283q;
        tVar.f1638D = i6;
        tVar.d();
    }

    public void setTopInsetScrimEnabled(boolean z5) {
        this.f16289w = z5;
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem findItem = this.f16282p.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.f16283q.f1650o.t((l.m) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
