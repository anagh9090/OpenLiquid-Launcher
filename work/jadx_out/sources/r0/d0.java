package r0;

import android.os.Build;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;
import r.C2041g;

/* loaded from: classes.dex */
public final class d0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public int f23665k;

    /* renamed from: l, reason: collision with root package name */
    public int f23666l;

    /* renamed from: m, reason: collision with root package name */
    public OverScroller f23667m;

    /* renamed from: n, reason: collision with root package name */
    public Interpolator f23668n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f23669o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f23670p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f23671q;

    public d0(RecyclerView recyclerView) {
        this.f23671q = recyclerView;
        A3.g gVar = RecyclerView.f6399S0;
        this.f23668n = gVar;
        this.f23669o = false;
        this.f23670p = false;
        this.f23667m = new OverScroller(recyclerView.getContext(), gVar);
    }

    public final void a(int i6, int i7) {
        RecyclerView recyclerView = this.f23671q;
        recyclerView.setScrollState(2);
        this.f23666l = 0;
        this.f23665k = 0;
        Interpolator interpolator = this.f23668n;
        A3.g gVar = RecyclerView.f6399S0;
        if (interpolator != gVar) {
            this.f23668n = gVar;
            this.f23667m = new OverScroller(recyclerView.getContext(), gVar);
        }
        this.f23667m.fling(0, 0, i6, i7, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.f23669o) {
            this.f23670p = true;
            return;
        }
        RecyclerView recyclerView = this.f23671q;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = O.S.f2213a;
        recyclerView.postOnAnimation(this);
    }

    public final void c(int i6, int i7, int i8, Interpolator interpolator) {
        boolean z5;
        int height;
        RecyclerView recyclerView = this.f23671q;
        if (i8 == Integer.MIN_VALUE) {
            int abs = Math.abs(i6);
            int abs2 = Math.abs(i7);
            if (abs > abs2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                height = recyclerView.getWidth();
            } else {
                height = recyclerView.getHeight();
            }
            if (!z5) {
                abs = abs2;
            }
            i8 = Math.min((int) (((abs / height) + 1.0f) * 300.0f), 2000);
        }
        int i9 = i8;
        if (interpolator == null) {
            interpolator = RecyclerView.f6399S0;
        }
        if (this.f23668n != interpolator) {
            this.f23668n = interpolator;
            this.f23667m = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f23666l = 0;
        this.f23665k = 0;
        recyclerView.setScrollState(2);
        this.f23667m.startScroll(0, 0, i6, i7, i9);
        if (Build.VERSION.SDK_INT < 23) {
            this.f23667m.computeScrollOffset();
        }
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        int i7;
        int i8;
        int i9;
        boolean awakenScrollBars;
        boolean z5;
        boolean z6;
        boolean z7;
        int i10;
        RecyclerView recyclerView = this.f23671q;
        if (recyclerView.f6469x == null) {
            recyclerView.removeCallbacks(this);
            this.f23667m.abortAnimation();
            return;
        }
        this.f23670p = false;
        this.f23669o = true;
        recyclerView.s();
        OverScroller overScroller = this.f23667m;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i11 = currX - this.f23665k;
            int i12 = currY - this.f23666l;
            this.f23665k = currX;
            this.f23666l = currY;
            int r5 = RecyclerView.r(i11, recyclerView.f6429S, recyclerView.f6431U, recyclerView.getWidth());
            int r6 = RecyclerView.r(i12, recyclerView.f6430T, recyclerView.f6432V, recyclerView.getHeight());
            int[] iArr = recyclerView.f6408D0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean y5 = recyclerView.y(r5, r6, 1, iArr, null);
            int[] iArr2 = recyclerView.f6408D0;
            if (y5) {
                r5 -= iArr2[0];
                r6 -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.q(r5, r6);
            }
            if (recyclerView.f6467w != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.o0(r5, r6, iArr2);
                int i13 = iArr2[0];
                int i14 = iArr2[1];
                int i15 = r5 - i13;
                int i16 = r6 - i14;
                C2089x c2089x = recyclerView.f6469x.e;
                if (c2089x != null && !c2089x.f23869d && c2089x.e) {
                    int b2 = recyclerView.f6458r0.b();
                    if (b2 == 0) {
                        c2089x.g();
                    } else if (c2089x.f23866a >= b2) {
                        c2089x.f23866a = b2 - 1;
                        c2089x.e(i13, i14);
                    } else {
                        c2089x.e(i13, i14);
                    }
                }
                i6 = i15;
                i8 = i13;
                i7 = i16;
                i9 = i14;
            } else {
                i6 = r5;
                i7 = r6;
                i8 = 0;
                i9 = 0;
            }
            if (!recyclerView.f6473z.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f6408D0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.z(i8, i9, i6, i7, null, 1, iArr3);
            int i17 = i6 - iArr2[0];
            int i18 = i7 - iArr2[1];
            if (i8 != 0 || i9 != 0) {
                recyclerView.A(i8, i9);
            }
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            if (overScroller.getCurrX() == overScroller.getFinalX()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (overScroller.getCurrY() == overScroller.getFinalY()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (!overScroller.isFinished() && ((!z5 && i17 == 0) || (!z6 && i18 == 0))) {
                z7 = false;
            } else {
                z7 = true;
            }
            C2089x c2089x2 = recyclerView.f6469x.e;
            if ((c2089x2 == null || !c2089x2.f23869d) && z7) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i17 < 0) {
                        i10 = -currVelocity;
                    } else if (i17 > 0) {
                        i10 = currVelocity;
                    } else {
                        i10 = 0;
                    }
                    if (i18 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i18 <= 0) {
                        currVelocity = 0;
                    }
                    if (i10 < 0) {
                        recyclerView.C();
                        if (recyclerView.f6429S.isFinished()) {
                            recyclerView.f6429S.onAbsorb(-i10);
                        }
                    } else if (i10 > 0) {
                        recyclerView.E();
                        if (recyclerView.f6431U.isFinished()) {
                            recyclerView.f6431U.onAbsorb(i10);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.F();
                        if (recyclerView.f6430T.isFinished()) {
                            recyclerView.f6430T.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.B();
                        if (recyclerView.f6432V.isFinished()) {
                            recyclerView.f6432V.onAbsorb(currVelocity);
                        }
                    }
                    if (i10 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = O.S.f2213a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.f6397Q0) {
                    C2041g c2041g = recyclerView.f6456q0;
                    int[] iArr4 = c2041g.f23565c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    c2041g.f23566d = 0;
                }
            } else {
                b();
                RunnableC2076k runnableC2076k = recyclerView.f6454p0;
                if (runnableC2076k != null) {
                    runnableC2076k.a(recyclerView, i8, i9);
                }
            }
        }
        C2089x c2089x3 = recyclerView.f6469x.e;
        if (c2089x3 != null && c2089x3.f23869d) {
            c2089x3.e(0, 0);
        }
        this.f23669o = false;
        if (this.f23670p) {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = O.S.f2213a;
            recyclerView.postOnAnimation(this);
        } else {
            recyclerView.setScrollState(0);
            recyclerView.v0(1);
        }
    }
}
