package com.luutinhit.launcher6.util.recyclerviewbouncy;

import B3.p;
import X.e;
import X.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.appslibrary.AppsLibraryItemFull;
import com.luutinhit.launcher6.appslibrary.i;
import com.luutinhit.launcher6.appslibrary.n;
import com.luutinhit.launcherios.g;
import java.util.ArrayList;
import p3.C2012g;
import r0.AbstractC2049D;
import r0.AbstractC2057L;
import r0.C2084s;
import w3.M;
import w3.U;
import y3.C2253a;
import y3.c;
import y3.d;
import z3.C2271a;
import z3.InterfaceC2272b;

/* loaded from: classes.dex */
public final class BouncyRecyclerView extends RecyclerView {

    /* renamed from: u1, reason: collision with root package name */
    public static final /* synthetic */ int f19311u1 = 0;
    public C2271a U0;

    /* renamed from: V0, reason: collision with root package name */
    public C2084s f19312V0;

    /* renamed from: W0, reason: collision with root package name */
    public InterfaceC2272b f19313W0;

    /* renamed from: X0, reason: collision with root package name */
    public d f19314X0;

    /* renamed from: Y0, reason: collision with root package name */
    public float f19315Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public float f19316Z0;

    /* renamed from: a1, reason: collision with root package name */
    public Integer f19317a1;

    /* renamed from: b1, reason: collision with root package name */
    public float f19318b1;

    /* renamed from: c1, reason: collision with root package name */
    public float f19319c1;

    /* renamed from: d1, reason: collision with root package name */
    public boolean f19320d1;

    /* renamed from: e1, reason: collision with root package name */
    public boolean f19321e1;

    /* renamed from: f1, reason: collision with root package name */
    public final int f19322f1;

    /* renamed from: g1, reason: collision with root package name */
    public final int f19323g1;
    public final int h1;

    /* renamed from: i1, reason: collision with root package name */
    public int f19324i1;
    public float j1;

    /* renamed from: k1, reason: collision with root package name */
    public float f19325k1;

    /* renamed from: l1, reason: collision with root package name */
    public float f19326l1;
    public float m1;

    /* renamed from: n1, reason: collision with root package name */
    public boolean f19327n1;

    /* renamed from: o1, reason: collision with root package name */
    public int f19328o1;

    /* renamed from: p1, reason: collision with root package name */
    public float f19329p1;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f19330q1;

    /* renamed from: r1, reason: collision with root package name */
    public float f19331r1;

    /* renamed from: s1, reason: collision with root package name */
    public VelocityTracker f19332s1;

