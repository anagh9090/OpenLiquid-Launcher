package com.luutinhit.launcher6;

import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.IBinder;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.luutinhit.launcher6.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1563d0 {

    /* renamed from: A, reason: collision with root package name */
    public VelocityTracker f17968A;

    /* renamed from: a, reason: collision with root package name */
    public final Launcher f17969a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f17970b;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f17973f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public int f17974h;

    /* renamed from: i, reason: collision with root package name */
    public int f17975i;

    /* renamed from: j, reason: collision with root package name */
    public final int f17976j;

    /* renamed from: k, reason: collision with root package name */
    public C1636p0 f17977k;

    /* renamed from: n, reason: collision with root package name */
    public IBinder f17980n;

    /* renamed from: o, reason: collision with root package name */
    public View f17981o;

    /* renamed from: p, reason: collision with root package name */
    public View f17982p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC1595l0 f17983q;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1640q0 f17986t;

    /* renamed from: u, reason: collision with root package name */
    public InputMethodManager f17987u;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f17971c = new Rect();

    /* renamed from: d, reason: collision with root package name */
    public final int[] f17972d = new int[2];

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f17978l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f17979m = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public int f17984r = 0;

    /* renamed from: s, reason: collision with root package name */
    public final G0.n f17985s = new G0.n(this);

    /* renamed from: v, reason: collision with root package name */
    public final int[] f17988v = new int[2];

    /* renamed from: w, reason: collision with root package name */
    public long f17989w = -1;

    /* renamed from: x, reason: collision with root package name */
    public int f17990x = 0;

    /* renamed from: y, reason: collision with root package name */
    public final int[] f17991y = new int[2];

    /* renamed from: z, reason: collision with root package name */
    public final Rect f17992z = new Rect();

    public C1563d0(Launcher launcher) {
        Resources resources = launcher.getResources();
        this.f17969a = launcher;
        this.f17970b = new Handler();
        this.f17976j = resources.getDimensionPixelSize(R.dimen.scroll_zone);
        this.f17968A = VelocityTracker.obtain();
        float f6 = resources.getDisplayMetrics().density;
        resources.getInteger(R.integer.config_flingToDeleteMinVelocity);
        this.e = f3.z(resources);
    }

    public static Bitmap i(DragLayer dragLayer) {
        dragLayer.clearFocus();
        dragLayer.setPressed(false);
        boolean willNotCacheDrawing = dragLayer.willNotCacheDrawing();
        dragLayer.setWillNotCacheDrawing(false);
        int drawingCacheBackgroundColor = dragLayer.getDrawingCacheBackgroundColor();
        dragLayer.setDrawingCacheBackgroundColor(0);
        float alpha = dragLayer.getAlpha();
        dragLayer.setAlpha(1.0f);
        if (drawingCacheBackgroundColor != 0) {
            dragLayer.destroyDrawingCache();
        }
        dragLayer.buildDrawingCache();
        Bitmap drawingCache = dragLayer.getDrawingCache();
        if (drawingCache == null) {
            dragLayer.toString();
            new RuntimeException();
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(drawingCache);
        dragLayer.destroyDrawingCache();
        dragLayer.setAlpha(alpha);
        dragLayer.setWillNotCacheDrawing(willNotCacheDrawing);
        dragLayer.setDrawingCacheBackgroundColor(drawingCacheBackgroundColor);
        return createBitmap;
    }

    public final void a() {
        if (this.f17973f) {
            InterfaceC1640q0 interfaceC1640q0 = this.f17986t;
            if (interfaceC1640q0 != null) {
                interfaceC1640q0.B(this.f17977k);
            }
            C1636p0 c1636p0 = this.f17977k;
            c1636p0.f19063l = false;
            c1636p0.f19062k = true;
            c1636p0.e = true;
            c1636p0.f19059h.F(null, c1636p0, false);
        }
        f();
    }

    public final void b(int i6, int i7) {
        int i8;
        Launcher launcher = this.f17969a;
        if (this.f17990x < ViewConfiguration.get(launcher).getScaledWindowTouchSlop()) {
            i8 = 900;
        } else {
            i8 = 500;
        }
        DragLayer dragLayer = launcher.getDragLayer();
        boolean z5 = this.e;
        int i9 = !z5 ? 1 : 0;
        Handler handler = this.f17970b;
        G0.n nVar = this.f17985s;
        int i10 = this.f17976j;
        if (i6 < i10) {
            if (this.f17984r == 0) {
                this.f17984r = 1;
                if (((Workspace) this.f17983q).k1(i6, i7, z5 ? 1 : 0)) {
                    dragLayer.onEnterScrollArea(z5 ? 1 : 0);
                    nVar.f1276l = z5 ? 1 : 0;
                    handler.postDelayed(nVar, i8);
                    return;
                }
                return;
            }
            return;
        }
        if (i6 > this.f17981o.getWidth() - i10) {
            if (this.f17984r == 0) {
                this.f17984r = 1;
                if (((Workspace) this.f17983q).k1(i6, i7, i9)) {
                    dragLayer.onEnterScrollArea(i9);
                    nVar.f1276l = i9;
                    handler.postDelayed(nVar, i8);
                    return;
                }
                return;
            }
            return;
        }
        d();
    }

    public final void c(InterfaceC1640q0 interfaceC1640q0) {
        if (interfaceC1640q0 != null) {
            InterfaceC1640q0 interfaceC1640q02 = this.f17986t;
            if (interfaceC1640q02 != interfaceC1640q0) {
                if (interfaceC1640q02 != null) {
                    interfaceC1640q02.B(this.f17977k);
                }
                interfaceC1640q0.b(this.f17977k);
            }
            interfaceC1640q0.z(this.f17977k);
        } else {
            InterfaceC1640q0 interfaceC1640q03 = this.f17986t;
            if (interfaceC1640q03 != null) {
                interfaceC1640q03.B(this.f17977k);
            }
        }
        this.f17986t = interfaceC1640q0;
    }

    public final void d() {
        Handler handler = this.f17970b;
        G0.n nVar = this.f17985s;
        handler.removeCallbacks(nVar);
        if (this.f17984r == 1) {
            this.f17984r = 0;
            nVar.f1276l = 1;
            Workspace workspace = (Workspace) this.f17983q;
            if (workspace.f17500r1) {
                workspace.invalidate();
                CellLayout currentDropLayout = workspace.getCurrentDropLayout();
                workspace.setCurrentDropLayout(currentDropLayout);
                workspace.setCurrentDragOverlappingLayout(currentDropLayout);
                workspace.f17500r1 = false;
            }
            this.f17969a.getDragLayer().onExitScrollArea();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(float f6, float f7) {
        int[] iArr = this.f17972d;
        InterfaceC1640q0 g = g((int) f6, (int) f7, iArr);
        C1636p0 c1636p0 = this.f17977k;
        boolean z5 = false;
        c1636p0.f19054a = iArr[0];
        c1636p0.f19055b = iArr[1];
        if (g != 0) {
            c1636p0.e = true;
            g.B(c1636p0);
            if (g.u(this.f17977k)) {
                g.s(this.f17977k);
                z5 = true;
            }
        }
        C1636p0 c1636p02 = this.f17977k;
        c1636p02.f19059h.F((View) g, c1636p02, z5);
    }

    public final void f() {
        boolean z5;
        if (this.f17973f) {
            int i6 = 0;
            this.f17973f = false;
            this.g = false;
            d();
            C1636p0 c1636p0 = this.f17977k;
            C1632o0 c1632o0 = c1636p0.f19058f;
            if (c1632o0 != null) {
                z5 = c1636p0.f19063l;
                if (!z5) {
                    c1632o0.b();
                    if (c1632o0.getParent() != null) {
                        c1632o0.f19038q.removeView(c1632o0);
                    }
                }
                this.f17977k.f19058f = null;
            } else {
                z5 = false;
            }
            if (!z5) {
                ArrayList arrayList = new ArrayList(this.f17979m);
                int size = arrayList.size();
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((InterfaceC1559c0) obj).C();
                }
            }
        }
        VelocityTracker velocityTracker = this.f17968A;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f17968A = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC1640q0 g(int i6, int i7, int[] iArr) {
        ArrayList arrayList = this.f17978l;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            InterfaceC1640q0 interfaceC1640q0 = (InterfaceC1640q0) arrayList.get(size);
            if (interfaceC1640q0.e()) {
                Rect rect = this.f17971c;
                interfaceC1640q0.f(rect);
                C1636p0 c1636p0 = this.f17977k;
                c1636p0.f19054a = i6;
                c1636p0.f19055b = i7;
                if (rect.contains(i6, i7)) {
                    iArr[0] = i6;
                    iArr[1] = i7;
                    this.f17969a.getDragLayer().mapCoordInSelfToDescendent((View) interfaceC1640q0, iArr);
                    return interfaceC1640q0;
                }
            }
        }
        return null;
    }

    public final int[] h(float f6, float f7) {
        this.f17969a.getDragLayer().getLocalVisibleRect(this.f17992z);
        int max = (int) Math.max(r1.left, Math.min(f6, r1.right - 1));
        int[] iArr = this.f17991y;
        iArr[0] = max;
        iArr[1] = (int) Math.max(r1.top, Math.min(f7, r1.bottom - 1));
        return iArr;
    }

    public final void j(int i6, int i7) {
        C1632o0 c1632o0 = this.f17977k.f19058f;
        c1632o0.setTranslationX((i6 - c1632o0.f19034m) + ((int) c1632o0.f19041t));
        c1632o0.setTranslationY((i7 - c1632o0.f19035n) + ((int) c1632o0.f19042u));
        int[] iArr = this.f17972d;
        InterfaceC1640q0 g = g(i6, i7, iArr);
        C1636p0 c1636p0 = this.f17977k;
        c1636p0.f19054a = iArr[0];
        c1636p0.f19055b = iArr[1];
        c(g);
        double d6 = this.f17990x;
        int[] iArr2 = this.f17988v;
        this.f17990x = (int) (Math.hypot(iArr2[0] - i6, iArr2[1] - i7) + d6);
        iArr2[0] = i6;
        iArr2[1] = i7;
        b(i6, i7);
    }

    public final void k(HashSet hashSet, HashSet hashSet2) {
        ComponentName component;
        C1636p0 c1636p0 = this.f17977k;
        if (c1636p0 != null) {
            Object obj = c1636p0.g;
            if (obj instanceof W2) {
                W2 w22 = (W2) obj;
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ComponentName componentName = (ComponentName) it.next();
                    Intent intent = w22.f17428B;
                    if (intent != null && (component = intent.getComponent()) != null && (component.equals(componentName) || hashSet.contains(component.getPackageName()))) {
                        a();
                        return;
                    }
                }
            }
        }
    }

    public final C1632o0 l(Bitmap bitmap, int i6, int i7, InterfaceC1624m0 interfaceC1624m0, Object obj, int i8, Point point, Rect rect, float f6, boolean z5) {
        int i9;
        int i10;
        boolean z6;
        I2.D d6;
        InputMethodManager inputMethodManager = this.f17987u;
        Launcher launcher = this.f17969a;
        if (inputMethodManager == null) {
            this.f17987u = (InputMethodManager) launcher.getSystemService("input_method");
        }
        this.f17987u.hideSoftInputFromWindow(this.f17980n, 0);
        ArrayList arrayList = this.f17979m;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            ((InterfaceC1559c0) obj2).E(interfaceC1624m0, obj);
        }
        int i12 = this.f17974h - i6;
        int i13 = this.f17975i - i7;
        if (rect == null) {
            i9 = 0;
        } else {
            i9 = rect.left;
        }
        if (rect == null) {
            i10 = 0;
        } else {
            i10 = rect.top;
        }
        this.f17973f = true;
        this.g = z5;
        C1636p0 c1636p0 = new C1636p0();
        this.f17977k = c1636p0;
        C1632o0 c1632o0 = new C1632o0(this.f17969a, bitmap, i12, i13, bitmap.getWidth(), bitmap.getHeight(), f6);
        c1636p0.f19058f = c1632o0;
        C1636p0 c1636p02 = this.f17977k;
        c1636p02.e = false;
        if (this.g) {
            c1636p02.f19056c = bitmap.getWidth() / 2;
            this.f17977k.f19057d = bitmap.getHeight() / 2;
            z6 = true;
            this.f17977k.f19060i = true;
        } else {
            z6 = true;
            c1636p02.f19056c = this.f17974h - (i6 + i9);
            c1636p02.f19057d = this.f17975i - (i7 + i10);
            if (((AccessibilityManager) c1632o0.getContext().getSystemService("accessibility")).isEnabled()) {
                d6 = new I2.D(1, c1632o0);
            } else {
                d6 = null;
            }
            c1636p02.f19064m = d6;
        }
        C1636p0 c1636p03 = this.f17977k;
        c1636p03.f19059h = interfaceC1624m0;
        c1636p03.g = obj;
        if (point != null) {
            c1632o0.setDragVisualizeOffset(new Point(point));
        }
        if (rect != null) {
            c1632o0.setDragRegion(new Rect(rect));
        }
        launcher.getDragLayer().performHapticFeedback(0);
        int i14 = this.f17974h;
        int i15 = this.f17975i;
        c1632o0.f19038q.addView(c1632o0);
        DragLayer.LayoutParams layoutParams = new DragLayer.LayoutParams(0, 0);
        Bitmap bitmap2 = c1632o0.f19032k;
        ((FrameLayout.LayoutParams) layoutParams).width = bitmap2.getWidth();
        ((FrameLayout.LayoutParams) layoutParams).height = bitmap2.getHeight();
        layoutParams.f16730d = z6;
        c1632o0.setLayoutParams(layoutParams);
        c1632o0.setTranslationX(i14 - c1632o0.f19034m);
        c1632o0.setTranslationY(i15 - c1632o0.f19035n);
        c1632o0.post(new RunnableC1562d(4, c1632o0));
        j(this.f17974h, this.f17975i);
        return c1632o0;
    }

    public final void m(View view, Bitmap bitmap, WidgetsContainerView widgetsContainerView, Q2 q22, Rect rect, float f6) {
        DragLayer dragLayer = this.f17969a.getDragLayer();
        int[] iArr = this.f17972d;
        dragLayer.getLocationInDragLayer(view, iArr);
        l(bitmap, iArr[0] + rect.left + ((int) (((bitmap.getWidth() * f6) - bitmap.getWidth()) / 2.0f)), iArr[1] + rect.top + ((int) (((bitmap.getHeight() * f6) - bitmap.getHeight()) / 2.0f)), widgetsContainerView, q22, 1, null, null, f6, false);
    }
}
