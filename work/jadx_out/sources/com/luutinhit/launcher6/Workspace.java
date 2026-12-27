package com.luutinhit.launcher6;

import B1.C0031n;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.app.WallpaperManager;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.google.android.gms.ads.internal.util.RunnableC0242k;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsAppStyle;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsList;
import com.luutinhit.launcher6.util.WallpaperOffsetInterpolator;
import g3.C1771d;
import g3.C1772e;
import g3.C1773f;
import g3.InterfaceC1770c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import m3.C1957e;
import o3.ViewOnClickListenerC1988d;

/* loaded from: classes.dex */
public class Workspace extends O2 implements InterfaceC1640q0, InterfaceC1624m0, InterfaceC1595l0, View.OnTouchListener, InterfaceC1559c0, ViewGroup.OnHierarchyChangeListener, InterfaceC1564d1, b3, InterfaceC1770c, X2 {

    /* renamed from: X1, reason: collision with root package name */
    public static Rect f17439X1;

    /* renamed from: Y1, reason: collision with root package name */
    public static Rect f17440Y1;

    /* renamed from: A0, reason: collision with root package name */
    public IBinder f17441A0;

    /* renamed from: A1, reason: collision with root package name */
    public FolderIcon f17442A1;

    /* renamed from: B0, reason: collision with root package name */
    public final int f17443B0;

    /* renamed from: B1, reason: collision with root package name */
    public boolean f17444B1;

    /* renamed from: C0, reason: collision with root package name */
    public int f17445C0;

    /* renamed from: C1, reason: collision with root package name */
    public boolean f17446C1;

    /* renamed from: D0, reason: collision with root package name */
    public V2 f17447D0;

    /* renamed from: D1, reason: collision with root package name */
    public final float f17448D1;

    /* renamed from: E0, reason: collision with root package name */
    public int f17449E0;

    /* renamed from: E1, reason: collision with root package name */
    public final Canvas f17450E1;

    /* renamed from: F0, reason: collision with root package name */
    public int f17451F0;

    /* renamed from: F1, reason: collision with root package name */
    public float f17452F1;

    /* renamed from: G0, reason: collision with root package name */
    public int f17453G0;

    /* renamed from: G1, reason: collision with root package name */
    public float f17454G1;

    /* renamed from: H0, reason: collision with root package name */
    public final w3.Q f17455H0;

    /* renamed from: H1, reason: collision with root package name */
    public int f17456H1;

    /* renamed from: I0, reason: collision with root package name */
    public final ArrayList f17457I0;

    /* renamed from: I1, reason: collision with root package name */
    public int f17458I1;

    /* renamed from: J0, reason: collision with root package name */
    public D1 f17459J0;

    /* renamed from: J1, reason: collision with root package name */
    public int f17460J1;

    /* renamed from: K0, reason: collision with root package name */
    public boolean f17461K0;

    /* renamed from: K1, reason: collision with root package name */
    public SparseArray f17462K1;

    /* renamed from: L0, reason: collision with root package name */
    public boolean f17463L0;
    public final ArrayList L1;

    /* renamed from: M0, reason: collision with root package name */
    public J f17464M0;

    /* renamed from: M1, reason: collision with root package name */
    public E0 f17465M1;

    /* renamed from: N0, reason: collision with root package name */
    public final C1555b0 f17466N0;

    /* renamed from: N1, reason: collision with root package name */
    public boolean f17467N1;

    /* renamed from: O0, reason: collision with root package name */
    public int[] f17468O0;
    public boolean O1;

    /* renamed from: P0, reason: collision with root package name */
    public int f17469P0;

    /* renamed from: P1, reason: collision with root package name */
    public float f17470P1;

    /* renamed from: Q0, reason: collision with root package name */
    public int f17471Q0;

    /* renamed from: Q1, reason: collision with root package name */
    public final v3 f17472Q1;

    /* renamed from: R0, reason: collision with root package name */
    public N1 f17473R0;
    public C1772e R1;

    /* renamed from: S0, reason: collision with root package name */
    public N1 f17474S0;

    /* renamed from: S1, reason: collision with root package name */
    public final n3 f17475S1;

    /* renamed from: T0, reason: collision with root package name */
    public boolean f17476T0;

    /* renamed from: T1, reason: collision with root package name */
    public final DecelerateInterpolator f17477T1;
    public boolean U0;

    /* renamed from: U1, reason: collision with root package name */
    public boolean f17478U1;

    /* renamed from: V0, reason: collision with root package name */
    public float f17479V0;

    /* renamed from: V1, reason: collision with root package name */
    public long f17480V1;

    /* renamed from: W0, reason: collision with root package name */
    public String f17481W0;

    /* renamed from: W1, reason: collision with root package name */
    public int f17482W1;

    /* renamed from: X0, reason: collision with root package name */
    public String f17483X0;

    /* renamed from: Y0, reason: collision with root package name */
    public CellLayout f17484Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public CellLayout f17485Z0;

    /* renamed from: a1, reason: collision with root package name */
    public CellLayout f17486a1;

    /* renamed from: b1, reason: collision with root package name */
    public final Launcher f17487b1;

    /* renamed from: c1, reason: collision with root package name */
    public final X0 f17488c1;

    /* renamed from: d1, reason: collision with root package name */
    public C1563d0 f17489d1;

    /* renamed from: e1, reason: collision with root package name */
    public final int[] f17490e1;

    /* renamed from: f1, reason: collision with root package name */
    public final int[] f17491f1;

    /* renamed from: g1, reason: collision with root package name */
    public float[] f17492g1;
    public final float[] h1;

    /* renamed from: i1, reason: collision with root package name */
    public final Matrix f17493i1;
    public final Matrix j1;

    /* renamed from: k1, reason: collision with root package name */
    public g2.e f17494k1;

    /* renamed from: l1, reason: collision with root package name */
    public final float f17495l1;
    public final float m1;

    /* renamed from: n1, reason: collision with root package name */
    public t3 f17496n1;

    /* renamed from: o1, reason: collision with root package name */
    public boolean f17497o1;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f17498p1;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f17499q1;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f17500r1;

    /* renamed from: s1, reason: collision with root package name */
    public final int[] f17501s1;

    /* renamed from: t1, reason: collision with root package name */
    public final int[] f17502t1;

    /* renamed from: u1, reason: collision with root package name */
    public final boolean f17503u1;

    /* renamed from: v1, reason: collision with root package name */
    public final WallpaperOffsetInterpolator f17504v1;
    public F1.c w1;

    /* renamed from: x1, reason: collision with root package name */
    public final RunnableC1550a f17505x1;

    /* renamed from: y0, reason: collision with root package name */
    public final LayoutTransition f17506y0;

    /* renamed from: y1, reason: collision with root package name */
    public final RunnableC1550a f17507y1;

    /* renamed from: z0, reason: collision with root package name */
    public final WallpaperManager f17508z0;

    /* renamed from: z1, reason: collision with root package name */
    public M0 f17509z1;

