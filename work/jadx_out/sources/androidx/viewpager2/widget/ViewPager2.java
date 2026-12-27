package androidx.viewpager2.widget;

import F0.a;
import G0.b;
import G0.c;
import G0.d;
import G0.e;
import G0.f;
import G0.k;
import G0.l;
import G0.m;
import G0.n;
import I0.j;
import O.S;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.work.impl.constraints.trackers.h;
import java.util.ArrayList;
import java.util.WeakHashMap;
import r0.AbstractC2049D;
import r0.AbstractC2054I;
import r0.AbstractC2057L;

/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: A, reason: collision with root package name */
    public boolean f6559A;

    /* renamed from: B, reason: collision with root package name */
    public int f6560B;

    /* renamed from: C, reason: collision with root package name */
    public final h f6561C;

    /* renamed from: k, reason: collision with root package name */
    public final Rect f6562k;

    /* renamed from: l, reason: collision with root package name */
    public final Rect f6563l;

    /* renamed from: m, reason: collision with root package name */
    public int f6564m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f6565n;

    /* renamed from: o, reason: collision with root package name */
    public final e f6566o;

    /* renamed from: p, reason: collision with root package name */
    public final G0.h f6567p;

    /* renamed from: q, reason: collision with root package name */
    public int f6568q;

    /* renamed from: r, reason: collision with root package name */
    public Parcelable f6569r;

    /* renamed from: s, reason: collision with root package name */
    public final l f6570s;

    /* renamed from: t, reason: collision with root package name */
    public final k f6571t;

    /* renamed from: u, reason: collision with root package name */
    public final d f6572u;

    /* renamed from: v, reason: collision with root package name */
    public final f f6573v;

    /* renamed from: w, reason: collision with root package name */
    public final j f6574w;

    /* renamed from: x, reason: collision with root package name */
    public final b f6575x;

    /* renamed from: y, reason: collision with root package name */
    public AbstractC2054I f6576y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f6577z;

    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.work.impl.constraints.trackers.h, java.lang.Object] */
    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6562k = new Rect();
        this.f6563l = new Rect();
        f fVar = new f();
        int i6 = 0;
        this.f6565n = false;
        this.f6566o = new e(i6, this);
        this.f6568q = -1;
        this.f6576y = null;
        this.f6577z = false;
        int i7 = 1;
        this.f6559A = true;
        this.f6560B = -1;
        ?? obj = new Object();
        obj.f6661n = this;
        obj.f6658k = new R0.f(4, (Object) obj);
        obj.f6659l = new f5.h(4, (Object) obj);
        this.f6561C = obj;
        l lVar = new l(this, context);
        this.f6570s = lVar;
        WeakHashMap weakHashMap = S.f2213a;
        lVar.setId(View.generateViewId());
        this.f6570s.setDescendantFocusability(131072);
        G0.h hVar = new G0.h(this);
        this.f6567p = hVar;
        this.f6570s.setLayoutManager(hVar);
        this.f6570s.setScrollingTouchSlop(1);
        int[] iArr = a.f1193a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        S.o(this, context, iArr, attributeSet, obtainStyledAttributes, 0);
        try {
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
            this.f6570s.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            l lVar2 = this.f6570s;
            Object obj2 = new Object();
            if (lVar2.f6423M == null) {
                lVar2.f6423M = new ArrayList();
            }
            lVar2.f6423M.add(obj2);
            d dVar = new d(this);
            this.f6572u = dVar;
            this.f6574w = new j(4, dVar);
            k kVar = new k(this);
            this.f6571t = kVar;
            kVar.a(this.f6570s);
            this.f6570s.m(this.f6572u);
            f fVar2 = new f();
            this.f6573v = fVar2;
            this.f6572u.f1257a = fVar2;
            f fVar3 = new f(this, i6);
            f fVar4 = new f(this, i7);
            ((ArrayList) fVar2.f1270b).add(fVar3);
            ((ArrayList) this.f6573v.f1270b).add(fVar4);
            h hVar2 = this.f6561C;
            l lVar3 = this.f6570s;
            hVar2.getClass();
            lVar3.setImportantForAccessibility(2);
            hVar2.f6660m = new e(i7, hVar2);
            ViewPager2 viewPager2 = (ViewPager2) hVar2.f6661n;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            ((ArrayList) this.f6573v.f1270b).add(fVar);
            b bVar = new b(this.f6567p);
            this.f6575x = bVar;
            ((ArrayList) this.f6573v.f1270b).add(bVar);
            l lVar4 = this.f6570s;
            attachViewToParent(lVar4, 0, lVar4.getLayoutParams());
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void a() {
        AbstractC2049D adapter;
        if (this.f6568q == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f6569r != null) {
            this.f6569r = null;
        }
        int max = Math.max(0, Math.min(this.f6568q, adapter.c() - 1));
        this.f6564m = max;
        this.f6568q = -1;
        this.f6570s.p0(max);
        this.f6561C.r();
    }

    public final void b(int i6, boolean z5) {
        int i7;
        int i8;
        f fVar;
        AbstractC2049D adapter = getAdapter();
        boolean z6 = false;
        if (adapter == null) {
            if (this.f6568q != -1) {
                this.f6568q = Math.max(i6, 0);
                return;
            }
            return;
        }
        if (adapter.c() > 0) {
            int min = Math.min(Math.max(i6, 0), adapter.c() - 1);
            int i9 = this.f6564m;
            if (min == i9 && this.f6572u.f1261f == 0) {
                return;
            }
            if (min == i9 && z5) {
                return;
            }
            double d6 = i9;
            this.f6564m = min;
            this.f6561C.r();
            d dVar = this.f6572u;
            if (dVar.f1261f != 0) {
                dVar.e();
                c cVar = dVar.g;
                d6 = cVar.f1255b + cVar.f1254a;
            }
            d dVar2 = this.f6572u;
            dVar2.getClass();
            if (z5) {
                i7 = 2;
            } else {
                i7 = 3;
            }
            dVar2.e = i7;
            if (dVar2.f1263i != min) {
                z6 = true;
            }
            dVar2.f1263i = min;
            dVar2.c(2);
            if (z6 && (fVar = dVar2.f1257a) != null) {
                fVar.c(min);
            }
            if (!z5) {
                this.f6570s.p0(min);
                return;
            }
            double d7 = min;
            if (Math.abs(d7 - d6) > 3.0d) {
                l lVar = this.f6570s;
                if (d7 > d6) {
                    i8 = min - 3;
                } else {
                    i8 = min + 3;
                }
                lVar.p0(i8);
                l lVar2 = this.f6570s;
                lVar2.post(new n(min, lVar2));
                return;
            }
            this.f6570s.s0(min);
        }
    }

    public final void c() {
        k kVar = this.f6571t;
        if (kVar != null) {
            View e = kVar.e(this.f6567p);
            if (e == null) {
                return;
            }
            this.f6567p.getClass();
            int I5 = AbstractC2057L.I(e);
            if (I5 != this.f6564m && getScrollState() == 0) {
                this.f6573v.c(I5);
            }
            this.f6565n = false;
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i6) {
        return this.f6570s.canScrollHorizontally(i6);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i6) {
        return this.f6570s.canScrollVertically(i6);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof m) {
            int i6 = ((m) parcelable).f1272k;
            sparseArray.put(this.f6570s.getId(), (Parcelable) sparseArray.get(i6));
            sparseArray.remove(i6);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f6561C.getClass();
        this.f6561C.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public AbstractC2049D getAdapter() {
        return this.f6570s.getAdapter();
    }

    public int getCurrentItem() {
        return this.f6564m;
    }

    public int getItemDecorationCount() {
        return this.f6570s.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f6560B;
    }

    public int getOrientation() {
        if (this.f6567p.f6380p == 1) {
            return 1;
        }
        return 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        l lVar = this.f6570s;
        if (getOrientation() == 0) {
            height = lVar.getWidth() - lVar.getPaddingLeft();
            paddingBottom = lVar.getPaddingRight();
        } else {
            height = lVar.getHeight() - lVar.getPaddingTop();
            paddingBottom = lVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f6572u.f1261f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i6;
        int i7;
        int c6;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.f6561C.f6661n;
        if (viewPager2.getAdapter() != null) {
            if (viewPager2.getOrientation() == 1) {
                i6 = viewPager2.getAdapter().c();
                i7 = 1;
            } else {
                i7 = viewPager2.getAdapter().c();
                i6 = 1;
            }
        } else {
            i6 = 0;
            i7 = 0;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) j.i(i6, i7, 0).f1536l);
        AbstractC2049D adapter = viewPager2.getAdapter();
        if (adapter != null && (c6 = adapter.c()) != 0 && viewPager2.f6559A) {
            if (viewPager2.f6564m > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (viewPager2.f6564m < c6 - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int measuredWidth = this.f6570s.getMeasuredWidth();
        int measuredHeight = this.f6570s.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f6562k;
        rect.left = paddingLeft;
        rect.right = (i8 - i6) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i9 - i7) - getPaddingBottom();
        Rect rect2 = this.f6563l;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f6570s.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f6565n) {
            c();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        measureChild(this.f6570s, i6, i7);
        int measuredWidth = this.f6570s.getMeasuredWidth();
        int measuredHeight = this.f6570s.getMeasuredHeight();
        int measuredState = this.f6570s.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i6, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i7, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof m)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        m mVar = (m) parcelable;
        super.onRestoreInstanceState(mVar.getSuperState());
        this.f6568q = mVar.f1273l;
        this.f6569r = mVar.f1274m;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, G0.m] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f1272k = this.f6570s.getId();
        int i6 = this.f6568q;
        if (i6 == -1) {
            i6 = this.f6564m;
        }
        baseSavedState.f1273l = i6;
        Parcelable parcelable = this.f6569r;
        if (parcelable != null) {
            baseSavedState.f1274m = parcelable;
            return baseSavedState;
        }
        this.f6570s.getAdapter();
        return baseSavedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i6, Bundle bundle) {
        int currentItem;
        this.f6561C.getClass();
        if (i6 != 8192 && i6 != 4096) {
            return super.performAccessibilityAction(i6, bundle);
        }
        h hVar = this.f6561C;
        hVar.getClass();
        if (i6 != 8192 && i6 != 4096) {
            throw new IllegalStateException();
        }
        ViewPager2 viewPager2 = (ViewPager2) hVar.f6661n;
        if (i6 == 8192) {
            currentItem = viewPager2.getCurrentItem() - 1;
        } else {
            currentItem = viewPager2.getCurrentItem() + 1;
        }
        if (viewPager2.f6559A) {
            viewPager2.b(currentItem, true);
        }
        return true;
    }

    public void setAdapter(AbstractC2049D abstractC2049D) {
        AbstractC2049D adapter = this.f6570s.getAdapter();
        h hVar = this.f6561C;
        if (adapter != null) {
            adapter.f23586k.unregisterObserver((e) hVar.f6660m);
        } else {
            hVar.getClass();
        }
        e eVar = this.f6566o;
        if (adapter != null) {
            adapter.f23586k.unregisterObserver(eVar);
        }
        this.f6570s.setAdapter(abstractC2049D);
        this.f6564m = 0;
        a();
        h hVar2 = this.f6561C;
        hVar2.r();
        if (abstractC2049D != null) {
            abstractC2049D.f23586k.registerObserver((e) hVar2.f6660m);
        }
        if (abstractC2049D != null) {
            abstractC2049D.f23586k.registerObserver(eVar);
        }
    }

    public void setCurrentItem(int i6) {
        Object obj = this.f6574w.f1536l;
        b(i6, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i6) {
        super.setLayoutDirection(i6);
        this.f6561C.r();
    }

    public void setOffscreenPageLimit(int i6) {
        if (i6 < 1 && i6 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f6560B = i6;
        this.f6570s.requestLayout();
    }

    public void setOrientation(int i6) {
        this.f6567p.e1(i6);
        this.f6561C.r();
    }

    public void setPageTransformer(G0.j jVar) {
        if (jVar != null) {
            if (!this.f6577z) {
                this.f6576y = this.f6570s.getItemAnimator();
                this.f6577z = true;
            }
            this.f6570s.setItemAnimator(null);
        } else if (this.f6577z) {
            this.f6570s.setItemAnimator(this.f6576y);
            this.f6576y = null;
            this.f6577z = false;
        }
        b bVar = this.f6575x;
        if (jVar != bVar.f1253b) {
            bVar.f1253b = jVar;
            if (jVar == null) {
                return;
            }
            d dVar = this.f6572u;
            dVar.e();
            c cVar = dVar.g;
            double d6 = cVar.f1255b + cVar.f1254a;
            int i6 = (int) d6;
            float f6 = (float) (d6 - i6);
            this.f6575x.b(i6, f6, Math.round(getPageSize() * f6));
        }
    }

    public void setUserInputEnabled(boolean z5) {
        this.f6559A = z5;
        this.f6561C.r();
    }
}
