package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import t1.C2123b;
import w.C2173a;
import x.C2217c;
import x.C2219e;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.2.0-alpha04";
    private static u sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<b> mConstraintHelpers;
    protected i mConstraintLayoutSpec;
    private p mConstraintSet;
    private int mConstraintSetId;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected w.f mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    e mMeasurer;
    private u.d mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private ArrayList<f> mModifiers;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<w.e> mTempMapIdToWidget;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new w.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new e(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        t(attributeSet, 0);
    }

    public static /* synthetic */ u.d access$000(ConstraintLayout constraintLayout) {
        constraintLayout.getClass();
        return null;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        if (max2 > 0) {
            return max2;
        }
        return max;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.constraintlayout.widget.u, java.lang.Object] */
    public static u getSharedValues() {
        if (sSharedValues == null) {
            ?? obj = new Object();
            new SparseIntArray();
            obj.f5842a = new HashMap();
            sSharedValues = obj;
        }
        return sSharedValues;
    }

    public void addValueModifier(f fVar) {
        if (this.mModifiers == null) {
            this.mModifiers = new ArrayList<>();
        }
        this.mModifiers.add(fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x019f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x02b4 -> B:76:0x02b5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void applyConstraintsFromLayoutParams(boolean z5, View view, w.e eVar, d dVar, SparseArray<w.e> sparseArray) {
        ConstraintLayout constraintLayout;
        float f6;
        w.e eVar2;
        int i6;
        w.e eVar3;
        int i7;
        w.e eVar4;
        int i8;
        w.e eVar5;
        d dVar2;
        w.e eVar6;
        int i9;
        float f7;
        int i10;
        float f8;
        int i11;
        w.e eVar7 = eVar;
        dVar.a();
        eVar7.f24470h0 = view.getVisibility();
        eVar7.f24468g0 = view;
        if (view instanceof b) {
            constraintLayout = this;
            Barrier barrier = (Barrier) ((b) view);
            barrier.h(eVar7, barrier.f5599r, constraintLayout.mLayoutWidget.f24520y0);
        } else {
            constraintLayout = this;
        }
        int i12 = -1;
        if (dVar.f5650d0) {
            w.h hVar = (w.h) eVar7;
            int i13 = dVar.f5665m0;
            int i14 = dVar.f5667n0;
            float f9 = dVar.f5669o0;
            if (f9 != -1.0f) {
                if (f9 > -1.0f) {
                    hVar.f24523t0 = f9;
                    hVar.f24524u0 = -1;
                    hVar.f24525v0 = -1;
                    return;
                }
                return;
            }
            if (i13 != -1) {
                if (i13 > -1) {
                    hVar.f24523t0 = -1.0f;
                    hVar.f24524u0 = i13;
                    hVar.f24525v0 = -1;
                    return;
                }
                return;
            }
            if (i14 != -1 && i14 > -1) {
                hVar.f24523t0 = -1.0f;
                hVar.f24524u0 = -1;
                hVar.f24525v0 = i14;
                return;
            }
            return;
        }
        int i15 = dVar.f0;
        int i16 = dVar.f5653g0;
        int i17 = dVar.f5655h0;
        int i18 = dVar.f5657i0;
        int i19 = dVar.f5659j0;
        int i20 = dVar.f5661k0;
        float f10 = dVar.f5663l0;
        int i21 = dVar.f5670p;
        if (i21 != -1) {
            w.e eVar8 = sparseArray.get(i21);
            if (eVar8 != null) {
                float f11 = dVar.f5673r;
                eVar.v(7, eVar8, 7, dVar.f5672q, 0);
                eVar7 = eVar;
                eVar7.f24435D = f11;
            }
            eVar6 = eVar7;
            dVar2 = dVar;
            i9 = 5;
            i6 = 2;
            i7 = 4;
            i8 = 3;
            f6 = 0.0f;
        } else {
            if (i15 != -1) {
                w.e eVar9 = sparseArray.get(i15);
                if (eVar9 != null) {
                    f6 = 0.0f;
                    eVar7.v(2, eVar9, 2, ((ViewGroup.MarginLayoutParams) dVar).leftMargin, i19);
                } else {
                    f6 = 0.0f;
                }
            } else {
                f6 = 0.0f;
                if (i16 != -1 && (eVar2 = sparseArray.get(i16)) != null) {
                    eVar.v(2, eVar2, 4, ((ViewGroup.MarginLayoutParams) dVar).leftMargin, i19);
                }
            }
            if (i17 != -1) {
                w.e eVar10 = sparseArray.get(i17);
                if (eVar10 != null) {
                    eVar.v(4, eVar10, 2, ((ViewGroup.MarginLayoutParams) dVar).rightMargin, i20);
                }
                i6 = 2;
            } else {
                i6 = 2;
                if (i18 != -1 && (eVar3 = sparseArray.get(i18)) != null) {
                    eVar.v(4, eVar3, 4, ((ViewGroup.MarginLayoutParams) dVar).rightMargin, i20);
                }
            }
            i7 = 4;
            int i22 = dVar.f5656i;
            if (i22 != -1) {
                w.e eVar11 = sparseArray.get(i22);
                if (eVar11 != null) {
                    eVar.v(3, eVar11, 3, ((ViewGroup.MarginLayoutParams) dVar).topMargin, dVar.f5679x);
                }
            } else {
                int i23 = dVar.f5658j;
                if (i23 != -1 && (eVar4 = sparseArray.get(i23)) != null) {
                    eVar.v(3, eVar4, 5, ((ViewGroup.MarginLayoutParams) dVar).topMargin, dVar.f5679x);
                }
            }
            int i24 = dVar.f5660k;
            if (i24 != -1) {
                w.e eVar12 = sparseArray.get(i24);
                if (eVar12 != null) {
                    eVar.v(5, eVar12, 3, ((ViewGroup.MarginLayoutParams) dVar).bottomMargin, dVar.f5681z);
                }
                i8 = 3;
            } else {
                i8 = 3;
                int i25 = dVar.f5662l;
                if (i25 != -1 && (eVar5 = sparseArray.get(i25)) != null) {
                    eVar.v(5, eVar5, 5, ((ViewGroup.MarginLayoutParams) dVar).bottomMargin, dVar.f5681z);
                }
            }
            int i26 = dVar.f5664m;
            if (i26 != -1) {
                dVar2 = dVar;
                constraintLayout.v(eVar, dVar2, sparseArray, i26, 6);
            } else {
                dVar2 = dVar;
                int i27 = dVar2.f5666n;
                if (i27 != -1) {
                    v(eVar, dVar2, sparseArray, i27, 3);
                    i8 = 3;
                } else {
                    int i28 = dVar2.f5668o;
                    if (i28 != -1) {
                        v(eVar, dVar2, sparseArray, i28, 5);
                        eVar6 = eVar;
                        i9 = 5;
                        if (f10 >= f6) {
                            eVar6.f24466e0 = f10;
                        }
                        f7 = dVar2.f5622F;
                        if (f7 >= f6) {
                            eVar6.f0 = f7;
                        }
                    }
                }
            }
            eVar6 = eVar;
            i9 = 5;
            if (f10 >= f6) {
            }
            f7 = dVar2.f5622F;
            if (f7 >= f6) {
            }
        }
        if (z5 && ((i11 = dVar2.f5636T) != -1 || dVar2.f5637U != -1)) {
            int i29 = dVar2.f5637U;
            eVar6.f24457Z = i11;
            eVar6.f24459a0 = i29;
        }
        boolean z6 = dVar2.f5644a0;
        w.d dVar3 = w.d.f24428l;
        w.d dVar4 = w.d.f24427k;
        w.d dVar5 = w.d.f24430n;
        w.d dVar6 = w.d.f24429m;
        int i30 = 0;
        if (!z6) {
            if (((ViewGroup.MarginLayoutParams) dVar2).width == -1) {
                if (dVar2.f5639W) {
                    eVar6.K(dVar6);
                } else {
                    eVar6.K(dVar5);
                }
                eVar6.i(i6).g = ((ViewGroup.MarginLayoutParams) dVar2).leftMargin;
                eVar6.i(i7).g = ((ViewGroup.MarginLayoutParams) dVar2).rightMargin;
            } else {
                eVar6.K(dVar6);
                eVar6.M(0);
            }
        } else {
            eVar6.K(dVar4);
            eVar6.M(((ViewGroup.MarginLayoutParams) dVar2).width);
            if (((ViewGroup.MarginLayoutParams) dVar2).width == -2) {
                eVar6.K(dVar3);
            }
        }
        if (!dVar2.f5646b0) {
            if (((ViewGroup.MarginLayoutParams) dVar2).height == -1) {
                if (dVar2.f5640X) {
                    eVar6.L(dVar6);
                } else {
                    eVar6.L(dVar5);
                }
                eVar6.i(i8).g = ((ViewGroup.MarginLayoutParams) dVar2).topMargin;
                eVar6.i(i9).g = ((ViewGroup.MarginLayoutParams) dVar2).bottomMargin;
            } else {
                eVar6.L(dVar6);
                eVar6.J(0);
            }
        } else {
            eVar6.L(dVar4);
            eVar6.J(((ViewGroup.MarginLayoutParams) dVar2).height);
            if (((ViewGroup.MarginLayoutParams) dVar2).height == -2) {
                eVar6.L(dVar3);
            }
        }
        String str = dVar2.f5623G;
        if (str != null && str.length() != 0) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    i12 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    i12 = 1;
                }
                i10 = indexOf + 1;
            } else {
                i10 = 0;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 >= 0 && indexOf2 < length - 1) {
                String substring2 = str.substring(i10, indexOf2);
                String substring3 = str.substring(indexOf2 + 1);
                if (substring2.length() > 0 && substring3.length() > 0) {
                    float parseFloat = Float.parseFloat(substring2);
                    float parseFloat2 = Float.parseFloat(substring3);
                    if (parseFloat > f6 && parseFloat2 > f6) {
                        if (i12 == 1) {
                            f8 = Math.abs(parseFloat2 / parseFloat);
                        } else {
                            f8 = Math.abs(parseFloat / parseFloat2);
                        }
                    }
                }
                f8 = 0.0f;
            } else {
                String substring4 = str.substring(i10);
                if (substring4.length() > 0) {
                    f8 = Float.parseFloat(substring4);
                }
                f8 = 0.0f;
            }
            if (f8 > f6) {
                eVar6.f24455X = f8;
                eVar6.f24456Y = i12;
            }
        } else {
            eVar6.f24455X = f6;
        }
        float f12 = dVar2.f5624H;
        float[] fArr = eVar6.f24480m0;
        fArr[0] = f12;
        fArr[1] = dVar2.f5625I;
        eVar6.f24476k0 = dVar2.f5626J;
        eVar6.f24478l0 = dVar2.f5627K;
        int i31 = dVar2.f5642Z;
        if (i31 >= 0 && i31 <= 3) {
            eVar6.f24487q = i31;
        }
        int i32 = dVar2.f5628L;
        int i33 = dVar2.f5630N;
        int i34 = dVar2.f5632P;
        float f13 = dVar2.f5634R;
        eVar6.f24489r = i32;
        eVar6.f24494u = i33;
        if (i34 == Integer.MAX_VALUE) {
            i34 = 0;
        }
        eVar6.f24495v = i34;
        eVar6.f24496w = f13;
        if (f13 > f6 && f13 < 1.0f && i32 == 0) {
            eVar6.f24489r = 2;
        }
        int i35 = dVar2.f5629M;
        int i36 = dVar2.f5631O;
        int i37 = dVar2.f5633Q;
        float f14 = dVar2.f5635S;
        eVar6.f24491s = i35;
        eVar6.f24497x = i36;
        if (i37 != Integer.MAX_VALUE) {
            i30 = i37;
        }
        eVar6.f24498y = i30;
        eVar6.f24499z = f14;
        if (f14 > f6 && f14 < 1.0f && i35 == 0) {
            eVar6.f24491s = 2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<b> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.mConstraintHelpers.get(i6).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i8 = (int) ((parseInt / 1080.0f) * width);
                        int i9 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f6 = i8;
                        float f7 = i9;
                        float f8 = i8 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f6, f7, f8, f7, paint);
                        float parseInt4 = i9 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f8, f7, f8, parseInt4, paint);
                        canvas.drawLine(f8, parseInt4, f6, parseInt4, paint);
                        canvas.drawLine(f6, parseInt4, f6, f7, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f6, f7, f8, parseInt4, paint);
                        canvas.drawLine(f6, parseInt4, f8, f7, paint);
                    }
                }
            }
        }
    }

    public boolean dynamicUpdateConstraints(int i6, int i7) {
        if (this.mModifiers != null) {
            View.MeasureSpec.getSize(i6);
            View.MeasureSpec.getSize(i7);
            ArrayList<f> arrayList = this.mModifiers;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                f fVar = arrayList.get(i8);
                i8++;
                if (fVar == null) {
                    Iterator it = this.mLayoutWidget.f24515t0.iterator();
                    if (it.hasNext()) {
                        View view = ((w.e) it.next()).f24468g0;
                        view.getId();
                        throw null;
                    }
                } else {
                    throw new ClassCastException();
                }
            }
        }
        return false;
    }

    public void fillMetrics(u.d dVar) {
        this.mLayoutWidget.f24521z0.getClass();
    }

    @Override // android.view.View
    public void forceLayout() {
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.forceLayout();
    }

    public Object getDesignInformation(int i6, Object obj) {
        if (i6 == 0 && (obj instanceof String)) {
            String str = (String) obj;
            HashMap<String, Integer> hashMap = this.mDesignIds;
            if (hashMap != null && hashMap.containsKey(str)) {
                return this.mDesignIds.get(str);
            }
            return null;
        }
        return null;
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.f24506G0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.mLayoutWidget.f24473j == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.mLayoutWidget.f24473j = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.mLayoutWidget.f24473j = "parent";
            }
        }
        w.f fVar = this.mLayoutWidget;
        if (fVar.f24474j0 == null) {
            fVar.f24474j0 = fVar.f24473j;
        }
        ArrayList arrayList = fVar.f24515t0;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            w.e eVar = (w.e) obj;
            View view = eVar.f24468g0;
            if (view != null) {
                if (eVar.f24473j == null && (id = view.getId()) != -1) {
                    eVar.f24473j = getContext().getResources().getResourceEntryName(id);
                }
                if (eVar.f24474j0 == null) {
                    eVar.f24474j0 = eVar.f24473j;
                }
            }
        }
        this.mLayoutWidget.n(sb);
        return sb.toString();
    }

    public View getViewById(int i6) {
        return this.mChildrenByIds.get(i6);
    }

    public final w.e getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view != null) {
            if (view.getLayoutParams() instanceof d) {
                return ((d) view.getLayoutParams()).f5671p0;
            }
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (view.getLayoutParams() instanceof d) {
                return ((d) view.getLayoutParams()).f5671p0;
            }
            return null;
        }
        return null;
    }

    public boolean isRtl() {
        if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            return USE_CONSTRAINTS_HELPER;
        }
        return false;
    }

    public void loadLayoutDescription(int i6) {
        if (i6 != 0) {
            try {
                this.mConstraintLayoutSpec = new i(getContext(), this, i6);
                return;
            } catch (Resources.NotFoundException unused) {
                this.mConstraintLayoutSpec = null;
                return;
            }
        }
        this.mConstraintLayoutSpec = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            d dVar = (d) childAt.getLayoutParams();
            w.e eVar = dVar.f5671p0;
            if (childAt.getVisibility() != 8 || dVar.f5650d0 || dVar.f5651e0 || isInEditMode) {
                int r5 = eVar.r();
                int s4 = eVar.s();
                childAt.layout(r5, s4, eVar.q() + r5, eVar.k() + s4);
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                this.mConstraintHelpers.get(i11).getClass();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i6, int i7) {
        boolean z5;
        w.e eVar;
        boolean dynamicUpdateConstraints = this.mDirtyHierarchy | dynamicUpdateConstraints(i6, i7);
        this.mDirtyHierarchy = dynamicUpdateConstraints;
        if (!dynamicUpdateConstraints) {
            int childCount = getChildCount();
            int i8 = 0;
            while (true) {
                if (i8 >= childCount) {
                    break;
                }
                if (getChildAt(i8).isLayoutRequested()) {
                    this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
                    break;
                }
                i8++;
            }
        }
        this.mOnMeasureWidthMeasureSpec = i6;
        this.mOnMeasureHeightMeasureSpec = i7;
        this.mLayoutWidget.f24520y0 = isRtl();
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            int childCount2 = getChildCount();
            int i9 = 0;
            while (true) {
                if (i9 < childCount2) {
                    if (getChildAt(i9).isLayoutRequested()) {
                        z5 = USE_CONSTRAINTS_HELPER;
                        break;
                    }
                    i9++;
                } else {
                    z5 = false;
                    break;
                }
            }
            if (z5) {
                boolean isInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i10 = 0; i10 < childCount3; i10++) {
                    w.e viewWidget = getViewWidget(getChildAt(i10));
                    if (viewWidget != null) {
                        viewWidget.C();
                    }
                }
                if (isInEditMode) {
                    for (int i11 = 0; i11 < childCount3; i11++) {
                        View childAt = getChildAt(i11);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                            int indexOf = resourceName.indexOf(47);
                            if (indexOf != -1) {
                                resourceName = resourceName.substring(indexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id == 0) {
                                eVar = this.mLayoutWidget;
                            } else {
                                View view = this.mChildrenByIds.get(id);
                                if (view == null && (view = findViewById(id)) != null && view != this && view.getParent() == this) {
                                    onViewAdded(view);
                                }
                                if (view == this) {
                                    eVar = this.mLayoutWidget;
                                } else if (view == null) {
                                    eVar = null;
                                } else {
                                    eVar = ((d) view.getLayoutParams()).f5671p0;
                                }
                            }
                            eVar.f24474j0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.mConstraintSetId != -1) {
                    for (int i12 = 0; i12 < childCount3; i12++) {
                        getChildAt(i12).getId();
                    }
                }
                p pVar = this.mConstraintSet;
                if (pVar != null) {
                    pVar.c(this);
                }
                this.mLayoutWidget.f24515t0.clear();
                int size = this.mConstraintHelpers.size();
                if (size > 0) {
                    for (int i13 = 0; i13 < size; i13++) {
                        b bVar = this.mConstraintHelpers.get(i13);
                        if (bVar.isInEditMode()) {
                            bVar.setIds(bVar.f5613o);
                        }
                        C2173a c2173a = bVar.f5612n;
                        if (c2173a != null) {
                            c2173a.f24530u0 = 0;
                            Arrays.fill(c2173a.f24529t0, (Object) null);
                            for (int i14 = 0; i14 < bVar.f5610l; i14++) {
                                int i15 = bVar.f5609k[i14];
                                View viewById = getViewById(i15);
                                if (viewById == null) {
                                    Integer valueOf = Integer.valueOf(i15);
                                    HashMap hashMap = bVar.f5615q;
                                    String str = (String) hashMap.get(valueOf);
                                    int d6 = bVar.d(this, str);
                                    if (d6 != 0) {
                                        bVar.f5609k[i14] = d6;
                                        hashMap.put(Integer.valueOf(d6), str);
                                        viewById = getViewById(d6);
                                    }
                                }
                                if (viewById != null) {
                                    bVar.f5612n.P(getViewWidget(viewById));
                                }
                            }
                            bVar.f5612n.getClass();
                        }
                    }
                }
                for (int i16 = 0; i16 < childCount3; i16++) {
                    getChildAt(i16);
                }
                this.mTempMapIdToWidget.clear();
                this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
                this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
                for (int i17 = 0; i17 < childCount3; i17++) {
                    View childAt2 = getChildAt(i17);
                    this.mTempMapIdToWidget.put(childAt2.getId(), getViewWidget(childAt2));
                }
                for (int i18 = 0; i18 < childCount3; i18++) {
                    View childAt3 = getChildAt(i18);
                    w.e viewWidget2 = getViewWidget(childAt3);
                    if (viewWidget2 != null) {
                        d dVar = (d) childAt3.getLayoutParams();
                        w.f fVar = this.mLayoutWidget;
                        fVar.f24515t0.add(viewWidget2);
                        w.e eVar2 = viewWidget2.f24452U;
                        if (eVar2 != null) {
                            ((w.f) eVar2).f24515t0.remove(viewWidget2);
                            viewWidget2.C();
                        }
                        viewWidget2.f24452U = fVar;
                        applyConstraintsFromLayoutParams(isInEditMode, childAt3, viewWidget2, dVar, this.mTempMapIdToWidget);
                    }
                }
            }
            if (z5) {
                w.f fVar2 = this.mLayoutWidget;
                fVar2.f24516u0.e(fVar2);
            }
        }
        this.mLayoutWidget.f24521z0.getClass();
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i6, i7);
        int q5 = this.mLayoutWidget.q();
        int k5 = this.mLayoutWidget.k();
        w.f fVar3 = this.mLayoutWidget;
        resolveMeasuredDimension(i6, i7, q5, k5, fVar3.f24507H0, fVar3.f24508I0);
    }

    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        isAttachedToWindow();
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        w.e viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof w.h)) {
            d dVar = (d) view.getLayoutParams();
            w.h hVar = new w.h();
            dVar.f5671p0 = hVar;
            dVar.f5650d0 = USE_CONSTRAINTS_HELPER;
            hVar.Q(dVar.f5638V);
        }
        if (view instanceof b) {
            b bVar = (b) view;
            bVar.f();
            ((d) view.getLayoutParams()).f5651e0 = USE_CONSTRAINTS_HELPER;
            if (!this.mConstraintHelpers.contains(bVar)) {
                this.mConstraintHelpers.add(bVar);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        w.e viewWidget = getViewWidget(view);
        this.mLayoutWidget.f24515t0.remove(viewWidget);
        viewWidget.C();
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    public void parseLayoutDescription(int i6) {
        this.mConstraintLayoutSpec = new i(getContext(), this, i6);
    }

    public void removeValueModifier(f fVar) {
        if (fVar == null) {
            return;
        }
        this.mModifiers.remove(fVar);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
        e eVar = this.mMeasurer;
        int i10 = eVar.e;
        int resolveSizeAndState = View.resolveSizeAndState(i8 + eVar.f5685d, i6, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(i9 + i10, i7, 0) & 16777215;
        int min = Math.min(this.mMaxWidth, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.mMaxHeight, resolveSizeAndState2);
        if (z5) {
            min |= 16777216;
        }
        if (z6) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.mLastMeasureWidth = min;
        this.mLastMeasureHeight = min2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:363:0x0060, code lost:
    
        if (isRtl() != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void resolveSystem(w.f fVar, int i6, int i7, int i8) {
        boolean z5;
        char c6;
        char c7;
        boolean z6;
        boolean z7;
        boolean z8;
        e eVar;
        int i9;
        int i10;
        boolean z9;
        int i11;
        boolean z10;
        boolean z11;
        ArrayList arrayList;
        int i12;
        int i13;
        boolean b2;
        e eVar2;
        boolean z12;
        int i14;
        e eVar3;
        boolean z13;
        x.k kVar;
        x.m mVar;
        boolean z14;
        int i15;
        int i16;
        boolean z15;
        boolean z16;
        int i17;
        int i18;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i8);
        int size2 = View.MeasureSpec.getSize(i8);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i19 = max + max2;
        int paddingWidth = getPaddingWidth();
        e eVar4 = this.mMeasurer;
        eVar4.f5683b = max;
        eVar4.f5684c = max2;
        eVar4.f5685d = paddingWidth;
        eVar4.e = i19;
        eVar4.f5686f = i7;
        eVar4.g = i8;
        int max3 = Math.max(0, getPaddingStart());
        int max4 = Math.max(0, getPaddingEnd());
        if (max3 <= 0 && max4 <= 0) {
            max3 = Math.max(0, getPaddingLeft());
        }
        max4 = max3;
        int i20 = size - paddingWidth;
        int i21 = size2 - i19;
        setSelfDimensionBehaviour(fVar, mode, i20, mode2, i21);
        fVar.f24500A0 = max4;
        fVar.f24501B0 = max;
        C2123b c2123b = fVar.f24516u0;
        c2123b.getClass();
        e eVar5 = fVar.f24519x0;
        int size3 = fVar.f24515t0.size();
        int q5 = fVar.q();
        int k5 = fVar.k();
        boolean c8 = w.j.c(i6, 128);
        if (!c8 && !w.j.c(i6, 64)) {
            z5 = false;
        } else {
            z5 = USE_CONSTRAINTS_HELPER;
        }
        w.d dVar = w.d.f24429m;
        if (z5) {
            int i22 = 0;
            while (i22 < size3) {
                c7 = 0;
                w.e eVar6 = (w.e) fVar.f24515t0.get(i22);
                c6 = 1;
                w.d[] dVarArr = eVar6.f24451T;
                boolean z22 = z5;
                if (dVarArr[0] == dVar) {
                    z19 = USE_CONSTRAINTS_HELPER;
                } else {
                    z19 = false;
                }
                if (dVarArr[1] == dVar) {
                    z20 = USE_CONSTRAINTS_HELPER;
                } else {
                    z20 = false;
                }
                if (z19 && z20 && eVar6.f24455X > 0.0f) {
                    z21 = USE_CONSTRAINTS_HELPER;
                } else {
                    z21 = false;
                }
                if ((eVar6.x() && z21) || ((eVar6.y() && z21) || (eVar6 instanceof w.l) || eVar6.x() || eVar6.y())) {
                    z6 = false;
                    break;
                } else {
                    i22++;
                    z5 = z22;
                }
            }
        }
        c6 = 1;
        c7 = 0;
        z6 = z5;
        if ((mode == 1073741824 && mode2 == 1073741824) || c8) {
            z7 = USE_CONSTRAINTS_HELPER;
        } else {
            z7 = false;
        }
        boolean z23 = z6 & z7;
        w.d dVar2 = w.d.f24428l;
        if (z23) {
            int min = Math.min(fVar.f24434C[c7], i20);
            int min2 = Math.min(fVar.f24434C[c6], i21);
            if (mode == 1073741824 && fVar.q() != min) {
                fVar.M(min);
                C2219e c2219e = fVar.f24517v0;
                z14 = USE_CONSTRAINTS_HELPER;
                c2219e.f24959b = USE_CONSTRAINTS_HELPER;
            } else {
                z14 = USE_CONSTRAINTS_HELPER;
            }
            if (mode2 == 1073741824 && fVar.k() != min2) {
                fVar.J(min2);
                fVar.f24517v0.f24959b = z14;
            }
            C2219e c2219e2 = fVar.f24517v0;
            if (mode == 1073741824 && mode2 == 1073741824) {
                boolean z24 = c2219e2.f24959b;
                w.f fVar2 = c2219e2.f24958a;
                if (!z24 && !c2219e2.f24960c) {
                    z8 = z23;
                    i17 = 0;
                } else {
                    ArrayList arrayList2 = fVar2.f24515t0;
                    int size4 = arrayList2.size();
                    z8 = z23;
                    int i23 = 0;
                    while (i23 < size4) {
                        ArrayList arrayList3 = arrayList2;
                        w.e eVar7 = (w.e) arrayList2.get(i23);
                        eVar7.h();
                        eVar7.f24458a = false;
                        eVar7.f24464d.n();
                        eVar7.e.m();
                        i23++;
                        arrayList2 = arrayList3;
                    }
                    fVar2.h();
                    i17 = 0;
                    fVar2.f24458a = false;
                    fVar2.f24464d.n();
                    fVar2.e.m();
                    c2219e2.f24960c = false;
                }
                c2219e2.b(c2219e2.f24961d);
                fVar2.f24457Z = i17;
                fVar2.f24459a0 = i17;
                w.d j6 = fVar2.j(i17);
                w.d j7 = fVar2.j(1);
                if (c2219e2.f24959b) {
                    c2219e2.c();
                }
                int r5 = fVar2.r();
                i9 = size3;
                int s4 = fVar2.s();
                eVar = eVar5;
                fVar2.f24464d.f24991h.d(r5);
                fVar2.e.f24991h.d(s4);
                c2219e2.g();
                w.d dVar3 = w.d.f24427k;
                ArrayList arrayList4 = c2219e2.e;
                if (j6 != dVar2 && j7 != dVar2) {
                    i18 = s4;
                    i10 = q5;
                } else {
                    i18 = s4;
                    if (c8) {
                        int size5 = arrayList4.size();
                        i10 = q5;
                        int i24 = 0;
                        while (true) {
                            if (i24 >= size5) {
                                break;
                            }
                            Object obj = arrayList4.get(i24);
                            i24++;
                            if (!((x.o) obj).k()) {
                                c8 = false;
                                break;
                            }
                        }
                    } else {
                        i10 = q5;
                    }
                    if (c8 && j6 == dVar2) {
                        fVar2.K(dVar3);
                        fVar2.M(c2219e2.d(fVar2, 0));
                        fVar2.f24464d.e.d(fVar2.q());
                    }
                    if (c8 && j7 == dVar2) {
                        fVar2.L(dVar3);
                        fVar2.J(c2219e2.d(fVar2, 1));
                        fVar2.e.e.d(fVar2.k());
                    }
                }
                w.d dVar4 = fVar2.f24451T[0];
                w.d dVar5 = w.d.f24430n;
                if (dVar4 != dVar3 && dVar4 != dVar5) {
                    z17 = false;
                } else {
                    int q6 = fVar2.q() + r5;
                    fVar2.f24464d.f24992i.d(q6);
                    fVar2.f24464d.e.d(q6 - r5);
                    c2219e2.g();
                    w.d dVar6 = fVar2.f24451T[1];
                    if (dVar6 == dVar3 || dVar6 == dVar5) {
                        int k6 = fVar2.k() + i18;
                        fVar2.e.f24992i.d(k6);
                        fVar2.e.e.d(k6 - i18);
                    }
                    c2219e2.g();
                    z17 = USE_CONSTRAINTS_HELPER;
                }
                int size6 = arrayList4.size();
                int i25 = 0;
                while (i25 < size6) {
                    Object obj2 = arrayList4.get(i25);
                    i25++;
                    x.o oVar = (x.o) obj2;
                    if (oVar.f24987b != fVar2 || oVar.g) {
                        oVar.e();
                    }
                }
                int size7 = arrayList4.size();
                int i26 = 0;
                while (i26 < size7) {
                    Object obj3 = arrayList4.get(i26);
                    i26++;
                    x.o oVar2 = (x.o) obj3;
                    if (z17 || oVar2.f24987b != fVar2) {
                        if (!oVar2.f24991h.f24971j || ((!oVar2.f24992i.f24971j && !(oVar2 instanceof x.i)) || (!oVar2.e.f24971j && !(oVar2 instanceof C2217c) && !(oVar2 instanceof x.i)))) {
                            z18 = false;
                            break;
                        }
                    }
                }
                z18 = USE_CONSTRAINTS_HELPER;
                fVar2.K(j6);
                fVar2.L(j7);
                z9 = z18;
                i16 = 1073741824;
                i11 = 2;
            } else {
                z8 = z23;
                eVar = eVar5;
                i9 = size3;
                i10 = q5;
                boolean z25 = c2219e2.f24959b;
                w.f fVar3 = c2219e2.f24958a;
                if (z25) {
                    ArrayList arrayList5 = fVar3.f24515t0;
                    int size8 = arrayList5.size();
                    int i27 = 0;
                    while (i27 < size8) {
                        Object obj4 = arrayList5.get(i27);
                        i27++;
                        w.e eVar8 = (w.e) obj4;
                        eVar8.h();
                        eVar8.f24458a = false;
                        x.k kVar2 = eVar8.f24464d;
                        ArrayList arrayList6 = arrayList5;
                        kVar2.e.f24971j = false;
                        kVar2.g = false;
                        kVar2.n();
                        x.m mVar2 = eVar8.e;
                        mVar2.e.f24971j = false;
                        mVar2.g = false;
                        mVar2.m();
                        arrayList5 = arrayList6;
                    }
                    i15 = 0;
                    fVar3.h();
                    fVar3.f24458a = false;
                    x.k kVar3 = fVar3.f24464d;
                    kVar3.e.f24971j = false;
                    kVar3.g = false;
                    kVar3.n();
                    x.m mVar3 = fVar3.e;
                    mVar3.e.f24971j = false;
                    mVar3.g = false;
                    mVar3.m();
                    c2219e2.c();
                } else {
                    i15 = 0;
                }
                c2219e2.b(c2219e2.f24961d);
                fVar3.f24457Z = i15;
                fVar3.f24459a0 = i15;
                fVar3.f24464d.f24991h.d(i15);
                fVar3.e.f24991h.d(i15);
                i16 = 1073741824;
                if (mode == 1073741824) {
                    z9 = fVar.R(i15, c8);
                    i11 = 1;
                } else {
                    z9 = USE_CONSTRAINTS_HELPER;
                    i11 = 0;
                }
                if (mode2 == 1073741824) {
                    z9 &= fVar.R(1, c8);
                    i11++;
                }
            }
            if (z9) {
                if (mode == i16) {
                    z15 = USE_CONSTRAINTS_HELPER;
                } else {
                    z15 = false;
                }
                if (mode2 == i16) {
                    z16 = USE_CONSTRAINTS_HELPER;
                } else {
                    z16 = false;
                }
                fVar.N(z15, z16);
            }
        } else {
            z8 = z23;
            eVar = eVar5;
            i9 = size3;
            i10 = q5;
            z9 = false;
            i11 = 0;
        }
        if (z9 && i11 == 2) {
            return;
        }
        int i28 = fVar.f24506G0;
        if (i9 > 0) {
            int size9 = fVar.f24515t0.size();
            boolean U5 = fVar.U(64);
            e eVar9 = fVar.f24519x0;
            for (int i29 = 0; i29 < size9; i29++) {
                w.e eVar10 = (w.e) fVar.f24515t0.get(i29);
                if (!(eVar10 instanceof w.h) && !(eVar10 instanceof C2173a) && !eVar10.f24437F && (!U5 || (kVar = eVar10.f24464d) == null || (mVar = eVar10.e) == null || !kVar.e.f24971j || !mVar.e.f24971j)) {
                    w.d j8 = eVar10.j(0);
                    w.d j9 = eVar10.j(1);
                    if (j8 == dVar && eVar10.f24489r != 1 && j9 == dVar && eVar10.f24491s != 1) {
                        z13 = USE_CONSTRAINTS_HELPER;
                    } else {
                        z13 = false;
                    }
                    if (!z13 && fVar.U(1) && !(eVar10 instanceof w.l)) {
                        if (j8 == dVar && eVar10.f24489r == 0 && j9 != dVar && !eVar10.x()) {
                            z13 = USE_CONSTRAINTS_HELPER;
                        }
                        if (j9 == dVar && eVar10.f24491s == 0 && j8 != dVar && !eVar10.x()) {
                            z13 = USE_CONSTRAINTS_HELPER;
                        }
                        if ((j8 == dVar || j9 == dVar) && eVar10.f24455X > 0.0f) {
                            z13 = USE_CONSTRAINTS_HELPER;
                        }
                    }
                    if (!z13) {
                        c2123b.b(0, eVar9, eVar10);
                    }
                }
            }
            ConstraintLayout constraintLayout = eVar9.f5682a;
            int childCount = constraintLayout.getChildCount();
            for (int i30 = 0; i30 < childCount; i30++) {
                constraintLayout.getChildAt(i30);
            }
            int size10 = constraintLayout.mConstraintHelpers.size();
            if (size10 > 0) {
                for (int i31 = 0; i31 < size10; i31++) {
                    ((b) constraintLayout.mConstraintHelpers.get(i31)).getClass();
                }
            }
        }
        c2123b.e(fVar);
        ArrayList arrayList7 = (ArrayList) c2123b.f24102a;
        int size11 = arrayList7.size();
        int i32 = i10;
        if (i9 > 0) {
            c2123b.d(fVar, 0, i32, k5);
        }
        if (size11 > 0) {
            w.d[] dVarArr2 = fVar.f24451T;
            if (dVarArr2[0] == dVar2) {
                z10 = USE_CONSTRAINTS_HELPER;
            } else {
                z10 = false;
            }
            if (dVarArr2[1] == dVar2) {
                z11 = USE_CONSTRAINTS_HELPER;
            } else {
                z11 = false;
            }
            int q7 = fVar.q();
            w.f fVar4 = (w.f) c2123b.f24104c;
            int max5 = Math.max(q7, fVar4.f24463c0);
            int max6 = Math.max(fVar.k(), fVar4.f24465d0);
            int i33 = 0;
            boolean z26 = false;
            while (i33 < size11) {
                w.e eVar11 = (w.e) arrayList7.get(i33);
                if (!(eVar11 instanceof w.l)) {
                    z12 = z11;
                    i14 = i33;
                    eVar3 = eVar;
                } else {
                    int q8 = eVar11.q();
                    int k7 = eVar11.k();
                    z12 = z11;
                    i14 = i33;
                    eVar3 = eVar;
                    boolean b6 = z26 | c2123b.b(1, eVar3, eVar11);
                    int q9 = eVar11.q();
                    boolean z27 = b6;
                    int k8 = eVar11.k();
                    if (q9 != q8) {
                        eVar11.M(q9);
                        if (z10 && eVar11.r() + eVar11.f24453V > max5) {
                            max5 = Math.max(max5, eVar11.i(4).e() + eVar11.r() + eVar11.f24453V);
                        }
                        z27 = USE_CONSTRAINTS_HELPER;
                    }
                    if (k8 != k7) {
                        eVar11.J(k8);
                        if (z12 && eVar11.s() + eVar11.f24454W > max6) {
                            max6 = Math.max(max6, eVar11.i(5).e() + eVar11.s() + eVar11.f24454W);
                        }
                        z27 = USE_CONSTRAINTS_HELPER;
                    }
                    ((w.l) eVar11).getClass();
                    z26 = z27;
                }
                i33 = i14 + 1;
                eVar = eVar3;
                z11 = z12;
            }
            boolean z28 = z11;
            e eVar12 = eVar;
            int i34 = 0;
            while (i34 < 2) {
                boolean z29 = z26;
                int i35 = 0;
                while (i35 < size11) {
                    w.e eVar13 = (w.e) arrayList7.get(i35);
                    if (((eVar13 instanceof w.i) && !(eVar13 instanceof w.l)) || (eVar13 instanceof w.h)) {
                        arrayList = arrayList7;
                    } else {
                        arrayList = arrayList7;
                        if (eVar13.f24470h0 != 8 && ((!z8 || !eVar13.f24464d.e.f24971j || !eVar13.e.e.f24971j) && !(eVar13 instanceof w.l))) {
                            int q10 = eVar13.q();
                            int k9 = eVar13.k();
                            i12 = size11;
                            int i36 = eVar13.f24461b0;
                            i13 = i35;
                            int i37 = 1;
                            if (i34 == 1) {
                                i37 = 2;
                            }
                            b2 = c2123b.b(i37, eVar12, eVar13) | z29;
                            int q11 = eVar13.q();
                            eVar2 = eVar12;
                            int k10 = eVar13.k();
                            if (q11 != q10) {
                                eVar13.M(q11);
                                if (z10 && eVar13.r() + eVar13.f24453V > max5) {
                                    max5 = Math.max(max5, eVar13.i(4).e() + eVar13.r() + eVar13.f24453V);
                                }
                                b2 = USE_CONSTRAINTS_HELPER;
                            }
                            if (k10 != k9) {
                                eVar13.J(k10);
                                if (z28 && eVar13.s() + eVar13.f24454W > max6) {
                                    max6 = Math.max(max6, eVar13.i(5).e() + eVar13.s() + eVar13.f24454W);
                                }
                                b2 = USE_CONSTRAINTS_HELPER;
                            }
                            if (eVar13.f24436E && i36 != eVar13.f24461b0) {
                                b2 = USE_CONSTRAINTS_HELPER;
                            }
                            z29 = b2;
                            size11 = i12;
                            eVar12 = eVar2;
                            i35 = i13 + 1;
                            arrayList7 = arrayList;
                        }
                    }
                    i12 = size11;
                    eVar2 = eVar12;
                    i13 = i35;
                    b2 = z29;
                    z29 = b2;
                    size11 = i12;
                    eVar12 = eVar2;
                    i35 = i13 + 1;
                    arrayList7 = arrayList;
                }
                ArrayList arrayList8 = arrayList7;
                int i38 = size11;
                e eVar14 = eVar12;
                if (!z29) {
                    break;
                }
                i34++;
                c2123b.d(fVar, i34, i32, k5);
                arrayList7 = arrayList8;
                size11 = i38;
                eVar12 = eVar14;
                z26 = false;
            }
        }
        fVar.f24506G0 = i28;
        u.c.f24208q = fVar.U(512);
    }

    public void setConstraintSet(p pVar) {
        this.mConstraintSet = pVar;
    }

    public void setDesignInformation(int i6, Object obj, Object obj2) {
        if (i6 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.mDesignIds.put(str, num);
        }
    }

    @Override // android.view.View
    public void setId(int i6) {
        this.mChildrenByIds.remove(getId());
        super.setId(i6);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i6) {
        if (i6 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i6;
        requestLayout();
    }

    public void setMaxWidth(int i6) {
        if (i6 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i6;
        requestLayout();
    }

    public void setMinHeight(int i6) {
        if (i6 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i6;
        requestLayout();
    }

    public void setMinWidth(int i6) {
        if (i6 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i6;
        requestLayout();
    }

    public void setOnConstraintsChanged(r rVar) {
        i iVar = this.mConstraintLayoutSpec;
        if (iVar != null) {
            iVar.getClass();
        }
    }

    public void setOptimizationLevel(int i6) {
        this.mOptimizationLevel = i6;
        w.f fVar = this.mLayoutWidget;
        fVar.f24506G0 = i6;
        u.c.f24208q = fVar.U(512);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSelfDimensionBehaviour(w.f fVar, int i6, int i7, int i8, int i9) {
        w.d dVar;
        int i10;
        int i11;
        e eVar = this.mMeasurer;
        int i12 = eVar.e;
        int i13 = eVar.f5685d;
        w.d dVar2 = w.d.f24427k;
        int childCount = getChildCount();
        w.d dVar3 = w.d.f24428l;
        if (i6 != Integer.MIN_VALUE) {
            if (i6 != 0) {
                if (i6 != 1073741824) {
                    dVar = dVar2;
                } else {
                    i7 = Math.min(this.mMaxWidth - i13, i7);
                    dVar = dVar2;
                    if (i8 != Integer.MIN_VALUE) {
                        if (i8 != 0) {
                            if (i8 == 1073741824) {
                                i9 = Math.min(this.mMaxHeight - i12, i9);
                                if (i7 == fVar.q() || i9 != fVar.k()) {
                                    fVar.f24517v0.f24960c = USE_CONSTRAINTS_HELPER;
                                }
                                fVar.f24457Z = 0;
                                fVar.f24459a0 = 0;
                                int i14 = this.mMaxWidth - i13;
                                int[] iArr = fVar.f24434C;
                                iArr[0] = i14;
                                iArr[1] = this.mMaxHeight - i12;
                                fVar.f24463c0 = 0;
                                fVar.f24465d0 = 0;
                                fVar.K(dVar);
                                fVar.M(i7);
                                fVar.L(dVar2);
                                fVar.J(i9);
                                i10 = this.mMinWidth - i13;
                                if (i10 < 0) {
                                    fVar.f24463c0 = 0;
                                } else {
                                    fVar.f24463c0 = i10;
                                }
                                i11 = this.mMinHeight - i12;
                                if (i11 < 0) {
                                    fVar.f24465d0 = 0;
                                    return;
                                } else {
                                    fVar.f24465d0 = i11;
                                    return;
                                }
                            }
                        } else if (childCount == 0) {
                            i9 = Math.max(0, this.mMinHeight);
                        } else {
                            dVar2 = dVar3;
                        }
                        i9 = 0;
                        if (i7 == fVar.q()) {
                        }
                        fVar.f24517v0.f24960c = USE_CONSTRAINTS_HELPER;
                        fVar.f24457Z = 0;
                        fVar.f24459a0 = 0;
                        int i142 = this.mMaxWidth - i13;
                        int[] iArr2 = fVar.f24434C;
                        iArr2[0] = i142;
                        iArr2[1] = this.mMaxHeight - i12;
                        fVar.f24463c0 = 0;
                        fVar.f24465d0 = 0;
                        fVar.K(dVar);
                        fVar.M(i7);
                        fVar.L(dVar2);
                        fVar.J(i9);
                        i10 = this.mMinWidth - i13;
                        if (i10 < 0) {
                        }
                        i11 = this.mMinHeight - i12;
                        if (i11 < 0) {
                        }
                    } else if (childCount == 0) {
                        i9 = Math.max(0, this.mMinHeight);
                    }
                    dVar2 = dVar3;
                    if (i7 == fVar.q()) {
                    }
                    fVar.f24517v0.f24960c = USE_CONSTRAINTS_HELPER;
                    fVar.f24457Z = 0;
                    fVar.f24459a0 = 0;
                    int i1422 = this.mMaxWidth - i13;
                    int[] iArr22 = fVar.f24434C;
                    iArr22[0] = i1422;
                    iArr22[1] = this.mMaxHeight - i12;
                    fVar.f24463c0 = 0;
                    fVar.f24465d0 = 0;
                    fVar.K(dVar);
                    fVar.M(i7);
                    fVar.L(dVar2);
                    fVar.J(i9);
                    i10 = this.mMinWidth - i13;
                    if (i10 < 0) {
                    }
                    i11 = this.mMinHeight - i12;
                    if (i11 < 0) {
                    }
                }
            } else if (childCount == 0) {
                i7 = Math.max(0, this.mMinWidth);
            } else {
                dVar = dVar3;
            }
            i7 = 0;
            if (i8 != Integer.MIN_VALUE) {
            }
            dVar2 = dVar3;
            if (i7 == fVar.q()) {
            }
            fVar.f24517v0.f24960c = USE_CONSTRAINTS_HELPER;
            fVar.f24457Z = 0;
            fVar.f24459a0 = 0;
            int i14222 = this.mMaxWidth - i13;
            int[] iArr222 = fVar.f24434C;
            iArr222[0] = i14222;
            iArr222[1] = this.mMaxHeight - i12;
            fVar.f24463c0 = 0;
            fVar.f24465d0 = 0;
            fVar.K(dVar);
            fVar.M(i7);
            fVar.L(dVar2);
            fVar.J(i9);
            i10 = this.mMinWidth - i13;
            if (i10 < 0) {
            }
            i11 = this.mMinHeight - i12;
            if (i11 < 0) {
            }
        } else if (childCount == 0) {
            i7 = Math.max(0, this.mMinWidth);
        }
        dVar = dVar3;
        if (i8 != Integer.MIN_VALUE) {
        }
        dVar2 = dVar3;
        if (i7 == fVar.q()) {
        }
        fVar.f24517v0.f24960c = USE_CONSTRAINTS_HELPER;
        fVar.f24457Z = 0;
        fVar.f24459a0 = 0;
        int i142222 = this.mMaxWidth - i13;
        int[] iArr2222 = fVar.f24434C;
        iArr2222[0] = i142222;
        iArr2222[1] = this.mMaxHeight - i12;
        fVar.f24463c0 = 0;
        fVar.f24465d0 = 0;
        fVar.K(dVar);
        fVar.M(i7);
        fVar.L(dVar2);
        fVar.J(i9);
        i10 = this.mMinWidth - i13;
        if (i10 < 0) {
        }
        i11 = this.mMinHeight - i12;
        if (i11 < 0) {
        }
    }

    public void setState(int i6, int i7, int i8) {
        i iVar = this.mConstraintLayoutSpec;
        if (iVar != null) {
            iVar.b(i6, i7, i8);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(AttributeSet attributeSet, int i6) {
        w.f fVar = this.mLayoutWidget;
        fVar.f24468g0 = this;
        e eVar = this.mMeasurer;
        fVar.f24519x0 = eVar;
        fVar.f24517v0.f24962f = eVar;
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, t.f5821b, i6, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = obtainStyledAttributes.getIndex(i7);
                if (index == 16) {
                    this.mMinWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == 17) {
                    this.mMinHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == 14) {
                    this.mMaxWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == 15) {
                    this.mMaxHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == 113) {
                    this.mOptimizationLevel = obtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        p pVar = new p();
                        this.mConstraintSet = pVar;
                        pVar.l(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        w.f fVar2 = this.mLayoutWidget;
        fVar2.f24506G0 = this.mOptimizationLevel;
        u.c.f24208q = fVar2.U(512);
    }

    public final void v(w.e eVar, d dVar, SparseArray sparseArray, int i6, int i7) {
        View view = this.mChildrenByIds.get(i6);
        w.e eVar2 = (w.e) sparseArray.get(i6);
        if (eVar2 != null && view != null && (view.getLayoutParams() instanceof d)) {
            dVar.f5648c0 = USE_CONSTRAINTS_HELPER;
            if (i7 == 6) {
                d dVar2 = (d) view.getLayoutParams();
                dVar2.f5648c0 = USE_CONSTRAINTS_HELPER;
                dVar2.f5671p0.f24436E = USE_CONSTRAINTS_HELPER;
            }
            eVar.i(6).b(eVar2.i(i7), dVar.f5620D, dVar.f5619C, USE_CONSTRAINTS_HELPER);
            eVar.f24436E = USE_CONSTRAINTS_HELPER;
            eVar.i(3).j();
            eVar.i(5).j();
        }
    }

    @Override // android.view.ViewGroup
    public d generateDefaultLayoutParams() {
        return new d(-2, -2);
    }

    @Override // android.view.ViewGroup
    public d generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new d(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new w.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new e(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        t(attributeSet, i6);
    }
}
