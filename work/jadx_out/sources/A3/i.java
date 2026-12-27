package A3;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: u, reason: collision with root package name */
    public static final g f145u = new g(0);

    /* renamed from: a, reason: collision with root package name */
    public int f146a;

    /* renamed from: b, reason: collision with root package name */
    public int f147b;

    /* renamed from: d, reason: collision with root package name */
    public float[] f149d;
    public float[] e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f150f;
    public float[] g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f151h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f152i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f153j;

    /* renamed from: k, reason: collision with root package name */
    public VelocityTracker f154k;

    /* renamed from: l, reason: collision with root package name */
    public final float f155l;

    /* renamed from: m, reason: collision with root package name */
    public float f156m;

    /* renamed from: n, reason: collision with root package name */
    public final int f157n;

    /* renamed from: o, reason: collision with root package name */
    public final OverScroller f158o;

    /* renamed from: p, reason: collision with root package name */
    public final R0.f f159p;

    /* renamed from: q, reason: collision with root package name */
    public View f160q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f161r;

    /* renamed from: s, reason: collision with root package name */
    public final f f162s;

    /* renamed from: c, reason: collision with root package name */
    public int f148c = -1;

    /* renamed from: t, reason: collision with root package name */
    public final h f163t = new h(0, this);

    public i(Context context, f fVar, Interpolator interpolator, R0.f fVar2) {
        this.f162s = fVar;
        this.f159p = fVar2;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f157n = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f147b = viewConfiguration.getScaledTouchSlop();
        this.f155l = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f156m = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f158o = new OverScroller(context, interpolator == null ? f145u : interpolator);
    }

    public final void a() {
        b();
        if (this.f146a == 2) {
            OverScroller overScroller = this.f158o;
            overScroller.getCurrX();
            overScroller.getCurrY();
            overScroller.abortAnimation();
            overScroller.getCurrX();
            this.f159p.B(overScroller.getCurrY(), this.f160q);
        }
        l(0);
    }

    public final void b() {
        this.f148c = -1;
        float[] fArr = this.f149d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.e, 0.0f);
            Arrays.fill(this.f150f, 0.0f);
            Arrays.fill(this.g, 0.0f);
            Arrays.fill(this.f151h, 0);
            Arrays.fill(this.f152i, 0);
            Arrays.fill(this.f153j, 0);
        }
        VelocityTracker velocityTracker = this.f154k;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f154k = null;
        }
    }

    public final void c(int i6) {
        float[] fArr = this.f149d;
        if (fArr != null && fArr.length > i6) {
            fArr[i6] = 0.0f;
            this.e[i6] = 0.0f;
            this.f150f[i6] = 0.0f;
            this.g[i6] = 0.0f;
            this.f151h[i6] = 0;
            this.f152i[i6] = 0;
            this.f153j[i6] = 0;
        }
    }

    public final int d(int i6, int i7, int i8) {
        int abs;
        if (i6 == 0) {
            return 0;
        }
        float width = this.f162s.getWidth() / 2;
        float sin = (((float) Math.sin((float) ((Math.min(1.0f, Math.abs(i6) / r0) - 0.5f) * 0.4712389167638204d))) * width) + width;
        int abs2 = Math.abs(i7);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(sin / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i6) / i8) + 1.0f) * 256.0f);
        }
        return Math.min(abs, 600);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f6) {
        int e;
        i iVar;
        this.f161r = true;
        View view = this.f160q;
        R0.f fVar = this.f159p;
        Objects.toString(view);
        f fVar2 = (f) fVar.f2873l;
        if (fVar2.f133r) {
            f6 = -f6;
        }
        if (f6 > 0.0f) {
            float f7 = fVar2.f109D;
            float f8 = fVar2.f111F;
            if (f7 <= f8) {
                e = fVar2.e(f8);
                iVar = fVar2.f121P;
                if (iVar != null) {
                    int left = view.getLeft();
                    if (iVar.f161r) {
                        iVar.g(left, e, (int) iVar.f154k.getXVelocity(iVar.f148c), (int) iVar.f154k.getYVelocity(iVar.f148c));
                    } else {
                        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
                    }
                }
                fVar2.invalidate();
                this.f161r = false;
                if (this.f146a != 1) {
                    l(0);
                    return;
                }
                return;
            }
        }
        if (f6 > 0.0f && fVar2.f109D > fVar2.f111F) {
            e = fVar2.e(1.0f);
        } else {
            if (f6 < 0.0f) {
                float f9 = fVar2.f109D;
                float f10 = fVar2.f111F;
                if (f9 >= f10) {
                    e = fVar2.e(f10);
                }
            }
            if (f6 < 0.0f && fVar2.f109D < fVar2.f111F) {
                e = fVar2.e(0.0f);
            } else {
                float f11 = fVar2.f109D;
                float f12 = fVar2.f111F;
                if (f11 >= (f12 + 1.0f) / 2.0f) {
                    e = fVar2.e(1.0f);
                } else if (f11 >= f12 / 2.0f) {
                    e = fVar2.e(f12);
                } else {
                    e = fVar2.e(0.0f);
                }
            }
        }
        iVar = fVar2.f121P;
        if (iVar != null) {
        }
        fVar2.invalidate();
        this.f161r = false;
        if (this.f146a != 1) {
        }
    }

    public final View f(int i6, int i7) {
        f fVar = this.f162s;
        for (int childCount = fVar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = fVar.getChildAt(childCount);
            if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && i7 >= childAt.getTop() && i7 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean g(int i6, int i7, int i8, int i9) {
        float f6;
        float f7;
        float f8;
        float f9;
        int left = this.f160q.getLeft();
        int top = this.f160q.getTop();
        int i10 = i6 - left;
        int i11 = i7 - top;
        OverScroller overScroller = this.f158o;
        if (i10 == 0 && i11 == 0) {
            overScroller.abortAnimation();
            l(0);
            return false;
        }
        View view = this.f160q;
        int i12 = (int) this.f156m;
        int i13 = (int) this.f155l;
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
        int i14 = (int) this.f156m;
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
        R0.f fVar = this.f159p;
        int d6 = d(i10, i8, 0);
        Objects.toString(view);
        overScroller.startScroll(left, top, i10, i11, (int) ((d(i11, i9, ((f) fVar.f2873l).f110E) * f11) + (d6 * f10)));
        l(2);
        return true;
    }

    public final void h(MotionEvent motionEvent) {
        boolean z5;
        int min;
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f154k == null) {
            this.f154k = VelocityTracker.obtain();
        }
        this.f154k.addMovement(motionEvent);
        int i7 = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                if (this.f146a == 1 && pointerId == this.f148c) {
                                    int pointerCount = motionEvent.getPointerCount();
                                    while (true) {
                                        if (i7 < pointerCount) {
                                            int pointerId2 = motionEvent.getPointerId(i7);
                                            if (pointerId2 != this.f148c) {
                                                View f6 = f((int) motionEvent.getX(i7), (int) motionEvent.getY(i7));
                                                View view = this.f160q;
                                                if (f6 == view && m(pointerId2, view)) {
                                                    i6 = this.f148c;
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
                                        i();
                                    }
                                }
                                c(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        float x2 = motionEvent.getX(actionIndex);
                        float y5 = motionEvent.getY(actionIndex);
                        j(pointerId3, x2, y5);
                        if (this.f146a == 0) {
                            m(pointerId3, f((int) x2, (int) y5));
                            int i8 = this.f151h[pointerId3];
                            return;
                        }
                        int i9 = (int) x2;
                        int i10 = (int) y5;
                        View view2 = this.f160q;
                        if (view2 != null && i9 >= view2.getLeft() && i9 < view2.getRight() && i10 >= view2.getTop() && i10 < view2.getBottom()) {
                            i7 = 1;
                        }
                        if (i7 != 0) {
                            m(pointerId3, this.f160q);
                            return;
                        }
                        return;
                    }
                    if (this.f146a == 1) {
                        e(0.0f);
                    }
                    b();
                    return;
                }
                int i11 = this.f146a;
                R0.f fVar = this.f159p;
                if (i11 == 1) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f148c);
                    float x5 = motionEvent.getX(findPointerIndex);
                    float y6 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f150f;
                    int i12 = this.f148c;
                    int i13 = (int) (x5 - fArr[i12]);
                    int i14 = (int) (y6 - this.g[i12]);
                    this.f160q.getLeft();
                    int top = this.f160q.getTop() + i14;
                    int left = this.f160q.getLeft();
                    int top2 = this.f160q.getTop();
                    if (i13 != 0) {
                        this.f160q.offsetLeftAndRight(0 - left);
                    }
                    if (i14 != 0) {
                        Objects.toString(this.f160q);
                        f fVar2 = (f) fVar.f2873l;
                        int e = fVar2.e(0.0f);
                        int e4 = fVar2.e(1.0f);
                        if (fVar2.f133r) {
                            min = Math.min(Math.max(top, e4), e);
                        } else {
                            min = Math.min(Math.max(top, e), e4);
                        }
                        top = min;
                        this.f160q.offsetTopAndBottom(top - top2);
                    }
                    if (i13 != 0 || i14 != 0) {
                        fVar.B(top, this.f160q);
                    }
                    k(motionEvent);
                    return;
                }
                int pointerCount2 = motionEvent.getPointerCount();
                for (int i15 = 0; i15 < pointerCount2; i15++) {
                    int pointerId4 = motionEvent.getPointerId(i15);
                    float x6 = motionEvent.getX(i15);
                    float y7 = motionEvent.getY(i15);
                    float f7 = x6 - this.f149d[pointerId4];
                    float f8 = y7 - this.e[pointerId4];
                    Math.abs(f7);
                    Math.abs(f8);
                    int i16 = this.f151h[pointerId4];
                    Math.abs(f8);
                    Math.abs(f7);
                    int i17 = this.f151h[pointerId4];
                    Math.abs(f7);
                    Math.abs(f8);
                    int i18 = this.f151h[pointerId4];
                    Math.abs(f8);
                    Math.abs(f7);
                    int i19 = this.f151h[pointerId4];
                    if (this.f146a == 1) {
                        break;
                    }
                    View f9 = f((int) this.f149d[pointerId4], (int) this.e[pointerId4]);
                    if (f9 != null) {
                        Objects.toString(f9);
                        if (((f) fVar.f2873l).f110E > 0 && Math.abs(f8) > this.f147b) {
                            z5 = true;
                            if (!z5 && m(pointerId4, f9)) {
                                break;
                            }
                        }
                    }
                    z5 = false;
                    if (!z5) {
                    }
                }
                k(motionEvent);
                return;
            }
            if (this.f146a == 1) {
                i();
            }
            b();
            return;
        }
        float x7 = motionEvent.getX();
        float y8 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View f10 = f((int) x7, (int) y8);
        j(pointerId5, x7, y8);
        m(pointerId5, f10);
        int i20 = this.f151h[pointerId5];
    }

    public final void i() {
        VelocityTracker velocityTracker = this.f154k;
        float f6 = this.f155l;
        velocityTracker.computeCurrentVelocity(1000, f6);
        Math.abs(this.f154k.getXVelocity(this.f148c));
        float yVelocity = this.f154k.getYVelocity(this.f148c);
        float f7 = this.f156m;
        float abs = Math.abs(yVelocity);
        if (abs < f7) {
            f6 = 0.0f;
        } else if (abs > f6) {
            if (yVelocity <= 0.0f) {
                f6 = -f6;
            }
        } else {
            f6 = yVelocity;
        }
        e(f6);
    }

    public final void j(int i6, float f6, float f7) {
        float[] fArr = this.f149d;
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
                float[] fArr7 = this.f150f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f151h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f152i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f153j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f149d = fArr2;
            this.e = fArr3;
            this.f150f = fArr4;
            this.g = fArr5;
            this.f151h = iArr;
            this.f152i = iArr2;
            this.f153j = iArr3;
        }
        float[] fArr9 = this.f149d;
        this.f150f[i6] = f6;
        fArr9[i6] = f6;
        float[] fArr10 = this.e;
        this.g[i6] = f7;
        fArr10[i6] = f7;
        int[] iArr7 = this.f151h;
        int i9 = (int) f6;
        int i10 = (int) f7;
        f fVar = this.f162s;
        int left = fVar.getLeft();
        int i11 = this.f157n;
        if (i9 < left + i11) {
            i7 = 1;
        }
        if (i10 < fVar.getTop() + i11) {
            i7 |= 4;
        }
        if (i9 > fVar.getRight() - i11) {
            i7 |= 2;
        }
        if (i10 > fVar.getBottom() - i11) {
            i7 |= 8;
        }
        iArr7[i6] = i7;
    }

    public final void k(MotionEvent motionEvent) {
        float[] fArr;
        int pointerCount = motionEvent.getPointerCount();
        for (int i6 = 0; i6 < pointerCount; i6++) {
            int pointerId = motionEvent.getPointerId(i6);
            float x2 = motionEvent.getX(i6);
            float y5 = motionEvent.getY(i6);
            float[] fArr2 = this.f150f;
            if (fArr2 != null && (fArr = this.g) != null && fArr2.length > pointerId && fArr.length > pointerId) {
                fArr2[pointerId] = x2;
                fArr[pointerId] = y5;
            }
        }
    }

    public final void l(int i6) {
        if (this.f146a != i6) {
            this.f146a = i6;
            f fVar = (f) this.f159p.f2873l;
            i iVar = fVar.f121P;
            if (iVar != null && iVar.f146a == 0) {
                fVar.f109D = fVar.f(fVar.f141z.getTop());
                fVar.b();
                float f6 = fVar.f109D;
                if (f6 == 1.0f) {
                    fVar.u();
                    fVar.setPanelStateInternal(e.f99k);
                } else if (f6 == 0.0f) {
                    fVar.setPanelStateInternal(e.f100l);
                } else if (f6 < 0.0f) {
                    fVar.setPanelStateInternal(e.f102n);
                    fVar.f141z.setVisibility(4);
                } else {
                    fVar.u();
                    fVar.setPanelStateInternal(e.f101m);
                }
            }
            if (this.f146a == 0) {
                this.f160q = null;
            }
        }
    }

    public final boolean m(int i6, View view) {
        if (view == this.f160q && this.f148c == i6) {
            return true;
        }
        if (view != null) {
            R0.f fVar = this.f159p;
            Objects.toString(view);
            f fVar2 = (f) fVar.f2873l;
            if (!fVar2.f112G && view == fVar2.f141z) {
                this.f148c = i6;
                ViewParent parent = view.getParent();
                f fVar3 = this.f162s;
                if (parent == fVar3) {
                    this.f160q = view;
                    this.f148c = i6;
                    Objects.toString(view);
                    int childCount = fVar2.getChildCount();
                    for (int i7 = 0; i7 < childCount; i7++) {
                        View childAt = fVar2.getChildAt(i7);
                        if (childAt.getVisibility() == 4) {
                            childAt.setVisibility(0);
                        }
                    }
                    l(1);
                    return true;
                }
                throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + fVar3 + ")");
            }
        }
        return false;
    }
}
