package r0;

import O.C0078k;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: r0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2084s extends AbstractC2055J implements InterfaceC2059N {

    /* renamed from: A, reason: collision with root package name */
    public int f23814A;

    /* renamed from: B, reason: collision with root package name */
    public RecyclerView f23815B;

    /* renamed from: D, reason: collision with root package name */
    public VelocityTracker f23817D;

    /* renamed from: E, reason: collision with root package name */
    public ArrayList f23818E;

    /* renamed from: F, reason: collision with root package name */
    public ArrayList f23819F;

    /* renamed from: H, reason: collision with root package name */
    public C0078k f23821H;

    /* renamed from: I, reason: collision with root package name */
    public C2083r f23822I;

    /* renamed from: K, reason: collision with root package name */
    public Rect f23824K;

    /* renamed from: L, reason: collision with root package name */
    public long f23825L;

    /* renamed from: n, reason: collision with root package name */
    public float f23829n;

    /* renamed from: o, reason: collision with root package name */
    public float f23830o;

    /* renamed from: p, reason: collision with root package name */
    public float f23831p;

    /* renamed from: q, reason: collision with root package name */
    public float f23832q;

    /* renamed from: r, reason: collision with root package name */
    public float f23833r;

    /* renamed from: s, reason: collision with root package name */
    public float f23834s;

    /* renamed from: t, reason: collision with root package name */
    public float f23835t;

    /* renamed from: u, reason: collision with root package name */
    public float f23836u;

    /* renamed from: w, reason: collision with root package name */
    public final AbstractC2082q f23838w;

    /* renamed from: y, reason: collision with root package name */
    public int f23840y;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f23826k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final float[] f23827l = new float[2];

    /* renamed from: m, reason: collision with root package name */
    public e0 f23828m = null;

    /* renamed from: v, reason: collision with root package name */
    public int f23837v = -1;

    /* renamed from: x, reason: collision with root package name */
    public int f23839x = 0;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f23841z = new ArrayList();

    /* renamed from: C, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.G f23816C = new com.google.android.gms.ads.internal.util.G(12, this);

    /* renamed from: G, reason: collision with root package name */
    public View f23820G = null;

    /* renamed from: J, reason: collision with root package name */
    public final C2080o f23823J = new C2080o(this);

    public C2084s(AbstractC2082q abstractC2082q) {
        this.f23838w = abstractC2082q;
    }

    public static boolean p(View view, float f6, float f7, float f8, float f9) {
        if (f6 >= f8 && f6 <= f8 + view.getWidth() && f7 >= f9 && f7 <= f9 + view.getHeight()) {
            return true;
        }
        return false;
    }

    @Override // r0.InterfaceC2059N
    public final void c(View view) {
        r(view);
        e0 R5 = this.f23815B.R(view);
        if (R5 != null) {
            e0 e0Var = this.f23828m;
            if (e0Var != null && R5 == e0Var) {
                s(null, 0);
                return;
            }
            m(R5, false);
            if (this.f23826k.remove(R5.f23681k)) {
                this.f23838w.a(this.f23815B, R5);
            }
        }
    }

    @Override // r0.AbstractC2055J
    public final void f(Rect rect, View view, RecyclerView recyclerView) {
        rect.setEmpty();
    }

    @Override // r0.AbstractC2055J
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        float f6;
        float f7;
        if (this.f23828m != null) {
            float[] fArr = this.f23827l;
            o(fArr);
            float f8 = fArr[0];
            f6 = fArr[1];
            f7 = f8;
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        e0 e0Var = this.f23828m;
        ArrayList arrayList = this.f23841z;
        int i6 = this.f23839x;
        AbstractC2082q abstractC2082q = this.f23838w;
        abstractC2082q.getClass();
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C2081p c2081p = (C2081p) arrayList.get(i7);
            e0 e0Var2 = c2081p.f23797o;
            float f9 = c2081p.f23793k;
            float f10 = c2081p.f23795m;
            if (f9 == f10) {
                c2081p.f23801s = e0Var2.f23681k.getTranslationX();
            } else {
                c2081p.f23801s = w3.a0.a(f10, f9, c2081p.f23805w, f9);
            }
            float f11 = c2081p.f23794l;
            float f12 = c2081p.f23796n;
            if (f11 == f12) {
                c2081p.f23802t = e0Var2.f23681k.getTranslationY();
            } else {
                c2081p.f23802t = w3.a0.a(f12, f11, c2081p.f23805w, f11);
            }
            int save = canvas.save();
            abstractC2082q.l(canvas, recyclerView, c2081p.f23797o, c2081p.f23801s, c2081p.f23802t, c2081p.f23798p, false);
            canvas.restoreToCount(save);
        }
        if (e0Var != null) {
            int save2 = canvas.save();
            abstractC2082q.l(canvas, recyclerView, e0Var, f7, f6, i6, true);
            canvas.restoreToCount(save2);
        }
    }

    @Override // r0.AbstractC2055J
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        boolean z5 = false;
        if (this.f23828m != null) {
            float[] fArr = this.f23827l;
            o(fArr);
            float f6 = fArr[0];
            float f7 = fArr[1];
        }
        e0 e0Var = this.f23828m;
        ArrayList arrayList = this.f23841z;
        AbstractC2082q abstractC2082q = this.f23838w;
        abstractC2082q.getClass();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            C2081p c2081p = (C2081p) arrayList.get(i6);
            int save = canvas.save();
            abstractC2082q.m(c2081p.f23797o);
            canvas.restoreToCount(save);
        }
        if (e0Var != null) {
            int save2 = canvas.save();
            abstractC2082q.m(e0Var);
            canvas.restoreToCount(save2);
        }
        for (int i7 = size - 1; i7 >= 0; i7--) {
            C2081p c2081p2 = (C2081p) arrayList.get(i7);
            boolean z6 = c2081p2.f23804v;
            if (z6 && !c2081p2.f23800r) {
                arrayList.remove(i7);
            } else if (!z6) {
                z5 = true;
            }
        }
        if (z5) {
            recyclerView.invalidate();
        }
    }

    public final void i(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f23815B;
        if (recyclerView2 != recyclerView) {
            C2080o c2080o = this.f23823J;
            if (recyclerView2 != null) {
                recyclerView2.k0(this);
                RecyclerView recyclerView3 = this.f23815B;
                recyclerView3.f6401A.remove(c2080o);
                if (recyclerView3.f6403B == c2080o) {
                    recyclerView3.f6403B = null;
                }
                ArrayList arrayList = this.f23815B.f6423M;
                if (arrayList != null) {
                    arrayList.remove(this);
                }
                ArrayList arrayList2 = this.f23841z;
                int size = arrayList2.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    C2081p c2081p = (C2081p) arrayList2.get(0);
                    c2081p.f23799q.cancel();
                    this.f23838w.a(this.f23815B, c2081p.f23797o);
                }
                arrayList2.clear();
                this.f23820G = null;
                VelocityTracker velocityTracker = this.f23817D;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f23817D = null;
                }
                C2083r c2083r = this.f23822I;
                if (c2083r != null) {
                    c2083r.f23812a = false;
                    this.f23822I = null;
                }
                if (this.f23821H != null) {
                    this.f23821H = null;
                }
            }
            this.f23815B = recyclerView;
            if (recyclerView != null) {
                Resources resources = recyclerView.getResources();
                this.f23831p = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
                this.f23832q = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
                this.f23814A = ViewConfiguration.get(this.f23815B.getContext()).getScaledTouchSlop();
                this.f23815B.l(this);
                this.f23815B.f6401A.add(c2080o);
                RecyclerView recyclerView4 = this.f23815B;
                if (recyclerView4.f6423M == null) {
                    recyclerView4.f6423M = new ArrayList();
                }
                recyclerView4.f6423M.add(this);
                this.f23822I = new C2083r(this);
                this.f23821H = new C0078k(this.f23815B.getContext(), this.f23822I);
            }
        }
    }

    public final int j(e0 e0Var, int i6) {
        int i7;
        if ((i6 & 12) != 0) {
            int i8 = 4;
            if (this.f23833r > 0.0f) {
                i7 = 8;
            } else {
                i7 = 4;
            }
            VelocityTracker velocityTracker = this.f23817D;
            AbstractC2082q abstractC2082q = this.f23838w;
            if (velocityTracker != null && this.f23837v > -1) {
                float f6 = this.f23832q;
                abstractC2082q.getClass();
                velocityTracker.computeCurrentVelocity(1000, f6);
                float xVelocity = this.f23817D.getXVelocity(this.f23837v);
                float yVelocity = this.f23817D.getYVelocity(this.f23837v);
                if (xVelocity > 0.0f) {
                    i8 = 8;
                }
                float abs = Math.abs(xVelocity);
                if ((i8 & i6) != 0 && i7 == i8 && abs >= this.f23831p && abs > Math.abs(yVelocity)) {
                    return i8;
                }
            }
            float g = abstractC2082q.g() * this.f23815B.getWidth();
            if ((i6 & i7) != 0 && Math.abs(this.f23833r) > g) {
                return i7;
            }
            return 0;
        }
        return 0;
    }

    public final void k(int i6, int i7, MotionEvent motionEvent) {
        View n2;
        if (this.f23828m == null && i6 == 2 && this.f23839x != 2) {
            AbstractC2082q abstractC2082q = this.f23838w;
            if (abstractC2082q.i() && this.f23815B.getScrollState() != 1) {
                AbstractC2057L layoutManager = this.f23815B.getLayoutManager();
                int i8 = this.f23837v;
                e0 e0Var = null;
                if (i8 != -1) {
                    int findPointerIndex = motionEvent.findPointerIndex(i8);
                    float x2 = motionEvent.getX(findPointerIndex) - this.f23829n;
                    float y5 = motionEvent.getY(findPointerIndex) - this.f23830o;
                    float abs = Math.abs(x2);
                    float abs2 = Math.abs(y5);
                    float f6 = this.f23814A;
                    if ((abs >= f6 || abs2 >= f6) && ((abs <= abs2 || !layoutManager.d()) && ((abs2 <= abs || !layoutManager.e()) && (n2 = n(motionEvent)) != null))) {
                        e0Var = this.f23815B.R(n2);
                    }
                }
                if (e0Var != null) {
                    RecyclerView recyclerView = this.f23815B;
                    int f7 = abstractC2082q.f(recyclerView, e0Var);
                    WeakHashMap weakHashMap = O.S.f2213a;
                    int b2 = (AbstractC2082q.b(f7, recyclerView.getLayoutDirection()) & 65280) >> 8;
                    if (b2 != 0) {
                        float x5 = motionEvent.getX(i7);
                        float y6 = motionEvent.getY(i7);
                        float f8 = x5 - this.f23829n;
                        float f9 = y6 - this.f23830o;
                        float abs3 = Math.abs(f8);
                        float abs4 = Math.abs(f9);
                        float f10 = this.f23814A;
                        if (abs3 >= f10 || abs4 >= f10) {
                            if (abs3 > abs4) {
                                if (f8 >= 0.0f || (b2 & 4) != 0) {
                                    if (f8 > 0.0f && (b2 & 8) == 0) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else if (f9 >= 0.0f || (b2 & 1) != 0) {
                                if (f9 > 0.0f && (b2 & 2) == 0) {
                                    return;
                                }
                            } else {
                                return;
                            }
                            this.f23834s = 0.0f;
                            this.f23833r = 0.0f;
                            this.f23837v = motionEvent.getPointerId(0);
                            s(e0Var, 1);
                        }
                    }
                }
            }
        }
    }

    public final int l(e0 e0Var, int i6) {
        int i7;
        if ((i6 & 3) != 0) {
            int i8 = 1;
            if (this.f23834s > 0.0f) {
                i7 = 2;
            } else {
                i7 = 1;
            }
            VelocityTracker velocityTracker = this.f23817D;
            AbstractC2082q abstractC2082q = this.f23838w;
            if (velocityTracker != null && this.f23837v > -1) {
                float f6 = this.f23832q;
                abstractC2082q.getClass();
                velocityTracker.computeCurrentVelocity(1000, f6);
                float xVelocity = this.f23817D.getXVelocity(this.f23837v);
                float yVelocity = this.f23817D.getYVelocity(this.f23837v);
                if (yVelocity > 0.0f) {
                    i8 = 2;
                }
                float abs = Math.abs(yVelocity);
                if ((i8 & i6) != 0 && i8 == i7 && abs >= this.f23831p && abs > Math.abs(xVelocity)) {
                    return i8;
                }
            }
            float g = abstractC2082q.g() * this.f23815B.getHeight();
            if ((i6 & i7) != 0 && Math.abs(this.f23834s) > g) {
                return i7;
            }
            return 0;
        }
        return 0;
    }

    public final void m(e0 e0Var, boolean z5) {
        ArrayList arrayList = this.f23841z;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2081p c2081p = (C2081p) arrayList.get(size);
            if (c2081p.f23797o == e0Var) {
                c2081p.f23803u |= z5;
                if (!c2081p.f23804v) {
                    c2081p.f23799q.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View n(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y5 = motionEvent.getY();
        e0 e0Var = this.f23828m;
        if (e0Var != null) {
            float f6 = this.f23835t + this.f23833r;
            float f7 = this.f23836u + this.f23834s;
            View view = e0Var.f23681k;
            if (p(view, x2, y5, f6, f7)) {
                return view;
            }
        }
        ArrayList arrayList = this.f23841z;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2081p c2081p = (C2081p) arrayList.get(size);
            View view2 = c2081p.f23797o.f23681k;
            if (p(view2, x2, y5, c2081p.f23801s, c2081p.f23802t)) {
                return view2;
            }
        }
        RecyclerView recyclerView = this.f23815B;
        for (int g = recyclerView.f6453p.g() - 1; g >= 0; g--) {
            View f8 = recyclerView.f6453p.f(g);
            float translationX = f8.getTranslationX();
            float translationY = f8.getTranslationY();
            if (x2 >= f8.getLeft() + translationX && x2 <= f8.getRight() + translationX && y5 >= f8.getTop() + translationY && y5 <= f8.getBottom() + translationY) {
                return f8;
            }
        }
        return null;
    }

    public final void o(float[] fArr) {
        if ((this.f23840y & 12) != 0) {
            fArr[0] = (this.f23835t + this.f23833r) - this.f23828m.f23681k.getLeft();
        } else {
            fArr[0] = this.f23828m.f23681k.getTranslationX();
        }
        if ((this.f23840y & 3) != 0) {
            fArr[1] = (this.f23836u + this.f23834s) - this.f23828m.f23681k.getTop();
        } else {
            fArr[1] = this.f23828m.f23681k.getTranslationY();
        }
    }

    public final void q(e0 e0Var) {
        char c6;
        ArrayList arrayList;
        int bottom;
        int abs;
        int top;
        int abs2;
        int left;
        int abs3;
        int right;
        int abs4;
        int i6;
        int i7;
        int i8;
        int i9;
        if (!this.f23815B.isLayoutRequested() && this.f23839x == 2) {
            AbstractC2082q abstractC2082q = this.f23838w;
            float e = abstractC2082q.e();
            int i10 = (int) (this.f23835t + this.f23833r);
            int i11 = (int) (this.f23836u + this.f23834s);
            float abs5 = Math.abs(i11 - e0Var.f23681k.getTop());
            View view = e0Var.f23681k;
            if (abs5 >= view.getHeight() * e || Math.abs(i10 - view.getLeft()) >= view.getWidth() * e) {
                ArrayList arrayList2 = this.f23818E;
                if (arrayList2 == null) {
                    this.f23818E = new ArrayList();
                    this.f23819F = new ArrayList();
                } else {
                    arrayList2.clear();
                    this.f23819F.clear();
                }
                int round = Math.round(this.f23835t + this.f23833r);
                int round2 = Math.round(this.f23836u + this.f23834s);
                int width = view.getWidth() + round;
                int height = view.getHeight() + round2;
                int i12 = (round + width) / 2;
                int i13 = (round2 + height) / 2;
                AbstractC2057L layoutManager = this.f23815B.getLayoutManager();
                int v5 = layoutManager.v();
                int i14 = 0;
                while (i14 < v5) {
                    View u4 = layoutManager.u(i14);
                    if (u4 == view) {
                        i6 = i14;
                    } else {
                        i6 = i14;
                        if (u4.getBottom() >= round2 && u4.getTop() <= height && u4.getRight() >= round && u4.getLeft() <= width) {
                            e0 R5 = this.f23815B.R(u4);
                            int abs6 = Math.abs(i12 - ((u4.getRight() + u4.getLeft()) / 2));
                            int abs7 = Math.abs(i13 - ((u4.getBottom() + u4.getTop()) / 2));
                            int i15 = (abs7 * abs7) + (abs6 * abs6);
                            i7 = round;
                            int size = this.f23818E.size();
                            i8 = i10;
                            i9 = i11;
                            int i16 = 0;
                            int i17 = 0;
                            while (i16 < size) {
                                int i18 = size;
                                if (i15 <= ((Integer) this.f23819F.get(i16)).intValue()) {
                                    break;
                                }
                                i17++;
                                i16++;
                                size = i18;
                            }
                            this.f23818E.add(i17, R5);
                            this.f23819F.add(i17, Integer.valueOf(i15));
                            i14 = i6 + 1;
                            round = i7;
                            i10 = i8;
                            i11 = i9;
                        }
                    }
                    i7 = round;
                    i8 = i10;
                    i9 = i11;
                    i14 = i6 + 1;
                    round = i7;
                    i10 = i8;
                    i11 = i9;
                }
                int i19 = i10;
                int i20 = i11;
                ArrayList arrayList3 = this.f23818E;
                if (arrayList3.size() != 0) {
                    int width2 = view.getWidth() + i19;
                    int height2 = view.getHeight() + i20;
                    int left2 = i19 - view.getLeft();
                    int top2 = i20 - view.getTop();
                    int size2 = arrayList3.size();
                    e0 e0Var2 = null;
                    int i21 = -1;
                    int i22 = 0;
                    while (i22 < size2) {
                        e0 e0Var3 = (e0) arrayList3.get(i22);
                        if (left2 > 0 && (right = e0Var3.f23681k.getRight() - width2) < 0) {
                            arrayList = arrayList3;
                            if (e0Var3.f23681k.getRight() > view.getRight() && (abs4 = Math.abs(right)) > i21) {
                                i21 = abs4;
                                e0Var2 = e0Var3;
                            }
                        } else {
                            arrayList = arrayList3;
                        }
                        if (left2 < 0 && (left = e0Var3.f23681k.getLeft() - i19) > 0 && e0Var3.f23681k.getLeft() < view.getLeft() && (abs3 = Math.abs(left)) > i21) {
                            i21 = abs3;
                            e0Var2 = e0Var3;
                        }
                        if (top2 < 0 && (top = e0Var3.f23681k.getTop() - i20) > 0 && e0Var3.f23681k.getTop() < view.getTop() && (abs2 = Math.abs(top)) > i21) {
                            i21 = abs2;
                            e0Var2 = e0Var3;
                        }
                        if (top2 > 0 && (bottom = e0Var3.f23681k.getBottom() - height2) < 0 && e0Var3.f23681k.getBottom() > view.getBottom() && (abs = Math.abs(bottom)) > i21) {
                            i21 = abs;
                            e0Var2 = e0Var3;
                        }
                        i22++;
                        arrayList3 = arrayList;
                    }
                    if (e0Var2 == null) {
                        this.f23818E.clear();
                        this.f23819F.clear();
                        return;
                    }
                    int f6 = e0Var2.f();
                    e0Var.f();
                    if (abstractC2082q.n(this.f23815B, e0Var, e0Var2)) {
                        RecyclerView recyclerView = this.f23815B;
                        AbstractC2057L layoutManager2 = recyclerView.getLayoutManager();
                        boolean z5 = layoutManager2 instanceof LinearLayoutManager;
                        View view2 = e0Var2.f23681k;
                        if (z5) {
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager2;
                            linearLayoutManager.c("Cannot drop a view during a scroll or layout calculation");
                            linearLayoutManager.J0();
                            linearLayoutManager.b1();
                            int I5 = AbstractC2057L.I(view);
                            int I6 = AbstractC2057L.I(view2);
                            if (I5 < I6) {
                                c6 = 1;
                            } else {
                                c6 = 65535;
                            }
                            if (linearLayoutManager.f6385u) {
                                if (c6 == 1) {
                                    linearLayoutManager.d1(I6, linearLayoutManager.f6382r.g() - (linearLayoutManager.f6382r.c(view) + linearLayoutManager.f6382r.e(view2)));
                                    return;
                                } else {
                                    linearLayoutManager.d1(I6, linearLayoutManager.f6382r.g() - linearLayoutManager.f6382r.b(view2));
                                    return;
                                }
                            }
                            if (c6 == 65535) {
                                linearLayoutManager.d1(I6, linearLayoutManager.f6382r.e(view2));
                                return;
                            } else {
                                linearLayoutManager.d1(I6, linearLayoutManager.f6382r.b(view2) - linearLayoutManager.f6382r.c(view));
                                return;
                            }
                        }
                        if (layoutManager2.d()) {
                            if (AbstractC2057L.z(view2) <= recyclerView.getPaddingLeft()) {
                                recyclerView.p0(f6);
                            }
                            if (AbstractC2057L.B(view2) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                                recyclerView.p0(f6);
                            }
                        }
                        if (layoutManager2.e()) {
                            if (AbstractC2057L.C(view2) <= recyclerView.getPaddingTop()) {
                                recyclerView.p0(f6);
                            }
                            if (AbstractC2057L.y(view2) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                                recyclerView.p0(f6);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void r(View view) {
        if (view == this.f23820G) {
            this.f23820G = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0092, code lost:
    
        if (r8 > 0) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(e0 e0Var, int i6) {
        AbstractC2082q abstractC2082q;
        boolean z5;
        boolean z6;
        int l2;
        VelocityTracker velocityTracker;
        char c6;
        float signum;
        Object[] objArr;
        if (e0Var == this.f23828m && i6 == this.f23839x) {
            return;
        }
        this.f23825L = Long.MIN_VALUE;
        int i7 = this.f23839x;
        m(e0Var, true);
        this.f23839x = i6;
        if (i6 == 2) {
            if (e0Var != null) {
                this.f23820G = e0Var.f23681k;
            } else {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
        }
        int i8 = (1 << ((i6 * 8) + 8)) - 1;
        e0 e0Var2 = this.f23828m;
        AbstractC2082q abstractC2082q2 = this.f23838w;
        if (e0Var2 != null) {
            View view = e0Var2.f23681k;
            if (view.getParent() != null) {
                if (i7 != 2 && this.f23839x != 2) {
                    int f6 = abstractC2082q2.f(this.f23815B, e0Var2);
                    RecyclerView recyclerView = this.f23815B;
                    WeakHashMap weakHashMap = O.S.f2213a;
                    int b2 = (AbstractC2082q.b(f6, recyclerView.getLayoutDirection()) & 65280) >> 8;
                    if (b2 != 0) {
                        int i9 = (f6 & 65280) >> 8;
                        if (Math.abs(this.f23833r) > Math.abs(this.f23834s)) {
                            l2 = j(e0Var2, b2);
                            if (l2 > 0) {
                                if ((i9 & l2) == 0) {
                                    l2 = AbstractC2082q.c(l2, this.f23815B.getLayoutDirection());
                                }
                            } else {
                                l2 = l(e0Var2, b2);
                            }
                            velocityTracker = this.f23817D;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                this.f23817D = null;
                            }
                            int i10 = 4;
                            float f7 = 0.0f;
                            if (l2 == 1 && l2 != 2) {
                                if (l2 != 4 && l2 != 8 && l2 != 16 && l2 != 32) {
                                    objArr = null;
                                    signum = 0.0f;
                                    c6 = 0;
                                } else {
                                    c6 = 0;
                                    objArr = null;
                                    f7 = Math.signum(this.f23833r) * this.f23815B.getWidth();
                                    signum = 0.0f;
                                }
                            } else {
                                c6 = 0;
                                signum = Math.signum(this.f23834s) * this.f23815B.getHeight();
                                objArr = null;
                            }
                            if (i7 == 2) {
                                i10 = 8;
                            } else if (l2 > 0) {
                                i10 = 2;
                            }
                            float[] fArr = this.f23827l;
                            o(fArr);
                            abstractC2082q = abstractC2082q2;
                            z5 = false;
                            C2081p c2081p = new C2081p(this, e0Var2, i7, fArr[c6], fArr[1], f7, signum, l2, e0Var2);
                            long d6 = abstractC2082q.d(this.f23815B, i10);
                            ValueAnimator valueAnimator = c2081p.f23799q;
                            valueAnimator.setDuration(d6);
                            this.f23841z.add(c2081p);
                            e0Var2.C(false);
                            valueAnimator.start();
                            z6 = true;
                        } else {
                            l2 = l(e0Var2, b2);
                            if (l2 <= 0) {
                                l2 = j(e0Var2, b2);
                                if (l2 > 0) {
                                    if ((i9 & l2) == 0) {
                                        l2 = AbstractC2082q.c(l2, this.f23815B.getLayoutDirection());
                                    }
                                }
                            }
                            velocityTracker = this.f23817D;
                            if (velocityTracker != null) {
                            }
                            int i102 = 4;
                            float f72 = 0.0f;
                            if (l2 == 1) {
                            }
                            c6 = 0;
                            signum = Math.signum(this.f23834s) * this.f23815B.getHeight();
                            objArr = null;
                            if (i7 == 2) {
                            }
                            float[] fArr2 = this.f23827l;
                            o(fArr2);
                            abstractC2082q = abstractC2082q2;
                            z5 = false;
                            C2081p c2081p2 = new C2081p(this, e0Var2, i7, fArr2[c6], fArr2[1], f72, signum, l2, e0Var2);
                            long d62 = abstractC2082q.d(this.f23815B, i102);
                            ValueAnimator valueAnimator2 = c2081p2.f23799q;
                            valueAnimator2.setDuration(d62);
                            this.f23841z.add(c2081p2);
                            e0Var2.C(false);
                            valueAnimator2.start();
                            z6 = true;
                        }
                    }
                }
                l2 = 0;
                velocityTracker = this.f23817D;
                if (velocityTracker != null) {
                }
                int i1022 = 4;
                float f722 = 0.0f;
                if (l2 == 1) {
                }
                c6 = 0;
                signum = Math.signum(this.f23834s) * this.f23815B.getHeight();
                objArr = null;
                if (i7 == 2) {
                }
                float[] fArr22 = this.f23827l;
                o(fArr22);
                abstractC2082q = abstractC2082q2;
                z5 = false;
                C2081p c2081p22 = new C2081p(this, e0Var2, i7, fArr22[c6], fArr22[1], f722, signum, l2, e0Var2);
                long d622 = abstractC2082q.d(this.f23815B, i1022);
                ValueAnimator valueAnimator22 = c2081p22.f23799q;
                valueAnimator22.setDuration(d622);
                this.f23841z.add(c2081p22);
                e0Var2.C(false);
                valueAnimator22.start();
                z6 = true;
            } else {
                abstractC2082q = abstractC2082q2;
                z5 = false;
                r(view);
                abstractC2082q.a(this.f23815B, e0Var2);
                z6 = false;
            }
            this.f23828m = null;
        } else {
            abstractC2082q = abstractC2082q2;
            z5 = false;
            z6 = false;
        }
        if (e0Var != null) {
            RecyclerView recyclerView2 = this.f23815B;
            int f8 = abstractC2082q.f(recyclerView2, e0Var);
            WeakHashMap weakHashMap2 = O.S.f2213a;
            this.f23840y = (AbstractC2082q.b(f8, recyclerView2.getLayoutDirection()) & i8) >> (this.f23839x * 8);
            View view2 = e0Var.f23681k;
            this.f23835t = view2.getLeft();
            this.f23836u = view2.getTop();
            this.f23828m = e0Var;
            if (i6 == 2) {
                view2.performHapticFeedback(z5 ? 1 : 0);
            }
        }
        ViewParent parent = this.f23815B.getParent();
        if (parent != null) {
            if (this.f23828m != null) {
                z5 = true;
            }
            parent.requestDisallowInterceptTouchEvent(z5);
        }
        if (!z6) {
            this.f23815B.getLayoutManager().f23602f = true;
        }
        abstractC2082q.o(this.f23828m, this.f23839x);
        this.f23815B.invalidate();
    }

    public final void t(E3.m mVar) {
        AbstractC2082q abstractC2082q = this.f23838w;
        RecyclerView recyclerView = this.f23815B;
        int f6 = abstractC2082q.f(recyclerView, mVar);
        WeakHashMap weakHashMap = O.S.f2213a;
        if ((AbstractC2082q.b(f6, recyclerView.getLayoutDirection()) & 16711680) == 0 || mVar.f23681k.getParent() != this.f23815B) {
            return;
        }
        VelocityTracker velocityTracker = this.f23817D;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f23817D = VelocityTracker.obtain();
        this.f23834s = 0.0f;
        this.f23833r = 0.0f;
        s(mVar, 2);
    }

    public final void u(int i6, int i7, MotionEvent motionEvent) {
        float x2 = motionEvent.getX(i7);
        float y5 = motionEvent.getY(i7);
        float f6 = x2 - this.f23829n;
        this.f23833r = f6;
        this.f23834s = y5 - this.f23830o;
        if ((i6 & 4) == 0) {
            this.f23833r = Math.max(0.0f, f6);
        }
        if ((i6 & 8) == 0) {
            this.f23833r = Math.min(0.0f, this.f23833r);
        }
        if ((i6 & 1) == 0) {
            this.f23834s = Math.max(0.0f, this.f23834s);
        }
        if ((i6 & 2) == 0) {
            this.f23834s = Math.min(0.0f, this.f23834s);
        }
    }

    @Override // r0.InterfaceC2059N
    public final void a(View view) {
    }
}
