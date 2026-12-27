package r0;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: r0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2089x {

    /* renamed from: a, reason: collision with root package name */
    public int f23866a = -1;

    /* renamed from: b, reason: collision with root package name */
    public RecyclerView f23867b;

    /* renamed from: c, reason: collision with root package name */
    public AbstractC2057L f23868c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f23869d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public View f23870f;
    public final Y g;

    /* renamed from: h, reason: collision with root package name */
    public final LinearInterpolator f23871h;

    /* renamed from: i, reason: collision with root package name */
    public final DecelerateInterpolator f23872i;

    /* renamed from: j, reason: collision with root package name */
    public PointF f23873j;

    /* renamed from: k, reason: collision with root package name */
    public final DisplayMetrics f23874k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f23875l;

    /* renamed from: m, reason: collision with root package name */
    public float f23876m;

    /* renamed from: n, reason: collision with root package name */
    public int f23877n;

    /* renamed from: o, reason: collision with root package name */
    public int f23878o;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, r0.Y] */
    public C2089x(Context context) {
        ?? obj = new Object();
        obj.f23633d = -1;
        obj.f23634f = false;
        obj.f23630a = 0;
        obj.f23631b = 0;
        obj.f23632c = Integer.MIN_VALUE;
        obj.e = null;
        this.g = obj;
        this.f23871h = new LinearInterpolator();
        this.f23872i = new DecelerateInterpolator();
        this.f23875l = false;
        this.f23877n = 0;
        this.f23878o = 0;
        this.f23874k = context.getResources().getDisplayMetrics();
    }

    public static int a(int i6, int i7, int i8, int i9, int i10) {
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 == 1) {
                    return i9 - i7;
                }
                throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            }
            int i11 = i8 - i6;
            if (i11 > 0) {
                return i11;
            }
            int i12 = i9 - i7;
            if (i12 < 0) {
                return i12;
            }
            return 0;
        }
        return i8 - i6;
    }

    public float b(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int c(int i6) {
        float abs = Math.abs(i6);
        if (!this.f23875l) {
            this.f23876m = b(this.f23874k);
            this.f23875l = true;
        }
        return (int) Math.ceil(abs * this.f23876m);
    }

    public PointF d(int i6) {
        Object obj = this.f23868c;
        if (obj instanceof Z) {
            return ((Z) obj).a(i6);
        }
        return null;
    }

    public final void e(int i6, int i7) {
        PointF d6;
        RecyclerView recyclerView = this.f23867b;
        int i8 = -1;
        if (this.f23866a == -1 || recyclerView == null) {
            g();
        }
        if (this.f23869d && this.f23870f == null && this.f23868c != null && (d6 = d(this.f23866a)) != null) {
            float f6 = d6.x;
            if (f6 != 0.0f || d6.y != 0.0f) {
                recyclerView.o0((int) Math.signum(f6), (int) Math.signum(d6.y), null);
            }
        }
        boolean z5 = false;
        this.f23869d = false;
        View view = this.f23870f;
        Y y5 = this.g;
        if (view != null) {
            this.f23867b.getClass();
            e0 S5 = RecyclerView.S(view);
            if (S5 != null) {
                i8 = S5.j();
            }
            if (i8 == this.f23866a) {
                View view2 = this.f23870f;
                a0 a0Var = recyclerView.f6458r0;
                f(view2, y5);
                y5.a(recyclerView);
                g();
            } else {
                this.f23870f = null;
            }
        }
        if (this.e) {
            a0 a0Var2 = recyclerView.f6458r0;
            if (this.f23867b.f6469x.v() == 0) {
                g();
            } else {
                int i9 = this.f23877n;
                int i10 = i9 - i6;
                if (i9 * i10 <= 0) {
                    i10 = 0;
                }
                this.f23877n = i10;
                int i11 = this.f23878o;
                int i12 = i11 - i7;
                if (i11 * i12 <= 0) {
                    i12 = 0;
                }
                this.f23878o = i12;
                if (i10 == 0 && i12 == 0) {
                    PointF d7 = d(this.f23866a);
                    if (d7 != null) {
                        if (d7.x != 0.0f || d7.y != 0.0f) {
                            float f7 = d7.y;
                            float sqrt = (float) Math.sqrt((f7 * f7) + (r10 * r10));
                            float f8 = d7.x / sqrt;
                            d7.x = f8;
                            float f9 = d7.y / sqrt;
                            d7.y = f9;
                            this.f23873j = d7;
                            this.f23877n = (int) (f8 * 10000.0f);
                            this.f23878o = (int) (f9 * 10000.0f);
                            int c6 = c(10000);
                            LinearInterpolator linearInterpolator = this.f23871h;
                            y5.f23630a = (int) (this.f23877n * 1.2f);
                            y5.f23631b = (int) (this.f23878o * 1.2f);
                            y5.f23632c = (int) (c6 * 1.2f);
                            y5.e = linearInterpolator;
                            y5.f23634f = true;
                        }
                    }
                    y5.f23633d = this.f23866a;
                    g();
                }
            }
            if (y5.f23633d >= 0) {
                z5 = true;
            }
            y5.a(recyclerView);
            if (z5 && this.e) {
                this.f23869d = true;
                recyclerView.f6452o0.b();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(View view, Y y5) {
        int i6;
        AbstractC2057L abstractC2057L;
        int i7;
        PointF pointF;
        AbstractC2057L abstractC2057L2;
        int ceil;
        PointF pointF2 = this.f23873j;
        int i8 = -1;
        int i9 = 0;
        if (pointF2 != null) {
            float f6 = pointF2.x;
            if (f6 != 0.0f) {
                if (f6 > 0.0f) {
                    i6 = 1;
                } else {
                    i6 = -1;
                }
                abstractC2057L = this.f23868c;
                if (abstractC2057L == null && abstractC2057L.d()) {
                    C2058M c2058m = (C2058M) view.getLayoutParams();
                    i7 = a(AbstractC2057L.z(view) - ((ViewGroup.MarginLayoutParams) c2058m).leftMargin, AbstractC2057L.B(view) + ((ViewGroup.MarginLayoutParams) c2058m).rightMargin, abstractC2057L.F(), abstractC2057L.f23609n - abstractC2057L.G(), i6);
                } else {
                    i7 = 0;
                }
                pointF = this.f23873j;
                if (pointF != null) {
                    float f7 = pointF.y;
                    if (f7 != 0.0f) {
                        if (f7 > 0.0f) {
                            i8 = 1;
                        }
                        abstractC2057L2 = this.f23868c;
                        if (abstractC2057L2 != null && abstractC2057L2.e()) {
                            C2058M c2058m2 = (C2058M) view.getLayoutParams();
                            i9 = a(AbstractC2057L.C(view) - ((ViewGroup.MarginLayoutParams) c2058m2).topMargin, AbstractC2057L.y(view) + ((ViewGroup.MarginLayoutParams) c2058m2).bottomMargin, abstractC2057L2.H(), abstractC2057L2.f23610o - abstractC2057L2.E(), i8);
                        }
                        ceil = (int) Math.ceil(c((int) Math.sqrt((i9 * i9) + (i7 * i7))) / 0.3356d);
                        if (ceil > 0) {
                            DecelerateInterpolator decelerateInterpolator = this.f23872i;
                            y5.f23630a = -i7;
                            y5.f23631b = -i9;
                            y5.f23632c = ceil;
                            y5.e = decelerateInterpolator;
                            y5.f23634f = true;
                            return;
                        }
                        return;
                    }
                }
                i8 = 0;
                abstractC2057L2 = this.f23868c;
                if (abstractC2057L2 != null) {
                    C2058M c2058m22 = (C2058M) view.getLayoutParams();
                    i9 = a(AbstractC2057L.C(view) - ((ViewGroup.MarginLayoutParams) c2058m22).topMargin, AbstractC2057L.y(view) + ((ViewGroup.MarginLayoutParams) c2058m22).bottomMargin, abstractC2057L2.H(), abstractC2057L2.f23610o - abstractC2057L2.E(), i8);
                }
                ceil = (int) Math.ceil(c((int) Math.sqrt((i9 * i9) + (i7 * i7))) / 0.3356d);
                if (ceil > 0) {
                }
            }
        }
        i6 = 0;
        abstractC2057L = this.f23868c;
        if (abstractC2057L == null) {
        }
        i7 = 0;
        pointF = this.f23873j;
        if (pointF != null) {
        }
        i8 = 0;
        abstractC2057L2 = this.f23868c;
        if (abstractC2057L2 != null) {
        }
        ceil = (int) Math.ceil(c((int) Math.sqrt((i9 * i9) + (i7 * i7))) / 0.3356d);
        if (ceil > 0) {
        }
    }

    public final void g() {
        if (!this.e) {
            return;
        }
        this.e = false;
        this.f23878o = 0;
        this.f23877n = 0;
        this.f23873j = null;
        this.f23867b.f6458r0.f23639a = -1;
        this.f23870f = null;
        this.f23866a = -1;
        this.f23869d = false;
        AbstractC2057L abstractC2057L = this.f23868c;
        if (abstractC2057L.e == this) {
            abstractC2057L.e = null;
        }
        this.f23868c = null;
        this.f23867b = null;
    }
}
