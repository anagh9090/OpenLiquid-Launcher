package V;

import A3.g;
import A3.h;
import O.S;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: x, reason: collision with root package name */
    public static final g f3613x = new g(3);

    /* renamed from: a, reason: collision with root package name */
    public int f3614a;

    /* renamed from: b, reason: collision with root package name */
    public int f3615b;

    /* renamed from: d, reason: collision with root package name */
    public float[] f3617d;
    public float[] e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f3618f;
    public float[] g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f3619h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f3620i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f3621j;

    /* renamed from: k, reason: collision with root package name */
    public int f3622k;

    /* renamed from: l, reason: collision with root package name */
    public VelocityTracker f3623l;

    /* renamed from: m, reason: collision with root package name */
    public final float f3624m;

    /* renamed from: n, reason: collision with root package name */
    public float f3625n;

    /* renamed from: o, reason: collision with root package name */
    public int f3626o;

    /* renamed from: p, reason: collision with root package name */
    public final int f3627p;

    /* renamed from: q, reason: collision with root package name */
    public int f3628q;

    /* renamed from: r, reason: collision with root package name */
    public final OverScroller f3629r;

    /* renamed from: s, reason: collision with root package name */
    public final d f3630s;

    /* renamed from: t, reason: collision with root package name */
    public View f3631t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f3632u;

    /* renamed from: v, reason: collision with root package name */
    public final ViewGroup f3633v;

    /* renamed from: c, reason: collision with root package name */
    public int f3616c = -1;

    /* renamed from: w, reason: collision with root package name */
    public final h f3634w = new h(15, this);

    public e(Context context, ViewGroup viewGroup, d dVar) {
        if (viewGroup != null) {
            if (dVar != null) {
                this.f3633v = viewGroup;
                this.f3630s = dVar;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int i6 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
                this.f3627p = i6;
                this.f3626o = i6;
                this.f3615b = viewConfiguration.getScaledTouchSlop();
                this.f3624m = viewConfiguration.getScaledMaximumFlingVelocity();
                this.f3625n = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f3629r = new OverScroller(context, f3613x);
                return;
            }
            throw new IllegalArgumentException("Callback may not be null");
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    public static e h(ViewGroup viewGroup, float f6, d dVar) {
        e eVar = new e(viewGroup.getContext(), viewGroup, dVar);
        eVar.f3615b = (int) ((1.0f / f6) * eVar.f3615b);
        return eVar;
    }

    public final void a() {
        this.f3616c = -1;
        float[] fArr = this.f3617d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.e, 0.0f);
            Arrays.fill(this.f3618f, 0.0f);
            Arrays.fill(this.g, 0.0f);
            Arrays.fill(this.f3619h, 0);
            Arrays.fill(this.f3620i, 0);
            Arrays.fill(this.f3621j, 0);
            this.f3622k = 0;
        }
        VelocityTracker velocityTracker = this.f3623l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3623l = null;
        }
    }

    public final void b(int i6, View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f3633v;
        if (parent == viewGroup) {
            this.f3631t = view;
            this.f3616c = i6;
            this.f3630s.g(i6, view);
            p(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
    }

    public final boolean c(float f6, float f7, int i6, int i7) {
        float abs = Math.abs(f6);
        float abs2 = Math.abs(f7);
        if ((this.f3619h[i6] & i7) == i7 && (this.f3628q & i7) != 0 && (this.f3621j[i6] & i7) != i7 && (this.f3620i[i6] & i7) != i7) {
            float f8 = this.f3615b;
            if (abs > f8 || abs2 > f8) {
                if (abs < abs2 * 0.5f) {
                    this.f3630s.getClass();
                }
                if ((this.f3620i[i6] & i7) == 0 && abs > this.f3615b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(View view, float f6, float f7) {
        boolean z5;
        boolean z6;
        if (view != null) {
            d dVar = this.f3630s;
            if (dVar.c(view) > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (dVar.d() > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z5 && z6) {
                float f8 = (f7 * f7) + (f6 * f6);
                int i6 = this.f3615b;
                if (f8 > i6 * i6) {
                }
            } else if (!z5 ? !(!z6 || Math.abs(f7) <= this.f3615b) : Math.abs(f6) > this.f3615b) {
                return true;
            }
        }
        return false;
    }

    public final void e(int i6) {
        float[] fArr = this.f3617d;
        if (fArr != null) {
            int i7 = this.f3622k;
            int i8 = 1 << i6;
            if ((i7 & i8) != 0) {
                fArr[i6] = 0.0f;
                this.e[i6] = 0.0f;
                this.f3618f[i6] = 0.0f;
                this.g[i6] = 0.0f;
                this.f3619h[i6] = 0;
                this.f3620i[i6] = 0;
                this.f3621j[i6] = 0;
                this.f3622k = (~i8) & i7;
            }
        }
    }

    public final int f(int i6, int i7, int i8) {
        int abs;
        if (i6 == 0) {
            return 0;
        }
        float width = this.f3633v.getWidth() / 2;
        float sin = (((float) Math.sin((Math.min(1.0f, Math.abs(i6) / r0) - 0.5f) * 0.47123894f)) * width) + width;
        int abs2 = Math.abs(i7);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(sin / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i6) / i8) + 1.0f) * 256.0f);
        }
        return Math.min(abs, 600);
    }

    public final boolean g() {
        if (this.f3614a == 2) {
            OverScroller overScroller = this.f3629r;
            boolean computeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f3631t.getLeft();
            int top = currY - this.f3631t.getTop();
            if (left != 0) {
                S.i(left, this.f3631t);
            }
            if (top != 0) {
                S.j(top, this.f3631t);
            }
            if (left != 0 || top != 0) {
                this.f3630s.i(this.f3631t, currX, currY);
            }
            if (computeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.f3633v.post(this.f3634w);
            }
        }
        if (this.f3614a != 2) {
            return false;
        }
        return true;
    }

    public final View i(int i6, int i7) {
        ViewGroup viewGroup = this.f3633v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f3630s.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && i7 >= childAt.getTop() && i7 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean j(int i6, int i7, int i8, int i9) {
        float f6;
        float f7;
        float f8;
        float f9;
        int left = this.f3631t.getLeft();
        int top = this.f3631t.getTop();
        int i10 = i6 - left;
        int i11 = i7 - top;
        OverScroller overScroller = this.f3629r;
        if (i10 == 0 && i11 == 0) {
            overScroller.abortAnimation();
            p(0);
            return false;
        }
        View view = this.f3631t;
        int i12 = (int) this.f3625n;
        int i13 = (int) this.f3624m;
        int abs = Math.abs(i8);
        if (abs < i12) {
            i8 = 0;
        } else if (abs > i13) {
            if (i8 > 0) {
                i8 = i13;
            } else {
                i8 = -i13;
            }
        }
        int i14 = (int) this.f3625n;
        int abs2 = Math.abs(i9);
        if (abs2 < i14) {
            i9 = 0;
        } else if (abs2 > i13) {
            if (i9 > 0) {
                i9 = i13;
            } else {
                i9 = -i13;
            }
        }
        int abs3 = Math.abs(i10);
        int abs4 = Math.abs(i11);
        int abs5 = Math.abs(i8);
        int abs6 = Math.abs(i9);
        int i15 = abs5 + abs6;
        int i16 = abs3 + abs4;
        if (i8 != 0) {
            f6 = abs5;
            f7 = i15;
        } else {
            f6 = abs3;
            f7 = i16;
        }
        float f10 = f6 / f7;
        if (i9 != 0) {
            f8 = abs6;
            f9 = i15;
        } else {
            f8 = abs4;
            f9 = i16;
        }
        float f11 = f8 / f9;
        d dVar = this.f3630s;
        overScroller.startScroll(left, top, i10, i11, (int) ((f(i11, i9, dVar.d()) * f11) + (f(i10, i8, dVar.c(view)) * f10)));
        p(2);
        return true;
    }

    public final void k(MotionEvent motionEvent) {
        boolean z5;
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f3623l == null) {
            this.f3623l = VelocityTracker.obtain();
        }
        this.f3623l.addMovement(motionEvent);
        d dVar = this.f3630s;
        int i7 = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                if (this.f3614a == 1 && pointerId == this.f3616c) {
                                    int pointerCount = motionEvent.getPointerCount();
                                    while (true) {
                                        if (i7 < pointerCount) {
                                            int pointerId2 = motionEvent.getPointerId(i7);
                                            if (pointerId2 != this.f3616c) {
                                                View i8 = i((int) motionEvent.getX(i7), (int) motionEvent.getY(i7));
                                                View view = this.f3631t;
                                                if (i8 == view && t(pointerId2, view)) {
                                                    i6 = this.f3616c;
                                                    break;
                                                }
                                            }
                                            i7++;
                                        } else {
                                            i6 = -1;
                                            break;
                                        }
                                    }
                                    if (i6 == -1) {
                                        l();
                                    }
                                }
                                e(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        float x2 = motionEvent.getX(actionIndex);
                        float y5 = motionEvent.getY(actionIndex);
                        n(pointerId3, x2, y5);
                        if (this.f3614a == 0) {
                            t(pointerId3, i((int) x2, (int) y5));
                            if ((this.f3619h[pointerId3] & this.f3628q) != 0) {
                                dVar.f();
                                return;
                            }
                            return;
                        }
                        int i9 = (int) x2;
                        int i10 = (int) y5;
                        View view2 = this.f3631t;
                        if (view2 != null && i9 >= view2.getLeft() && i9 < view2.getRight() && i10 >= view2.getTop() && i10 < view2.getBottom()) {
                            i7 = 1;
                        }
                        if (i7 != 0) {
                            t(pointerId3, this.f3631t);
                            return;
                        }
                        return;
                    }
                    if (this.f3614a == 1) {
                        this.f3632u = true;
                        dVar.j(this.f3631t, 0.0f, 0.0f);
                        this.f3632u = false;
                        if (this.f3614a == 1) {
                            p(0);
                        }
                    }
                    a();
                    return;
                }
                if (this.f3614a == 1) {
                    int i11 = this.f3616c;
                    if ((this.f3622k & (1 << i11)) != 0) {
                        i7 = 1;
                    }
                    if (i7 != 0) {
                        int findPointerIndex = motionEvent.findPointerIndex(i11);
                        float x5 = motionEvent.getX(findPointerIndex);
                        float y6 = motionEvent.getY(findPointerIndex);
                        float[] fArr = this.f3618f;
                        int i12 = this.f3616c;
                        int i13 = (int) (x5 - fArr[i12]);
                        int i14 = (int) (y6 - this.g[i12]);
                        int left = this.f3631t.getLeft() + i13;
                        int top = this.f3631t.getTop() + i14;
                        int left2 = this.f3631t.getLeft();
                        int top2 = this.f3631t.getTop();
                        if (i13 != 0) {
                            left = dVar.a(left, this.f3631t);
                            S.i(left - left2, this.f3631t);
                        }
                        if (i14 != 0) {
                            top = dVar.b(this.f3631t, top);
                            S.j(top - top2, this.f3631t);
                        }
                        if (i13 != 0 || i14 != 0) {
                            dVar.i(this.f3631t, left, top);
                        }
                        o(motionEvent);
                        return;
                    }
                    return;
                }
                int pointerCount2 = motionEvent.getPointerCount();
                for (int i15 = 0; i15 < pointerCount2; i15++) {
                    int pointerId4 = motionEvent.getPointerId(i15);
                    if ((this.f3622k & (1 << pointerId4)) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        float x6 = motionEvent.getX(i15);
                        float y7 = motionEvent.getY(i15);
                        float f6 = x6 - this.f3617d[pointerId4];
                        float f7 = y7 - this.e[pointerId4];
                        m(pointerId4, f6, f7);
                        if (this.f3614a == 1) {
                            break;
                        }
                        View i16 = i((int) x6, (int) y7);
                        if (d(i16, f6, f7) && t(pointerId4, i16)) {
                            break;
                        }
                    }
                }
                o(motionEvent);
                return;
            }
            if (this.f3614a == 1) {
                l();
            }
            a();
            return;
        }
        float x7 = motionEvent.getX();
        float y8 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View i17 = i((int) x7, (int) y8);
        n(pointerId5, x7, y8);
        t(pointerId5, i17);
        if ((this.f3619h[pointerId5] & this.f3628q) != 0) {
            dVar.f();
        }
    }

    public final void l() {
        VelocityTracker velocityTracker = this.f3623l;
        float f6 = this.f3624m;
        velocityTracker.computeCurrentVelocity(1000, f6);
        float xVelocity = this.f3623l.getXVelocity(this.f3616c);
        float f7 = this.f3625n;
        float abs = Math.abs(xVelocity);
        if (abs < f7) {
            xVelocity = 0.0f;
        } else if (abs > f6) {
            if (xVelocity > 0.0f) {
                xVelocity = f6;
            } else {
                xVelocity = -f6;
            }
        }
        float yVelocity = this.f3623l.getYVelocity(this.f3616c);
        float f8 = this.f3625n;
        float abs2 = Math.abs(yVelocity);
        if (abs2 < f8) {
            f6 = 0.0f;
        } else if (abs2 > f6) {
            if (yVelocity <= 0.0f) {
                f6 = -f6;
            }
        } else {
            f6 = yVelocity;
        }
        this.f3632u = true;
        this.f3630s.j(this.f3631t, xVelocity, f6);
        this.f3632u = false;
        if (this.f3614a == 1) {
            p(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r4v3, types: [V.d] */
    public final void m(int i6, float f6, float f7) {
        boolean c6 = c(f6, f7, i6, 1);
        boolean z5 = c6;
        if (c(f7, f6, i6, 4)) {
            z5 = (c6 ? 1 : 0) | 4;
        }
        boolean z6 = z5;
        if (c(f6, f7, i6, 2)) {
            z6 = (z5 ? 1 : 0) | 2;
        }
        ?? r02 = z6;
        if (c(f7, f6, i6, 8)) {
            r02 = (z6 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f3620i;
            iArr[i6] = iArr[i6] | r02;
            this.f3630s.e(r02, i6);
        }
    }

    public final void n(int i6, float f6, float f7) {
        float[] fArr = this.f3617d;
        int i7 = 0;
        if (fArr == null || fArr.length <= i6) {
            int i8 = i6 + 1;
            float[] fArr2 = new float[i8];
            float[] fArr3 = new float[i8];
            float[] fArr4 = new float[i8];
            float[] fArr5 = new float[i8];
            int[] iArr = new int[i8];
            int[] iArr2 = new int[i8];
            int[] iArr3 = new int[i8];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f3618f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f3619h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f3620i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f3621j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f3617d = fArr2;
            this.e = fArr3;
            this.f3618f = fArr4;
            this.g = fArr5;
            this.f3619h = iArr;
            this.f3620i = iArr2;
            this.f3621j = iArr3;
        }
        float[] fArr9 = this.f3617d;
        this.f3618f[i6] = f6;
        fArr9[i6] = f6;
        float[] fArr10 = this.e;
        this.g[i6] = f7;
        fArr10[i6] = f7;
        int[] iArr7 = this.f3619h;
        int i9 = (int) f6;
        int i10 = (int) f7;
        ViewGroup viewGroup = this.f3633v;
        if (i9 < viewGroup.getLeft() + this.f3626o) {
            i7 = 1;
        }
        if (i10 < viewGroup.getTop() + this.f3626o) {
            i7 |= 4;
        }
        if (i9 > viewGroup.getRight() - this.f3626o) {
            i7 |= 2;
        }
        if (i10 > viewGroup.getBottom() - this.f3626o) {
            i7 |= 8;
        }
        iArr7[i6] = i7;
        this.f3622k = (1 << i6) | this.f3622k;
    }

    public final void o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i6 = 0; i6 < pointerCount; i6++) {
            int pointerId = motionEvent.getPointerId(i6);
            if ((this.f3622k & (1 << pointerId)) != 0) {
                float x2 = motionEvent.getX(i6);
                float y5 = motionEvent.getY(i6);
                this.f3618f[pointerId] = x2;
                this.g[pointerId] = y5;
            }
        }
    }

    public final void p(int i6) {
        this.f3633v.removeCallbacks(this.f3634w);
        if (this.f3614a != i6) {
            this.f3614a = i6;
            this.f3630s.h(i6);
            if (this.f3614a == 0) {
                this.f3631t = null;
            }
        }
    }

    public final boolean q(int i6, int i7) {
        if (this.f3632u) {
            return j(i6, i7, (int) this.f3623l.getXVelocity(this.f3616c), (int) this.f3623l.getYVelocity(this.f3616c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d4, code lost:
    
        if (r13 != r12) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(MotionEvent motionEvent) {
        boolean z5;
        View i6;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f3623l == null) {
            this.f3623l = VelocityTracker.obtain();
        }
        this.f3623l.addMovement(motionEvent);
        d dVar = this.f3630s;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                e(motionEvent.getPointerId(actionIndex));
                            }
                        } else {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x2 = motionEvent.getX(actionIndex);
                            float y5 = motionEvent.getY(actionIndex);
                            n(pointerId, x2, y5);
                            int i7 = this.f3614a;
                            if (i7 == 0) {
                                if ((this.f3619h[pointerId] & this.f3628q) != 0) {
                                    dVar.f();
                                }
                            } else if (i7 == 2 && (i6 = i((int) x2, (int) y5)) == this.f3631t) {
                                t(pointerId, i6);
                            }
                        }
                    }
                } else if (this.f3617d != null && this.e != null) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i8 = 0; i8 < pointerCount; i8++) {
                        int pointerId2 = motionEvent.getPointerId(i8);
                        if ((this.f3622k & (1 << pointerId2)) != 0) {
                            float x5 = motionEvent.getX(i8);
                            float y6 = motionEvent.getY(i8);
                            float f6 = x5 - this.f3617d[pointerId2];
                            float f7 = y6 - this.e[pointerId2];
                            View i9 = i((int) x5, (int) y6);
                            if (i9 != null && d(i9, f6, f7)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                int left = i9.getLeft();
                                int a6 = dVar.a(((int) f6) + left, i9);
                                int top = i9.getTop();
                                int b2 = dVar.b(i9, ((int) f7) + top);
                                int c6 = dVar.c(i9);
                                int d6 = dVar.d();
                                if (c6 != 0) {
                                    if (c6 > 0) {
                                    }
                                }
                                if (d6 == 0) {
                                    break;
                                }
                                if (d6 > 0 && b2 == top) {
                                    break;
                                }
                            }
                            m(pointerId2, f6, f7);
                            if (this.f3614a == 1) {
                                break;
                            }
                            if (z5 && t(pointerId2, i9)) {
                                break;
                            }
                        }
                    }
                    o(motionEvent);
                }
            }
            a();
        } else {
            float x6 = motionEvent.getX();
            float y7 = motionEvent.getY();
            int pointerId3 = motionEvent.getPointerId(0);
            n(pointerId3, x6, y7);
            View i10 = i((int) x6, (int) y7);
            if (i10 == this.f3631t && this.f3614a == 2) {
                t(pointerId3, i10);
            }
            if ((this.f3619h[pointerId3] & this.f3628q) != 0) {
                dVar.f();
            }
        }
        if (this.f3614a == 1) {
            return true;
        }
        return false;
    }

    public final boolean s(View view, int i6, int i7) {
        this.f3631t = view;
        this.f3616c = -1;
        boolean j6 = j(i6, i7, 0, 0);
        if (!j6 && this.f3614a == 0 && this.f3631t != null) {
            this.f3631t = null;
        }
        return j6;
    }

    public final boolean t(int i6, View view) {
        if (view == this.f3631t && this.f3616c == i6) {
            return true;
        }
        if (view != null && this.f3630s.k(i6, view)) {
            this.f3616c = i6;
            b(i6, view);
            return true;
        }
        return false;
    }
}