    /* renamed from: t1, reason: collision with root package name */
    public e f19333t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BouncyRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        I4.d.e(context, "context");
        this.f19315Y0 = 0.5f;
        this.f19316Z0 = 0.5f;
        this.f19317a1 = 1;
        this.f19318b1 = 1.0f;
        this.f19319c1 = 200.0f;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f19322f1 = viewConfiguration.getScaledTouchSlop();
        this.f19323g1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.h1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f19324i1 = -1;
        this.f19333t1 = A0(1);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, g.e, 0, 0);
        setLongPressDragEnabled(obtainStyledAttributes.getBoolean(0, false));
        setItemSwipeEnabled(obtainStyledAttributes.getBoolean(1, false));
        this.f19315Y0 = obtainStyledAttributes.getFloat(4, 0.5f);
        this.f19316Z0 = obtainStyledAttributes.getFloat(3, 0.5f);
        int i6 = obtainStyledAttributes.getInt(2, 0);
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 3) {
                        setDampingRatio(0.2f);
                    }
                } else {
                    setDampingRatio(0.5f);
                }
            } else {
                setDampingRatio(0.75f);
            }
        } else {
            setDampingRatio(1.0f);
        }
        int i7 = obtainStyledAttributes.getInt(5, 1);
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 == 3) {
                        setStiffness(10000.0f);
                    }
                } else {
                    setStiffness(1500.0f);
                }
            } else {
                setStiffness(200.0f);
            }
        } else {
            setStiffness(50.0f);
        }
        obtainStyledAttributes.recycle();
        m(new p(7, this));
        setEdgeEffectFactory(new c(this));
    }

    private final void setupDirection(Integer num) {
        this.f19333t1.b();
        this.f19333t1 = A0(num);
    }

    public final e A0(Integer num) {
        X.c cVar;
        if (num != null && num.intValue() == 0) {
            cVar = e.f4008l;
        } else {
            cVar = e.f4009m;
        }
        e eVar = new e(this, cVar);
        f fVar = new f();
        fVar.f4031i = 0.0f;
        fVar.a(this.f19318b1);
        fVar.b(this.f19319c1);
        eVar.f4023j = fVar;
        C2253a c2253a = new C2253a(this);
        if (!eVar.e) {
            ArrayList arrayList = eVar.f4022i;
            if (!arrayList.contains(c2253a)) {
                arrayList.add(c2253a);
            }
            U u4 = new U(1, this);
            ArrayList arrayList2 = eVar.f4021h;
            if (!arrayList2.contains(u4)) {
                arrayList2.add(u4);
            }
            return eVar;
        }
        throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
    }

    public final float B0() {
        if (H0()) {
            return getTranslationY();
        }
        return getTranslationX();
    }

    public final int C0() {
        if (H0()) {
            return getHeight();
        }
        return getWidth();
    }

    public final void D0(int i6, float f6) {
        float f7;
        this.f19333t1.b();
        this.f19327n1 = true;
        this.f19330q1 = false;
        this.f19331r1 = 0.0f;
        this.f19328o1 = i6;
        float B02 = B0();
        if (i6 * B02 > 0.0f) {
            f7 = F0(C0(), B02);
        } else {
            if (B02 != 0.0f) {
                y0(0.0f);
            }
            f7 = 0.0f;
        }
        float f8 = f7 + f6;
        if (i6 <= 0 ? f8 > 0.0f : f8 < 0.0f) {
            f8 = 0.0f;
        }
        this.f19329p1 = f8;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        float f9 = this.f19329p1;
        if (f9 == 0.0f) {
            return;
        }
        y0(M0(C0(), f9));
        if (f6 == 0.0f) {
            return;
        }
        I0(f6);
    }

    public final void E0(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f19324i1) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            if (i6 < motionEvent.getPointerCount()) {
                this.f19324i1 = motionEvent.getPointerId(i6);
                this.f19326l1 = getTranslationX() + motionEvent.getX(i6);
                this.m1 = getTranslationY() + motionEvent.getY(i6);
                return;
            }
            this.f19324i1 = -1;
        }
    }

    public final float F0(int i6, float f6) {
        if (f6 == 0.0f || i6 <= 0) {
            return 0.0f;
        }
        float f7 = i6 * 0.55f;
        float g = com.bumptech.glide.e.g(this.f19315Y0 * 0.65f, 0.2f, 0.75f);
        float abs = Math.abs(f6);
        float f8 = 0.95f * f7;
        if (abs > f8) {
            abs = f8;
        }
        float f9 = (abs * f7) / ((f7 - abs) * g);
        if (f6 > 0.0f) {
            return f9;
        }
        return -f9;
    }

    public final boolean G0(float f6) {
        if ((f6 > 0.0f && !z0(-1)) || (f6 < 0.0f && !z0(1))) {
            return true;
        }
        return false;
    }

    public final boolean H0() {
        Integer num = this.f19317a1;
        if (num == null || num.intValue() != 0) {
            return true;
        }
        return false;
    }

    public final void I0(float f6) {
        InterfaceC2272b interfaceC2272b;
        C0();
        Math.abs(f6);
        float f7 = this.f19329p1;
        if (f7 > 0.0f) {
            InterfaceC2272b interfaceC2272b2 = this.f19313W0;
            if (interfaceC2272b2 != null) {
                interfaceC2272b2.o();
            }
        } else if (f7 < 0.0f && (interfaceC2272b = this.f19313W0) != null) {
            interfaceC2272b.F();
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            R(getChildAt(i6));
        }
    }

    public final void J0() {
        d dVar = this.f19314X0;
        if (dVar != null) {
            float translationX = getTranslationX();
            float translationY = getTranslationY();
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                I4.d.d(childAt, "getChildAt(...)");
                if (RecyclerView.Q(childAt) != -1) {
                    int left = (int) (childAt.getLeft() + translationX);
                    int top = (int) (childAt.getTop() + translationY);
                    n nVar = ((i) dVar).f17711k;
                    nVar.getClass();
                    if ((Launcher.isUseLiquidGlass || M.K()) && childAt.getWidth() + left >= 0 && childAt.getHeight() + top >= 0) {
                        Launcher launcher = nVar.f17734k;
                        if (left <= launcher.screenWidth && top <= launcher.screenHeight && (childAt instanceof AppsLibraryItemFull)) {
                            AppsLibraryItemFull appsLibraryItemFull = (AppsLibraryItemFull) childAt;
                            if (Launcher.isUseLiquidGlass) {
                                appsLibraryItemFull.b0();
                            }
                            if (M.K()) {
                                appsLibraryItemFull.j0(true);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void K0(float f6) {
        if (f6 == 0.0f) {
            return;
        }
        float f7 = f6 + this.f19331r1;
        int i6 = (int) f7;
        this.f19331r1 = f7 - i6;
        if (i6 != 0) {
            if (H0()) {
                scrollBy(0, -i6);
            } else {
                scrollBy(-i6, 0);
            }
        }
    }

    public final void L0() {
        this.f19327n1 = false;
        this.f19328o1 = 0;
        this.f19329p1 = 0.0f;
        InterfaceC2272b interfaceC2272b = this.f19313W0;
        if (interfaceC2272b != null) {
            interfaceC2272b.q();
        }
        getTranslationX();
        getTranslationY();
        if (Math.abs(B0()) > 0.5f) {
            this.f19333t1.b();
            this.f19333t1.e();
        } else if (B0() != 0.0f) {
            y0(0.0f);
            InterfaceC2272b interfaceC2272b2 = this.f19313W0;
            if (interfaceC2272b2 != null) {
                interfaceC2272b2.n();
            }
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            R(getChildAt(i6));
        }
    }

    public final float M0(int i6, float f6) {
        if (f6 == 0.0f || i6 <= 0) {
            return 0.0f;
        }
        float f7 = i6 * 0.55f;
        float abs = Math.abs(f6) * com.bumptech.glide.e.g(this.f19315Y0 * 0.65f, 0.2f, 0.75f);
        float f8 = (abs * f7) / (f7 + abs);
        if (f6 > 0.0f) {
            return f8;
        }
        return -f8;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f6;
        float f7;
        I4.d.e(motionEvent, "ev");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float B02 = B0();
            if (B02 == 0.0f || (G0(B02) && Math.abs(B02) > 4.0f)) {
                f6 = 0.0f;
                f7 = 0.0f;
            } else {
                f6 = getTranslationX();
                f7 = getTranslationY();
                this.f19333t1.b();
                y0(0.0f);
                this.f19327n1 = false;
                this.f19328o1 = 0;
                this.f19329p1 = 0.0f;
                motionEvent.offsetLocation(f6, f7);
            }
            VelocityTracker velocityTracker = this.f19332s1;
            if (velocityTracker == null) {
                this.f19332s1 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            x0(motionEvent);
        } else {
            x0(motionEvent);
            f6 = 0.0f;
            f7 = 0.0f;
        }
        try {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (f6 != 0.0f || f7 != 0.0f) {
                motionEvent.offsetLocation(-f6, -f7);
            }
            if (actionMasked != 1 && actionMasked != 3) {
                return dispatchTouchEvent;
            }
            VelocityTracker velocityTracker2 = this.f19332s1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            this.f19332s1 = null;
            return dispatchTouchEvent;
        } catch (Throwable th) {
            if (f6 != 0.0f || f7 != 0.0f) {
                motionEvent.offsetLocation(-f6, -f7);
            }
            if (actionMasked == 1 || actionMasked == 3) {
                VelocityTracker velocityTracker3 = this.f19332s1;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                }
                this.f19332s1 = null;
            }
            throw th;
        }
    }

    public final float getDampingRatio() {
        return this.f19318b1;
    }

    public final float getFlingAnimationSize() {
        return this.f19316Z0;
    }

    public final boolean getItemSwipeEnabled() {
        return this.f19321e1;
    }

    public final boolean getLongPressDragEnabled() {
        return this.f19320d1;
    }

    public final InterfaceC2272b getOnOverPullListener() {
        return this.f19313W0;
    }

    public final d getOnOverScrollListener() {
        return this.f19314X0;
    }

    public final Integer getOrientation() {
        return this.f19317a1;
    }

    public final float getOverscrollAnimationSize() {
        return this.f19315Y0;
    }

    public final float getStiffness() {
        return this.f19319c1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f19333t1.b();
        VelocityTracker velocityTracker = this.f19332s1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f19332s1 = null;
        this.f19327n1 = false;
        this.f19328o1 = 0;
        this.f19329p1 = 0.0f;
        this.f19330q1 = false;
        this.f19331r1 = 0.0f;
        this.f19324i1 = -1;
        if (getTranslationX() != 0.0f) {
            setTranslationX(0.0f);
        }
        if (getTranslationY() != 0.0f) {
            setTranslationY(0.0f);
        }
        super.onDetachedFromWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f6;
        boolean z5;
        boolean z6;
        I4.d.e(motionEvent, "ev");
        C2271a c2271a = this.U0;
        if (c2271a != null && c2271a.g) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int i6 = this.f19322f1;
        int i7 = -1;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            E0(motionEvent);
                        }
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f19324i1);
                    if (findPointerIndex >= 0) {
                        float translationX = getTranslationX() + motionEvent.getX(findPointerIndex);
                        float translationY = getTranslationY() + motionEvent.getY(findPointerIndex);
                        float f7 = translationX - this.f19326l1;
                        float f8 = translationY - this.m1;
                        float f9 = translationX - this.j1;
                        float f10 = translationY - this.f19325k1;
                        if (H0()) {
                            f6 = f10;
                        } else {
                            f6 = f9;
                        }
                        if (!H0()) {
                            f9 = f10;
                        }
                        if (H0()) {
                            f7 = f8;
                        }
                        this.f19326l1 = translationX;
                        this.m1 = translationY;
                        if (Math.abs(f6) > i6 && Math.abs(f6) > Math.abs(f9)) {
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            if (f6 > 0.0f && !z0(-1)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (f6 < 0.0f && !z0(1)) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (!z5 && !z6) {
                                if (Math.abs(B0()) > 0.5f) {
                                    this.f19333t1.b();
                                    y0(0.0f);
                                    InterfaceC2272b interfaceC2272b = this.f19313W0;
                                    if (interfaceC2272b != null) {
                                        interfaceC2272b.n();
                                    }
                                    this.f19327n1 = false;
                                    this.f19328o1 = 0;
                                    this.f19329p1 = 0.0f;
                                    this.f19330q1 = true;
                                    this.f19331r1 = 0.0f;
                                    K0(f7);
                                    return true;
                                }
                            } else {
                                if (z5) {
                                    i7 = 1;
                                }
                                D0(i7, f6 - (i6 * i7));
                                return true;
                            }
                        }
                    }
                }
            }
            this.f19324i1 = -1;
            this.f19330q1 = false;
            this.f19331r1 = 0.0f;
            if (this.f19327n1 || (Math.abs(B0()) > 0.5f && !this.f19333t1.e)) {
                L0();
            }
        } else {
            this.f19324i1 = motionEvent.getPointerId(0);
            this.j1 = getTranslationX() + motionEvent.getX();
            float translationY2 = getTranslationY() + motionEvent.getY();
            this.f19325k1 = translationY2;
            this.f19326l1 = this.j1;
            this.m1 = translationY2;
            this.f19330q1 = false;
            this.f19331r1 = 0.0f;
            float B02 = B0();
            if (Math.abs(B02) > i6 && G0(B02)) {
                this.f19333t1.b();
                w0();
                this.f19327n1 = true;
                if (B02 > 0.0f) {
                    i7 = 1;
                }
                this.f19328o1 = i7;
                this.f19329p1 = F0(C0(), B02);
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
                return true;
            }
            this.f19327n1 = false;
            this.f19328o1 = 0;
            this.f19329p1 = 0.0f;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d9, code lost:
    
        if (r0 > 0.0f) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00db, code lost:
    
        r13 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00dd, code lost:
    
        r13 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e1, code lost:
    
        if (r13 > 0.0f) goto L62;
     */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        VelocityTracker velocityTracker;
        float xVelocity;
        float f6;
        boolean z6;
        boolean z7;
        ViewParent parent;
        boolean z8;
        I4.d.e(motionEvent, "ev");
        C2271a c2271a = this.U0;
        boolean z9 = false;
        if (c2271a != null && c2271a.g) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            this.f19330q1 = false;
            this.f19331r1 = 0.0f;
            if (this.f19327n1 || Math.abs(B0()) > 0.5f) {
                L0();
            }
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int i6 = this.f19322f1;
        int i7 = -1;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked != 6) {
                                return super.onTouchEvent(motionEvent);
                            }
                            E0(motionEvent);
                            if (!this.f19327n1 && !this.f19330q1) {
                                return super.onTouchEvent(motionEvent);
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.f19324i1 = motionEvent.getPointerId(actionIndex);
                            this.f19326l1 = getTranslationX() + motionEvent.getX(actionIndex);
                            this.m1 = getTranslationY() + motionEvent.getY(actionIndex);
                            if (!this.f19327n1 && !this.f19330q1) {
                                return super.onTouchEvent(motionEvent);
                            }
                        }
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f19324i1);
                    if (findPointerIndex < 0) {
                        return super.onTouchEvent(motionEvent);
                    }
                    float translationX = getTranslationX() + motionEvent.getX(findPointerIndex);
                    float translationY = getTranslationY() + motionEvent.getY(findPointerIndex);
                    float f7 = translationX - this.f19326l1;
                    float f8 = translationY - this.m1;
                    this.f19326l1 = translationX;
                    this.m1 = translationY;
                    if (H0()) {
                        f7 = f8;
                    }
                    if (this.f19327n1) {
                        int i8 = this.f19328o1;
                        if (i8 == 0) {
                            float f9 = this.f19329p1;
                            if (f9 == 0.0f) {
                                if (f7 == 0.0f) {
                                    i8 = 0;
                                }
                            }
                        }
                        float f10 = this.f19329p1 + f7;
                        if ((i8 > 0 && f10 <= 0.0f) || ((i8 < 0 && f10 >= 0.0f) || i8 == 0)) {
                            this.f19329p1 = 0.0f;
                            this.f19327n1 = false;
                            this.f19328o1 = 0;
                            y0(0.0f);
                            InterfaceC2272b interfaceC2272b = this.f19313W0;
                            if (interfaceC2272b != null) {
                                interfaceC2272b.n();
                            }
                            if ((f10 < 0.0f && z0(1)) || ((f10 > 0.0f && z0(-1)) || f10 == 0.0f)) {
                                this.f19330q1 = true;
                                this.f19331r1 = 0.0f;
                                K0(f10);
                                return true;
                            }
                            if (f10 > 0.0f) {
                                i7 = 1;
                            }
                            D0(i7, f10);
                            return true;
                        }
                        if (!G0(f10)) {
                            this.f19329p1 = 0.0f;
                            this.f19327n1 = false;
                            this.f19328o1 = 0;
                            y0(0.0f);
                            InterfaceC2272b interfaceC2272b2 = this.f19313W0;
                            if (interfaceC2272b2 != null) {
                                interfaceC2272b2.n();
                            }
                            this.f19330q1 = true;
                            this.f19331r1 = 0.0f;
                            K0(f7);
                            return true;
                        }
                        this.f19329p1 = f10;
                        y0(M0(C0(), f10));
                        I0(f7);
                        return true;
                    }
                    if (this.f19330q1) {
                        if (f7 != 0.0f) {
                            if (f7 > 0.0f && !z0(-1)) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (f7 < 0.0f && !z0(1)) {
                                z9 = true;
                            }
                            if (!z8 && !z9) {
                                K0(f7);
                                return true;
                            }
                            if (z8) {
                                i7 = 1;
                            }
                            D0(i7, f7);
                            return true;
                        }
                    } else {
                        float f11 = translationX - this.j1;
                        float f12 = translationY - this.f19325k1;
                        if (H0()) {
                            f6 = f12;
                        } else {
                            f6 = f11;
                        }
                        if (!H0()) {
                            f11 = f12;
                        }
                        if (Math.abs(f6) > i6 && Math.abs(f6) > Math.abs(f11)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6 && (parent = getParent()) != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        if ((getScrollState() == 1 || z6) && f7 != 0.0f) {
                            if (f7 > 0.0f && !z0(-1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (f7 < 0.0f && !z0(1)) {
                                z9 = true;
                            }
                            if (!z7 && !z9) {
                                if (z6 && getScrollState() != 1 && Math.abs(B0()) > 0.5f) {
                                    this.f19333t1.b();
                                    y0(0.0f);
                                    InterfaceC2272b interfaceC2272b3 = this.f19313W0;
                                    if (interfaceC2272b3 != null) {
                                        interfaceC2272b3.n();
                                    }
                                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                                    obtain.setAction(3);
                                    super.onTouchEvent(obtain);
                                    obtain.recycle();
                                    this.f19330q1 = true;
                                    this.f19331r1 = 0.0f;
                                    K0(f7);
                                    return true;
                                }
                            } else {
                                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                                obtain2.setAction(3);
                                super.onTouchEvent(obtain2);
                                obtain2.recycle();
                                if (z7) {
                                    i7 = 1;
                                }
                                D0(i7, f7);
                                return true;
                            }
                        }
                        return super.onTouchEvent(motionEvent);
                    }
                }
            }
            int i9 = this.f19324i1;
            this.f19324i1 = -1;
            if (this.f19330q1) {
                this.f19330q1 = false;
                this.f19331r1 = 0.0f;
                if (motionEvent.getActionMasked() == 1 && i9 != -1 && (velocityTracker = this.f19332s1) != null) {
                    velocityTracker.computeCurrentVelocity(1000, this.h1);
                    if (H0()) {
                        xVelocity = velocityTracker.getYVelocity(i9);
                    } else {
                        xVelocity = velocityTracker.getXVelocity(i9);
                    }
                    if (Math.abs(xVelocity) >= this.f19323g1) {
                        if (H0()) {
                            float f13 = -xVelocity;
                            if (!Float.isNaN(f13)) {
                                N(0, Math.round(f13));
                            } else {
                                throw new IllegalArgumentException("Cannot round NaN value.");
                            }
                        } else {
                            float f14 = -xVelocity;
                            if (!Float.isNaN(f14)) {
                                N(Math.round(f14), 0);
                            } else {
                                throw new IllegalArgumentException("Cannot round NaN value.");
                            }
                        }
                    }
                }
                if (Math.abs(B0()) > 0.5f && !this.f19333t1.e) {
                    L0();
                    return true;
                }
            } else {
                if (this.f19327n1) {
                    L0();
                    return true;
                }
                if (Math.abs(B0()) > 0.5f && !this.f19333t1.e) {
                    L0();
                }
                return super.onTouchEvent(motionEvent);
            }
        } else {
            this.f19324i1 = motionEvent.getPointerId(0);
            this.j1 = getTranslationX() + motionEvent.getX();
            float translationY2 = getTranslationY() + motionEvent.getY();
            this.f19325k1 = translationY2;
            this.f19326l1 = this.j1;
            this.m1 = translationY2;
            this.f19330q1 = false;
            this.f19331r1 = 0.0f;
            float B02 = B0();
            if (Math.abs(B02) > i6 && G0(B02)) {
                this.f19333t1.b();
                w0();
                this.f19327n1 = true;
                if (B02 > 0.0f) {
                    i7 = 1;
                }
                this.f19328o1 = i7;
                this.f19329p1 = F0(C0(), B02);
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
            } else {
                return super.onTouchEvent(motionEvent);
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(AbstractC2049D abstractC2049D) {
        C2084s c2084s = this.f19312V0;
        if (c2084s != null) {
            c2084s.i(null);
        }
        this.f19312V0 = null;
        super.setAdapter(abstractC2049D);
        if (abstractC2049D instanceof C2012g) {
            C2271a c2271a = new C2271a(abstractC2049D, this.f19320d1, this.f19321e1);
            this.U0 = c2271a;
            C2084s c2084s2 = new C2084s(c2271a);
            c2084s2.i(this);
            this.f19312V0 = c2084s2;
            return;
        }
        this.U0 = null;
    }

    public final void setDampingRatio(float f6) {
        this.f19318b1 = f6;
        e eVar = this.f19333t1;
        f fVar = new f();
        fVar.f4031i = 0.0f;
        fVar.a(f6);
        fVar.b(this.f19319c1);
        eVar.f4023j = fVar;
    }

    public final void setFlingAnimationSize(float f6) {
        this.f19316Z0 = f6;
    }

    public final void setItemSwipeEnabled(boolean z5) {
        this.f19321e1 = z5;
        C2271a c2271a = this.U0;
        if (c2271a != null) {
            c2271a.f25176f = z5;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(AbstractC2057L abstractC2057L) {
        super.setLayoutManager(abstractC2057L);
        if (abstractC2057L instanceof LinearLayoutManager) {
            setOrientation(Integer.valueOf(((LinearLayoutManager) abstractC2057L).f6380p));
        }
    }

    public final void setLongPressDragEnabled(boolean z5) {
        this.f19320d1 = z5;
        C2271a c2271a = this.U0;
        if (c2271a != null) {
            c2271a.e = z5;
        }
    }

    public final void setOnOverPullListener(InterfaceC2272b interfaceC2272b) {
        this.f19313W0 = interfaceC2272b;
    }

    public final void setOnOverScrollListener(d dVar) {
        this.f19314X0 = dVar;
    }

    public final void setOrientation(Integer num) {
        if (I4.d.a(this.f19317a1, num)) {
            return;
        }
        this.f19317a1 = num;
        setupDirection(num);
    }

    public final void setOverscrollAnimationSize(float f6) {
        this.f19315Y0 = f6;
    }

    public final void setStiffness(float f6) {
        this.f19319c1 = f6;
        e eVar = this.f19333t1;
        f fVar = new f();
        fVar.f4031i = 0.0f;
        fVar.a(this.f19318b1);
        fVar.b(f6);
        eVar.f4023j = fVar;
    }

    public final void x0(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.f19332s1;
        if (velocityTracker == null) {
            return;
        }
        float translationX = getTranslationX();
        float translationY = getTranslationY();
        if (translationX == 0.0f && translationY == 0.0f) {
            velocityTracker.addMovement(motionEvent);
            return;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(translationX, translationY);
        velocityTracker.addMovement(obtain);
        obtain.recycle();
    }

    public final void y0(float f6) {
        if (H0()) {
            if (getTranslationY() == f6) {
                return;
            }
            setTranslationY(f6);
            J0();
            return;
        }
        if (getTranslationX() == f6) {
            return;
        }
        setTranslationX(f6);
        J0();
    }

    public final boolean z0(int i6) {
        if (H0()) {
            return canScrollVertically(i6);
        }
        return canScrollHorizontally(i6);
    }
}
