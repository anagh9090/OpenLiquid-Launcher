package com.luutinhit.launcher6;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class FolderPagedView extends O2 {

    /* renamed from: M0, reason: collision with root package name */
    public static final int[] f16906M0 = new int[2];

    /* renamed from: A0, reason: collision with root package name */
    public final X0 f16907A0;

    /* renamed from: B0, reason: collision with root package name */
    public final HashMap f16908B0;

    /* renamed from: C0, reason: collision with root package name */
    public final int f16909C0;

    /* renamed from: D0, reason: collision with root package name */
    public final int f16910D0;

    /* renamed from: E0, reason: collision with root package name */
    public final int f16911E0;

    /* renamed from: F0, reason: collision with root package name */
    public int f16912F0;

    /* renamed from: G0, reason: collision with root package name */
    public int f16913G0;

    /* renamed from: H0, reason: collision with root package name */
    public int f16914H0;

    /* renamed from: I0, reason: collision with root package name */
    public Folder f16915I0;

    /* renamed from: J0, reason: collision with root package name */
    public FocusIndicatorView f16916J0;

    /* renamed from: K0, reason: collision with root package name */
    public ViewOnKeyListenerC1667x0 f16917K0;

    /* renamed from: L0, reason: collision with root package name */
    public PageIndicatorSpotlight f16918L0;

    /* renamed from: y0, reason: collision with root package name */
    public final boolean f16919y0;

    /* renamed from: z0, reason: collision with root package name */
    public final LayoutInflater f16920z0;

    public FolderPagedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16908B0 = new HashMap();
        T1 b2 = T1.b();
        C1576g1 c1576g1 = b2.e;
        int i6 = c1576g1.f18281f;
        this.f16909C0 = i6;
        int i7 = c1576g1.e;
        this.f16910D0 = i7;
        this.f16911E0 = i6 * i7;
        this.f16920z0 = LayoutInflater.from(context);
        this.f16907A0 = b2.f17366b;
        this.f16919y0 = f3.z(getResources());
        setImportantForAccessibility(1);
    }

    private void setupContentDimensions(int i6) {
        this.f16912F0 = i6;
        this.f16913G0 = this.f16909C0;
        this.f16914H0 = this.f16910D0;
        for (int pageCount = getPageCount() - 1; pageCount >= 0; pageCount--) {
            ((CellLayout) getChildAt(pageCount)).H(this.f16913G0, this.f16914H0);
        }
    }

    public final BubbleTextView A0(W2 w22) {
        BubbleTextView bubbleTextView = (BubbleTextView) this.f16920z0.inflate(R.layout.folder_application, (ViewGroup) null, false);
        Bitmap bitmap = w22.f17433G;
        X0 x02 = this.f16907A0;
        if (bitmap == null) {
            w22.i(x02);
        }
        w22.f17433G.getWidth();
        bubbleTextView.m0(w22, x02, false);
        bubbleTextView.setOnClickListener(this.f16915I0);
        bubbleTextView.setOnLongClickListener(this.f16915I0);
        bubbleTextView.setOnFocusChangeListener(this.f16916J0);
        bubbleTextView.setLongPressTimeout(1369);
        bubbleTextView.setOnKeyListener(this.f16917K0);
        bubbleTextView.setTextColor(this.f16915I0.f16871q.mIconTextColor);
        bubbleTextView.setLayoutParams(new L(w22.f18361o, w22.f18362p, w22.f18363q, w22.f18364r));
        return bubbleTextView;
    }

    public final void B0() {
        CellLayout currentCellLayout;
        if (w3.M.K() && (currentCellLayout = getCurrentCellLayout()) != null && currentCellLayout.getShortcutsAndWidgets() != null) {
            currentCellLayout.getShortcutsAndWidgets().r(0.0f);
        }
    }

    public final void C0(int i6) {
        try {
            CellLayout cellLayout = (CellLayout) getChildAt(i6);
            if (cellLayout != null) {
                V2 shortcutsAndWidgets = cellLayout.getShortcutsAndWidgets();
                for (int childCount = shortcutsAndWidgets.getChildCount() - 1; childCount >= 0; childCount--) {
                    ((BubbleTextView) shortcutsAndWidgets.getChildAt(childCount)).x0();
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.luutinhit.launcher6.O2
    public final View M(int i6) {
        return (CellLayout) getChildAt(i6);
    }

    @Override // com.luutinhit.launcher6.O2
    public final com.bumptech.glide.manager.e N(int i6) {
        return new com.bumptech.glide.manager.e(3);
    }

    @Override // com.luutinhit.launcher6.O2
    public final void W() {
        N2 n2 = this.f17230b0;
        if (n2 != null) {
            n2.onPageSwitch(M(getNextPage()), getNextPage());
        }
        PageIndicatorSpotlight pageIndicatorSpotlight = this.f17235h0;
        if (pageIndicatorSpotlight != null) {
            pageIndicatorSpotlight.setContentDescription(getPageIndicatorDescription());
            if (!this.f17249p0) {
                this.f17235h0.setActiveMarker(getNextPage());
            }
        }
        Folder folder = this.f16915I0;
        if (folder != null) {
            folder.f0();
        }
    }

    @Override // com.luutinhit.launcher6.O2
    public final void Y() {
        int[] iArr = f16906M0;
        P(iArr);
        for (int i6 = iArr[0]; i6 <= iArr[1]; i6++) {
            C0(i6);
        }
    }

    @Override // com.luutinhit.launcher6.O2
    public final void Z() {
        this.f17232d0 = false;
        B0();
    }

    public String getAccessibilityDescription() {
        return String.format(getContext().getString(R.string.folder_opened), Integer.valueOf(this.f16913G0), Integer.valueOf(this.f16914H0));
    }

    public int getAllocatedContentSize() {
        return this.f16912F0;
    }

    @Override // com.luutinhit.launcher6.O2
    public int getChildGap() {
        return getPaddingRight() + getPaddingLeft();
    }

    public CellLayout getCurrentCellLayout() {
        return (CellLayout) getChildAt(getNextPage());
    }

    public int getDesiredHeight() {
        if (getPageCount() <= 0) {
            return 0;
        }
        return getPaddingBottom() + getPaddingTop() + ((CellLayout) getChildAt(0)).getDesiredHeight();
    }

    public int getDesiredWidth() {
        if (getPageCount() <= 0) {
            return 0;
        }
        return getPaddingRight() + getPaddingLeft() + ((CellLayout) getChildAt(0)).getDesiredWidth();
    }

    public View getFirstItem() {
        if (getChildCount() < 1) {
            return null;
        }
        V2 shortcutsAndWidgets = getCurrentCellLayout().getShortcutsAndWidgets();
        if (this.f16913G0 > 0) {
            return shortcutsAndWidgets.e(0, 0);
        }
        return shortcutsAndWidgets.getChildAt(0);
    }

    public int getItemCount() {
        int childCount = getChildCount() - 1;
        if (childCount < 0) {
            return 0;
        }
        return (childCount * this.f16911E0) + ((CellLayout) getChildAt(childCount)).getShortcutsAndWidgets().getChildCount();
    }

    public View getLastItem() {
        if (getChildCount() < 1) {
            return null;
        }
        V2 shortcutsAndWidgets = getCurrentCellLayout().getShortcutsAndWidgets();
        int childCount = shortcutsAndWidgets.getChildCount() - 1;
        int i6 = this.f16913G0;
        if (i6 > 0) {
            return shortcutsAndWidgets.e(childCount % i6, childCount / i6);
        }
        return shortcutsAndWidgets.getChildAt(childCount);
    }

    @Override // com.luutinhit.launcher6.O2
    public final void h0(int i6) {
        if (w3.M.K()) {
            int currentPage = getCurrentPage();
            int childCount = getChildCount();
            for (int max = Math.max(0, currentPage - 1); max <= Math.min(childCount - 1, currentPage + 1); max++) {
                CellLayout cellLayout = (CellLayout) getChildAt(max);
                if (cellLayout != null && cellLayout.getShortcutsAndWidgets() != null) {
                    V2 shortcutsAndWidgets = cellLayout.getShortcutsAndWidgets();
                    int childCount2 = shortcutsAndWidgets.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        View childAt = shortcutsAndWidgets.getChildAt(i7);
                        if (childAt instanceof BubbleTextView) {
                            ((BubbleTextView) childAt).q();
                        }
                    }
                    shortcutsAndWidgets.r(1.0f);
                }
            }
        }
    }

    public void setFolder(Folder folder) {
        this.f16915I0 = folder;
        this.f16916J0 = (FocusIndicatorView) folder.findViewById(R.id.focus_indicator);
        this.f16917K0 = new ViewOnKeyListenerC1667x0(folder);
        PageIndicatorSpotlight pageIndicatorSpotlight = (PageIndicatorSpotlight) folder.findViewById(R.id.folder_page_indicator);
        this.f16918L0 = pageIndicatorSpotlight;
        if (pageIndicatorSpotlight != null) {
            pageIndicatorSpotlight.setHasBackground(false);
            C1555b0 deviceProfile = T1.b().d().getDeviceProfile();
            this.f16918L0.getLayoutParams().height = (int) (deviceProfile.f17774E * 1.6d);
        }
    }

    public void setMarkerScale(float f6) {
        PageIndicatorSpotlight pageIndicatorSpotlight = this.f16918L0;
        if (pageIndicatorSpotlight != null) {
            pageIndicatorSpotlight.setMarkerScale(f6);
        }
    }

    public final void w0(View view, W2 w22, int i6) {
        int i7 = this.f16911E0;
        int i8 = i6 % i7;
        int i9 = i6 / i7;
        w22.f18367u = i6;
        int i10 = this.f16913G0;
        w22.f18361o = i8 % i10;
        w22.f18362p = i8 / i10;
        L l2 = (L) view.getLayoutParams();
        l2.f17099a = w22.f18361o;
        l2.f17100b = w22.f18362p;
        ((CellLayout) getChildAt(i9)).a(view, -1, this.f16915I0.f16871q.getViewIdForItem(w22), l2, true);
    }

    public final int x0() {
        int itemCount = getItemCount();
        ArrayList arrayList = new ArrayList(this.f16915I0.getItemsInReadingOrder());
        arrayList.add(itemCount, null);
        y0(arrayList.size(), arrayList, false);
        setCurrentPage(itemCount / this.f16911E0);
        return itemCount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [com.luutinhit.launcher6.CellLayout] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.luutinhit.launcher6.O2, com.luutinhit.launcher6.FolderPagedView, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.luutinhit.launcher6.M2, android.view.ViewGroup$LayoutParams] */
    public final void y0(int i6, ArrayList arrayList, boolean z5) {
        boolean z6;
        ?? r13;
        int i7;
        ArrayList arrayList2 = new ArrayList();
        int i8 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            CellLayout cellLayout = (CellLayout) getChildAt(i9);
            cellLayout.removeAllViews();
            arrayList2.add(cellLayout);
        }
        setupContentDimensions(i6);
        Iterator it = arrayList2.iterator();
        AttributeSet attributeSet = null;
        CellLayout cellLayout2 = null;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < i6) {
            if (arrayList.size() > i10) {
                r13 = (View) arrayList.get(i10);
            } else {
                r13 = attributeSet;
            }
            if (cellLayout2 == null || i11 >= this.f16911E0) {
                if (it.hasNext()) {
                    cellLayout2 = (CellLayout) it.next();
                } else {
                    C1555b0 deviceProfile = ((Launcher) getContext()).getDeviceProfile();
                    CellLayout cellLayout3 = new CellLayout(getContext(), attributeSet);
                    int i13 = deviceProfile.f17783N;
                    int i14 = deviceProfile.f17784O;
                    cellLayout3.f16653l = i13;
                    cellLayout3.f16655n = i13;
                    cellLayout3.f16654m = i14;
                    cellLayout3.f16656o = i14;
                    cellLayout3.f16637M.o(i13, i14, cellLayout3.f16657p, cellLayout3.f16658q);
                    cellLayout3.getShortcutsAndWidgets().setMotionEventSplittingEnabled(false);
                    cellLayout3.setImportantForAccessibility(2);
                    cellLayout3.setInvertIfRtl(true);
                    cellLayout3.H(this.f16913G0, this.f16914H0);
                    ?? layoutParams = new ViewGroup.LayoutParams(-2, -2);
                    layoutParams.f17183a = false;
                    addView(cellLayout3, -1, layoutParams);
                    cellLayout2 = cellLayout3;
                }
                i11 = 0;
            }
            ?? r12 = cellLayout2;
            if (r13 != 0) {
                L l2 = (L) r13.getLayoutParams();
                int i15 = this.f16913G0;
                int i16 = i11 % i15;
                int i17 = i11 / i15;
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) r13.getTag();
                if (abstractC1584i1.f18361o != i16 || abstractC1584i1.f18362p != i17 || abstractC1584i1.f18367u != i12) {
                    abstractC1584i1.f18361o = i16;
                    abstractC1584i1.f18362p = i17;
                    abstractC1584i1.f18367u = i12;
                    if (z5) {
                        i7 = i10;
                        LauncherModel.d(getContext(), abstractC1584i1, this.f16915I0.f16873s.f18357k, 0L, abstractC1584i1.f18361o, abstractC1584i1.f18362p);
                        l2.f17099a = abstractC1584i1.f18361o;
                        l2.f17100b = abstractC1584i1.f18362p;
                        r12.a(r13, -1, this.f16915I0.f16871q.getViewIdForItem(abstractC1584i1), l2, true);
                        if (i12 < 9 && (r13 instanceof BubbleTextView)) {
                            ((BubbleTextView) r13).x0();
                        }
                    }
                }
                i7 = i10;
                l2.f17099a = abstractC1584i1.f18361o;
                l2.f17100b = abstractC1584i1.f18362p;
                r12.a(r13, -1, this.f16915I0.f16871q.getViewIdForItem(abstractC1584i1), l2, true);
                if (i12 < 9) {
                    ((BubbleTextView) r13).x0();
                }
            } else {
                i7 = i10;
            }
            i12++;
            i11++;
            i10 = i7 + 1;
            cellLayout2 = r12;
            attributeSet = null;
        }
        boolean z7 = false;
        while (it.hasNext()) {
            removeView((View) it.next());
            z7 = true;
        }
        if (z7) {
            setCurrentPage(0);
        }
        if (getPageCount() > 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        setEnableOverscroll(z6);
        PageIndicatorSpotlight pageIndicatorSpotlight = this.f16918L0;
        if (getPageCount() <= 1) {
            i8 = 8;
        }
        pageIndicatorSpotlight.setVisibility(i8);
    }

    public final void z0() {
        HashMap hashMap = this.f16908B0;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : new HashMap(hashMap).entrySet()) {
                ((View) entry.getKey()).animate().cancel();
                ((Runnable) entry.getValue()).run();
            }
        }
    }
}
