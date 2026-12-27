package com.luutinhit.launcher6.allapps;

import T2.ViewOnFocusChangeListenerC0118a;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.bumptech.glide.manager.d;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.AbstractC1623m;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.C1636p0;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.DeleteDropTarget;
import com.luutinhit.launcher6.ExtendedEditText;
import com.luutinhit.launcher6.Folder;
import com.luutinhit.launcher6.InterfaceC1624m0;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.f3;
import h3.AbstractC1792g;
import h3.C1789d;
import h3.C1791f;
import h3.l;
import h3.m;
import h3.n;
import h3.o;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import r0.C2064T;
import w3.C2191m;

/* loaded from: classes.dex */
public class AllAppsContainerView extends AbstractC1623m implements InterfaceC1624m0, View.OnTouchListener, View.OnLongClickListener {

    /* renamed from: A, reason: collision with root package name */
    public o f17587A;

    /* renamed from: B, reason: collision with root package name */
    public final int f17588B;

    /* renamed from: C, reason: collision with root package name */
    public int f17589C;

    /* renamed from: D, reason: collision with root package name */
    public int f17590D;

    /* renamed from: E, reason: collision with root package name */
    public final int f17591E;

    /* renamed from: F, reason: collision with root package name */
    public final Point f17592F;

    /* renamed from: G, reason: collision with root package name */
    public final Point f17593G;

    /* renamed from: r, reason: collision with root package name */
    public final Launcher f17594r;

    /* renamed from: s, reason: collision with root package name */
    public final l f17595s;

    /* renamed from: t, reason: collision with root package name */
    public final C1791f f17596t;

    /* renamed from: u, reason: collision with root package name */
    public final AllAppsGridAdapter$AppsGridLayoutManager f17597u;

    /* renamed from: v, reason: collision with root package name */
    public final C1789d f17598v;

    /* renamed from: w, reason: collision with root package name */
    public final Rect f17599w;

    /* renamed from: x, reason: collision with root package name */
    public AllAppsRecyclerView f17600x;

    /* renamed from: y, reason: collision with root package name */
    public View f17601y;

    /* renamed from: z, reason: collision with root package name */
    public ExtendedEditText f17602z;

