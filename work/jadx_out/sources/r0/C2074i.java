package r0;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: r0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2074i extends AbstractC2055J implements InterfaceC2061P {

    /* renamed from: M, reason: collision with root package name */
    public static final int[] f23724M = {R.attr.state_pressed};

    /* renamed from: N, reason: collision with root package name */
    public static final int[] f23725N = new int[0];

    /* renamed from: C, reason: collision with root package name */
    public final RecyclerView f23728C;

    /* renamed from: J, reason: collision with root package name */
    public final ValueAnimator f23735J;

    /* renamed from: K, reason: collision with root package name */
    public int f23736K;

    /* renamed from: L, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.G f23737L;

    /* renamed from: k, reason: collision with root package name */
    public final int f23738k;

    /* renamed from: l, reason: collision with root package name */
    public final int f23739l;

    /* renamed from: m, reason: collision with root package name */
    public final StateListDrawable f23740m;

    /* renamed from: n, reason: collision with root package name */
    public final Drawable f23741n;

    /* renamed from: o, reason: collision with root package name */
    public final int f23742o;

    /* renamed from: p, reason: collision with root package name */
    public final int f23743p;

    /* renamed from: q, reason: collision with root package name */
    public final StateListDrawable f23744q;

    /* renamed from: r, reason: collision with root package name */
    public final Drawable f23745r;

    /* renamed from: s, reason: collision with root package name */
    public final int f23746s;

    /* renamed from: t, reason: collision with root package name */
    public final int f23747t;

    /* renamed from: u, reason: collision with root package name */
    public int f23748u;

    /* renamed from: v, reason: collision with root package name */
    public int f23749v;

    /* renamed from: w, reason: collision with root package name */
    public float f23750w;

    /* renamed from: x, reason: collision with root package name */
    public int f23751x;

    /* renamed from: y, reason: collision with root package name */
    public int f23752y;

    /* renamed from: z, reason: collision with root package name */
    public float f23753z;

    /* renamed from: A, reason: collision with root package name */
    public int f23726A = 0;

    /* renamed from: B, reason: collision with root package name */
    public int f23727B = 0;

    /* renamed from: D, reason: collision with root package name */
    public boolean f23729D = false;

    /* renamed from: E, reason: collision with root package name */
    public boolean f23730E = false;

    /* renamed from: F, reason: collision with root package name */
    public int f23731F = 0;

    /* renamed from: G, reason: collision with root package name */
    public int f23732G = 0;

    /* renamed from: H, reason: collision with root package name */
    public final int[] f23733H = new int[2];

    /* renamed from: I, reason: collision with root package name */
    public final int[] f23734I = new int[2];

    public C2074i(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i6, int i7, int i8) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f23735J = ofFloat;
        this.f23736K = 0;
        com.google.android.gms.ads.internal.util.G g = new com.google.android.gms.ads.internal.util.G(11, this);
        this.f23737L = g;
        B3.p pVar = new B3.p(6, this);
        this.f23740m = stateListDrawable;
        this.f23741n = drawable;
        this.f23744q = stateListDrawable2;
        this.f23745r = drawable2;
        this.f23742o = Math.max(i6, stateListDrawable.getIntrinsicWidth());
        this.f23743p = Math.max(i6, drawable.getIntrinsicWidth());
        this.f23746s = Math.max(i6, stateListDrawable2.getIntrinsicWidth());
        this.f23747t = Math.max(i6, drawable2.getIntrinsicWidth());
        this.f23738k = i7;
        this.f23739l = i8;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new H2.c(2, this));
        ofFloat.addUpdateListener(new I3.a(4, this));
        RecyclerView recyclerView2 = this.f23728C;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                recyclerView2.k0(this);
                RecyclerView recyclerView3 = this.f23728C;
                recyclerView3.f6401A.remove(this);
                if (recyclerView3.f6403B == this) {
                    recyclerView3.f6403B = null;
                }
                ArrayList arrayList = this.f23728C.f6462t0;
                if (arrayList != null) {
                    arrayList.remove(pVar);
                }
                this.f23728C.removeCallbacks(g);
            }
            this.f23728C = recyclerView;
            if (recyclerView != null) {
                recyclerView.l(this);
                this.f23728C.f6401A.add(this);
                this.f23728C.m(pVar);
            }
        }
    }

    public static int k(float f6, float f7, int[] iArr, int i6, int i7, int i8) {
        int i9 = iArr[1] - iArr[0];
        if (i9 != 0) {
            int i10 = i6 - i8;
            int i11 = (int) (((f7 - f6) / i9) * i10);
            int i12 = i7 + i11;
            if (i12 < i10 && i12 >= 0) {
                return i11;
            }
        }
        return 0;
    }

    @Override // r0.InterfaceC2061P
    public final void b(MotionEvent motionEvent) {
        if (this.f23731F != 0) {
            if (motionEvent.getAction() == 0) {
                boolean j6 = j(motionEvent.getX(), motionEvent.getY());
                boolean i6 = i(motionEvent.getX(), motionEvent.getY());
                if (j6 || i6) {
                    if (i6) {
                        this.f23732G = 1;
                        this.f23753z = (int) motionEvent.getX();
                    } else if (j6) {
                        this.f23732G = 2;
                        this.f23750w = (int) motionEvent.getY();
                    }
                    l(2);
                    return;
                }
                return;
            }
            if (motionEvent.getAction() == 1 && this.f23731F == 2) {
                this.f23750w = 0.0f;
                this.f23753z = 0.0f;
                l(1);
                this.f23732G = 0;
                return;
            }
            if (motionEvent.getAction() == 2 && this.f23731F == 2) {
                m();
                int i7 = this.f23732G;
                int i8 = this.f23739l;
                if (i7 == 1) {
                    float x2 = motionEvent.getX();
                    int[] iArr = this.f23734I;
                    iArr[0] = i8;
                    int i9 = this.f23726A - i8;
                    iArr[1] = i9;
                    float max = Math.max(i8, Math.min(i9, x2));
                    if (Math.abs(this.f23752y - max) >= 2.0f) {
                        int k5 = k(this.f23753z, max, iArr, this.f23728C.computeHorizontalScrollRange(), this.f23728C.computeHorizontalScrollOffset(), this.f23726A);
                        if (k5 != 0) {
                            this.f23728C.scrollBy(k5, 0);
                        }
                        this.f23753z = max;
                    }
                }
                if (this.f23732G == 2) {
                    float y5 = motionEvent.getY();
                    int[] iArr2 = this.f23733H;
                    iArr2[0] = i8;
                    int i10 = this.f23727B - i8;
                    iArr2[1] = i10;
                    float max2 = Math.max(i8, Math.min(i10, y5));
                    if (Math.abs(this.f23749v - max2) >= 2.0f) {
                        int k6 = k(this.f23750w, max2, iArr2, this.f23728C.computeVerticalScrollRange(), this.f23728C.computeVerticalScrollOffset(), this.f23727B);
                        if (k6 != 0) {
                            this.f23728C.scrollBy(0, k6);
                        }
                        this.f23750w = max2;
                    }
                }
            }
        }
    }

    @Override // r0.InterfaceC2061P
    public final boolean d(MotionEvent motionEvent) {
        int i6 = this.f23731F;
        if (i6 == 1) {
            boolean j6 = j(motionEvent.getX(), motionEvent.getY());
            boolean i7 = i(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (j6 || i7) {
                    if (i7) {
                        this.f23732G = 1;
                        this.f23753z = (int) motionEvent.getX();
                    } else if (j6) {
                        this.f23732G = 2;
                        this.f23750w = (int) motionEvent.getY();
                    }
                    l(2);
                    return true;
                }
                return false;
            }
            return false;
        }
        if (i6 == 2) {
            return true;
        }
        return false;
    }

    @Override // r0.AbstractC2055J
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        int i6 = this.f23726A;
        RecyclerView recyclerView2 = this.f23728C;
        if (i6 == recyclerView2.getWidth() && this.f23727B == recyclerView2.getHeight()) {
            if (this.f23736K != 0) {
                if (this.f23729D) {
                    int i7 = this.f23726A;
                    int i8 = this.f23742o;
                    int i9 = i7 - i8;
                    int i10 = this.f23749v;
                    int i11 = this.f23748u;
                    int i12 = i10 - (i11 / 2);
                    StateListDrawable stateListDrawable = this.f23740m;
                    stateListDrawable.setBounds(0, 0, i8, i11);
                    int i13 = this.f23727B;
                    int i14 = this.f23743p;
                    Drawable drawable = this.f23741n;
                    drawable.setBounds(0, 0, i14, i13);
                    WeakHashMap weakHashMap = O.S.f2213a;
                    if (recyclerView2.getLayoutDirection() == 1) {
                        drawable.draw(canvas);
                        canvas.translate(i8, i12);
                        canvas.scale(-1.0f, 1.0f);
                        stateListDrawable.draw(canvas);
                        canvas.scale(-1.0f, 1.0f);
                        canvas.translate(-i8, -i12);
                    } else {
                        canvas.translate(i9, 0.0f);
                        drawable.draw(canvas);
                        canvas.translate(0.0f, i12);
                        stateListDrawable.draw(canvas);
                        canvas.translate(-i9, -i12);
                    }
                }
                if (this.f23730E) {
                    int i15 = this.f23727B;
                    int i16 = this.f23746s;
                    int i17 = i15 - i16;
                    int i18 = this.f23752y;
                    int i19 = this.f23751x;
                    int i20 = i18 - (i19 / 2);
                    StateListDrawable stateListDrawable2 = this.f23744q;
                    stateListDrawable2.setBounds(0, 0, i19, i16);
                    int i21 = this.f23726A;
                    int i22 = this.f23747t;
                    Drawable drawable2 = this.f23745r;
                    drawable2.setBounds(0, 0, i21, i22);
                    canvas.translate(0.0f, i17);
                    drawable2.draw(canvas);
                    canvas.translate(i20, 0.0f);
                    stateListDrawable2.draw(canvas);
                    canvas.translate(-i20, -i17);
                    return;
                }
                return;
            }
            return;
        }
        this.f23726A = recyclerView2.getWidth();
        this.f23727B = recyclerView2.getHeight();
        l(0);
    }

    public final boolean i(float f6, float f7) {
        if (f7 >= this.f23727B - this.f23746s) {
            int i6 = this.f23752y;
            int i7 = this.f23751x;
            if (f6 >= i6 - (i7 / 2) && f6 <= (i7 / 2) + i6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean j(float f6, float f7) {
        boolean z5;
        RecyclerView recyclerView = this.f23728C;
        WeakHashMap weakHashMap = O.S.f2213a;
        if (recyclerView.getLayoutDirection() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i6 = this.f23742o;
        if (!z5 ? f6 >= this.f23726A - i6 : f6 <= i6) {
            int i7 = this.f23749v;
            int i8 = this.f23748u / 2;
            if (f7 >= i7 - i8 && f7 <= i8 + i7) {
                return true;
            }
        }
        return false;
    }

    public final void l(int i6) {
        com.google.android.gms.ads.internal.util.G g = this.f23737L;
        StateListDrawable stateListDrawable = this.f23740m;
        if (i6 == 2 && this.f23731F != 2) {
            stateListDrawable.setState(f23724M);
            this.f23728C.removeCallbacks(g);
        }
        if (i6 == 0) {
            this.f23728C.invalidate();
        } else {
            m();
        }
        if (this.f23731F == 2 && i6 != 2) {
            stateListDrawable.setState(f23725N);
            this.f23728C.removeCallbacks(g);
            this.f23728C.postDelayed(g, 1200);
        } else if (i6 == 1) {
            this.f23728C.removeCallbacks(g);
            this.f23728C.postDelayed(g, 1500);
        }
        this.f23731F = i6;
    }

    public final void m() {
        int i6 = this.f23736K;
        ValueAnimator valueAnimator = this.f23735J;
        if (i6 != 0) {
            if (i6 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f23736K = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }

    @Override // r0.InterfaceC2061P
    public final void e(boolean z5) {
    }
}