    static {
        new Rect();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [w3.Q, android.util.LongSparseArray] */
    public Workspace(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17449E0 = -1;
        this.f17451F0 = -1;
        this.f17453G0 = -1;
        this.f17455H0 = new LongSparseArray();
        this.f17457I0 = new ArrayList();
        this.f17461K0 = false;
        this.f17463L0 = true;
        this.f17468O0 = new int[2];
        this.f17469P0 = -1;
        this.f17471Q0 = -1;
        this.f17479V0 = -1.0f;
        this.f17481W0 = "Widgets page";
        this.f17483X0 = "Apps Library page";
        this.f17484Y0 = null;
        this.f17485Z0 = null;
        this.f17486a1 = null;
        this.f17490e1 = new int[2];
        this.f17491f1 = new int[2];
        this.f17492g1 = new float[2];
        this.h1 = new float[2];
        this.f17493i1 = new Matrix();
        this.j1 = new Matrix();
        this.f17496n1 = t3.f19136l;
        this.f17497o1 = false;
        this.f17498p1 = true;
        this.f17499q1 = false;
        this.f17500r1 = false;
        this.f17501s1 = new int[2];
        this.f17502t1 = new int[2];
        Point point = new Point();
        this.f17505x1 = new RunnableC1550a();
        this.f17507y1 = new RunnableC1550a();
        this.f17509z1 = null;
        this.f17442A1 = null;
        this.f17444B1 = false;
        this.f17446C1 = false;
        this.f17450E1 = new Canvas();
        this.f17456H1 = 0;
        this.f17458I1 = -1;
        this.f17460J1 = -1;
        this.L1 = new ArrayList();
        this.f17475S1 = new n3(this, 0);
        this.f17477T1 = new DecelerateInterpolator(3.0f);
        this.f17480V1 = 0L;
        this.f17482W1 = 0;
        Launcher launcher = (Launcher) context;
        this.f17487b1 = launcher;
        this.f17472Q1 = new v3(launcher, this);
        Resources resources = getResources();
        C1555b0 deviceProfile = launcher.getDeviceProfile();
        this.f17466N0 = deviceProfile;
        this.f17503u1 = deviceProfile.e;
        this.f17508z0 = WallpaperManager.getInstance(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20302I, 0, 0);
        this.f17495l1 = resources.getInteger(R.integer.config_workspaceSpringLoadShrinkPercentage) / 100.0f;
        float integer = resources.getInteger(R.integer.config_workspaceOverviewShrinkPercentage) / 100.0f;
        this.m1 = integer;
        int i6 = obtainStyledAttributes.getInt(2, 1);
        this.f17445C0 = i6;
        this.f17443B0 = i6;
        obtainStyledAttributes.recycle();
        setOnHierarchyChangeListener(this);
        setHapticFeedbackEnabled(false);
        this.f17254s = this.f17445C0;
        this.f17488c1 = T1.b().f17366b;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        setChildrenDrawnWithCacheEnabled(true);
        setMinScale(integer);
        LayoutTransition layoutTransition = new LayoutTransition();
        this.f17506y0 = layoutTransition;
        layoutTransition.enableTransitionType(3);
        this.f17506y0.enableTransitionType(1);
        this.f17506y0.disableTransitionType(2);
        this.f17506y0.disableTransitionType(0);
        setLayoutTransition(this.f17506y0);
        this.f17504v1 = new WallpaperOffsetInterpolator(this);
        launcher.getWindowManager().getDefaultDisplay().getSize(point);
        this.f17448D1 = deviceProfile.f17776G * 0.55f;
        f3.f18262o.execute(new RunnableC1668x1(9, this));
        setMotionEventSplittingEnabled(true);
    }

    public static void E0(View view, boolean z5, ArrayList arrayList) {
        if (view != null) {
            int visibility = view.getVisibility();
            if (z5) {
                if (visibility == 8) {
                    return;
                }
            } else if (visibility != 0) {
                return;
            }
            if (view instanceof LiquidGlassView) {
                LiquidGlassView liquidGlassView = (LiquidGlassView) view;
                if (liquidGlassView.B() && liquidGlassView.getGlassWidthPx() > 0 && liquidGlassView.getGlassHeightPx() > 0) {
                    arrayList.add(liquidGlassView);
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    E0(viewGroup.getChildAt(i6), false, arrayList);
                }
            }
        }
    }

    public static void J0(View view, Canvas canvas, int i6) {
        Objects.toString(view);
        Objects.toString(canvas);
        canvas.save();
        float f6 = i6 / 2.0f;
        canvas.translate((-view.getScrollX()) + f6, (-view.getScrollY()) + f6);
        view.draw(canvas);
        canvas.restore();
    }

    public static int[] O0(int i6, int i7, int i8, int i9, CellLayout cellLayout, int[] iArr) {
        Objects.toString(cellLayout);
        return cellLayout.r(i6, i7, i8, i9, i8, i9, false, iArr, null);
    }

    public static Rect P0(Launcher launcher, int i6) {
        Objects.toString(launcher);
        C1576g1 c1576g1 = T1.b().e;
        Display defaultDisplay = launcher.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        Point point2 = new Point();
        defaultDisplay.getCurrentSizeRange(point, point2);
        int i7 = c1576g1.f18280d;
        int i8 = c1576g1.f18279c;
        f3.z(launcher.getResources());
        if (i6 == 0) {
            if (f17439X1 == null) {
                Rect i9 = c1576g1.f18291q.i();
                int i10 = (point2.x - i9.left) - i9.right;
                int i11 = (point.y - i9.top) - i9.bottom;
                Rect rect = new Rect();
                f17439X1 = rect;
                rect.set(i10 / i7, i11 / i8, 0, 0);
            }
            return f17439X1;
        }
        if (i6 == 1) {
            if (f17440Y1 == null) {
                Rect i12 = c1576g1.f18292r.i();
                int i13 = (point.x - i12.left) - i12.right;
                int i14 = (point2.y - i12.top) - i12.bottom;
                Rect rect2 = new Rect();
                f17440Y1 = rect2;
                rect2.set(i13 / i7, i14 / i8, 0, 0);
            }
            return f17440Y1;
        }
        return null;
    }

    public static boolean c1(long j6) {
        if (j6 != -301 && j6 != -302) {
            return false;
        }
        return true;
    }

    public static void i1(View view, float[] fArr, Matrix matrix) {
        Objects.toString(view);
        Objects.toString(matrix);
        fArr[0] = fArr[0] - view.getLeft();
        fArr[1] = fArr[1] - view.getTop();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (r1.f17102d != r1.f17100b) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean y1(View view, Object obj) {
        Objects.toString(obj);
        Objects.toString(view);
        if (view != null) {
            L l2 = (L) view.getLayoutParams();
            if (l2.e) {
                if (l2.f17101c == l2.f17099a) {
                }
                return false;
            }
        }
        if (view instanceof FolderIcon) {
            FolderIcon folderIcon = (FolderIcon) view;
            folderIcon.getClass();
            Objects.toString(obj);
            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
            if (!folderIcon.f16888R0.f16856b0 && folderIcon.s0(abstractC1584i1)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.O2
    public final void A(MotionEvent motionEvent) {
        View childAt;
        float x2 = motionEvent.getX() - this.f17452F1;
        float y5 = motionEvent.getY() - this.f17454G1;
        float abs = Math.abs(x2);
        float abs2 = Math.abs(y5);
        if (Float.compare(abs, 0.0f) != 0) {
            float atan = (float) Math.atan(abs2 / abs);
            float f6 = this.f17224S;
            if ((abs > f6 || abs2 > f6) && (childAt = getChildAt(this.f17254s)) != null) {
                childAt.cancelLongPress();
            }
            V0(getCurrentPage());
            V0(getCurrentPage());
            if (atan > 1.0471976f) {
                return;
            }
            if (atan > 0.5235988f) {
                super.G(motionEvent, (((float) Math.sqrt((atan - 0.5235988f) / 0.5235988f)) * 4.0f) + 1.0f);
            } else {
                super.A(motionEvent);
            }
        }
    }

    public final void A0(View view, Point point, InterfaceC1624m0 interfaceC1624m0, boolean z5) {
        ArrayList arrayList;
        Launcher launcher;
        AtomicInteger atomicInteger;
        boolean z6;
        boolean z7;
        Point point2;
        Rect rect;
        Objects.toString(view);
        Objects.toString(point);
        Objects.toString(interfaceC1624m0);
        view.clearFocus();
        view.setPressed(false);
        Launcher launcher2 = this.f17487b1;
        launcher2.onDragStarted(view);
        AtomicInteger atomicInteger2 = new AtomicInteger(2);
        if (w3.F.f(launcher2) && launcher2.getLiquidGlassBackdropManager() != null) {
            arrayList = new ArrayList(2);
            E0(view, true, arrayList);
        } else {
            arrayList = null;
        }
        Bitmap H02 = H0(view, atomicInteger2);
        int width = H02.getWidth();
        int height = H02.getHeight();
        float locationInDragLayer = launcher2.getDragLayer().getLocationInDragLayer(view, this.f17501s1);
        float f6 = width;
        int round = Math.round(r14[0] - ((f6 - (view.getWidth() * locationInDragLayer)) / 2.0f));
        float f7 = height;
        int round2 = Math.round((r14[1] - ((f7 - (locationInDragLayer * f7)) / 2.0f)) - (atomicInteger2.get() / 2.0f));
        boolean z8 = view instanceof BubbleTextView;
        C1555b0 c1555b0 = this.f17466N0;
        if (z8) {
            BubbleTextView bubbleTextView = (BubbleTextView) view;
            int i6 = c1555b0.f17776G;
            int paddingTop = view.getPaddingTop();
            int i7 = (width - i6) / 2;
            launcher = launcher2;
            int i8 = i7 + i6;
            int i9 = i6 + paddingTop;
            atomicInteger = atomicInteger2;
            if (bubbleTextView.f16577V0) {
                if (bubbleTextView.getIcon().getBounds().contains(point.x, point.y)) {
                    round = Math.round(r14[0]);
                } else {
                    round = Math.round((r14[0] + point.x) - (f6 / 2.0f));
                }
            }
            round2 += paddingTop;
            point2 = new Point((-atomicInteger.get()) / 2, atomicInteger.get() / 2);
            rect = new Rect(i7, paddingTop, i8, i9);
            z7 = z8;
            z6 = false;
        } else {
            launcher = launcher2;
            atomicInteger = atomicInteger2;
            if (view instanceof FolderIcon) {
                int i10 = c1555b0.f17782M;
                z6 = false;
                point2 = new Point((-atomicInteger.get()) / 2, (atomicInteger.get() / 2) - view.getPaddingTop());
                rect = new Rect(0, view.getPaddingTop(), view.getWidth(), i10);
                z7 = z8;
            } else {
                z6 = false;
                z7 = z8;
                point2 = null;
                rect = null;
            }
        }
        int i11 = round2;
        int i12 = round;
        if (z7) {
            ((BubbleTextView) view).setStayPressed(z6);
        }
        if (view.getTag() != null && (view.getTag() instanceof AbstractC1584i1)) {
            if (view.getParent() instanceof V2) {
                this.f17447D0 = (V2) view.getParent();
            }
            C1632o0 l2 = this.f17489d1.l(H02, i12, i11, interfaceC1624m0, view.getTag(), 0, point2, rect, locationInDragLayer, z5);
            l2.setIntrinsicIconScaleFactor(interfaceC1624m0.getIntrinsicIconScaleFactor());
            if (arrayList != null && !arrayList.isEmpty() && launcher.getLiquidGlassBackdropManager() != null) {
                int size = arrayList.size();
                float[] fArr = new float[size];
                float[] fArr2 = new float[size];
                float[] fArr3 = new float[2];
                for (int i13 = 0; i13 < size; i13++) {
                    View view2 = (View) arrayList.get(i13);
                    char c6 = 0;
                    fArr3[0] = 0.0f;
                    fArr3[1] = 0.0f;
                    while (view2 != view) {
                        Object parent = view2.getParent();
                        if (parent instanceof View) {
                            fArr3[c6] = ((view2.getTranslationX() + view2.getLeft()) - r10.getScrollX()) + fArr3[c6];
                            fArr3[1] = ((view2.getTranslationY() + view2.getTop()) - r10.getScrollY()) + fArr3[1];
                            view2 = (View) parent;
                            c6 = 0;
                        }
                    }
                    fArr[i13] = fArr3[0];
                    fArr2[i13] = fArr3[1];
                }
                C1957e liquidGlassBackdropManager = launcher.getLiquidGlassBackdropManager();
                float scrollX = (atomicInteger.get() / 2.0f) - view.getScrollX();
                float scrollY = (atomicInteger.get() / 2.0f) - view.getScrollY();
                l2.b();
                int size2 = arrayList.size();
                if (size2 > 0 && view.getWidth() > 0 && view.getHeight() > 0) {
                    l2.f19047z = new WeakReference(view);
                    l2.f19021A = new WeakReference(liquidGlassBackdropManager);
                    l2.f19022B = new WeakReference[size2];
                    l2.f19023C = new float[size2];
                    l2.f19024D = new float[size2];
                    l2.f19025E = new float[size2];
                    l2.f19026F = new float[size2];
                    l2.f19027G = new boolean[size2];
                    for (int i14 = 0; i14 < size2; i14++) {
                        LiquidGlassView liquidGlassView = (LiquidGlassView) arrayList.get(i14);
                        liquidGlassView.setMotionLodEnabled(true);
                        l2.f19022B[i14] = new WeakReference(liquidGlassView);
                        l2.f19023C[i14] = fArr[i14];
                        l2.f19024D[i14] = fArr2[i14];
                        l2.f19025E[i14] = liquidGlassView.getGlassLeftPx();
                        l2.f19026F[i14] = liquidGlassView.getGlassTopPx();
                        l2.f19027G[i14] = false;
                    }
                    l2.f19028H = size2;
                    l2.f19029I = scrollX;
                    l2.f19030J = scrollY;
                    l2.invalidate();
                }
            }
            H02.recycle();
            return;
        }
        throw new IllegalStateException("Drag started with a view that has no tag set. This will cause a crash (issue 11627249) down the line. View: " + view + "  tag: " + view.getTag());
    }

    public final boolean A1() {
        if (this.f17496n1 != t3.f19136l) {
            return true;
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void B(C1636p0 c1636p0) {
        Objects.toString(c1636p0);
        if (this.f17500r1) {
            if (this.f17231c0) {
                this.f17486a1 = (CellLayout) getChildAt(getNextPage());
            } else {
                this.f17486a1 = this.f17485Z0;
            }
        } else {
            this.f17486a1 = this.f17484Y0;
        }
        int i6 = this.f17456H1;
        if (i6 == 1) {
            this.f17444B1 = true;
        } else if (i6 == 2) {
            this.f17446C1 = true;
        }
        setCurrentDragOverlappingLayout(null);
        this.f17500r1 = false;
        setCurrentDropLayout(null);
        setCurrentDragOverlappingLayout(null);
        ((RunnableC1550a) this.f17494k1.f21497l).a();
        this.f17487b1.getDragLayer().hidePageHints();
    }

    public final void B0() {
        FolderIcon folderIcon = this.f17442A1;
        if (folderIcon != null) {
            folderIcon.getClass();
            folderIcon.f16893X0.b();
            folderIcon.f16903i1.a();
            this.f17442A1 = null;
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    public final void C() {
        boolean z5;
        if (!this.f17461K0) {
            if (this.f17447D0 != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            o1(true, null, 0, z5);
        }
        v1(false);
        Launcher launcher = this.f17487b1;
        launcher.unlockScreenOrientation(false);
        Context context = getContext();
        InstallShortcutReceiver.f17063c = false;
        if (InstallShortcutReceiver.f17062b) {
            InstallShortcutReceiver.c(context);
        }
        this.f17447D0 = null;
        launcher.onInteractionEnd();
    }

    public final void C0() {
        M0 m02 = this.f17509z1;
        if (m02 != null) {
            m02.b();
            this.f17509z1 = null;
        }
        RunnableC1550a runnableC1550a = this.f17505x1;
        runnableC1550a.f17546n = null;
        runnableC1550a.a();
    }

    @Override // com.luutinhit.launcher6.X2
    public final void D(View view, Bundle bundle) {
        Objects.toString(view);
        Objects.toString(bundle);
        bundle.putString("container", "homescreen");
        bundle.putInt("container_page", getCurrentPage());
    }

    public final void D0(boolean z5) {
        if (z5) {
            this.f17507y1.a();
        }
        this.f17458I1 = -1;
        this.f17460J1 = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(InterfaceC1624m0 interfaceC1624m0, Object obj) {
        boolean z5;
        int childCount;
        boolean z6;
        Objects.toString(interfaceC1624m0);
        Objects.toString(obj);
        boolean z7 = false;
        v1(false);
        Launcher launcher = this.f17487b1;
        launcher.lockScreenOrientation();
        launcher.onInteractionBegin();
        InstallShortcutReceiver.f17063c = true;
        if (this.f17463L0) {
            this.f17461K0 = false;
            this.f17459J0 = null;
            V2 v22 = this.f17447D0;
            if (v22 != null) {
                if (v22.getChildCount() == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z6;
                if (indexOfChild((CellLayout) this.f17447D0.getParent()) == getLastNormalPageIndex()) {
                    z5 = true;
                    if ((z7 || !z5) && !this.f17455H0.e(-201L)) {
                        if (!Z0()) {
                            childCount = getChildCount() - 1;
                        } else {
                            childCount = getChildCount();
                        }
                        b1(childCount, -201L);
                    }
                    return;
                }
            }
            z5 = false;
            if (z7) {
            }
            if (!Z0()) {
            }
            b1(childCount, -201L);
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public final void F(View view, C1636p0 c1636p0, boolean z5) {
        boolean z6;
        J j6;
        Objects.toString(view);
        Objects.toString(c1636p0);
        if (this.f17467N1) {
            this.f17465M1 = new E0(this, view, c1636p0, z5, 2);
            return;
        }
        if (this.f17465M1 != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 && (!z6 || this.O1)) {
            if (view != this && (j6 = this.f17464M0) != null) {
                r1(j6.f17064a);
            }
        } else {
            J j7 = this.f17464M0;
            if (j7 != null) {
                CellLayout cellLayout = this.f17487b1.getCellLayout(j7.g, j7.f17068f);
                if (cellLayout != null) {
                    cellLayout.z(this.f17464M0.f17064a);
                } else {
                    WeakReference weakReference = T1.f17362h;
                }
            }
        }
        if (c1636p0.f19062k || (z6 && !this.O1)) {
            this.f17464M0.f17064a.setVisibility(0);
        }
        this.f17464M0 = null;
    }

    public final long F0() {
        Launcher launcher = this.f17487b1;
        if (launcher.isWorkspaceLoading()) {
            Launcher.addDumpLog("Workspace", "    - workspace loading, skip", true);
            return -1L;
        }
        int T02 = T0(-201L);
        w3.Q q5 = this.f17455H0;
        CellLayout cellLayout = (CellLayout) q5.get(-201L);
        q5.remove(-201L);
        ArrayList arrayList = this.f17457I0;
        arrayList.remove((Object) (-201L));
        long y5 = T1.e().f17150l.y();
        q5.put(y5, cellLayout);
        arrayList.add(Long.valueOf(y5));
        x1();
        if (getPageIndicator() != null) {
            PageIndicatorSpotlight pageIndicator = getPageIndicator();
            N(T02);
            pageIndicator.getClass();
        }
        launcher.getModel().getClass();
        LauncherModel.I(launcher, arrayList);
        return y5;
    }

    @Override // com.luutinhit.launcher6.O2
    public final void G(MotionEvent motionEvent, float f6) {
        super.G(motionEvent, 1.0f);
    }

    public final void G0(int i6) {
        long j6;
        if (i6 == 0) {
            j6 = -301;
        } else {
            j6 = -302;
        }
        w3.Q q5 = this.f17455H0;
        if (!q5.e(j6)) {
            CellLayout cellLayout = (CellLayout) this.f17487b1.getLayoutInflater().inflate(R.layout.workspace_screen, (ViewGroup) this, false);
            cellLayout.f16660s = false;
            cellLayout.f16661t = false;
            q5.put(j6, cellLayout);
            ArrayList arrayList = this.f17457I0;
            if (i6 == 0) {
                arrayList.add(0, -301L);
            } else {
                arrayList.add(arrayList.size(), -302L);
            }
            int i7 = this.f17466N0.f17774E;
            cellLayout.setPadding(i7, 0, i7, 0);
            v(cellLayout, i6);
            this.f17479V0 = -1.0f;
            this.f17453G0 = -1;
            this.f17222Q = true;
            this.f17221P = true;
            if (i6 == 0) {
                this.f17445C0 = this.f17443B0 + 1;
                int i8 = this.f17256t;
                if (i8 != -1001) {
                    this.f17256t = i8 + 1;
                } else {
                    setCurrentPage(getCurrentPage() + 1);
                }
            }
        }
    }

    public final Bitmap H0(View view, AtomicInteger atomicInteger) {
        Objects.toString(view);
        Objects.toString(atomicInteger);
        int i6 = atomicInteger.get();
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth() + i6, view.getHeight() + i6, Bitmap.Config.ARGB_8888);
        Canvas canvas = this.f17450E1;
        canvas.setBitmap(createBitmap);
        J0(view, canvas, i6);
        canvas.setBitmap(null);
        return createBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I0(View view, long j6, CellLayout cellLayout, int[] iArr, float f6, boolean z5, C1632o0 c1632o0, n3 n3Var) {
        boolean z6;
        long R02;
        boolean z7;
        Objects.toString(view);
        Objects.toString(cellLayout);
        Objects.toString(c1632o0);
        Objects.toString(n3Var);
        if (f6 <= this.f17448D1) {
            View e = cellLayout.f16637M.e(iArr[0], iArr[1]);
            J j7 = this.f17464M0;
            if (j7 != null) {
                CellLayout U0 = U0(j7.f17064a);
                J j8 = this.f17464M0;
                if (j8.f17065b == iArr[0] && j8.f17066c == iArr[1] && U0 == cellLayout) {
                    z6 = true;
                    if (e != null && !z6 && this.f17444B1) {
                        this.f17444B1 = false;
                        R02 = R0(cellLayout);
                        z7 = e.getTag() instanceof W2;
                        boolean z8 = view.getTag() instanceof W2;
                        if (z7 && z8) {
                            W2 w22 = (W2) view.getTag();
                            W2 w23 = (W2) e.getTag();
                            if (!z5) {
                                U0(this.f17464M0.f17064a).removeView(this.f17464M0.f17064a);
                            }
                            Rect rect = new Rect();
                            float descendantRectRelativeToSelf = this.f17487b1.getDragLayer().getDescendantRectRelativeToSelf(e, rect);
                            cellLayout.removeView(e);
                            FolderIcon addFolder = this.f17487b1.addFolder(cellLayout, j6, R02, iArr[0], iArr[1]);
                            w23.f18361o = -1;
                            w23.f18362p = -1;
                            w22.f18361o = -1;
                            w22.f18362p = -1;
                            if (c1632o0 == null) {
                                addFolder.getClass();
                                Objects.toString(w23);
                                Objects.toString(e);
                                Objects.toString(w22);
                                Objects.toString(c1632o0);
                                Objects.toString(rect);
                                Objects.toString(n3Var);
                                Drawable n02 = FolderIcon.n0((BubbleTextView) e);
                                n02.getIntrinsicWidth();
                                e.getMeasuredWidth();
                                addFolder.j0();
                                addFolder.i0(n02, 350, false, null);
                                Objects.toString(w23);
                                addFolder.f16889S0.f(w23);
                                addFolder.p0(w22, c1632o0, rect, descendantRectRelativeToSelf, 1, n3Var, null);
                                return true;
                            }
                            addFolder.getClass();
                            Objects.toString(w23);
                            addFolder.f16889S0.f(w23);
                            Objects.toString(w22);
                            addFolder.f16889S0.f(w22);
                            return true;
                        }
                    }
                }
            }
            z6 = false;
            if (e != null) {
                this.f17444B1 = false;
                R02 = R0(cellLayout);
                z7 = e.getTag() instanceof W2;
                boolean z82 = view.getTag() instanceof W2;
                if (z7) {
                    W2 w222 = (W2) view.getTag();
                    W2 w232 = (W2) e.getTag();
                    if (!z5) {
                    }
                    Rect rect2 = new Rect();
                    float descendantRectRelativeToSelf2 = this.f17487b1.getDragLayer().getDescendantRectRelativeToSelf(e, rect2);
                    cellLayout.removeView(e);
                    FolderIcon addFolder2 = this.f17487b1.addFolder(cellLayout, j6, R02, iArr[0], iArr[1]);
                    w232.f18361o = -1;
                    w232.f18362p = -1;
                    w222.f18361o = -1;
                    w222.f18362p = -1;
                    if (c1632o0 == null) {
                    }
                }
            }
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.O2
    public final void K(int[] iArr) {
        int firstNormalPageIndex = getFirstNormalPageIndex();
        int lastNormalPageIndex = getLastNormalPageIndex();
        int max = Math.max(0, Math.min(firstNormalPageIndex, getChildCount() - 1));
        iArr[0] = max;
        iArr[1] = Math.max(max, Math.min(lastNormalPageIndex, getChildCount() - 1));
    }

    public final void K0(int i6, int i7) {
        if (i6 > i7) {
            i7 = i6;
            i6 = i7;
        }
        int childCount = getChildCount();
        int min = Math.min(i7, childCount - 1);
        for (int max = Math.max(i6, 0); max <= min; max++) {
            CellLayout cellLayout = (CellLayout) getChildAt(max);
            cellLayout.setChildrenDrawnWithCacheEnabled(true);
            cellLayout.setChildrenDrawingCacheEnabled(true);
        }
    }

    public final void L0(int i6, int i7) {
        boolean z5;
        if (this.f17498p1 && !Launcher.isUseLiquidGlass && !w3.M.K()) {
            int childCount = getChildCount();
            if (i6 == i7) {
                if (i7 < childCount - 1) {
                    i7++;
                } else if (i6 > 0) {
                    i6--;
                }
            }
            if (i6 != this.f17449E0 || i7 != this.f17451F0 || childCount != this.f17453G0) {
                this.f17449E0 = i6;
                this.f17451F0 = i7;
                this.f17453G0 = childCount;
                CellLayout cellLayout = (CellLayout) this.f17455H0.get(-301L);
                CellLayout cellLayout2 = (CellLayout) this.f17455H0.get(-302L);
                for (int i8 = 0; i8 < childCount; i8++) {
                    CellLayout cellLayout3 = (CellLayout) getChildAt(i8);
                    if (cellLayout3 != cellLayout && cellLayout3 != cellLayout2 && i6 <= i8 && i8 <= i7 && l0(cellLayout3)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    cellLayout3.o(z5);
                }
            }
        }
    }

    public final int[] M0(AbstractC1584i1 abstractC1584i1, boolean z5) {
        CellLayout cellLayout;
        Objects.toString(abstractC1584i1);
        int[] iArr = new int[2];
        int firstNormalPageIndex = getFirstNormalPageIndex();
        if (firstNormalPageIndex >= 0 && firstNormalPageIndex < getChildCount()) {
            cellLayout = (CellLayout) getChildAt(firstNormalPageIndex);
        } else {
            cellLayout = null;
        }
        CellLayout cellLayout2 = cellLayout;
        if (cellLayout2 != null) {
            int i6 = abstractC1584i1.f18363q;
            int i7 = abstractC1584i1.f18364r;
            Objects.toString(cellLayout2);
            Rect rect = new Rect();
            cellLayout2.g(0, 0, i6, i7, rect);
            iArr[0] = rect.width();
            int height = rect.height();
            iArr[1] = height;
            if (z5) {
                int i8 = iArr[0];
                int i9 = (int) this.f17495l1;
                iArr[0] = i8 * i9;
                iArr[1] = height * i9;
            }
            return iArr;
        }
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        return iArr;
    }

    @Override // com.luutinhit.launcher6.O2
    public final com.bumptech.glide.manager.e N(int i6) {
        if (V0(i6) == -201) {
            if (this.f17457I0.size() - (getNumRightCustomPages() + getNumLeftCustomPages()) > 1) {
                return new com.bumptech.glide.manager.e(3);
            }
        }
        return new com.bumptech.glide.manager.e(3);
    }

    public final void N0(int i6, boolean z5, Runnable runnable) {
        Objects.toString(runnable);
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("alpha", 0.0f);
        PropertyValuesHolder ofFloat2 = PropertyValuesHolder.ofFloat("backgroundAlpha", 0.0f);
        CellLayout cellLayout = (CellLayout) this.f17455H0.get(-201L);
        this.f17459J0 = new D1(this, cellLayout, z5);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(cellLayout, ofFloat, ofFloat2);
        ofPropertyValuesHolder.setDuration(150);
        ofPropertyValuesHolder.setStartDelay(i6);
        ofPropertyValuesHolder.addListener(new B0.k(6, this, runnable));
        ofPropertyValuesHolder.start();
    }

    public final View Q0(r3 r3Var) {
        Objects.toString(r3Var);
        View[] viewArr = new View[1];
        h1(false, new P2(7, r3Var, viewArr));
        return viewArr[0];
    }

    public final long R0(CellLayout cellLayout) {
        Objects.toString(cellLayout);
        w3.Q q5 = this.f17455H0;
        int indexOfValue = q5.indexOfValue(cellLayout);
        if (indexOfValue != -1) {
            return q5.keyAt(indexOfValue);
        }
        return -1L;
    }

    public final String S0(int i6) {
        int numLeftCustomPages = getNumLeftCustomPages();
        int childCount = getChildCount() - (getNumRightCustomPages() + getNumLeftCustomPages());
        int indexOf = this.f17457I0.indexOf(-201L);
        if (indexOf >= 0 && childCount > 1) {
            if (i6 == indexOf) {
                return getContext().getString(R.string.workspace_new_page);
            }
            childCount--;
        }
        if (childCount <= 0) {
            return getContext().getString(R.string.all_apps_home_button_label);
        }
        return getContext().getString(R.string.workspace_scroll_format, Integer.valueOf((i6 + 1) - numLeftCustomPages), Integer.valueOf(childCount));
    }

    public final int T0(long j6) {
        return indexOfChild((View) this.f17455H0.get(j6));
    }

    public final CellLayout U0(View view) {
        Objects.toString(view);
        ArrayList<CellLayout> workspaceAndHotseatCellLayouts = getWorkspaceAndHotseatCellLayouts();
        int size = workspaceAndHotseatCellLayouts.size();
        int i6 = 0;
        while (i6 < size) {
            CellLayout cellLayout = workspaceAndHotseatCellLayouts.get(i6);
            i6++;
            CellLayout cellLayout2 = cellLayout;
            if (cellLayout2.getShortcutsAndWidgets().indexOfChild(view) > -1) {
                return cellLayout2;
            }
        }
        return null;
    }

    public final long V0(int i6) {
        if (i6 >= 0) {
            ArrayList arrayList = this.f17457I0;
            if (i6 < arrayList.size()) {
                return ((Long) arrayList.get(i6)).longValue();
            }
            return -1L;
        }
        return -1L;
    }

    @Override // com.luutinhit.launcher6.O2
    public final void W() {
        boolean z5;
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
        int nextPage = getNextPage();
        boolean z6 = true;
        if (Y0() && nextPage == T0(-301L)) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 != this.f17476T0) {
            this.f17476T0 = z5;
            N1 n12 = this.f17473R0;
            if (n12 != null) {
                if (z5) {
                    n12.g(false);
                } else {
                    n12.i();
                }
            }
        }
        if (!Z0() || nextPage != T0(-302L)) {
            z6 = false;
        }
        if (z6 != this.U0) {
            this.U0 = z6;
            N1 n13 = this.f17474S0;
            if (n13 != null) {
                if (z6) {
                    n13.g(false);
                } else {
                    n13.i();
                }
            }
        }
    }

    public final CellLayout W0(long j6) {
        return (CellLayout) this.f17455H0.get(j6);
    }

    @Override // com.luutinhit.launcher6.O2
    public final void X() {
        this.f17249p0 = false;
        Launcher launcher = this.f17487b1;
        if (launcher.isWorkspaceLoading()) {
            return;
        }
        ArrayList arrayList = this.f17457I0;
        arrayList.clear();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            arrayList.add(Long.valueOf(R0((CellLayout) getChildAt(i6))));
        }
        x1();
        launcher.getModel().getClass();
        LauncherModel.I(launcher, arrayList);
        setLayoutTransition(this.f17506y0);
    }

    public final C1553a2 X0(int i6) {
        V2 shortcutsAndWidgets;
        C1553a2 c1553a2 = null;
        if (i6 <= 0) {
            return null;
        }
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if ((childAt instanceof CellLayout) && (shortcutsAndWidgets = ((CellLayout) childAt).getShortcutsAndWidgets()) != null) {
                int childCount2 = shortcutsAndWidgets.getChildCount();
                for (int i8 = 0; i8 < childCount2; i8++) {
                    View childAt2 = shortcutsAndWidgets.getChildAt(i8);
                    if (childAt2 instanceof C1553a2) {
                        C1553a2 c1553a22 = (C1553a2) childAt2;
                        Object tag = childAt2.getTag();
                        if (tag instanceof C1557b2) {
                            C1557b2 c1557b2 = (C1557b2) tag;
                            if (!c1557b2.g() && c1557b2.f17833B == i6) {
                                return c1553a22;
                            }
                            if (c1553a2 == null && c1557b2.g() && c1557b2.f18357k == i6) {
                                c1553a2 = c1553a22;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        return c1553a2;
    }

    @Override // com.luutinhit.launcher6.O2
    public final void Y() {
        if (isHardwareAccelerated()) {
            v1(false);
        } else {
            int i6 = this.f17259v;
            if (i6 != -1) {
                K0(this.f17254s, i6);
            } else {
                int i7 = this.f17254s;
                K0(i7 - 1, i7 + 1);
            }
        }
        if (getPageIndicator() != null) {
            getPageIndicator().k0();
        }
    }

    public final boolean Y0() {
        return this.f17455H0.e(-301L);
    }

    @Override // com.luutinhit.launcher6.O2
    public final void Z() {
        this.f17232d0 = false;
        if (isHardwareAccelerated()) {
            v1(false);
        } else {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                CellLayout cellLayout = (CellLayout) getChildAt(i6);
                cellLayout.setChildrenDrawnWithCacheEnabled(false);
                if (!isHardwareAccelerated()) {
                    cellLayout.setChildrenDrawingCacheEnabled(false);
                }
            }
        }
        if (this.f17489d1.f17973f && A1()) {
            C1563d0 c1563d0 = this.f17489d1;
            int[] iArr = c1563d0.f17988v;
            int i7 = iArr[0];
            int i8 = iArr[1];
            int[] iArr2 = c1563d0.f17972d;
            InterfaceC1640q0 g = c1563d0.g(i7, i8, iArr2);
            C1636p0 c1636p0 = c1563d0.f17977k;
            c1636p0.f19054a = iArr2[0];
            c1636p0.f19055b = iArr2[1];
            c1563d0.c(g);
        }
        F1.c cVar = this.w1;
        if (cVar != null) {
            cVar.run();
            this.w1 = null;
        }
        if (this.f17499q1) {
            t1();
            this.f17499q1 = false;
        }
        if (!this.f17487b1.isShaking() && getPageIndicator() != null) {
            PageIndicatorSpotlight pageIndicator = getPageIndicator();
            RunnableC1668x1 runnableC1668x1 = pageIndicator.f17292d1;
            pageIndicator.removeCallbacks(runnableC1668x1);
            pageIndicator.postOnAnimationDelayed(runnableC1668x1, 1369L);
        }
        w1(0.0f);
    }

    public final boolean Z0() {
        return this.f17455H0.e(-302L);
    }

    @Override // com.luutinhit.launcher6.O2
    public final void a0() {
    }

    public final boolean a1() {
        int childCount = getChildCount() - (getNumRightCustomPages() + getNumLeftCustomPages());
        if (this.f17455H0.e(-201L) && childCount > 1) {
            return true;
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.O2, android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i6, int i7) {
        Objects.toString(arrayList);
        if (!this.f17487b1.isAppsViewVisible()) {
            Folder openFolder = getOpenFolder();
            if (openFolder != null) {
                openFolder.addFocusables(arrayList, i6);
            } else {
                super.addFocusables(arrayList, i6, i7);
            }
        }
    }

    @Override // android.view.View
    public final void announceForAccessibility(CharSequence charSequence) {
        if (!this.f17487b1.isAppsViewVisible()) {
            super.announceForAccessibility(charSequence);
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void b(C1636p0 c1636p0) {
        Objects.toString(c1636p0);
        this.f17444B1 = false;
        this.f17446C1 = false;
        this.f17486a1 = null;
        CellLayout currentDropLayout = getCurrentDropLayout();
        setCurrentDropLayout(currentDropLayout);
        setCurrentDragOverlappingLayout(currentDropLayout);
        if (!A1()) {
            this.f17487b1.getDragLayer().showPageHints();
        }
    }

    @Override // com.luutinhit.launcher6.O2
    public final void b0() {
    }

    public final void b1(int i6, long j6) {
        int i7;
        w3.Q q5 = this.f17455H0;
        if (!q5.e(j6)) {
            Launcher launcher = this.f17487b1;
            CellLayout cellLayout = (CellLayout) launcher.getLayoutInflater().inflate(R.layout.workspace_screen, (ViewGroup) this, false);
            C1555b0 c1555b0 = this.f17466N0;
            int i8 = c1555b0.f17775F;
            if (i8 <= 0) {
                i8 = c1555b0.f17774E;
            }
            if (!c1555b0.f17807h && !c1555b0.f17802d) {
                i7 = 0;
            } else {
                i7 = c1555b0.f17774E;
            }
            cellLayout.setPadding(i8, i7, i8, 0);
            cellLayout.setOnLongClickListener(this.f17223R);
            cellLayout.setOnClickListener(launcher);
            cellLayout.setSoundEffectsEnabled(false);
            q5.put(j6, cellLayout);
            this.f17457I0.add(i6, Long.valueOf(j6));
            addView(cellLayout, i6);
            C1771d c1771d = T1.b().f17369f;
            if (c1771d != null && c1771d.f21515m != null) {
                cellLayout.n(2, true);
                return;
            }
            return;
        }
        throw new RuntimeException("Screen id " + j6 + " already exists!");
    }

    @Override // com.luutinhit.launcher6.O2, android.view.View
    public final void computeScroll() {
        super.computeScroll();
        this.f17504v1.b();
    }

    @Override // com.luutinhit.launcher6.O2
    public final void d0() {
        super.d0();
        setLayoutTransition(null);
    }

    public final boolean d1() {
        Objects.toString(this.f17496n1);
        if (this.f17496n1 == t3.f19140p) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Objects.toString(sparseArray);
        this.f17462K1 = sparseArray;
    }

    @Override // com.luutinhit.launcher6.O2, android.view.ViewGroup, android.view.View
    public final boolean dispatchUnhandledMove(View view, int i6) {
        Objects.toString(view);
        if (!A1()) {
            return super.dispatchUnhandledMove(view, i6);
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final boolean e() {
        return true;
    }

    @Override // com.luutinhit.launcher6.O2
    public final void e0(float f6) {
        y(f6);
    }

    public final boolean e1() {
        int T02;
        if (this.f17256t != -1001 || !Y0() || (T02 = T0(-301L)) < 0 || T02 != getNextPage()) {
            return false;
        }
        return true;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void f(Rect rect) {
        Objects.toString(rect);
        this.f17487b1.getDragLayer().getDescendantRectRelativeToSelf(this, rect);
    }

    public final boolean f1() {
        int T02;
        if (this.f17256t != -1001 || !Z0() || (T02 = T0(-302L)) < 0 || T02 != getNextPage()) {
            return false;
        }
        return true;
    }

    public final boolean g1(int i6, int i7, Rect rect) {
        Objects.toString(rect);
        int[] iArr = this.f17491f1;
        iArr[0] = i6;
        iArr[1] = i7;
        this.f17487b1.getDragLayer().getDescendantCoordRelativeToSelf(this, iArr, true);
        C1555b0 c1555b0 = this.f17466N0;
        c1555b0.getClass();
        return new Rect(0, c1555b0.f17820o - c1555b0.f17793X, c1555b0.f17819n, Integer.MAX_VALUE).contains(iArr[0], iArr[1]);
    }

    public ArrayList<V2> getAllShortcutAndWidgetContainers() {
        ArrayList<V2> arrayList = new ArrayList<>();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            arrayList.add(((CellLayout) getChildAt(i6)).getShortcutsAndWidgets());
        }
        Launcher launcher = this.f17487b1;
        if (launcher.getHotseat() != null) {
            arrayList.add(launcher.getHotseat().getLayout().getShortcutsAndWidgets());
        }
        return arrayList;
    }

    public CellLayout getCurrentCellLayout() {
        return (CellLayout) getChildAt(getNextPage());
    }

    public CellLayout getCurrentDropLayout() {
        return (CellLayout) getChildAt(getNextPage());
    }

    @Override // com.luutinhit.launcher6.O2
    public String getCurrentPageDescription() {
        String str;
        String str2;
        int i6 = this.f17259v;
        if (i6 == -1) {
            i6 = this.f17254s;
        }
        long V02 = V0(i6);
        if (V02 == -301 && (str2 = this.f17481W0) != null) {
            return str2;
        }
        if (V02 == -302 && (str = this.f17483X0) != null) {
            return str;
        }
        return S0(i6);
    }

    public int getCurrentPageOffsetFromCustomContent() {
        getNextPage();
        getNumLeftCustomPages();
        return getNextPage() - getNumLeftCustomPages();
    }

    public N1 getCustomContentCallbacks() {
        return this.f17473R0;
    }

    public int getDefaultPage() {
        return this.f17445C0;
    }

    @Override // android.view.ViewGroup
    public int getDescendantFocusability() {
        if (A1()) {
            return 393216;
        }
        return super.getDescendantFocusability();
    }

    public J getDragInfo() {
        return this.f17464M0;
    }

    public int getFirstNormalPageIndex() {
        return getNumLeftCustomPages();
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public float getIntrinsicIconScaleFactor() {
        return 1.0f;
    }

    public int getLastNormalPageIndex() {
        return Math.max(0, (getChildCount() - 1) - getNumRightCustomPages());
    }

    public int getNumLeftCustomPages() {
        return Y0() ? 1 : 0;
    }

    public int getNumRightCustomPages() {
        return Z0() ? 1 : 0;
    }

    public Folder getOpenFolder() {
        DragLayer dragLayer = this.f17487b1.getDragLayer();
        int childCount = dragLayer.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = dragLayer.getChildAt(i6);
            if (childAt instanceof Folder) {
                Folder folder = (Folder) childAt;
                if (folder.getInfo().f17266C) {
                    return folder;
                }
            }
        }
        return null;
    }

    public int getOverviewModeTranslationY() {
        f3.z(getResources());
        C1555b0 c1555b0 = this.f17466N0;
        Rect i6 = c1555b0.i();
        int min = Math.min(c1555b0.f17822q, Math.max(c1555b0.f17821p, (int) (c1555b0.f17825t * c1555b0.f17820o)));
        int normalChildHeight = (int) (this.m1 * getNormalChildHeight());
        Rect rect = this.f17255s0;
        int i7 = rect.top + i6.top;
        int viewportHeight = (getViewportHeight() - rect.bottom) - i6.bottom;
        int i8 = rect.top;
        return (-((((viewportHeight - i7) - normalChildHeight) / 2) + i7)) + (((((getViewportHeight() - rect.bottom) - min) - i8) - normalChildHeight) / 2) + i8;
    }

    @Override // com.luutinhit.launcher6.O2
    public View.OnClickListener getPageIndicatorClickListener() {
        return new o3(this);
    }

    @Override // com.luutinhit.launcher6.O2
    public String getPageIndicatorDescription() {
        return getCurrentPageDescription() + ", " + getResources().getString(R.string.settings_button_text);
    }

    @Override // com.luutinhit.launcher6.O2
    public Matrix getPageShiftMatrix() {
        if (Float.compare(this.f17470P1, 0.0f) != 0) {
            Matrix matrix = this.j1;
            matrix.set(getMatrix());
            matrix.postTranslate(-this.f17470P1, 0.0f);
            return matrix;
        }
        return super.getPageShiftMatrix();
    }

    public N1 getRightCustomContentCallbacks() {
        return this.f17474S0;
    }

    public ArrayList<Long> getScreenOrder() {
        return this.f17457I0;
    }

    public t3 getState() {
        return this.f17496n1;
    }

    @Override // com.luutinhit.launcher6.O2
    public int getUnboundedScrollX() {
        return super.getUnboundedScrollX();
    }

    public float getWallpaperOffsetForCenterPage() {
        int O5 = O(getPageNearestToCenterOfScreen());
        WallpaperOffsetInterpolator wallpaperOffsetInterpolator = this.f17504v1;
        Workspace workspace = wallpaperOffsetInterpolator.f19302a;
        int childCount = workspace.getChildCount();
        if (childCount >= 4 && workspace.a1()) {
            childCount--;
        }
        wallpaperOffsetInterpolator.c(O5, childCount, WallpaperOffsetInterpolator.f19301l);
        return r2[0] / r2[1];
    }

    public ArrayList<CellLayout> getWorkspaceAndHotseatCellLayouts() {
        ArrayList<CellLayout> arrayList = new ArrayList<>();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            arrayList.add((CellLayout) getChildAt(i6));
        }
        Launcher launcher = this.f17487b1;
        if (launcher.getHotseat() != null) {
            arrayList.add(launcher.getHotseat().getLayout());
        }
        return arrayList;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void h() {
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d6  */
    @Override // com.luutinhit.launcher6.O2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(int i6) {
        boolean z5;
        float f6;
        float f7;
        float f8;
        char c6;
        float f9;
        float f10;
        float f11;
        N1 n12;
        N1 n13;
        N1 n14;
        N1 n15;
        int O5;
        int T02;
        int i7;
        int O6;
        int measuredWidth;
        boolean z6 = this.f17503u1;
        boolean z7 = this.f17257t0;
        float f12 = 1.0f;
        if (z6 && !A1()) {
            int childCount = getChildCount() - getNumRightCustomPages();
            for (int numLeftCustomPages = getNumLeftCustomPages(); numLeftCustomPages < childCount; numLeftCustomPages++) {
                CellLayout cellLayout = (CellLayout) getChildAt(numLeftCustomPages);
                if (cellLayout != null) {
                    int O7 = i6 - (O(numLeftCustomPages) + (getViewportWidth() / 2));
                    int childCount2 = getChildCount();
                    int i8 = numLeftCustomPages + 1;
                    if ((O7 < 0 && !z7) || (O7 > 0 && z7)) {
                        i8 = numLeftCustomPages - 1;
                    }
                    if (i8 >= 0 && i8 <= childCount2 - 1) {
                        measuredWidth = Math.abs(O(i8) - O(numLeftCustomPages));
                    } else {
                        measuredWidth = cellLayout.getMeasuredWidth() + this.f17206A;
                    }
                    cellLayout.getShortcutsAndWidgets().setAlpha(1.0f - Math.abs(Math.max(Math.min(O7 / (measuredWidth * 1.0f), 1.0f), -1.0f)));
                }
            }
        }
        boolean Y02 = Y0();
        Launcher launcher = this.f17487b1;
        if (!Y02 && !Z0()) {
            if (this.f17479V0 != 0.0f) {
                this.f17479V0 = 0.0f;
                if (launcher.getHotseat() != null) {
                    launcher.getHotseat().setTranslationX(0.0f);
                }
                if (getPageIndicator() != null) {
                    getPageIndicator().setTranslationX(0.0f);
                }
                if (!launcher.isOpeningFolder() && !launcher.showingFloatingMenu && (launcher.getSearchView() == null || !launcher.getSearchView().H())) {
                    launcher.showBlurWallpaperBackground(0.0f);
                }
            }
            c6 = 1;
        } else {
            int childCount3 = getChildCount();
            int scrollX = getScrollX();
            if (Y0() && (T02 = T0(-301L)) >= 0 && (i7 = T02 + 1) < childCount3) {
                if (!z7) {
                    float O8 = O(i7) - O(T02);
                    if (O8 > 0.0f) {
                        f6 = O8 - ((scrollX - O(T02)) - L(T02));
                        if (f6 > 0.0f) {
                            f8 = f6 / O8;
                            f7 = Math.min(O8, f6);
                            z5 = z7;
                        }
                    }
                    f6 = 0.0f;
                    f7 = 0.0f;
                    f8 = 0.0f;
                    z5 = z7;
                } else {
                    float O9 = O(T02) - O(i7);
                    if (O9 > 0.0f && (O6 = (scrollX - O(i7)) - L(i7)) > 0) {
                        float f13 = O6;
                        float f14 = f13 / O9;
                        f7 = -Math.min(O9, f13);
                        z5 = z7;
                        f6 = -O6;
                        f8 = f14;
                    }
                }
                if (f8 != 0.0f && Z0()) {
                    c6 = 1;
                    int T03 = T0(-302L);
                    if (T03 > 0 && T03 < childCount3) {
                        if (!z5) {
                            int O10 = O(T03);
                            int i9 = T03 - 1;
                            float O11 = O10 - O(i9);
                            if (O11 > 0.0f && (O5 = (scrollX - O(i9)) - L(i9)) > 0) {
                                float f15 = O5;
                                f11 = f15 / O11;
                                f10 = -O5;
                                f9 = -Math.min(O11, f15);
                                if (f8 <= 0.0f) {
                                    if (f11 > 0.0f) {
                                        f8 = -f11;
                                    } else {
                                        f8 = 0.0f;
                                    }
                                }
                                if (f8 <= 0.0f) {
                                    if (f11 > 0.0f) {
                                        f6 = f10;
                                    } else {
                                        f6 = 0.0f;
                                    }
                                }
                                if (Float.compare(f8, this.f17479V0) != 0) {
                                    float f16 = this.f17479V0;
                                    this.f17479V0 = f8;
                                    w3.Q q5 = this.f17455H0;
                                    if (f8 > 0.0f) {
                                        if (f16 < 0.0f && (n15 = this.f17474S0) != null) {
                                            n15.p();
                                            this.f17474S0.o(0.0f);
                                        }
                                        CellLayout cellLayout2 = (CellLayout) q5.get(-301L);
                                        if (cellLayout2 != null && cellLayout2.getVisibility() != 0 && !A1()) {
                                            cellLayout2.setVisibility(0);
                                        }
                                        N1 n16 = this.f17473R0;
                                        if (n16 != null) {
                                            Math.min(1.0f, f8);
                                            n16.p();
                                            this.f17473R0.o(f6);
                                        }
                                    } else if (f8 < 0.0f) {
                                        if (f16 > 0.0f && (n14 = this.f17473R0) != null) {
                                            n14.p();
                                            this.f17473R0.o(0.0f);
                                        }
                                        CellLayout cellLayout3 = (CellLayout) q5.get(-302L);
                                        if (cellLayout3 != null && cellLayout3.getVisibility() != 0 && !A1()) {
                                            cellLayout3.setVisibility(0);
                                        }
                                        N1 n17 = this.f17474S0;
                                        if (n17 != null) {
                                            Math.max(-1.0f, f8);
                                            n17.p();
                                            this.f17474S0.o(f6);
                                        }
                                    } else {
                                        if (f16 > 0.0f && (n13 = this.f17473R0) != null) {
                                            n13.p();
                                            this.f17473R0.o(0.0f);
                                        }
                                        if (f16 < 0.0f && (n12 = this.f17474S0) != null) {
                                            n12.p();
                                            this.f17474S0.o(0.0f);
                                        }
                                        if (this.f17473R0 == null && this.f17474S0 == null && launcher != null && !launcher.isOpeningFolder() && !launcher.showingFloatingMenu && (launcher.getSearchView() == null || !launcher.getSearchView().H())) {
                                            launcher.showBlurWallpaperBackground(0.0f);
                                        }
                                    }
                                    if (launcher != null && launcher.getHotseat() != null && launcher.getHotseat().getTranslationX() != f9) {
                                        launcher.getHotseat().setTranslationX(f9);
                                    }
                                    PageIndicatorSpotlight pageIndicator = getPageIndicator();
                                    if (pageIndicator != null && pageIndicator.getTranslationX() != f9) {
                                        pageIndicator.setTranslationX(f9);
                                    }
                                }
                            }
                        } else {
                            int i10 = T03 - 1;
                            float O12 = O(i10) - O(T03);
                            if (O12 > 0.0f) {
                                int L5 = (L(i10) + O(i10)) - scrollX;
                                if (L5 > 0) {
                                    f10 = L5;
                                    f11 = f10 / O12;
                                    f9 = Math.min(O12, f10);
                                    if (f8 <= 0.0f) {
                                    }
                                    if (f8 <= 0.0f) {
                                    }
                                    if (Float.compare(f8, this.f17479V0) != 0) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    c6 = 1;
                }
                f9 = f7;
                f10 = 0.0f;
                f11 = 0.0f;
                if (f8 <= 0.0f) {
                }
                if (f8 <= 0.0f) {
                }
                if (Float.compare(f8, this.f17479V0) != 0) {
                }
            }
            z5 = z7;
            f6 = 0.0f;
            f7 = 0.0f;
            f8 = 0.0f;
            if (f8 != 0.0f) {
            }
            c6 = 1;
            f9 = f7;
            f10 = 0.0f;
            f11 = 0.0f;
            if (f8 <= 0.0f) {
            }
            if (f8 <= 0.0f) {
            }
            if (Float.compare(f8, this.f17479V0) != 0) {
            }
        }
        int[] iArr = this.f17502t1;
        P(iArr);
        L0(iArr[0], iArr[c6]);
        int O13 = i6 - (O(getCurrentPage()) + (getViewportWidth() / 2));
        if (O13 == 0 && !this.f17231c0) {
            f12 = 0.0f;
        } else if (O13 != 0) {
            f12 = O13;
        }
        w1(f12);
    }

    public final void h1(boolean z5, r3 r3Var) {
        Objects.toString(r3Var);
        ArrayList<V2> allShortcutAndWidgetContainers = getAllShortcutAndWidgetContainers();
        int size = allShortcutAndWidgetContainers.size();
        for (int i6 = 0; i6 < size; i6++) {
            V2 v22 = allShortcutAndWidgetContainers.get(i6);
            int childCount = v22.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = v22.getChildAt(i7);
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) childAt.getTag();
                if (z5 && (abstractC1584i1 instanceof P0) && (childAt instanceof FolderIcon)) {
                    FolderIcon folderIcon = (FolderIcon) childAt;
                    ArrayList<View> itemsInReadingOrder = folderIcon.getFolder().getItemsInReadingOrder();
                    int size2 = itemsInReadingOrder.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        View view = itemsInReadingOrder.get(i8);
                        if (r3Var.h((AbstractC1584i1) view.getTag(), view, folderIcon)) {
                            return;
                        }
                    }
                } else if (r3Var.h(abstractC1584i1, childAt, null)) {
                    return;
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.O2
    public final void i0() {
        if (!A1()) {
            super.i0();
        }
        Folder openFolder = getOpenFolder();
        if (openFolder != null) {
            openFolder.M();
        }
    }

    @Override // com.luutinhit.launcher6.b3
    public final void j() {
        this.f17467N1 = true;
    }

    @Override // com.luutinhit.launcher6.O2
    public final void j0() {
        if (!A1()) {
            super.j0();
        }
        Folder openFolder = getOpenFolder();
        if (openFolder != null) {
            openFolder.M();
        }
    }

    public final void j1(Hotseat hotseat, float[] fArr) {
        Objects.toString(hotseat);
        int i6 = (int) fArr[0];
        int[] iArr = this.f17491f1;
        iArr[0] = i6;
        iArr[1] = (int) fArr[1];
        Launcher launcher = this.f17487b1;
        launcher.getDragLayer().getDescendantCoordRelativeToSelf(this, iArr, true);
        launcher.getDragLayer().mapCoordInSelfToDescendent(hotseat.getLayout(), iArr);
        fArr[0] = iArr[0];
        fArr[1] = iArr[1];
    }

    public final boolean k1(int i6, int i7, int i8) {
        int i9;
        Launcher launcher = this.f17487b1;
        boolean z5 = launcher.getDeviceProfile().g;
        if (launcher.getHotseat() != null && !z5) {
            Rect rect = new Rect();
            launcher.getHotseat().getHitRect(rect);
            if (rect.contains(i6, i7)) {
                return false;
            }
        }
        if (!A1() && getOpenFolder() == null) {
            this.f17500r1 = true;
            int nextPage = getNextPage();
            if (i8 == 0) {
                i9 = -1;
            } else {
                i9 = 1;
            }
            int i10 = nextPage + i9;
            setCurrentDropLayout(null);
            if (i10 >= 0 && i10 < getChildCount() && !c1(V0(i10))) {
                setCurrentDragOverlappingLayout((CellLayout) getChildAt(i10));
                invalidate();
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.O2
    public final boolean l0(View view) {
        CellLayout cellLayout = (CellLayout) view;
        if (super.l0(view)) {
            if (cellLayout.getShortcutsAndWidgets().getAlpha() > 0.0f || cellLayout.getBackgroundAlpha() > 0.0f) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void l1() {
        V2 shortcutsAndWidgets;
        Launcher launcher = this.f17487b1;
        if (launcher.getAppWidgetHost() != null) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if ((childAt instanceof CellLayout) && (shortcutsAndWidgets = ((CellLayout) childAt).getShortcutsAndWidgets()) != null) {
                    for (int childCount2 = shortcutsAndWidgets.getChildCount() - 1; childCount2 >= 0; childCount2--) {
                        View childAt2 = shortcutsAndWidgets.getChildAt(childCount2);
                        if (childAt2 != null) {
                            Object tag = childAt2.getTag();
                            if (tag instanceof C1557b2) {
                                C1557b2 c1557b2 = (C1557b2) tag;
                                AppWidgetHostView appWidgetHostView = c1557b2.f17838G;
                                if (appWidgetHostView instanceof C1553a2) {
                                    C1553a2 c1553a2 = (C1553a2) appWidgetHostView;
                                    if (c1553a2.e()) {
                                        launcher.removeItem(c1553a2, c1557b2, false);
                                        launcher.bindAppWidget(c1557b2);
                                        AppWidgetHostView appWidgetHostView2 = c1557b2.f17838G;
                                        if (appWidgetHostView2 == null || appWidgetHostView2.getParent() == null) {
                                            c1557b2.f17838G = c1553a2;
                                            c1553a2.q();
                                            launcher.restoreAppWidgetToWorkspace(c1557b2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void m1() {
        setLayoutTransition(null);
        if (Y0()) {
            n1(0);
        }
        if (Z0()) {
            n1(1);
        }
        removeAllViews();
        this.f17457I0.clear();
        this.f17455H0.clear();
        this.f17445C0 = this.f17443B0;
        this.f17476T0 = false;
        this.U0 = false;
        this.f17479V0 = -1.0f;
        this.f17453G0 = -1;
        setLayoutTransition(this.f17506y0);
    }

    public final void n1(int i6) {
        long j6;
        long j7;
        if (i6 == 0) {
            j6 = -301;
        } else {
            j6 = -302;
        }
        if (i6 == 0) {
            j7 = -301L;
        } else {
            j7 = -302L;
        }
        CellLayout W02 = W0(j6);
        if (W02 == null) {
            return;
        }
        this.f17455H0.remove(j6);
        this.f17457I0.remove(j7);
        removeView(W02);
        if (i6 == 0) {
            N1 n12 = this.f17473R0;
            if (n12 != null) {
                n12.p();
                this.f17473R0.i();
                this.f17473R0 = null;
            }
            this.f17481W0 = null;
            this.f17476T0 = false;
            this.f17445C0 = this.f17443B0;
            int i7 = this.f17256t;
            if (i7 != -1001) {
                this.f17256t = Math.max(0, i7 - 1);
            } else if (getChildCount() > 0) {
                setCurrentPage(Math.max(0, getCurrentPage() - 1));
            } else {
                this.f17254s = Math.max(0, this.f17254s - 1);
            }
        }
        if (i6 == 1) {
            N1 n13 = this.f17474S0;
            if (n13 != null) {
                n13.p();
                this.f17474S0.i();
                this.f17474S0 = null;
            }
            this.f17483X0 = null;
            this.U0 = false;
            if (this.f17256t == -1001 && getChildCount() > 0 && getCurrentPage() >= getChildCount()) {
                setCurrentPage(getChildCount() - 1);
            }
        }
        this.f17479V0 = -1.0f;
        this.f17453G0 = -1;
        this.f17222Q = true;
        this.f17221P = true;
    }

    public final void o1(boolean z5, Runnable runnable, int i6, boolean z6) {
        int size;
        Objects.toString(runnable);
        Launcher launcher = this.f17487b1;
        if (launcher.isWorkspaceLoading()) {
            Launcher.addDumpLog("Workspace", "    - workspace loading, skip", true);
            return;
        }
        if (i6 > 0) {
            postDelayed(new RunnableC0242k(this, z5, runnable, z6), i6);
            return;
        }
        boolean isWorkspaceLoading = launcher.isWorkspaceLoading();
        ArrayList arrayList = this.f17457I0;
        if (isWorkspaceLoading) {
            Launcher.addDumpLog("Workspace", "    - workspace loading, skip", true);
        } else if (!a1() && arrayList.size() != 0 && (size = (arrayList.size() - 1) - getNumRightCustomPages()) >= getNumLeftCustomPages()) {
            Long l2 = (Long) arrayList.get(size);
            long longValue = l2.longValue();
            if (!c1(longValue)) {
                w3.Q q5 = this.f17455H0;
                CellLayout cellLayout = (CellLayout) q5.get(longValue);
                if (cellLayout != null && cellLayout.getShortcutsAndWidgets().getChildCount() == 0 && !cellLayout.f16659r) {
                    q5.remove(longValue);
                    arrayList.remove(l2);
                    q5.put(-201L, cellLayout);
                    arrayList.add(-201L);
                    x1();
                    launcher.getModel().getClass();
                    LauncherModel.I(launcher, arrayList);
                }
            }
        }
        if (a1()) {
            if (getNextPage() == arrayList.indexOf(-201L)) {
                o0(getNextPage() - 1, 400);
                N0(400, z6, runnable);
                return;
            } else {
                o0(getNextPage(), 0);
                N0(0, z6, runnable);
                return;
            }
        }
        if (z6) {
            t1();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.luutinhit.launcher6.O2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
        } catch (Throwable unused) {
        }
        IBinder windowToken = getWindowToken();
        this.f17441A0 = windowToken;
        this.f17504v1.a(windowToken);
        computeScroll();
        C1563d0 c1563d0 = this.f17489d1;
        if (c1563d0 != null) {
            c1563d0.f17980n = this.f17441A0;
        }
        Launcher launcher = this.f17487b1;
        IBinder iBinder = this.f17441A0;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                org.lsposed.hiddenapibypass.i.a("Landroid/app/WallpaperManager;");
                WallpaperManager.class.getDeclaredMethod("setWallpaperZoomOut", IBinder.class, Float.TYPE).invoke(WallpaperManager.getInstance(launcher), iBinder, Float.valueOf(1.0f));
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // com.luutinhit.launcher6.O2, android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        Objects.toString(view);
        Objects.toString(view2);
        if (view2 instanceof CellLayout) {
            CellLayout cellLayout = (CellLayout) view2;
            cellLayout.setOnInterceptTouchListener(this);
            cellLayout.setClickable(true);
            cellLayout.setImportantForAccessibility(2);
            cellLayout.setIsShaking(this.f17487b1.isShaking());
            super.onChildViewAdded(view, view2);
            return;
        }
        throw new IllegalArgumentException("A Workspace can only have CellLayout children.");
    }

    @Override // com.luutinhit.launcher6.O2, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable unused) {
        }
        this.f17504v1.a(null);
        this.f17441A0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Launcher launcher = this.f17487b1;
        if (launcher != null && launcher.getModel() != null) {
            launcher.getModel().getClass();
            if (!LauncherModel.f17121C.isEmpty()) {
                post(this.f17475S1);
            }
        }
    }

    @Override // com.luutinhit.launcher6.O2, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        Objects.toString(motionEvent);
        V0(getCurrentPage());
        V0(getCurrentPage());
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // com.luutinhit.launcher6.O2, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        CellLayout cellLayout;
        String str;
        ViewOnClickListenerC1988d viewOnClickListenerC1988d;
        SlidingUpWidgetsList slidingUpWidgetsList;
        SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle;
        int[] iArr = this.f17490e1;
        Launcher launcher = this.f17487b1;
        if ((launcher != null && launcher.isWidgetConfigOverlayShowing()) || (launcher != null && (viewOnClickListenerC1988d = launcher.leftPage) != null && (((slidingUpWidgetsList = viewOnClickListenerC1988d.f23333r) != null && slidingUpWidgetsList.getVisibility() == 0) || ((slidingUpWidgetsAppStyle = viewOnClickListenerC1988d.f23334s) != null && slidingUpWidgetsAppStyle.getVisibility() == 0)))) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if ((action == 1 || action == 6) && this.f17220O == 0 && (cellLayout = (CellLayout) getChildAt(this.f17254s)) != null) {
                try {
                    Objects.toString(motionEvent);
                    getLocationOnScreen(iArr);
                    int actionIndex = motionEvent.getActionIndex();
                    iArr[0] = iArr[0] + ((int) motionEvent.getX(actionIndex));
                    iArr[1] = iArr[1] + ((int) motionEvent.getY(actionIndex));
                    IBinder windowToken = getWindowToken();
                    if (windowToken != null) {
                        WallpaperManager wallpaperManager = this.f17508z0;
                        if (motionEvent.getAction() == 1) {
                            str = "android.wallpaper.tap";
                        } else {
                            str = "android.wallpaper.secondaryTap";
                        }
                        wallpaperManager.sendWallpaperCommand(windowToken, str, iArr[0], iArr[1], 0, null);
                    }
                } catch (Throwable unused) {
                }
                try {
                    float x2 = motionEvent.getX() - cellLayout.getLeft();
                    float y5 = motionEvent.getY() - cellLayout.getTop();
                    cellLayout.C((int) x2, (int) y5, iArr);
                    if (cellLayout.f16637M.e(iArr[0], iArr[1]) != null) {
                        this.f17482W1 = 0;
                    } else {
                        V2 shortcutsAndWidgets = cellLayout.getShortcutsAndWidgets();
                        if (shortcutsAndWidgets != null) {
                            int childCount = shortcutsAndWidgets.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                View childAt = shortcutsAndWidgets.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0 && x2 >= childAt.getLeft() && x2 <= childAt.getRight() && y5 >= childAt.getTop() && y5 <= childAt.getBottom()) {
                                    this.f17482W1 = 0;
                                    break;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (uptimeMillis - this.f17480V1 <= 500) {
                            this.f17482W1++;
                        } else {
                            this.f17482W1 = 1;
                        }
                        this.f17480V1 = uptimeMillis;
                        if (this.f17482W1 >= 10) {
                            this.f17482W1 = 0;
                            Activity g = m3.n.g(getContext());
                            if (g != null && !g.isFinishing() && !g.isDestroyed()) {
                                g.runOnUiThread(new D.a(g, 1));
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        } else {
            this.f17452F1 = motionEvent.getX();
            this.f17454G1 = motionEvent.getY();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.luutinhit.launcher6.O2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        if (this.f17250q && (i10 = this.f17254s) >= 0 && i10 < getChildCount()) {
            this.f17504v1.b();
            WallpaperOffsetInterpolator wallpaperOffsetInterpolator = this.f17504v1;
            IBinder iBinder = wallpaperOffsetInterpolator.e;
            if (iBinder != null) {
                Message.obtain(wallpaperOffsetInterpolator.f19304c, 5, iBinder).sendToTarget();
            }
        }
        super.onLayout(z5, i6, i7, i8, i9);
    }

    @Override // com.luutinhit.launcher6.O2, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i6, Rect rect) {
        Objects.toString(rect);
        if (!this.f17487b1.isAppsViewVisible()) {
            Folder openFolder = getOpenFolder();
            if (openFolder != null) {
                return openFolder.requestFocus(i6, rect);
            }
            return super.onRequestFocusInDescendants(i6, rect);
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!A1()) {
            if (A1() || indexOfChild(view) == this.f17254s) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.luutinhit.launcher6.O2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Launcher launcher = this.f17487b1;
        if (launcher != null && launcher.isWidgetConfigOverlayShowing()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        this.f17487b1.onWindowVisibilityChanged(i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1(HashSet hashSet, com.luutinhit.launcher6.compat.q qVar) {
        Objects.toString(hashSet);
        Objects.toString(qVar);
        ArrayList<CellLayout> workspaceAndHotseatCellLayouts = getWorkspaceAndHotseatCellLayouts();
        int size = workspaceAndHotseatCellLayouts.size();
        int i6 = 0;
        while (i6 < size) {
            CellLayout cellLayout = workspaceAndHotseatCellLayouts.get(i6);
            i6++;
            CellLayout cellLayout2 = cellLayout;
            V2 shortcutsAndWidgets = cellLayout2.getShortcutsAndWidgets();
            HashMap hashMap = new HashMap();
            for (int i7 = 0; i7 < shortcutsAndWidgets.getChildCount(); i7++) {
                View childAt = shortcutsAndWidgets.getChildAt(i7);
                hashMap.put((AbstractC1584i1) childAt.getTag(), childAt);
            }
            ArrayList arrayList = new ArrayList();
            HashMap hashMap2 = new HashMap();
            LauncherModel.i(hashMap.keySet(), new C0031n(hashSet, qVar, hashMap2, arrayList, hashMap, 19));
            for (P0 p02 : hashMap2.keySet()) {
                ArrayList arrayList2 = (ArrayList) hashMap2.get(p02);
                int size2 = arrayList2.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj = arrayList2.get(i8);
                    i8++;
                    p02.g((W2) obj);
                }
            }
            int size3 = arrayList.size();
            int i9 = 0;
            while (i9 < size3) {
                Object obj2 = arrayList.get(i9);
                i9++;
                View view = (View) obj2;
                cellLayout2.removeViewInLayout(view);
                if (view instanceof InterfaceC1640q0) {
                    this.f17489d1.f17978l.remove((InterfaceC1640q0) view);
                }
            }
            if (arrayList.size() > 0) {
                shortcutsAndWidgets.requestLayout();
                shortcutsAndWidgets.invalidate();
            }
        }
        t1();
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    @Override // g3.InterfaceC1770c
    public final void q(boolean z5) {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((CellLayout) getChildAt(i6)).n(2, z5);
        }
        Launcher launcher = this.f17487b1;
        if (z5) {
            setOnClickListener(null);
        } else {
            setOnClickListener(launcher);
        }
        launcher.getHotseat().getLayout().n(2, z5);
    }

    public final void q1(HashSet hashSet, com.luutinhit.launcher6.compat.q qVar) {
        Objects.toString(hashSet);
        Objects.toString(qVar);
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        ArrayList<CellLayout> workspaceAndHotseatCellLayouts = getWorkspaceAndHotseatCellLayouts();
        int size = workspaceAndHotseatCellLayouts.size();
        int i6 = 0;
        while (i6 < size) {
            CellLayout cellLayout = workspaceAndHotseatCellLayouts.get(i6);
            i6++;
            V2 shortcutsAndWidgets = cellLayout.getShortcutsAndWidgets();
            int childCount = shortcutsAndWidgets.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                hashSet2.add((AbstractC1584i1) shortcutsAndWidgets.getChildAt(i7).getTag());
            }
        }
        LauncherModel.i(hashSet2, new g2.e(hashSet, qVar, hashSet3, 22));
        p1(hashSet3, qVar);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public final boolean r() {
        return this.f17487b1.getDeviceProfile().f17796a.f18278b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r1(View view) {
        Objects.toString(view);
        CellLayout U0 = U0(view);
        if (U0 != null) {
            U0.removeView(view);
        } else {
            WeakReference weakReference = T1.f17362h;
        }
        if (view instanceof InterfaceC1640q0) {
            this.f17489d1.f17978l.remove((InterfaceC1640q0) view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0100, code lost:
    
        if (r1 != false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016e  */
    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(C1636p0 c1636p0) {
        View view;
        Launcher launcher;
        C1636p0 c1636p02;
        RunnableC1672y1 runnableC1672y1;
        int i6;
        View view2;
        View view3;
        int i7;
        boolean z5;
        long j6;
        long R02;
        int i8;
        int i9;
        float f6;
        CellLayout cellLayout;
        int i10;
        int i11;
        boolean z6;
        long j7;
        CellLayout cellLayout2;
        char c6;
        AbstractC1584i1 abstractC1584i1;
        AbstractC1584i1 abstractC1584i12;
        C1553a2 c1553a2;
        AppWidgetProviderInfo appWidgetInfo;
        int i12;
        int i13;
        long j8;
        AbstractC1584i1 abstractC1584i13;
        View createShortcut;
        AbstractC1584i1 abstractC1584i14;
        CellLayout cellLayout3;
        AbstractC1584i1 abstractC1584i15;
        int i14;
        boolean z7;
        AbstractC1584i1 abstractC1584i16;
        long j9;
        AbstractC1584i1 abstractC1584i17;
        CellLayout cellLayout4;
        boolean z8;
        int i15;
        boolean z9;
        AppWidgetHostView appWidgetHostView;
        int i16;
        C1561c2 c1561c2;
        int i17;
        int i18;
        boolean z10;
        int i19;
        boolean z12;
        boolean y12;
        Workspace workspace = this;
        float f7 = workspace.f17448D1;
        int i20 = 1;
        Objects.toString(c1636p0);
        workspace.f17492g1 = c1636p0.a(workspace.f17492g1);
        CellLayout cellLayout5 = workspace.f17486a1;
        Launcher launcher2 = workspace.f17487b1;
        if (cellLayout5 != null) {
            if (launcher2.isHotseatLayout(cellLayout5)) {
                workspace.j1(launcher2.getHotseat(), workspace.f17492g1);
            } else {
                i1(cellLayout5, workspace.f17492g1, null);
            }
        }
        if (c1636p0.f19059h != workspace) {
            float[] fArr = workspace.f17492g1;
            int[] iArr = {(int) fArr[0], (int) fArr[1]};
            Object obj = c1636p0.g;
            Objects.toString(obj);
            Objects.toString(cellLayout5);
            Objects.toString(c1636p0);
            n3 n3Var = new n3(workspace, i20);
            AbstractC1584i1 abstractC1584i18 = (AbstractC1584i1) obj;
            int i21 = abstractC1584i18.f18363q;
            int i22 = abstractC1584i18.f18364r;
            J j10 = workspace.f17464M0;
            if (j10 != null) {
                i21 = j10.f17067d;
                i22 = j10.e;
            }
            int i23 = i22;
            int i24 = i21;
            if (launcher2.isHotseatLayout(cellLayout5)) {
                j8 = -101;
            } else {
                j8 = -100;
            }
            long R03 = workspace.R0(cellLayout5);
            if (!launcher2.isHotseatLayout(cellLayout5) && R03 != workspace.V0(workspace.f17254s) && workspace.f17496n1 != t3.f19138n) {
                workspace.o0(workspace.T0(R03), 950);
            }
            if (abstractC1584i18 instanceof Q2) {
                Q2 q22 = (Q2) obj;
                if (q22.f18358l == 1) {
                    abstractC1584i15 = abstractC1584i18;
                    i14 = 2;
                    int[] O02 = O0(iArr[0], iArr[1], i24, i23, cellLayout5, workspace.f17468O0);
                    cellLayout3 = cellLayout5;
                    workspace.f17468O0 = O02;
                    float[] fArr2 = workspace.f17492g1;
                    float t5 = cellLayout3.t(fArr2[0], fArr2[1], O02);
                    AbstractC1584i1 abstractC1584i19 = (AbstractC1584i1) c1636p0.g;
                    int[] iArr2 = workspace.f17468O0;
                    Objects.toString(abstractC1584i19);
                    Objects.toString(cellLayout3);
                    V2 v22 = cellLayout3.f16637M;
                    if (t5 > f7) {
                        z12 = false;
                    } else {
                        z12 = workspace.z1(v22.e(iArr2[0], iArr2[1]), abstractC1584i19, true);
                    }
                    if (!z12) {
                        Object obj2 = c1636p0.g;
                        int[] iArr3 = workspace.f17468O0;
                        Objects.toString(obj2);
                        Objects.toString(cellLayout3);
                        if (t5 > f7) {
                            y12 = false;
                        } else {
                            y12 = y1(v22.e(iArr3[0], iArr3[1]), obj2);
                        }
                    }
                    z7 = false;
                    abstractC1584i16 = (AbstractC1584i1) c1636p0.g;
                    if (!z7) {
                        int i25 = abstractC1584i16.f18363q;
                        int i26 = abstractC1584i16.f18364r;
                        int i27 = abstractC1584i16.f18365s;
                        if (i27 > 0 && (i19 = abstractC1584i16.f18366t) > 0) {
                            i17 = i27;
                            i18 = i19;
                        } else {
                            i17 = i25;
                            i18 = i26;
                        }
                        int[] iArr4 = new int[i14];
                        float[] fArr3 = workspace.f17492g1;
                        abstractC1584i17 = abstractC1584i15;
                        j9 = R03;
                        cellLayout4 = cellLayout3;
                        workspace.f17468O0 = cellLayout4.B((int) fArr3[0], (int) fArr3[1], i17, i18, abstractC1584i17.f18363q, abstractC1584i17.f18364r, null, workspace.f17468O0, iArr4, 3);
                        int i28 = iArr4[0];
                        if (i28 == abstractC1584i16.f18363q && iArr4[1] == abstractC1584i16.f18364r) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        abstractC1584i16.f18363q = i28;
                        abstractC1584i16.f18364r = iArr4[1];
                        z8 = z10;
                    } else {
                        j9 = R03;
                        abstractC1584i17 = abstractC1584i15;
                        cellLayout4 = cellLayout3;
                        z8 = false;
                    }
                    m3 m3Var = new m3(workspace, q22, j8, j9, abstractC1584i16);
                    i15 = q22.f18358l;
                    if (i15 == 4 && i15 != 5) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    if (!z9) {
                        appWidgetHostView = ((B3.c) q22).f539E;
                    } else {
                        appWidgetHostView = null;
                    }
                    if (appWidgetHostView != null && z8) {
                        ViewOnKeyListenerC1570f.d(abstractC1584i16.f18363q, abstractC1584i16.f18364r, appWidgetHostView, launcher2);
                    }
                    if (!z9 && (c1561c2 = ((B3.c) q22).f538D) != null && ((AppWidgetProviderInfo) c1561c2).configure != null) {
                        i16 = 1;
                    } else {
                        i16 = 0;
                    }
                    z0(abstractC1584i17, cellLayout4, c1636p0.f19058f, m3Var, i16, appWidgetHostView);
                    return;
                }
                cellLayout3 = cellLayout5;
                abstractC1584i15 = abstractC1584i18;
                i14 = 2;
                z7 = true;
                abstractC1584i16 = (AbstractC1584i1) c1636p0.g;
                if (!z7) {
                }
                m3 m3Var2 = new m3(workspace, q22, j8, j9, abstractC1584i16);
                i15 = q22.f18358l;
                if (i15 == 4) {
                }
                z9 = true;
                if (!z9) {
                }
                if (appWidgetHostView != null) {
                    ViewOnKeyListenerC1570f.d(abstractC1584i16.f18363q, abstractC1584i16.f18364r, appWidgetHostView, launcher2);
                }
                if (!z9) {
                }
                i16 = 0;
                z0(abstractC1584i17, cellLayout4, c1636p0.f19058f, m3Var2, i16, appWidgetHostView);
                return;
            }
            int i29 = abstractC1584i18.f18358l;
            if (i29 != 0 && i29 != 1) {
                if (i29 == 2) {
                    createShortcut = FolderIcon.m0(launcher2, cellLayout5, (P0) abstractC1584i18, workspace.f17488c1);
                    abstractC1584i14 = abstractC1584i18;
                } else {
                    throw new IllegalStateException("Unknown item type: " + abstractC1584i18.f18358l);
                }
            } else {
                if (abstractC1584i18.f18359m == -1 && (abstractC1584i18 instanceof C1558c)) {
                    abstractC1584i13 = ((C1558c) abstractC1584i18).i();
                } else {
                    abstractC1584i13 = abstractC1584i18;
                }
                createShortcut = launcher2.createShortcut(cellLayout5, (W2) abstractC1584i13);
                abstractC1584i14 = abstractC1584i13;
            }
            View view4 = createShortcut;
            int[] O03 = O0(iArr[0], iArr[1], i24, i23, cellLayout5, workspace.f17468O0);
            workspace.f17468O0 = O03;
            float[] fArr4 = workspace.f17492g1;
            float t6 = cellLayout5.t(fArr4[0], fArr4[1], O03);
            c1636p0.f19061j = n3Var;
            if (!workspace.I0(view4, j8, cellLayout5, workspace.f17468O0, t6, true, c1636p0.f19058f, n3Var) && !workspace.y0(view4, cellLayout5, workspace.f17468O0, t6, c1636p0, true)) {
                float[] fArr5 = workspace.f17492g1;
                int[] B5 = cellLayout5.B((int) fArr5[0], (int) fArr5[1], 1, 1, 1, 1, null, workspace.f17468O0, null, 3);
                workspace.f17468O0 = B5;
                LauncherModel.d(workspace.f17487b1, abstractC1584i14, j8, R03, B5[0], B5[1]);
                AbstractC1584i1 abstractC1584i110 = abstractC1584i14;
                int[] iArr5 = workspace.f17468O0;
                int i30 = iArr5[0];
                int i31 = iArr5[1];
                int i32 = abstractC1584i110.f18363q;
                int i33 = abstractC1584i110.f18364r;
                Objects.toString(view4);
                workspace.x0(view4, j8, R03, i30, i31, i32, i33, false, false);
                cellLayout5.z(view4);
                cellLayout5.getShortcutsAndWidgets().g(view4);
                if (c1636p0.f19058f != null) {
                    workspace.setFinalTransitionTransform(cellLayout5);
                    launcher2.getDragLayer().animateViewIntoPosition(c1636p0.f19058f, view4, n3Var, workspace);
                    Objects.toString(cellLayout5);
                    return;
                }
                return;
            }
            return;
        }
        J j11 = workspace.f17464M0;
        if (j11 != null) {
            View view5 = j11.f17064a;
            if (cellLayout5 != null && !c1636p0.f19062k) {
                if (workspace.U0(view5) != cellLayout5) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean isHotseatLayout = launcher2.isHotseatLayout(cellLayout5);
                if (isHotseatLayout) {
                    j6 = -101;
                } else {
                    j6 = -100;
                }
                if (workspace.f17468O0[0] < 0) {
                    R02 = workspace.f17464M0.f17068f;
                } else {
                    R02 = workspace.R0(cellLayout5);
                }
                long j12 = R02;
                J j13 = workspace.f17464M0;
                if (j13 != null) {
                    i8 = j13.f17067d;
                } else {
                    i8 = 1;
                }
                if (j13 != null) {
                    i9 = j13.e;
                } else {
                    i9 = 1;
                }
                float[] fArr6 = workspace.f17492g1;
                int[] O04 = O0((int) fArr6[0], (int) fArr6[1], i8, i9, cellLayout5, workspace.f17468O0);
                workspace.f17468O0 = O04;
                float[] fArr7 = workspace.f17492g1;
                float t7 = cellLayout5.t(fArr7[0], fArr7[1], O04);
                if (!workspace.f17500r1) {
                    f6 = t7;
                    cellLayout = cellLayout5;
                    i10 = 2;
                    if (workspace.I0(view5, j6, cellLayout, workspace.f17468O0, f6, false, c1636p0.f19058f, null)) {
                        return;
                    }
                } else {
                    f6 = t7;
                    cellLayout = cellLayout5;
                    i10 = 2;
                }
                CellLayout cellLayout6 = cellLayout;
                if (!workspace.y0(view5, cellLayout6, workspace.f17468O0, f6, c1636p0, false)) {
                    AbstractC1584i1 abstractC1584i111 = (AbstractC1584i1) c1636p0.g;
                    int i34 = abstractC1584i111.f18363q;
                    int i35 = abstractC1584i111.f18364r;
                    int i36 = abstractC1584i111.f18365s;
                    if (i36 > 0 && (i13 = abstractC1584i111.f18366t) > 0) {
                        i34 = i36;
                        i11 = i13;
                    } else {
                        i11 = i35;
                    }
                    int[] iArr6 = new int[i10];
                    float[] fArr8 = workspace.f17492g1;
                    int[] B6 = cellLayout6.B((int) fArr8[0], (int) fArr8[1], i34, i11, i8, i9, view5, workspace.f17468O0, iArr6, 2);
                    workspace.f17468O0 = B6;
                    if (B6[0] >= 0 && B6[1] >= 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6 && (view5 instanceof AppWidgetHostView) && ((i12 = iArr6[0]) != abstractC1584i111.f18363q || iArr6[1] != abstractC1584i111.f18364r)) {
                        abstractC1584i111.f18363q = i12;
                        int i37 = iArr6[1];
                        abstractC1584i111.f18364r = i37;
                        ViewOnKeyListenerC1570f.d(i12, i37, (AppWidgetHostView) view5, launcher2);
                    }
                    if (workspace.V0(workspace.f17254s) != j12 && !isHotseatLayout) {
                        int T02 = workspace.T0(j12);
                        workspace.n0(T02);
                        i6 = T02;
                    } else {
                        i6 = -1;
                    }
                    if (z6) {
                        AbstractC1584i1 abstractC1584i112 = (AbstractC1584i1) view5.getTag();
                        if (z5) {
                            CellLayout U0 = workspace.U0(view5);
                            if (U0 != null) {
                                U0.removeView(view5);
                            } else {
                                WeakReference weakReference = T1.f17362h;
                            }
                            int[] iArr7 = workspace.f17468O0;
                            int i38 = iArr7[0];
                            int i39 = iArr7[1];
                            j7 = j12;
                            int i40 = abstractC1584i112.f18363q;
                            int i41 = abstractC1584i112.f18364r;
                            Objects.toString(view5);
                            c1636p02 = c1636p0;
                            launcher = launcher2;
                            cellLayout2 = cellLayout6;
                            c6 = 0;
                            abstractC1584i1 = abstractC1584i111;
                            workspace.x0(view5, j6, j7, i38, i39, i40, i41, false, false);
                            view = view5;
                        } else {
                            c1636p02 = c1636p0;
                            j7 = j12;
                            launcher = launcher2;
                            cellLayout2 = cellLayout6;
                            c6 = 0;
                            view = view5;
                            abstractC1584i1 = abstractC1584i111;
                        }
                        L l2 = (L) view.getLayoutParams();
                        int[] iArr8 = workspace.f17468O0;
                        int i42 = iArr8[c6];
                        l2.f17101c = i42;
                        l2.f17099a = i42;
                        int i43 = iArr8[1];
                        l2.f17102d = i43;
                        l2.f17100b = i43;
                        l2.f17103f = abstractC1584i1.f18363q;
                        l2.g = abstractC1584i1.f18364r;
                        l2.f17104h = true;
                        if (j6 != -101 && (view instanceof C1553a2) && (appWidgetInfo = (c1553a2 = (C1553a2) view).getAppWidgetInfo()) != null && appWidgetInfo.resizeMode != 0 && !c1636p02.f19060i) {
                            abstractC1584i12 = abstractC1584i112;
                            workspace = this;
                            runnableC1672y1 = new RunnableC1672y1(21, workspace, new F1.c(this, abstractC1584i12, c1553a2, cellLayout2, 18, false));
                        } else {
                            abstractC1584i12 = abstractC1584i112;
                            runnableC1672y1 = null;
                        }
                        LauncherModel.t(workspace.f17487b1, abstractC1584i12, j6, j7, l2.f17099a, l2.f17100b, abstractC1584i1.f18363q, abstractC1584i1.f18364r);
                    } else {
                        c1636p02 = c1636p0;
                        view = view5;
                        launcher = launcher2;
                        L l5 = (L) view.getLayoutParams();
                        int[] iArr9 = workspace.f17468O0;
                        iArr9[0] = l5.f17099a;
                        iArr9[1] = l5.f17100b;
                        ((CellLayout) view.getParent().getParent()).w(view);
                        runnableC1672y1 = null;
                    }
                } else {
                    return;
                }
            } else {
                view = view5;
                launcher = launcher2;
                c1636p02 = c1636p0;
                runnableC1672y1 = null;
                i6 = -1;
            }
            CellLayout cellLayout7 = (CellLayout) view.getParent().getParent();
            RunnableC1672y1 runnableC1672y12 = new RunnableC1672y1(22, workspace, runnableC1672y1);
            workspace.f17497o1 = true;
            if (c1636p02.f19058f.f19039r) {
                int i44 = ((AbstractC1584i1) view.getTag()).f18358l;
                if (i44 != 4 && i44 != 5) {
                    if (i6 < 0) {
                        i7 = -1;
                    } else {
                        i7 = Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT;
                    }
                    view3 = view;
                    launcher.getDragLayer().animateViewIntoPosition(c1636p02.f19058f, view3, i7, runnableC1672y12, this);
                } else {
                    view3 = view;
                    launcher.getDragLayer().animateViewIntoPosition(c1636p02.f19058f, view3, Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT, runnableC1672y12, this);
                }
                view2 = view3;
            } else {
                view2 = view;
                c1636p02.f19063l = false;
                view2.setVisibility(0);
            }
            cellLayout7.z(view2);
        }
    }

    public final void s1(int i6) {
        if (this.f17462K1 != null && i6 >= 0 && i6 < getChildCount()) {
            this.L1.add(Integer.valueOf(i6));
            CellLayout cellLayout = (CellLayout) getChildAt(i6);
            if (cellLayout != null) {
                SparseArray sparseArray = this.f17462K1;
                Objects.toString(sparseArray);
                try {
                    cellLayout.dispatchRestoreInstanceState(sparseArray);
                } catch (Exception unused) {
                    WeakReference weakReference = T1.f17362h;
                }
            }
        }
    }

    public void setAddNewPageOnDrag(boolean z5) {
        this.f17463L0 = z5;
    }

    public void setCurrentDragOverlappingLayout(CellLayout cellLayout) {
        Objects.toString(cellLayout);
        CellLayout cellLayout2 = this.f17485Z0;
        if (cellLayout2 != null) {
            cellLayout2.setIsDragOverlapping(false);
        }
        this.f17485Z0 = cellLayout;
        if (cellLayout != null) {
            cellLayout.setIsDragOverlapping(true);
        }
        invalidate();
    }

    public void setCurrentDropLayout(CellLayout cellLayout) {
        Objects.toString(cellLayout);
        CellLayout cellLayout2 = this.f17484Y0;
        if (cellLayout2 != null) {
            cellLayout2.G();
            CellLayout cellLayout3 = this.f17484Y0;
            if (cellLayout3.f16636L) {
                cellLayout3.f16636L = false;
            }
            int[] iArr = cellLayout3.f16635K;
            iArr[1] = -1;
            iArr[0] = -1;
            cellLayout3.G();
            cellLayout3.setIsDragOverlapping(false);
        }
        this.f17484Y0 = cellLayout;
        if (cellLayout != null) {
            cellLayout.f16636L = true;
        }
        D0(true);
        C0();
        if (-1 == this.f17469P0 && -1 == this.f17471Q0) {
            return;
        }
        this.f17469P0 = -1;
        this.f17471Q0 = -1;
        setDragMode(0);
    }

    public void setCurrentPageAfterCustomContentSync(int i6) {
        a(true);
        if (getChildCount() == 0) {
            this.f17254s = 0;
            this.f17259v = -1;
            this.f17479V0 = -1.0f;
            this.f17453G0 = -1;
            this.f17222Q = true;
            this.f17221P = true;
            return;
        }
        int v02 = v0(i6);
        this.f17479V0 = -1.0f;
        this.f17453G0 = -1;
        this.f17222Q = true;
        this.f17221P = true;
        this.f17254s = v02;
        this.f17259v = -1;
        if (!c1(V0(v02))) {
            Launcher launcher = this.f17487b1;
            if (launcher.getHotseat() != null) {
                launcher.getHotseat().setTranslationX(0.0f);
            }
            if (getPageIndicator() != null) {
                getPageIndicator().setTranslationX(0.0f);
            }
        }
        W();
        u0();
        requestLayout();
        invalidate();
    }

    public void setDragMode(int i6) {
        if (i6 != this.f17456H1) {
            if (i6 == 0) {
                B0();
                D0(false);
                C0();
            } else if (i6 == 2) {
                D0(true);
                C0();
            } else if (i6 == 1) {
                B0();
                D0(true);
            } else if (i6 == 3) {
                B0();
                C0();
            }
            this.f17456H1 = i6;
        }
    }

    public void setFinalTransitionTransform(CellLayout cellLayout) {
        Objects.toString(cellLayout);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        Objects.toString(rect);
        Rect rect2 = this.f17255s0;
        rect2.set(rect);
        CellLayout W02 = W0(-301L);
        if (W02 != null && W02.getShortcutsAndWidgets() != null) {
            KeyEvent.Callback childAt = W02.getShortcutsAndWidgets().getChildAt(0);
            if (childAt instanceof InterfaceC1564d1) {
                ((InterfaceC1564d1) childAt).setInsets(rect2);
            }
        }
        CellLayout W03 = W0(-302L);
        if (W03 != null && W03.getShortcutsAndWidgets() != null) {
            KeyEvent.Callback childAt2 = W03.getShortcutsAndWidgets().getChildAt(0);
            if (childAt2 instanceof InterfaceC1564d1) {
                ((InterfaceC1564d1) childAt2).setInsets(rect2);
            }
        }
    }

    public void setLauncherOverlay(O1 o12) {
        Objects.toString(o12);
        float min = Math.min(1.0f, Math.max(0.0f, 0.0f) / 1.0f);
        float interpolation = 1.0f - this.f17477T1.getInterpolation(min);
        Launcher launcher = this.f17487b1;
        float measuredWidth = launcher.getDragLayer().getMeasuredWidth() * min * 1.0f;
        if (this.f17257t0) {
            measuredWidth = -measuredWidth;
        }
        this.f17470P1 = measuredWidth;
        PageIndicatorSpotlight pageIndicator = getPageIndicator();
        if (pageIndicator != null) {
            pageIndicator.setTranslationX(measuredWidth);
            pageIndicator.setAlpha(interpolation);
        }
        View childAt = getChildAt(getCurrentPage());
        if (childAt != null) {
            childAt.setTranslationX(measuredWidth);
            childAt.setAlpha(interpolation);
        }
        Hotseat hotseat = launcher.getHotseat();
        if (hotseat != null) {
            hotseat.setTranslationX(measuredWidth);
            hotseat.setAlpha(interpolation);
        }
        if (measuredWidth == 0.0f) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt2 = getChildAt(childCount);
                if (childAt2 != null) {
                    childAt2.setTranslationX(0.0f);
                    childAt2.setAlpha(interpolation);
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.O2, android.view.View
    public void setScaleX(float f6) {
        super.setScaleX(f6);
        w1(getTranslationY());
    }

    @Override // com.luutinhit.launcher6.O2, android.view.View
    public void setScaleY(float f6) {
        super.setScaleY(f6);
        w1(getTranslationY());
    }

    public void setState(t3 t3Var) {
        this.f17496n1 = t3Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f6) {
        super.setTranslationY(f6);
        w1(f6);
    }

    public void setup(C1563d0 c1563d0) {
        Objects.toString(c1563d0);
        g2.e eVar = new g2.e(21, false);
        eVar.f21499n = this.f17487b1;
        RunnableC1550a runnableC1550a = new RunnableC1550a();
        eVar.f21497l = runnableC1550a;
        runnableC1550a.f17546n = eVar;
        this.f17494k1 = eVar;
        this.f17489d1 = c1563d0;
        v1(false);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1624m0
    public final boolean t() {
        return true;
    }

    public final void t1() {
        ArrayList arrayList;
        Launcher launcher = this.f17487b1;
        if (launcher.isWorkspaceLoading()) {
            Launcher.addDumpLog("Workspace", "    - workspace loading, skip", true);
            return;
        }
        if (this.f17231c0) {
            this.f17499q1 = true;
            return;
        }
        int nextPage = getNextPage();
        ArrayList arrayList2 = new ArrayList();
        w3.Q q5 = this.f17455H0;
        int size = q5.size();
        for (int i6 = 0; i6 < size; i6++) {
            long keyAt = q5.keyAt(i6);
            CellLayout cellLayout = (CellLayout) q5.valueAt(i6);
            if (keyAt >= 0 && cellLayout.getShortcutsAndWidgets().getChildCount() == 0) {
                arrayList2.add(Long.valueOf(keyAt));
            }
        }
        C1771d c1771d = T1.b().f17369f;
        int numRightCustomPages = getNumRightCustomPages() + getNumLeftCustomPages() + 1;
        int size2 = arrayList2.size();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            arrayList = this.f17457I0;
            if (i8 >= size2) {
                break;
            }
            Object obj = arrayList2.get(i8);
            i8++;
            Long l2 = (Long) obj;
            CellLayout cellLayout2 = (CellLayout) q5.get(l2.longValue());
            q5.remove(l2.longValue());
            arrayList.remove(l2);
            if (getChildCount() > numRightCustomPages) {
                if (indexOfChild(cellLayout2) < nextPage) {
                    i7++;
                }
                if (c1771d != null && c1771d.f21515m != null) {
                    cellLayout2.n(2, false);
                }
                removeView(cellLayout2);
            } else {
                this.f17459J0 = null;
                q5.put(-201L, cellLayout2);
                arrayList.add(-201L);
            }
            x1();
        }
        if (!arrayList2.isEmpty()) {
            launcher.getModel().getClass();
            LauncherModel.I(launcher, arrayList);
        }
        if (!arrayList2.isEmpty() && i7 >= 0) {
            setCurrentPage(Math.max(getFirstNormalPageIndex(), Math.min(nextPage - i7, getLastNormalPageIndex())));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a7, code lost:
    
        if (r3 != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cd, code lost:
    
        if (r1 != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010e, code lost:
    
        if (r12 != false) goto L55;
     */
    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(C1636p0 c1636p0) {
        CellLayout cellLayout;
        t3 t3Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean y12;
        boolean z12;
        Objects.toString(c1636p0);
        CellLayout cellLayout2 = this.f17486a1;
        boolean z5 = true;
        if (c1636p0.f19059h != this) {
            if (cellLayout2 == null || ((t3Var = this.f17496n1) != t3.f19136l && t3Var != t3.f19138n)) {
                return false;
            }
            this.f17492g1 = c1636p0.a(this.f17492g1);
            Launcher launcher = this.f17487b1;
            if (launcher.isHotseatLayout(cellLayout2)) {
                j1(launcher.getHotseat(), this.f17492g1);
            } else {
                i1(cellLayout2, this.f17492g1, null);
            }
            J j6 = this.f17464M0;
            if (j6 != null) {
                i6 = j6.f17067d;
                i7 = j6.e;
            } else {
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) c1636p0.g;
                i6 = abstractC1584i1.f18363q;
                i7 = abstractC1584i1.f18364r;
            }
            int i10 = i7;
            int i11 = i6;
            Object obj = c1636p0.g;
            if (obj instanceof B3.c) {
                B3.c cVar = (B3.c) obj;
                int i12 = cVar.f18365s;
                i8 = cVar.f18366t;
                i9 = i12;
            } else {
                i8 = i10;
                i9 = i11;
            }
            float[] fArr = this.f17492g1;
            int[] O02 = O0((int) fArr[0], (int) fArr[1], i9, i8, cellLayout2, this.f17468O0);
            this.f17468O0 = O02;
            float[] fArr2 = this.f17492g1;
            float t5 = cellLayout2.t(fArr2[0], fArr2[1], O02);
            boolean z6 = this.f17444B1;
            V2 v22 = cellLayout2.f16637M;
            if (z6) {
                AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) c1636p0.g;
                int[] iArr = this.f17468O0;
                Objects.toString(abstractC1584i12);
                Objects.toString(cellLayout2);
                if (t5 > this.f17448D1) {
                    z12 = false;
                } else {
                    z12 = z1(v22.e(iArr[0], iArr[1]), abstractC1584i12, true);
                }
            }
            if (this.f17446C1) {
                Object obj2 = c1636p0.g;
                int[] iArr2 = this.f17468O0;
                Objects.toString(obj2);
                Objects.toString(cellLayout2);
                if (t5 > this.f17448D1) {
                    y12 = false;
                } else {
                    y12 = y1(v22.e(iArr2[0], iArr2[1]), obj2);
                }
            }
            float[] fArr3 = this.f17492g1;
            int i13 = (int) fArr3[0];
            int i14 = (int) fArr3[1];
            cellLayout = cellLayout2;
            int[] B5 = cellLayout.B(i13, i14, i9, i8, i11, i10, null, this.f17468O0, new int[2], 4);
            this.f17468O0 = B5;
            if (B5[0] < 0 || B5[1] < 0) {
                boolean isHotseatLayout = launcher.isHotseatLayout(cellLayout);
                if (this.f17468O0 != null && isHotseatLayout) {
                    Hotseat hotseat = launcher.getHotseat();
                    int[] iArr3 = this.f17468O0;
                    int i15 = iArr3[0];
                    int i16 = iArr3[1];
                    hotseat.getClass();
                    if (i15 != hotseat.f17040Y0) {
                        z5 = false;
                    }
                }
                launcher.showOutOfSpaceMessage(isHotseatLayout);
                return false;
            }
        } else {
            cellLayout = cellLayout2;
        }
        if (R0(cellLayout) == -201) {
            F0();
        }
        return true;
    }

    public final void u1() {
        t3 t3Var;
        int i6;
        boolean z5 = f3.f18258k;
        t3 t3Var2 = t3.f19136l;
        int i7 = 0;
        if (z5) {
            int pageCount = getPageCount();
            int numLeftCustomPages = getNumLeftCustomPages();
            int numRightCustomPages = pageCount - getNumRightCustomPages();
            while (true) {
                t3Var = t3.f19140p;
                if (numLeftCustomPages >= numRightCustomPages) {
                    break;
                }
                CellLayout cellLayout = (CellLayout) getChildAt(numLeftCustomPages);
                Objects.toString(cellLayout);
                t3 t3Var3 = this.f17496n1;
                if (t3Var3 == t3Var) {
                    cellLayout.setImportantForAccessibility(1);
                    cellLayout.getShortcutsAndWidgets().setImportantForAccessibility(4);
                    cellLayout.setContentDescription(S0(numLeftCustomPages));
                    if (this.R1 == null) {
                        this.R1 = new C1772e(this);
                    }
                    cellLayout.setAccessibilityDelegate(this.R1);
                } else {
                    if (t3Var3 == t3Var2) {
                        i6 = 0;
                    } else {
                        i6 = 4;
                    }
                    cellLayout.setImportantForAccessibility(2);
                    cellLayout.getShortcutsAndWidgets().setImportantForAccessibility(i6);
                    cellLayout.setContentDescription(null);
                    cellLayout.setAccessibilityDelegate(null);
                }
                numLeftCustomPages++;
            }
            t3 t3Var4 = this.f17496n1;
            if (t3Var4 != t3Var2 && t3Var4 != t3Var) {
                i7 = 4;
            }
            setImportantForAccessibility(i7);
            return;
        }
        if (this.f17496n1 != t3Var2) {
            i7 = 4;
        }
        setImportantForAccessibility(i7);
    }

    public final void v1(boolean z5) {
        boolean z6;
        boolean z7;
        if (this.f17496n1 != t3.f19140p) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (!Launcher.isUseLiquidGlass && !w3.M.K() && (z5 || z6 || this.f17497o1 || this.f17231c0)) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7 != this.f17498p1) {
            this.f17498p1 = z7;
            this.f17449E0 = -1;
            this.f17451F0 = -1;
            this.f17453G0 = -1;
            if (z7) {
                P(this.f17502t1);
                int[] iArr = this.f17502t1;
                L0(iArr[0], iArr[1]);
            } else {
                for (int i6 = 0; i6 < getPageCount(); i6++) {
                    ((CellLayout) getChildAt(i6)).o(false);
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.b3
    public final void w(boolean z5) {
        this.f17467N1 = false;
        this.O1 = z5;
        E0 e02 = this.f17465M1;
        if (e02 != null) {
            e02.run();
        }
    }

    public final void w0() {
        int childCount;
        if (!this.f17455H0.e(-201L)) {
            if (Z0()) {
                childCount = getChildCount() - 1;
            } else {
                childCount = getChildCount();
            }
            b1(childCount, -201L);
        }
    }

    public final void w1(float f6) {
        int childCount = getChildCount();
        if (childCount > 0) {
            int[] iArr = this.f17502t1;
            P(iArr);
            int max = Math.max(0, iArr[0]);
            int i6 = childCount - 1;
            int min = Math.min(i6, iArr[1]);
            if (max > min) {
                int currentPage = getCurrentPage();
                max = Math.max(0, currentPage - 1);
                min = Math.min(i6, currentPage + 1);
            }
            while (max <= min) {
                View childAt = getChildAt(max);
                if (childAt instanceof CellLayout) {
                    ((CellLayout) childAt).getShortcutsAndWidgets().r(f6);
                }
                max++;
            }
        }
    }

    @Override // g3.InterfaceC1770c
    public final void x(J j6, boolean z5) {
        Objects.toString(j6);
        View view = j6.f17064a;
        if (!view.isInTouchMode()) {
            return;
        }
        this.f17464M0 = j6;
        if (view instanceof FolderIcon) {
            ((FolderIcon) view).setVisibilityGlassBackground(false);
        }
        view.setVisibility(4);
        CellLayout cellLayout = (CellLayout) view.getParent().getParent();
        cellLayout.getClass();
        Objects.toString(view);
        cellLayout.x(view);
        Objects.toString(view);
        Objects.toString(this);
        A0(view, new Point(), this, z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0086 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:45:0x0010, B:7:0x002c, B:9:0x0041, B:11:0x0049, B:12:0x007e, B:14:0x0086, B:17:0x009a, B:18:0x009c, B:22:0x00bb, B:24:0x00c3, B:25:0x00e5, B:27:0x00e9, B:28:0x00f1, B:30:0x00f5, B:35:0x008c, B:36:0x005a, B:38:0x0066, B:40:0x006a, B:41:0x0070, B:42:0x00ff, B:43:0x0106), top: B:44:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c3 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:45:0x0010, B:7:0x002c, B:9:0x0041, B:11:0x0049, B:12:0x007e, B:14:0x0086, B:17:0x009a, B:18:0x009c, B:22:0x00bb, B:24:0x00c3, B:25:0x00e5, B:27:0x00e9, B:28:0x00f1, B:30:0x00f5, B:35:0x008c, B:36:0x005a, B:38:0x0066, B:40:0x006a, B:41:0x0070, B:42:0x00ff, B:43:0x0106), top: B:44:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e9 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:45:0x0010, B:7:0x002c, B:9:0x0041, B:11:0x0049, B:12:0x007e, B:14:0x0086, B:17:0x009a, B:18:0x009c, B:22:0x00bb, B:24:0x00c3, B:25:0x00e5, B:27:0x00e9, B:28:0x00f1, B:30:0x00f5, B:35:0x008c, B:36:0x005a, B:38:0x0066, B:40:0x006a, B:41:0x0070, B:42:0x00ff, B:43:0x0106), top: B:44:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f5 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:45:0x0010, B:7:0x002c, B:9:0x0041, B:11:0x0049, B:12:0x007e, B:14:0x0086, B:17:0x009a, B:18:0x009c, B:22:0x00bb, B:24:0x00c3, B:25:0x00e5, B:27:0x00e9, B:28:0x00f1, B:30:0x00f5, B:35:0x008c, B:36:0x005a, B:38:0x0066, B:40:0x006a, B:41:0x0070, B:42:0x00ff, B:43:0x0106), top: B:44:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:45:0x0010, B:7:0x002c, B:9:0x0041, B:11:0x0049, B:12:0x007e, B:14:0x0086, B:17:0x009a, B:18:0x009c, B:22:0x00bb, B:24:0x00c3, B:25:0x00e5, B:27:0x00e9, B:28:0x00f1, B:30:0x00f5, B:35:0x008c, B:36:0x005a, B:38:0x0066, B:40:0x006a, B:41:0x0070, B:42:0x00ff, B:43:0x0106), top: B:44:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0(View view, long j6, long j7, int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
        CellLayout W02;
        int i10;
        int i11;
        ViewGroup.LayoutParams layoutParams;
        L l2;
        int viewIdForItem;
        boolean z7;
        int i12;
        L l5;
        Objects.toString(view);
        if (j6 == -100) {
            try {
                if (W0(j7) == null) {
                    return;
                }
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        if (j7 != -201) {
            Launcher launcher = this.f17487b1;
            if (j6 == -101) {
                W02 = launcher.getHotseat().getLayout();
                view.setOnKeyListener(new S0(1));
                if (view instanceof FolderIcon) {
                    ((FolderIcon) view).setTextVisible(false);
                }
                if (z6) {
                    i10 = (int) j7;
                    launcher.getHotseat().getClass();
                    launcher.getHotseat().getClass();
                    i11 = 0;
                    layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof L) {
                        l2 = new L(i10, i11, i8, i9);
                    } else {
                        l2 = (L) layoutParams;
                        l2.f17099a = i10;
                        l2.f17100b = i11;
                        l2.f17103f = i8;
                        l2.g = i9;
                    }
                    if (i8 < 0 && i9 < 0) {
                        l2.f17104h = false;
                    }
                    viewIdForItem = launcher.getViewIdForItem((AbstractC1584i1) view.getTag());
                    z7 = !(view instanceof Folder);
                    if (!z5) {
                        i12 = 0;
                    } else {
                        i12 = -1;
                    }
                    l5 = l2;
                    if (!W02.a(view, i12, viewIdForItem, l5, z7)) {
                        Launcher.addDumpLog("Workspace", "Failed to add to item at (" + l5.f17099a + "," + l5.f17100b + ") to CellLayout", true);
                    }
                    if (!(view instanceof Folder)) {
                        view.setHapticFeedbackEnabled(false);
                        view.setOnLongClickListener(this.f17223R);
                    }
                    if (!(view instanceof InterfaceC1640q0)) {
                        this.f17489d1.f17978l.add((InterfaceC1640q0) view);
                        return;
                    }
                    return;
                }
                launcher.getHotseat().getClass();
            } else {
                if (view instanceof FolderIcon) {
                    ((FolderIcon) view).setTextVisible(true);
                }
                W02 = W0(j7);
                view.setOnKeyListener(new S0(2));
            }
            i10 = i6;
            i11 = i7;
            layoutParams = view.getLayoutParams();
            if (layoutParams instanceof L) {
            }
            if (i8 < 0) {
                l2.f17104h = false;
            }
            viewIdForItem = launcher.getViewIdForItem((AbstractC1584i1) view.getTag());
            z7 = !(view instanceof Folder);
            if (!z5) {
            }
            l5 = l2;
            if (!W02.a(view, i12, viewIdForItem, l5, z7)) {
            }
            if (!(view instanceof Folder)) {
            }
            if (!(view instanceof InterfaceC1640q0)) {
            }
        } else {
            throw new RuntimeException("Screen id should not be EXTRA_EMPTY_SCREEN_ID");
        }
    }

    public final void x1() {
        if (Z0()) {
            ArrayList arrayList = this.f17457I0;
            arrayList.remove((Object) (-302L));
            arrayList.add(-302L);
        }
    }

    public final boolean y0(View view, CellLayout cellLayout, int[] iArr, float f6, C1636p0 c1636p0, boolean z5) {
        Objects.toString(view);
        Objects.toString(cellLayout);
        Objects.toString(c1636p0);
        if (f6 <= this.f17448D1) {
            View e = cellLayout.f16637M.e(iArr[0], iArr[1]);
            if (this.f17446C1) {
                this.f17446C1 = false;
                if (e instanceof FolderIcon) {
                    FolderIcon folderIcon = (FolderIcon) e;
                    Object obj = c1636p0.g;
                    folderIcon.getClass();
                    Objects.toString(obj);
                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
                    if (!folderIcon.f16888R0.f16856b0 && folderIcon.s0(abstractC1584i1)) {
                        folderIcon.o0(c1636p0);
                        if (!z5) {
                            U0(this.f17464M0.f17064a).removeView(this.f17464M0.f17064a);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0197  */
    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(C1636p0 c1636p0) {
        View view;
        char c6;
        char c7;
        CellLayout cellLayout;
        int i6;
        char c8;
        int i7;
        char c9;
        View view2;
        int i8;
        RunnableC1550a runnableC1550a;
        int i9;
        CellLayout cellLayout2;
        int i10;
        CellLayout cellLayout3;
        long j6;
        int i11;
        Objects.toString(c1636p0);
        if (!this.f17500r1) {
            t3 t3Var = this.f17496n1;
            t3 t3Var2 = t3.f19136l;
            t3 t3Var3 = t3.f19138n;
            if (t3Var != t3Var2 && t3Var != t3Var3) {
                return;
            }
            Rect rect = new Rect();
            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) c1636p0.g;
            if (abstractC1584i1 == null) {
                WeakReference weakReference = T1.f17362h;
                return;
            }
            if (abstractC1584i1.f18363q >= 0 && abstractC1584i1.f18364r >= 0) {
                this.f17492g1 = c1636p0.a(this.f17492g1);
                J j7 = this.f17464M0;
                if (j7 == null) {
                    view = null;
                } else {
                    view = j7.f17064a;
                }
                boolean A12 = A1();
                Launcher launcher = this.f17487b1;
                int i12 = 2;
                if (A12) {
                    if (launcher.getHotseat() != null && g1(c1636p0.f19054a, c1636p0.f19055b, rect)) {
                        cellLayout3 = launcher.getHotseat().getLayout();
                    } else {
                        cellLayout3 = null;
                    }
                    if (cellLayout3 == null) {
                        C1632o0 c1632o0 = c1636p0.f19058f;
                        float f6 = c1636p0.f19054a;
                        float f7 = c1636p0.f19055b;
                        Objects.toString(c1632o0);
                        int childCount = getChildCount();
                        float f8 = Float.MAX_VALUE;
                        int i13 = 0;
                        CellLayout cellLayout4 = null;
                        while (true) {
                            if (i13 < childCount) {
                                c7 = 1;
                                if (c1(((Long) this.f17457I0.get(i13)).longValue())) {
                                    i11 = childCount;
                                } else {
                                    CellLayout cellLayout5 = (CellLayout) getChildAt(i13);
                                    c6 = 0;
                                    float[] fArr = new float[i12];
                                    fArr[0] = f6;
                                    fArr[1] = f7;
                                    Matrix matrix = cellLayout5.getMatrix();
                                    Matrix matrix2 = this.f17493i1;
                                    matrix.invert(matrix2);
                                    i1(cellLayout5, fArr, matrix2);
                                    float f9 = fArr[0];
                                    if (f9 >= 0.0f && f9 <= cellLayout5.getWidth()) {
                                        float f10 = fArr[1];
                                        if (f10 >= 0.0f && f10 <= cellLayout5.getHeight()) {
                                            cellLayout3 = cellLayout5;
                                            break;
                                        }
                                    }
                                    float width = cellLayout5.getWidth() / 2;
                                    float[] fArr2 = this.h1;
                                    fArr2[0] = width;
                                    fArr2[1] = cellLayout5.getHeight() / 2;
                                    Objects.toString(cellLayout5);
                                    i11 = childCount;
                                    fArr2[0] = fArr2[0] + cellLayout5.getLeft();
                                    fArr2[1] = fArr2[1] + cellLayout5.getTop();
                                    fArr[0] = f6;
                                    fArr[1] = f7;
                                    float f11 = f6 - fArr2[0];
                                    float f12 = fArr2[1];
                                    float f13 = f12 - f12;
                                    float f14 = (f13 * f13) + (f11 * f11);
                                    if (f14 < f8) {
                                        f8 = f14;
                                        cellLayout4 = cellLayout5;
                                    }
                                }
                                i13++;
                                childCount = i11;
                                i12 = 2;
                            } else {
                                c6 = 0;
                                c7 = 1;
                                cellLayout3 = cellLayout4;
                                break;
                            }
                        }
                    } else {
                        c6 = 0;
                        c7 = 1;
                    }
                    if (cellLayout3 != this.f17484Y0) {
                        setCurrentDropLayout(cellLayout3);
                        setCurrentDragOverlappingLayout(cellLayout3);
                        if (this.f17496n1 == t3Var3) {
                            if (launcher.isHotseatLayout(cellLayout3)) {
                                ((RunnableC1550a) this.f17494k1.f21497l).a();
                            } else {
                                g2.e eVar = this.f17494k1;
                                CellLayout cellLayout6 = this.f17484Y0;
                                RunnableC1550a runnableC1550a2 = (RunnableC1550a) eVar.f21497l;
                                runnableC1550a2.a();
                                if (cellLayout6 == null) {
                                    j6 = 950;
                                } else {
                                    j6 = 500;
                                }
                                runnableC1550a2.b(j6);
                                eVar.f21498m = cellLayout6;
                            }
                        }
                    }
                } else {
                    c6 = 0;
                    c7 = 1;
                    if (launcher.getHotseat() != null) {
                        Object obj = c1636p0.g;
                        if (!(obj instanceof C1557b2) && !(obj instanceof B3.c) && g1(c1636p0.f19054a, c1636p0.f19055b, rect)) {
                            cellLayout = launcher.getHotseat().getLayout();
                            if (cellLayout == null) {
                                cellLayout = getCurrentDropLayout();
                            }
                            if (cellLayout != this.f17484Y0) {
                                setCurrentDropLayout(cellLayout);
                                setCurrentDragOverlappingLayout(cellLayout);
                            }
                        }
                    }
                    cellLayout = null;
                    if (cellLayout == null) {
                    }
                    if (cellLayout != this.f17484Y0) {
                    }
                }
                CellLayout cellLayout7 = this.f17484Y0;
                if (cellLayout7 != null) {
                    if (launcher.isHotseatLayout(cellLayout7)) {
                        j1(launcher.getHotseat(), this.f17492g1);
                    } else {
                        i1(this.f17484Y0, this.f17492g1, null);
                    }
                    int i14 = abstractC1584i1.f18363q;
                    int i15 = abstractC1584i1.f18364r;
                    int i16 = abstractC1584i1.f18365s;
                    if (i16 > 0 && (i10 = abstractC1584i1.f18366t) > 0) {
                        i14 = i16;
                        i6 = i10;
                    } else {
                        i6 = i15;
                    }
                    float[] fArr3 = this.f17492g1;
                    int i17 = i14;
                    int[] O02 = O0((int) fArr3[c6], (int) fArr3[c7], i17, i6, this.f17484Y0, this.f17468O0);
                    int i18 = i6;
                    this.f17468O0 = O02;
                    int i19 = O02[c6];
                    int i20 = O02[c7];
                    if (i19 == this.f17469P0 && i20 == this.f17471Q0) {
                        c8 = 0;
                    } else {
                        this.f17469P0 = i19;
                        this.f17471Q0 = i20;
                        c8 = 0;
                        setDragMode(0);
                    }
                    CellLayout cellLayout8 = this.f17484Y0;
                    float[] fArr4 = this.f17492g1;
                    float t5 = cellLayout8.t(fArr4[c8], fArr4[c7], this.f17468O0);
                    CellLayout cellLayout9 = this.f17484Y0;
                    int[] iArr = this.f17468O0;
                    Objects.toString(cellLayout9);
                    Objects.toString(c1636p0);
                    if (t5 <= this.f17448D1) {
                        CellLayout cellLayout10 = this.f17484Y0;
                        int[] iArr2 = this.f17468O0;
                        View e = cellLayout10.f16637M.e(iArr2[0], iArr2[c7]);
                        AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) c1636p0.g;
                        boolean z12 = z1(e, abstractC1584i12, false);
                        if (this.f17456H1 == 0 && z12) {
                            RunnableC1550a runnableC1550a3 = this.f17505x1;
                            if (!runnableC1550a3.f17547o) {
                                q3 q3Var = new q3(this, cellLayout9, iArr[0], iArr[c7]);
                                if (!c1636p0.f19060i) {
                                    runnableC1550a3.f17546n = q3Var;
                                    runnableC1550a3.b(0L);
                                } else {
                                    q3Var.j(runnableC1550a3);
                                }
                                I2.D d6 = c1636p0.f19064m;
                                if (d6 != null) {
                                    d6.a(C1773f.L(getContext(), e));
                                }
                            }
                        }
                        boolean y12 = y1(e, abstractC1584i12);
                        if (y12 && this.f17456H1 == 0) {
                            FolderIcon folderIcon = (FolderIcon) e;
                            this.f17442A1 = folderIcon;
                            folderIcon.getClass();
                            Objects.toString(abstractC1584i12);
                            if (!folderIcon.f16888R0.f16856b0 && folderIcon.s0(abstractC1584i12)) {
                                L l2 = (L) folderIcon.getLayoutParams();
                                CellLayout cellLayout11 = (CellLayout) folderIcon.getParent().getParent();
                                M0 m02 = folderIcon.f16893X0;
                                int i21 = l2.f17099a;
                                int i22 = l2.f17100b;
                                m02.f17173a = i21;
                                m02.f17174b = i22;
                                Objects.toString(cellLayout11);
                                m02.f17175c = cellLayout11;
                                folderIcon.f16893X0.a();
                                cellLayout11.I(folderIcon.f16893X0);
                                J0 j02 = folderIcon.m1;
                                RunnableC1550a runnableC1550a4 = folderIcon.f16903i1;
                                runnableC1550a4.f17546n = j02;
                                if ((abstractC1584i12 instanceof C1558c) || (abstractC1584i12 instanceof W2)) {
                                    runnableC1550a4.b(800L);
                                }
                                folderIcon.j1 = abstractC1584i12;
                            }
                            setDragMode(2);
                            I2.D d7 = c1636p0.f19064m;
                            if (d7 != null) {
                                d7.a(C1773f.L(getContext(), e));
                            }
                            i7 = 0;
                            c9 = 1;
                        } else {
                            if (this.f17456H1 == 2 && !y12) {
                                i7 = 0;
                                setDragMode(0);
                            } else {
                                i7 = 0;
                            }
                            c9 = 1;
                            if (this.f17456H1 == 1 && !z12) {
                                setDragMode(i7);
                            }
                        }
                        CellLayout cellLayout12 = this.f17484Y0;
                        float[] fArr5 = this.f17492g1;
                        int i23 = (int) fArr5[i7];
                        int i24 = (int) fArr5[c9];
                        int i25 = abstractC1584i1.f18363q;
                        int i26 = abstractC1584i1.f18364r;
                        int[] iArr3 = this.f17468O0;
                        cellLayout12.getClass();
                        Objects.toString(view);
                        int[] r5 = cellLayout12.r(i23, i24, i25, i26, i25, i26, false, iArr3, null);
                        int i27 = r5[0];
                        int i28 = r5[1];
                        view2 = view;
                        ArrayList arrayList = cellLayout12.f16642R;
                        cellLayout12.u(i27, i28, i25, i26, view2, null, arrayList);
                        boolean isEmpty = arrayList.isEmpty();
                        i8 = this.f17456H1;
                        if (i8 != 0 || i8 == 3) {
                            runnableC1550a = this.f17507y1;
                            if (!runnableC1550a.f17547o && (this.f17458I1 != i19 || this.f17460J1 != i20)) {
                                CellLayout cellLayout13 = this.f17484Y0;
                                float[] fArr6 = this.f17492g1;
                                cellLayout13.B((int) fArr6[0], (int) fArr6[1], i17, i18, abstractC1584i1.f18363q, abstractC1584i1.f18364r, view2, this.f17468O0, new int[2], 0);
                                runnableC1550a.f17546n = new s3(this, i17, i18, abstractC1584i1.f18363q, abstractC1584i1.f18364r, view2);
                                runnableC1550a.b(350L);
                            }
                        }
                        i9 = this.f17456H1;
                        if ((i9 != 1 || i9 == 2 || isEmpty) && (cellLayout2 = this.f17484Y0) != null) {
                            cellLayout2.G();
                            return;
                        }
                        return;
                    }
                    i7 = 0;
                    c9 = 1;
                    CellLayout cellLayout122 = this.f17484Y0;
                    float[] fArr52 = this.f17492g1;
                    int i232 = (int) fArr52[i7];
                    int i242 = (int) fArr52[c9];
                    int i252 = abstractC1584i1.f18363q;
                    int i262 = abstractC1584i1.f18364r;
                    int[] iArr32 = this.f17468O0;
                    cellLayout122.getClass();
                    Objects.toString(view);
                    int[] r52 = cellLayout122.r(i232, i242, i252, i262, i252, i262, false, iArr32, null);
                    int i272 = r52[0];
                    int i282 = r52[1];
                    view2 = view;
                    ArrayList arrayList2 = cellLayout122.f16642R;
                    cellLayout122.u(i272, i282, i252, i262, view2, null, arrayList2);
                    boolean isEmpty2 = arrayList2.isEmpty();
                    i8 = this.f17456H1;
                    if (i8 != 0) {
                    }
                    runnableC1550a = this.f17507y1;
                    if (!runnableC1550a.f17547o) {
                        CellLayout cellLayout132 = this.f17484Y0;
                        float[] fArr62 = this.f17492g1;
                        cellLayout132.B((int) fArr62[0], (int) fArr62[1], i17, i18, abstractC1584i1.f18363q, abstractC1584i1.f18364r, view2, this.f17468O0, new int[2], 0);
                        runnableC1550a.f17546n = new s3(this, i17, i18, abstractC1584i1.f18363q, abstractC1584i1.f18364r, view2);
                        runnableC1550a.b(350L);
                    }
                    i9 = this.f17456H1;
                    if (i9 != 1) {
                    }
                    cellLayout2.G();
                    return;
                }
                return;
            }
            throw new RuntimeException("Improper spans found");
        }
    }

    public final void z0(AbstractC1584i1 abstractC1584i1, CellLayout cellLayout, C1632o0 c1632o0, Runnable runnable, int i6, AppWidgetHostView appWidgetHostView) {
        boolean z5;
        int i7;
        Objects.toString(abstractC1584i1);
        Objects.toString(cellLayout);
        Objects.toString(c1632o0);
        Objects.toString(runnable);
        Objects.toString(appWidgetHostView);
        Rect rect = new Rect();
        Launcher launcher = this.f17487b1;
        launcher.getDragLayer().getViewRectRelativeToSelf(c1632o0, rect);
        float[] fArr = {1.0f, 1.0f};
        int[] iArr = this.f17468O0;
        Objects.toString(c1632o0);
        Objects.toString(cellLayout);
        Objects.toString(abstractC1584i1);
        int i8 = abstractC1584i1.f18363q;
        int i9 = abstractC1584i1.f18364r;
        int i10 = iArr[0];
        int i11 = iArr[1];
        Objects.toString(cellLayout);
        Rect rect2 = new Rect();
        cellLayout.g(i10, i11, i8, i9, rect2);
        int[] iArr2 = {rect2.left, rect2.top};
        setFinalTransitionTransform(cellLayout);
        float descendantCoordRelativeToSelf = launcher.getDragLayer().getDescendantCoordRelativeToSelf(cellLayout, iArr2, true);
        Objects.toString(cellLayout);
        iArr2[0] = iArr2[0] - ((int) (((c1632o0.getMeasuredWidth() - (rect2.width() * descendantCoordRelativeToSelf)) / 2.0f) - Math.ceil(cellLayout.getUnusedHorizontalSpace() / 2.0f)));
        iArr2[1] = iArr2[1] - ((int) ((c1632o0.getMeasuredHeight() - (descendantCoordRelativeToSelf * rect2.height())) / 2.0f));
        int integer = launcher.getResources().getInteger(R.integer.config_dropAnimMaxDuration) - 200;
        int i12 = abstractC1584i1.f18358l;
        if (i12 != 4 && i12 != 5) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (appWidgetHostView == null && z5) {
            fArr[1] = 1.0f;
            fArr[0] = 1.0f;
        }
        DragLayer dragLayer = launcher.getDragLayer();
        if (i6 == 4) {
            launcher.getDragLayer().animateViewIntoPosition(c1632o0, iArr2, 0.0f, 0.1f, 0.1f, 0, runnable, integer);
            return;
        }
        if (i6 == 1) {
            i7 = 2;
        } else {
            i7 = 0;
        }
        dragLayer.animateViewIntoPosition(c1632o0, rect.left, rect.top, iArr2[0], iArr2[1], 1.0f, 1.0f, 1.0f, fArr[0], fArr[1], new RunnableC1672y1(appWidgetHostView, runnable, 20, false), i7, integer, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (r1.f17102d != r1.f17100b) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z1(View view, AbstractC1584i1 abstractC1584i1, boolean z5) {
        boolean z6;
        boolean z7;
        Objects.toString(abstractC1584i1);
        Objects.toString(view);
        if (view != null) {
            L l2 = (L) view.getLayoutParams();
            if (l2.e) {
                if (l2.f17101c == l2.f17099a) {
                }
                return false;
            }
        }
        J j6 = this.f17464M0;
        if (j6 != null && view == j6.f17064a) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (view != null && !z6 && (!z5 || this.f17444B1)) {
            boolean z8 = view.getTag() instanceof W2;
            int i6 = abstractC1584i1.f18358l;
            if (i6 != 0 && i6 != 1) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (z8 && z7) {
                return true;
            }
        }
        return false;
    }
}
