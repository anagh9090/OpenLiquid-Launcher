package com.google.android.material.button;

import E0.e;
import I2.C;
import O.S;
import P2.k;
import U2.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.media.j;
import com.google.android.material.timepicker.h;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import s2.AbstractC2111a;
import s3.C2113b;
import z2.C2270d;

/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f16122u = 0;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f16123k;

    /* renamed from: l, reason: collision with root package name */
    public final j f16124l;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedHashSet f16125m;

    /* renamed from: n, reason: collision with root package name */
    public final C2113b f16126n;

    /* renamed from: o, reason: collision with root package name */
    public Integer[] f16127o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f16128p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f16129q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f16130r;

    /* renamed from: s, reason: collision with root package name */
    public final int f16131s;

    /* renamed from: t, reason: collision with root package name */
    public HashSet f16132t;

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, R.attr.materialButtonToggleGroupStyle);
        this.f16123k = new ArrayList();
        this.f16124l = new j(23, this);
        this.f16125m = new LinkedHashSet();
        this.f16126n = new C2113b(2, this);
        this.f16128p = false;
        this.f16132t = new HashSet();
        TypedArray g = C.g(getContext(), attributeSet, AbstractC2111a.f24017n, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        setSingleSelection(g.getBoolean(2, false));
        this.f16131s = g.getResourceId(0, -1);
        this.f16130r = g.getBoolean(1, false);
        setChildrenDrawingOrderEnabled(true);
        g.recycle();
        WeakHashMap weakHashMap = S.f2213a;
        setImportantForAccessibility(1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (c(i6)) {
                return i6;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if ((getChildAt(i7) instanceof MaterialButton) && c(i7)) {
                i6++;
            }
        }
        return i6;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap weakHashMap = S.f2213a;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f16124l);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
        LinearLayout.LayoutParams layoutParams;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex != -1) {
            for (int i6 = firstVisibleChildIndex + 1; i6 < getChildCount(); i6++) {
                MaterialButton materialButton = (MaterialButton) getChildAt(i6);
                int min = Math.min(materialButton.getStrokeWidth(), ((MaterialButton) getChildAt(i6 - 1)).getStrokeWidth());
                ViewGroup.LayoutParams layoutParams2 = materialButton.getLayoutParams();
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                } else {
                    layoutParams = new LinearLayout.LayoutParams(layoutParams2.width, layoutParams2.height);
                }
                if (getOrientation() == 0) {
                    layoutParams.setMarginEnd(0);
                    layoutParams.setMarginStart(-min);
                    layoutParams.topMargin = 0;
                } else {
                    layoutParams.bottomMargin = 0;
                    layoutParams.topMargin = -min;
                    layoutParams.setMarginStart(0);
                }
                materialButton.setLayoutParams(layoutParams);
            }
            if (getChildCount() != 0 && firstVisibleChildIndex != -1) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
                if (getOrientation() == 1) {
                    layoutParams3.topMargin = 0;
                    layoutParams3.bottomMargin = 0;
                } else {
                    layoutParams3.setMarginEnd(0);
                    layoutParams3.setMarginStart(0);
                    layoutParams3.leftMargin = 0;
                    layoutParams3.rightMargin = 0;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            return;
        }
        super.addView(view, i6, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        b(materialButton.getId(), materialButton.f16119x);
        k shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f16123k.add(new C2270d(shapeAppearanceModel.e, shapeAppearanceModel.f2459h, shapeAppearanceModel.f2458f, shapeAppearanceModel.g));
        S.p(materialButton, new e(4, this));
    }

    public final void b(int i6, boolean z5) {
        if (i6 != -1) {
            HashSet hashSet = new HashSet(this.f16132t);
            if (z5 && !hashSet.contains(Integer.valueOf(i6))) {
                if (this.f16129q && !hashSet.isEmpty()) {
                    hashSet.clear();
                }
                hashSet.add(Integer.valueOf(i6));
            } else if (!z5 && hashSet.contains(Integer.valueOf(i6))) {
                if (!this.f16130r || hashSet.size() > 1) {
                    hashSet.remove(Integer.valueOf(i6));
                }
            } else {
                return;
            }
            d(hashSet);
        }
    }

    public final boolean c(int i6) {
        if (getChildAt(i6).getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void d(Set set) {
        HashSet hashSet = this.f16132t;
        this.f16132t = new HashSet(set);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            int id = ((MaterialButton) getChildAt(i6)).getId();
            boolean contains = set.contains(Integer.valueOf(id));
            View findViewById = findViewById(id);
            if (findViewById instanceof MaterialButton) {
                this.f16128p = true;
                ((MaterialButton) findViewById).setChecked(contains);
                this.f16128p = false;
            }
            if (hashSet.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                set.contains(Integer.valueOf(id));
                Iterator it = this.f16125m.iterator();
                while (it.hasNext()) {
                    ((h) it.next()).a();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f16126n);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            treeMap.put((MaterialButton) getChildAt(i6), Integer.valueOf(i6));
        }
        this.f16127o = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e() {
        boolean z5;
        C2270d c2270d;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i6 = 0; i6 < childCount; i6++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i6);
            if (materialButton.getVisibility() != 8) {
                P2.j e = materialButton.getShapeAppearanceModel().e();
                C2270d c2270d2 = (C2270d) this.f16123k.get(i6);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    if (getOrientation() == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    P2.a aVar = C2270d.e;
                    if (i6 == firstVisibleChildIndex) {
                        if (z5) {
                            if (C.f(this)) {
                                c2270d = new C2270d(aVar, aVar, c2270d2.f25172b, c2270d2.f25173c);
                            } else {
                                c2270d = new C2270d(c2270d2.f25171a, c2270d2.f25174d, aVar, aVar);
                            }
                        } else {
                            c2270d = new C2270d(c2270d2.f25171a, aVar, c2270d2.f25172b, aVar);
                        }
                    } else if (i6 == lastVisibleChildIndex) {
                        if (z5) {
                            if (C.f(this)) {
                                c2270d = new C2270d(c2270d2.f25171a, c2270d2.f25174d, aVar, aVar);
                            } else {
                                c2270d = new C2270d(aVar, aVar, c2270d2.f25172b, c2270d2.f25173c);
                            }
                        } else {
                            c2270d = new C2270d(aVar, c2270d2.f25174d, aVar, c2270d2.f25173c);
                        }
                    } else {
                        c2270d2 = null;
                    }
                    c2270d2 = c2270d;
                }
                if (c2270d2 == null) {
                    e.e = new P2.a(0.0f);
                    e.f2447f = new P2.a(0.0f);
                    e.g = new P2.a(0.0f);
                    e.f2448h = new P2.a(0.0f);
                } else {
                    e.e = c2270d2.f25171a;
                    e.f2448h = c2270d2.f25174d;
                    e.f2447f = c2270d2.f25172b;
                    e.g = c2270d2.f25173c;
                }
                materialButton.setShapeAppearanceModel(e.a());
            }
        }
    }

    public int getCheckedButtonId() {
        if (this.f16129q && !this.f16132t.isEmpty()) {
            return ((Integer) this.f16132t.iterator().next()).intValue();
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            int id = ((MaterialButton) getChildAt(i6)).getId();
            if (this.f16132t.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i6, int i7) {
        Integer[] numArr = this.f16127o;
        if (numArr != null && i7 < numArr.length) {
            return numArr[i7].intValue();
        }
        return i7;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i6 = this.f16131s;
        if (i6 != -1) {
            d(Collections.singleton(Integer.valueOf(i6)));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i6;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        int visibleButtonCount = getVisibleButtonCount();
        if (this.f16129q) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) I0.j.i(1, visibleButtonCount, i6).f1536l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        e();
        a();
        super.onMeasure(i6, i7);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f16123k.remove(indexOfChild);
        }
        e();
        a();
    }

    public void setSelectionRequired(boolean z5) {
        this.f16130r = z5;
    }

    public void setSingleSelection(boolean z5) {
        if (this.f16129q != z5) {
            this.f16129q = z5;
            d(new HashSet());
        }
    }

    public void setSingleSelection(int i6) {
        setSingleSelection(getResources().getBoolean(i6));
    }
}