    public AllAppsContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17599w = new Rect();
        this.f17592F = new Point(-1, -1);
        this.f17593G = new Point();
        Resources resources = context.getResources();
        Launcher launcher = (Launcher) context;
        this.f17594r = launcher;
        this.f17588B = resources.getDimensionPixelSize(R.dimen.all_apps_grid_view_start_margin);
        l lVar = new l(context);
        this.f17595s = lVar;
        C1791f c1791f = new C1791f(launcher, lVar, this, launcher, this);
        this.f17596t = c1791f;
        lVar.f21677k = c1791f;
        this.f17597u = c1791f.f21648q;
        this.f17598v = c1791f.f21649r;
        this.f17591E = resources.getDimensionPixelSize(R.dimen.all_apps_list_top_bottom_padding);
        Selection.setSelection(new SpannableStringBuilder(), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(View view, C1636p0 c1636p0, boolean z5) {
        boolean z6;
        Launcher launcher = this.f17594r;
        if (!z5 || (view != launcher.getWorkspace() && !(view instanceof DeleteDropTarget) && !(view instanceof Folder))) {
            launcher.exitSpringLoadedDragModeDelayed(true, Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT, null);
        }
        launcher.unlockScreenOrientation(false);
        if (!z5) {
            if (view instanceof Workspace) {
                CellLayout cellLayout = (CellLayout) ((Workspace) view).getChildAt(launcher.getCurrentWorkspaceScreen());
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) c1636p0.g;
                if (cellLayout != null) {
                    z6 = !cellLayout.p(abstractC1584i1.f18363q, abstractC1584i1.f18364r, null);
                    if (z6) {
                        launcher.showOutOfSpaceMessage(false);
                    }
                    c1636p0.f19063l = false;
                }
            }
            z6 = false;
            if (z6) {
            }
            c1636p0.f19063l = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (r3 != 3) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(MotionEvent motionEvent) {
        C1555b0 deviceProfile = this.f17594r.getDeviceProfile();
        int x2 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        Point point = this.f17592F;
        if (action != 0) {
            if (action == 1) {
                if (point.x > -1) {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
                    if (((float) Math.hypot(motionEvent.getX() - point.x, motionEvent.getY() - point.y)) < viewConfiguration.getScaledTouchSlop()) {
                        ((Launcher) getContext()).showWorkspace(true);
                        return true;
                    }
                }
            }
            point.set(-1, -1);
        } else {
            Rect rect = this.f17599w;
            if (!rect.isEmpty()) {
                new Rect(rect).inset((-deviceProfile.f17797a0) / 2, 0);
                if (motionEvent.getX() < r7.left || motionEvent.getX() > r7.right) {
                    point.set(x2, y5);
                    return true;
                }
            } else if (motionEvent.getX() < getPaddingLeft() || motionEvent.getX() > getWidth() - getPaddingRight()) {
                point.set(x2, y5);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        throw null;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public float getIntrinsicIconScaleFactor() {
        C1555b0 deviceProfile = this.f17594r.getDeviceProfile();
        return deviceProfile.f17797a0 / deviceProfile.f17776G;
    }

    @Override // com.luutinhit.launcher6.AbstractC1623m, android.view.View
    public final void onFinishInflate() {
        o mVar;
        super.onFinishInflate();
        getContentView().setOnFocusChangeListener(new ViewOnFocusChangeListenerC0118a(2, this));
        this.f17601y = findViewById(R.id.search_container);
        this.f17602z = (ExtendedEditText) findViewById(R.id.search_box_input);
        if (f3.f18258k) {
            mVar = new n(this.f17601y);
        } else {
            mVar = new m(this.f17601y);
        }
        this.f17587A = mVar;
        AllAppsRecyclerView allAppsRecyclerView = (AllAppsRecyclerView) findViewById(R.id.apps_list_view);
        this.f17600x = allAppsRecyclerView;
        allAppsRecyclerView.setApps(this.f17595s);
        this.f17600x.setLayoutManager(this.f17597u);
        this.f17600x.setAdapter(this.f17596t);
        this.f17600x.setHasFixedSize(true);
        this.f17600x.m(this.f17587A);
        this.f17600x.setElevationController(this.f17587A);
        C1789d c1789d = this.f17598v;
        if (c1789d != null) {
            this.f17600x.l(c1789d);
        }
        LayoutInflater from = LayoutInflater.from(getContext());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getResources().getDisplayMetrics().widthPixels, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getResources().getDisplayMetrics().heightPixels, Integer.MIN_VALUE);
        BubbleTextView bubbleTextView = (BubbleTextView) from.inflate(R.layout.all_apps_icon, (ViewGroup) this, false);
        bubbleTextView.getClass();
        bubbleTextView.r0(bubbleTextView.f16572P0.resizeIconDrawable(new ColorDrawable()), bubbleTextView.f16578W0);
        bubbleTextView.setText("");
        bubbleTextView.measure(makeMeasureSpec, makeMeasureSpec2);
        BubbleTextView bubbleTextView2 = (BubbleTextView) from.inflate(R.layout.all_apps_prediction_bar_icon, (ViewGroup) this, false);
        bubbleTextView2.getClass();
        bubbleTextView2.r0(bubbleTextView2.f16572P0.resizeIconDrawable(new ColorDrawable()), bubbleTextView2.f16578W0);
        bubbleTextView2.setText("");
        bubbleTextView2.measure(makeMeasureSpec, makeMeasureSpec2);
        AllAppsRecyclerView allAppsRecyclerView2 = this.f17600x;
        int measuredHeight = bubbleTextView2.getMeasuredHeight();
        int measuredHeight2 = bubbleTextView.getMeasuredHeight();
        allAppsRecyclerView2.f17608f1 = measuredHeight;
        allAppsRecyclerView2.f17609g1 = measuredHeight2;
        a();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent);
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (!view.isInTouchMode()) {
            return false;
        }
        Launcher launcher = this.f17594r;
        if (launcher.isAppsViewVisible()) {
            launcher.getWorkspace().getClass();
            if (!launcher.isDraggingEnabled()) {
                return false;
            }
            launcher.getWorkspace().A0(view, this.f17593G, this, false);
            launcher.enterSpringLoadedDragMode();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v12, types: [E1.h, java.lang.Object] */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int size;
        int i8;
        d dVar;
        Rect rect = this.f18992l;
        int i9 = rect.left;
        int i10 = rect.top;
        int size2 = View.MeasureSpec.getSize(i6) - rect.right;
        int size3 = View.MeasureSpec.getSize(i7) - rect.bottom;
        Rect rect2 = this.f17599w;
        rect2.set(i9, i10, size2, size3);
        if (!rect2.isEmpty()) {
            size = rect2.width();
        } else {
            size = View.MeasureSpec.getSize(i6);
        }
        int maxScrollbarWidth = size - (this.f17600x.getMaxScrollbarWidth() * 2);
        C1555b0 deviceProfile = this.f17594r.getDeviceProfile();
        Resources resources = getResources();
        deviceProfile.getClass();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.all_apps_grid_view_start_margin);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.all_apps_icon_width_gap);
        if (maxScrollbarWidth > 0) {
            i8 = maxScrollbarWidth;
        } else {
            i8 = deviceProfile.f17819n;
        }
        int i11 = (i8 + dimensionPixelSize2) - dimensionPixelSize;
        int i12 = deviceProfile.f17797a0;
        int i13 = i11 / (dimensionPixelSize2 + i12);
        int max = Math.max(deviceProfile.f17796a.f18288n, i13);
        if (this.f17589C != i13 || this.f17590D != max) {
            this.f17589C = i13;
            this.f17590D = max;
            if (this.f17588B != 0 && deviceProfile.f17805f) {
                int ceil = (int) Math.ceil(i13 / 2.0f);
                ?? obj = new Object();
                obj.f1070k = ceil;
                obj.f1071l = Charset.forName("US-ASCII").newEncoder();
                dVar = obj;
            } else {
                dVar = new d(14);
            }
            AllAppsRecyclerView allAppsRecyclerView = this.f17600x;
            allAppsRecyclerView.f17607e1 = this.f17589C;
            C2064T recycledViewPool = allAppsRecyclerView.getRecycledViewPool();
            int ceil2 = (int) Math.ceil(deviceProfile.f17820o / i12);
            recycledViewPool.c(3, 1);
            recycledViewPool.c(4, 1);
            recycledViewPool.c(5, 1);
            recycledViewPool.c(1, allAppsRecyclerView.f17607e1 * ceil2);
            recycledViewPool.c(2, allAppsRecyclerView.f17607e1);
            recycledViewPool.c(0, ceil2);
            int i14 = this.f17589C;
            C1791f c1791f = this.f17596t;
            c1791f.f21642C = i14;
            c1791f.f21648q.q1(i14);
            int i15 = this.f17589C;
            int i16 = this.f17590D;
            l lVar = this.f17595s;
            lVar.f21681o = i15;
            lVar.f21682p = i16;
            lVar.f21680n = dVar;
            lVar.c();
            int i17 = this.f17589C;
            if (i17 > 0) {
                int i18 = ((maxScrollbarWidth / i17) - i12) / 2;
                this.f17602z.setPaddingRelative(i18, 0, i18, 0);
            }
        }
        super.onMeasure(i6, i7);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0 || action == 2) {
            this.f17593G.set((int) motionEvent.getX(), (int) motionEvent.getY());
            return false;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public final boolean r() {
        return true;
    }

    public void setApps(List<C1558c> list) {
        l lVar = this.f17595s;
        HashMap hashMap = lVar.f21671c;
        hashMap.clear();
        for (C1558c c1558c : list) {
            hashMap.put(new C2191m(c1558c.f17842E, c1558c.f18356A), c1558c);
        }
        lVar.b();
    }

    public void setPredictedApps(List<C2191m> list) {
        l lVar = this.f17595s;
        ArrayList arrayList = lVar.f21674h;
        arrayList.clear();
        arrayList.addAll(list);
        lVar.b();
    }

    public void setSearchBarController(AbstractC1792g abstractC1792g) {
        Object obj = null;
        obj.getClass();
        throw new RuntimeException("Expected search bar controller to only be set once");
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public final boolean t() {
        return false;
    }
}
