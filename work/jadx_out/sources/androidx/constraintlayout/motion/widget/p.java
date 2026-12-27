package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import com.google.android.gms.internal.ads.Up;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import v.C2159b;
import v.C2162e;
import w3.a0;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: A, reason: collision with root package name */
    public m[] f5517A;

    /* renamed from: b, reason: collision with root package name */
    public final View f5526b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5527c;

    /* renamed from: j, reason: collision with root package name */
    public c2.a[] f5532j;

    /* renamed from: k, reason: collision with root package name */
    public C2159b f5533k;

    /* renamed from: o, reason: collision with root package name */
    public int[] f5537o;

    /* renamed from: p, reason: collision with root package name */
    public double[] f5538p;

    /* renamed from: q, reason: collision with root package name */
    public double[] f5539q;

    /* renamed from: r, reason: collision with root package name */
    public String[] f5540r;

    /* renamed from: s, reason: collision with root package name */
    public int[] f5541s;

    /* renamed from: x, reason: collision with root package name */
    public HashMap f5546x;

    /* renamed from: y, reason: collision with root package name */
    public HashMap f5547y;

    /* renamed from: z, reason: collision with root package name */
    public HashMap f5548z;

    /* renamed from: a, reason: collision with root package name */
    public final Rect f5525a = new Rect();

    /* renamed from: d, reason: collision with root package name */
    public boolean f5528d = false;
    public int e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final A f5529f = new A();
    public final A g = new A();

    /* renamed from: h, reason: collision with root package name */
    public final n f5530h = new n();

    /* renamed from: i, reason: collision with root package name */
    public final n f5531i = new n();

    /* renamed from: l, reason: collision with root package name */
    public float f5534l = Float.NaN;

    /* renamed from: m, reason: collision with root package name */
    public float f5535m = 0.0f;

    /* renamed from: n, reason: collision with root package name */
    public float f5536n = 1.0f;

    /* renamed from: t, reason: collision with root package name */
    public final float[] f5542t = new float[4];

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f5543u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    public final float[] f5544v = new float[1];

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f5545w = new ArrayList();

    /* renamed from: B, reason: collision with root package name */
    public int f5518B = -1;

    /* renamed from: C, reason: collision with root package name */
    public int f5519C = -1;

    /* renamed from: D, reason: collision with root package name */
    public View f5520D = null;

    /* renamed from: E, reason: collision with root package name */
    public int f5521E = -1;

    /* renamed from: F, reason: collision with root package name */
    public float f5522F = Float.NaN;

    /* renamed from: G, reason: collision with root package name */
    public Interpolator f5523G = null;

    /* renamed from: H, reason: collision with root package name */
    public boolean f5524H = false;

    public p(View view) {
        this.f5526b = view;
        this.f5527c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof androidx.constraintlayout.widget.d) {
            ((androidx.constraintlayout.widget.d) layoutParams).getClass();
        }
    }

    public static void g(Rect rect, Rect rect2, int i6, int i7, int i8) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        return;
                    }
                    int i9 = rect.left + rect.right;
                    rect2.left = i7 - ((rect.width() + (rect.bottom + rect.top)) / 2);
                    rect2.top = (i9 - rect.height()) / 2;
                    rect2.right = rect.width() + rect2.left;
                    rect2.bottom = rect.height() + rect2.top;
                    return;
                }
                int i10 = rect.left + rect.right;
                rect2.left = ((rect.height() / 2) + rect.top) - (i10 / 2);
                rect2.top = i8 - ((rect.height() + i10) / 2);
                rect2.right = rect.width() + rect2.left;
                rect2.bottom = rect.height() + rect2.top;
                return;
            }
            int i11 = rect.left + rect.right;
            rect2.left = i7 - ((rect.width() + (rect.top + rect.bottom)) / 2);
            rect2.top = (i11 - rect.height()) / 2;
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        int i12 = rect.left + rect.right;
        rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
        rect2.top = i8 - ((rect.height() + i12) / 2);
        rect2.right = rect.width() + rect2.left;
        rect2.bottom = rect.height() + rect2.top;
    }

    public final float a(float f6, float[] fArr) {
        float f7 = 0.0f;
        float f8 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f9 = this.f5536n;
            if (f9 != 1.0d) {
                float f10 = this.f5535m;
                if (f6 < f10) {
                    f6 = 0.0f;
                }
                if (f6 > f10 && f6 < 1.0d) {
                    f6 = Math.min((f6 - f10) * f9, 1.0f);
                }
            }
        }
        C2162e c2162e = this.f5529f.f5305k;
        ArrayList arrayList = this.f5543u;
        int size = arrayList.size();
        float f11 = Float.NaN;
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            A a6 = (A) obj;
            C2162e c2162e2 = a6.f5305k;
            if (c2162e2 != null) {
                float f12 = a6.f5307m;
                if (f12 < f6) {
                    c2162e = c2162e2;
                    f7 = f12;
                } else if (Float.isNaN(f11)) {
                    f11 = a6.f5307m;
                }
            }
        }
        if (c2162e != null) {
            if (!Float.isNaN(f11)) {
                f8 = f11;
            }
            float f13 = f8 - f7;
            double d6 = (f6 - f7) / f13;
            f6 = (((float) c2162e.a(d6)) * f13) + f7;
            if (fArr != null) {
                fArr[0] = (float) c2162e.b(d6);
            }
        }
        return f6;
    }

    public final void b(double d6, float[] fArr, float[] fArr2) {
        float f6;
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f5532j[0].x(d6, dArr);
        this.f5532j[0].A(d6, dArr2);
        float f7 = 0.0f;
        Arrays.fill(fArr2, 0.0f);
        int[] iArr = this.f5537o;
        A a6 = this.f5529f;
        float f8 = a6.f5309o;
        float f9 = a6.f5310p;
        float f10 = a6.f5311q;
        float f11 = a6.f5312r;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            float f15 = (float) dArr[i6];
            float f16 = (float) dArr2[i6];
            int i7 = iArr[i6];
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            f11 = f15;
                            f14 = f16;
                        }
                    } else {
                        f10 = f15;
                        f13 = f16;
                    }
                } else {
                    f9 = f15;
                    f12 = f16;
                }
            } else {
                f8 = f15;
                f7 = f16;
            }
        }
        float f17 = (f13 / 2.0f) + f7;
        float f18 = (f14 / 2.0f) + f12;
        p pVar = a6.f5317w;
        if (pVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            pVar.b(d6, fArr3, fArr4);
            float f19 = fArr3[0];
            float f20 = fArr3[1];
            float f21 = fArr4[0];
            float f22 = fArr4[1];
            double d7 = f8;
            double d8 = f9;
            float sin = (float) (((Math.sin(d8) * d7) + f19) - (f10 / 2.0f));
            float cos = (float) ((f20 - (Math.cos(d8) * d7)) - (f11 / 2.0f));
            double d9 = f7;
            f6 = 2.0f;
            double d10 = f12;
            float cos2 = (float) ((Math.cos(d8) * d10) + (Math.sin(d8) * d9) + f21);
            f18 = (float) ((Math.sin(d8) * d10) + (f22 - (Math.cos(d8) * d9)));
            f9 = cos;
            f8 = sin;
            f17 = cos2;
        } else {
            f6 = 2.0f;
        }
        fArr[0] = (f10 / f6) + f8 + 0.0f;
        fArr[1] = (f11 / f6) + f9 + 0.0f;
        fArr2[0] = f17;
        fArr2[1] = f18;
    }

    public final void c(float f6, float f7, float f8, float[] fArr) {
        double[] dArr;
        float[] fArr2 = this.f5544v;
        float a6 = a(f6, fArr2);
        c2.a[] aVarArr = this.f5532j;
        int i6 = 0;
        if (aVarArr != null) {
            double d6 = a6;
            aVarArr[0].A(d6, this.f5539q);
            this.f5532j[0].x(d6, this.f5538p);
            float f9 = fArr2[0];
            while (true) {
                dArr = this.f5539q;
                if (i6 >= dArr.length) {
                    break;
                }
                dArr[i6] = dArr[i6] * f9;
                i6++;
            }
            C2159b c2159b = this.f5533k;
            if (c2159b != null) {
                double[] dArr2 = this.f5538p;
                if (dArr2.length > 0) {
                    c2159b.x(d6, dArr2);
                    this.f5533k.A(d6, this.f5539q);
                    int[] iArr = this.f5537o;
                    double[] dArr3 = this.f5539q;
                    double[] dArr4 = this.f5538p;
                    this.f5529f.getClass();
                    A.e(f7, f8, fArr, iArr, dArr3, dArr4);
                    return;
                }
                return;
            }
            int[] iArr2 = this.f5537o;
            double[] dArr5 = this.f5538p;
            this.f5529f.getClass();
            A.e(f7, f8, fArr, iArr2, dArr, dArr5);
            return;
        }
        A a7 = this.g;
        float f10 = a7.f5309o;
        A a8 = this.f5529f;
        float f11 = f10 - a8.f5309o;
        float f12 = a7.f5310p - a8.f5310p;
        float f13 = a7.f5311q - a8.f5311q;
        float f14 = (a7.f5312r - a8.f5312r) + f12;
        fArr[0] = ((f13 + f11) * f7) + ((1.0f - f7) * f11);
        fArr[1] = (f14 * f8) + ((1.0f - f8) * f12);
    }

    public final float d() {
        float[] fArr = new float[2];
        float f6 = 1.0f / 99;
        double d6 = 0.0d;
        double d7 = 0.0d;
        int i6 = 0;
        float f7 = 0.0f;
        while (i6 < 100) {
            float f8 = i6 * f6;
            double d8 = f8;
            C2162e c2162e = this.f5529f.f5305k;
            ArrayList arrayList = this.f5543u;
            int size = arrayList.size();
            float f9 = Float.NaN;
            int i7 = 0;
            float f10 = 0.0f;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                A a6 = (A) obj;
                float f11 = f6;
                C2162e c2162e2 = a6.f5305k;
                if (c2162e2 != null) {
                    float f12 = a6.f5307m;
                    if (f12 < f8) {
                        f10 = f12;
                        c2162e = c2162e2;
                    } else if (Float.isNaN(f9)) {
                        f9 = a6.f5307m;
                    }
                }
                f6 = f11;
            }
            float f13 = f6;
            if (c2162e != null) {
                if (Float.isNaN(f9)) {
                    f9 = 1.0f;
                }
                d8 = (((float) c2162e.a((f8 - f10) / r17)) * (f9 - f10)) + f10;
            }
            double d9 = d8;
            this.f5532j[0].x(d9, this.f5538p);
            int i8 = i6;
            this.f5529f.c(d9, this.f5537o, this.f5538p, fArr, 0);
            if (i8 > 0) {
                f7 += (float) Math.hypot(d7 - fArr[1], d6 - fArr[0]);
            }
            d6 = fArr[0];
            d7 = fArr[1];
            i6 = i8 + 1;
            f6 = f13;
        }
        return f7;
    }

    public final boolean e(float f6, long j6, View view, v.f fVar) {
        boolean z5;
        View view2;
        boolean z6;
        float f7;
        y.o oVar;
        boolean z7;
        float f8;
        float f9;
        float f10;
        float f11;
        boolean z8;
        float f12;
        View view3 = view;
        y.o oVar2 = null;
        float a6 = a(f6, null);
        int i6 = this.f5521E;
        if (i6 != -1) {
            float f13 = 1.0f / i6;
            float floor = ((float) Math.floor(a6 / f13)) * f13;
            float f14 = (a6 % f13) / f13;
            if (!Float.isNaN(this.f5522F)) {
                f14 = (f14 + this.f5522F) % 1.0f;
            }
            Interpolator interpolator = this.f5523G;
            if (interpolator != null) {
                f12 = interpolator.getInterpolation(f14);
            } else if (f14 > 0.5d) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            a6 = (f12 * f13) + floor;
        }
        HashMap hashMap = this.f5547y;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((y.k) it.next()).c(view3, a6);
            }
        }
        HashMap hashMap2 = this.f5546x;
        if (hashMap2 != null) {
            y.o oVar3 = null;
            z5 = false;
            for (y.q qVar : hashMap2.values()) {
                if (qVar instanceof y.o) {
                    oVar3 = (y.o) qVar;
                } else {
                    z5 |= qVar.d(a6, j6, view3, fVar);
                    view3 = view;
                }
            }
            oVar2 = oVar3;
        } else {
            z5 = false;
        }
        c2.a[] aVarArr = this.f5532j;
        A a7 = this.f5529f;
        if (aVarArr != null) {
            double d6 = a6;
            aVarArr[0].x(d6, this.f5538p);
            this.f5532j[0].A(d6, this.f5539q);
            C2159b c2159b = this.f5533k;
            if (c2159b != null) {
                double[] dArr = this.f5538p;
                f7 = 0.0f;
                if (dArr.length > 0) {
                    c2159b.x(d6, dArr);
                    this.f5533k.A(d6, this.f5539q);
                }
            } else {
                f7 = 0.0f;
            }
            if (!this.f5524H) {
                int[] iArr = this.f5537o;
                double[] dArr2 = this.f5538p;
                f8 = 2.0f;
                double[] dArr3 = this.f5539q;
                f9 = 1.0f;
                boolean z9 = this.f5528d;
                float f15 = a7.f5309o;
                float f16 = a7.f5310p;
                float f17 = a7.f5311q;
                float f18 = a7.f5312r;
                oVar = oVar2;
                if (iArr.length != 0) {
                    f10 = f17;
                    if (a7.f5320z.length <= iArr[iArr.length - 1]) {
                        int i7 = iArr[iArr.length - 1] + 1;
                        a7.f5320z = new double[i7];
                        a7.f5304A = new double[i7];
                    }
                } else {
                    f10 = f17;
                }
                Arrays.fill(a7.f5320z, Double.NaN);
                for (int i8 = 0; i8 < iArr.length; i8++) {
                    double[] dArr4 = a7.f5320z;
                    int i9 = iArr[i8];
                    dArr4[i9] = dArr2[i8];
                    a7.f5304A[i9] = dArr3[i8];
                }
                float f19 = Float.NaN;
                float f20 = f10;
                int i10 = 0;
                float f21 = 0.0f;
                float f22 = 0.0f;
                float f23 = 0.0f;
                float f24 = 0.0f;
                while (true) {
                    double[] dArr5 = a7.f5320z;
                    f11 = f18;
                    if (i10 >= dArr5.length) {
                        break;
                    }
                    if (Double.isNaN(dArr5[i10])) {
                        z8 = z5;
                    } else {
                        double d7 = 0.0d;
                        if (!Double.isNaN(a7.f5320z[i10])) {
                            d7 = a7.f5320z[i10] + 0.0d;
                        }
                        float f25 = (float) d7;
                        z8 = z5;
                        float f26 = (float) a7.f5304A[i10];
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    if (i10 != 4) {
                                        if (i10 == 5) {
                                            f19 = f25;
                                        }
                                    } else {
                                        f18 = f25;
                                        f24 = f26;
                                        i10++;
                                        z5 = z8;
                                    }
                                } else {
                                    f20 = f25;
                                    f23 = f26;
                                }
                            } else {
                                f16 = f25;
                                f22 = f26;
                            }
                        } else {
                            f15 = f25;
                            f21 = f26;
                        }
                    }
                    f18 = f11;
                    i10++;
                    z5 = z8;
                }
                z7 = z5;
                p pVar = a7.f5317w;
                if (pVar != null) {
                    float[] fArr = new float[2];
                    float[] fArr2 = new float[2];
                    pVar.b(d6, fArr, fArr2);
                    float f27 = fArr[0];
                    float f28 = fArr[1];
                    float f29 = fArr2[0];
                    float f30 = fArr2[1];
                    double d8 = f15;
                    double d9 = f16;
                    f15 = (float) (((Math.sin(d9) * d8) + f27) - (f20 / 2.0f));
                    f16 = (float) ((f28 - (Math.cos(d9) * d8)) - (f11 / 2.0f));
                    double d10 = f21;
                    double d11 = f22;
                    float cos = (float) ((Math.cos(d9) * d8 * d11) + (Math.sin(d9) * d10) + f29);
                    float sin = (float) ((Math.sin(d9) * d8 * d11) + (f30 - (Math.cos(d9) * d10)));
                    if (dArr3.length >= 2) {
                        dArr3[0] = cos;
                        dArr3[1] = sin;
                    }
                    if (!Float.isNaN(f19)) {
                        view2 = view;
                        view2.setRotation((float) (Math.toDegrees(Math.atan2(sin, cos)) + f19));
                    } else {
                        view2 = view;
                    }
                } else {
                    view2 = view;
                    if (!Float.isNaN(f19)) {
                        view2.setRotation(f19 + ((float) Math.toDegrees(Math.atan2((f24 / 2.0f) + f22, (f23 / 2.0f) + f21))) + f7);
                    }
                }
                float f31 = f15 + 0.5f;
                int i11 = (int) f31;
                float f32 = f16 + 0.5f;
                int i12 = (int) f32;
                int i13 = (int) (f31 + f20);
                int i14 = (int) (f32 + f11);
                int i15 = i13 - i11;
                int i16 = i14 - i12;
                if (i15 != view2.getMeasuredWidth() || i16 != view2.getMeasuredHeight() || z9) {
                    view2.measure(View.MeasureSpec.makeMeasureSpec(i15, 1073741824), View.MeasureSpec.makeMeasureSpec(i16, 1073741824));
                }
                view2.layout(i11, i12, i13, i14);
                this.f5528d = false;
            } else {
                view2 = view;
                oVar = oVar2;
                z7 = z5;
                f8 = 2.0f;
                f9 = 1.0f;
            }
            if (this.f5519C != -1) {
                if (this.f5520D == null) {
                    this.f5520D = ((View) view2.getParent()).findViewById(this.f5519C);
                }
                if (this.f5520D != null) {
                    float bottom = (this.f5520D.getBottom() + r1.getTop()) / f8;
                    float right = (this.f5520D.getRight() + this.f5520D.getLeft()) / f8;
                    if (view2.getRight() - view2.getLeft() > 0 && view2.getBottom() - view2.getTop() > 0) {
                        view2.setPivotX(right - view2.getLeft());
                        view2.setPivotY(bottom - view2.getTop());
                    }
                }
            }
            HashMap hashMap3 = this.f5547y;
            if (hashMap3 != null) {
                for (y.k kVar : hashMap3.values()) {
                    if (kVar instanceof y.i) {
                        double[] dArr6 = this.f5539q;
                        if (dArr6.length > 1) {
                            view2.setRotation(((y.i) kVar).a(a6) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                        }
                    }
                }
            }
            if (oVar != null) {
                double[] dArr7 = this.f5539q;
                double d12 = dArr7[0];
                double d13 = dArr7[1];
                y.o oVar4 = oVar;
                view2.setRotation(oVar4.b(a6, j6, view2, fVar) + ((float) Math.toDegrees(Math.atan2(d13, d12))));
                z6 = z7 | oVar4.f25108h;
            } else {
                z6 = z7;
            }
            int i17 = 1;
            while (true) {
                c2.a[] aVarArr2 = this.f5532j;
                if (i17 >= aVarArr2.length) {
                    break;
                }
                c2.a aVar = aVarArr2[i17];
                float[] fArr3 = this.f5542t;
                aVar.y(d6, fArr3);
                e5.b.N((androidx.constraintlayout.widget.a) a7.f5318x.get(this.f5540r[i17 - 1]), view2, fArr3);
                i17++;
            }
            n nVar = this.f5530h;
            if (nVar.f5500l == 0) {
                if (a6 <= f7) {
                    view2.setVisibility(nVar.f5501m);
                } else {
                    n nVar2 = this.f5531i;
                    if (a6 >= f9) {
                        view2.setVisibility(nVar2.f5501m);
                    } else if (nVar2.f5501m != nVar.f5501m) {
                        view2.setVisibility(0);
                    }
                }
            }
            if (this.f5517A != null) {
                int i18 = 0;
                while (true) {
                    m[] mVarArr = this.f5517A;
                    if (i18 >= mVarArr.length) {
                        break;
                    }
                    mVarArr[i18].g(view2, a6);
                    i18++;
                }
            }
        } else {
            view2 = view;
            boolean z10 = z5;
            float f33 = a7.f5309o;
            A a8 = this.g;
            float a9 = a0.a(a8.f5309o, f33, a6, f33);
            float f34 = a7.f5310p;
            float a10 = a0.a(a8.f5310p, f34, a6, f34);
            float f35 = a7.f5311q;
            float f36 = a8.f5311q;
            float a11 = a0.a(f36, f35, a6, f35);
            float f37 = a7.f5312r;
            float f38 = a8.f5312r;
            float f39 = a9 + 0.5f;
            int i19 = (int) f39;
            float f40 = a10 + 0.5f;
            int i20 = (int) f40;
            int i21 = (int) (f39 + a11);
            int a12 = (int) (f40 + a0.a(f38, f37, a6, f37));
            int i22 = i21 - i19;
            int i23 = a12 - i20;
            if (f36 != f35 || f38 != f37 || this.f5528d) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i22, 1073741824), View.MeasureSpec.makeMeasureSpec(i23, 1073741824));
                this.f5528d = false;
            }
            view2.layout(i19, i20, i21, a12);
            z6 = z10;
        }
        HashMap hashMap4 = this.f5548z;
        if (hashMap4 != null) {
            for (y.f fVar2 : hashMap4.values()) {
                if (fVar2 instanceof y.d) {
                    double[] dArr8 = this.f5539q;
                    view2.setRotation(((y.d) fVar2).a(a6) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    fVar2.e(view2, a6);
                }
            }
        }
        return z6;
    }

    public final void f(A a6) {
        a6.d((int) this.f5526b.getX(), (int) this.f5526b.getY(), this.f5526b.getWidth(), this.f5526b.getHeight());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:246:0x072f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:387:0x0baf. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:390:0x0c89. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0d22  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x05fd  */
    /* JADX WARN: Type inference failed for: r12v49, types: [y.j, y.k] */
    /* JADX WARN: Type inference failed for: r12v57, types: [y.k] */
    /* JADX WARN: Type inference failed for: r3v76, types: [y.h, y.k] */
    /* JADX WARN: Type inference failed for: r4v63, types: [y.n, y.q] */
    /* JADX WARN: Type inference failed for: r6v84, types: [java.lang.Object, androidx.constraintlayout.motion.widget.A] */
    /* JADX WARN: Type inference failed for: r9v48, types: [y.p, y.q] */
    /* JADX WARN: Type inference failed for: r9v53, types: [y.q] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i6, int i7, long j6) {
        Object obj;
        ArrayList arrayList;
        A a6;
        HashSet hashSet;
        HashSet hashSet2;
        A a7;
        ArrayList arrayList2;
        HashSet hashSet3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z5;
        String str7;
        int i8;
        int c6;
        androidx.constraintlayout.widget.a aVar;
        String str8;
        HashSet hashSet4;
        int i9;
        HashMap hashMap;
        String str9;
        Iterator it;
        Object obj2;
        Object obj3;
        String str10;
        char c7;
        String str11;
        y.m mVar;
        String str12;
        y.m mVar2;
        y.m mVar3;
        androidx.constraintlayout.widget.a aVar2;
        int i10;
        Integer num;
        HashSet hashSet5;
        HashSet hashSet6;
        Iterator it2;
        HashSet hashSet7;
        A a8;
        A a9;
        ArrayList arrayList3;
        Object obj4;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        char c8;
        y.g gVar;
        y.g gVar2;
        androidx.constraintlayout.widget.a aVar3;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        A a10;
        HashSet hashSet8;
        HashSet hashSet9;
        HashMap hashMap2;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        int i11;
        float f23;
        float f24;
        float min;
        float f25;
        float f26;
        String str25 = "translationY";
        String str26 = "translationX";
        String str27 = "scaleY";
        String str28 = "scaleX";
        String str29 = "progress";
        String str30 = "rotation";
        new HashSet();
        HashSet hashSet10 = new HashSet();
        HashSet hashSet11 = new HashSet();
        HashSet hashSet12 = new HashSet();
        HashMap hashMap3 = new HashMap();
        int i12 = this.f5518B;
        HashSet hashSet13 = hashSet10;
        A a11 = this.f5529f;
        HashSet hashSet14 = hashSet12;
        if (i12 != -1) {
            a11.f5314t = i12;
        }
        n nVar = this.f5530h;
        float f27 = nVar.f5503o;
        A a12 = a11;
        n nVar2 = this.f5531i;
        if (n.c(f27, nVar2.f5503o)) {
            hashSet11.add("alpha");
        }
        if (n.c(nVar.f5504p, nVar2.f5504p)) {
            hashSet11.add("elevation");
        }
        int i13 = nVar.f5501m;
        int i14 = nVar2.f5501m;
        if (i13 != i14 && nVar.f5500l == 0 && (i13 == 0 || i14 == 0)) {
            hashSet11.add("alpha");
        }
        if (n.c(nVar.f5505q, nVar2.f5505q)) {
            hashSet11.add("rotation");
        }
        if (!Float.isNaN(nVar.f5514z) || !Float.isNaN(nVar2.f5514z)) {
            hashSet11.add("transitionPathRotate");
        }
        if (!Float.isNaN(nVar.f5498A) || !Float.isNaN(nVar2.f5498A)) {
            hashSet11.add("progress");
        }
        if (n.c(nVar.f5506r, nVar2.f5506r)) {
            hashSet11.add("rotationX");
        }
        if (n.c(nVar.f5499k, nVar2.f5499k)) {
            hashSet11.add("rotationY");
        }
        if (n.c(nVar.f5509u, nVar2.f5509u)) {
            hashSet11.add("transformPivotX");
        }
        if (n.c(nVar.f5510v, nVar2.f5510v)) {
            hashSet11.add("transformPivotY");
        }
        if (n.c(nVar.f5507s, nVar2.f5507s)) {
            hashSet11.add("scaleX");
        }
        if (n.c(nVar.f5508t, nVar2.f5508t)) {
            hashSet11.add("scaleY");
        }
        if (n.c(nVar.f5511w, nVar2.f5511w)) {
            hashSet11.add("translationX");
        }
        if (n.c(nVar.f5512x, nVar2.f5512x)) {
            hashSet11.add("translationY");
        }
        if (n.c(nVar.f5513y, nVar2.f5513y)) {
            hashSet11.add("translationZ");
        }
        ArrayList arrayList4 = this.f5545w;
        A a13 = this.g;
        ArrayList arrayList5 = this.f5543u;
        Object obj5 = "rotationX";
        if (arrayList4 == null) {
            obj = "rotationY";
            arrayList = null;
        } else {
            int size = arrayList4.size();
            obj = "rotationY";
            int i15 = 0;
            ArrayList arrayList6 = null;
            while (i15 < size) {
                Object obj6 = arrayList4.get(i15);
                int i16 = i15 + 1;
                AbstractC0178b abstractC0178b = (AbstractC0178b) obj6;
                int i17 = size;
                if (abstractC0178b instanceof i) {
                    i iVar = (i) abstractC0178b;
                    ?? obj7 = new Object();
                    str20 = str26;
                    obj7.f5306l = 0;
                    obj7.f5313s = Float.NaN;
                    obj7.f5314t = -1;
                    obj7.f5315u = -1;
                    obj7.f5316v = Float.NaN;
                    obj7.f5317w = null;
                    obj7.f5318x = new LinkedHashMap();
                    obj7.f5319y = 0;
                    str19 = str25;
                    obj7.f5320z = new double[18];
                    obj7.f5304A = new double[18];
                    a10 = a12;
                    str23 = str29;
                    if (a10.f5315u != -1) {
                        float f28 = iVar.f5418a / 100.0f;
                        obj7.f5307m = f28;
                        obj7.f5306l = iVar.f5458h;
                        obj7.f5319y = iVar.f5463m;
                        if (Float.isNaN(iVar.f5459i)) {
                            f23 = f28;
                        } else {
                            f23 = iVar.f5459i;
                        }
                        str22 = str28;
                        if (Float.isNaN(iVar.f5460j)) {
                            f24 = f28;
                        } else {
                            f24 = iVar.f5460j;
                        }
                        str21 = str27;
                        float f29 = a13.f5311q - a10.f5311q;
                        float f30 = a13.f5312r;
                        float f31 = a10.f5312r;
                        obj7.f5308n = obj7.f5307m;
                        obj7.f5311q = (int) ((f29 * f23) + r3);
                        obj7.f5312r = (int) (((f30 - f31) * f24) + f31);
                        str24 = str30;
                        if (iVar.f5463m != 2) {
                            if (Float.isNaN(iVar.f5461k)) {
                                f26 = f28;
                            } else {
                                f26 = iVar.f5461k;
                            }
                            float f32 = a13.f5309o;
                            float f33 = a10.f5309o;
                            obj7.f5309o = a0.a(f32, f33, f26, f33);
                            if (!Float.isNaN(iVar.f5462l)) {
                                f28 = iVar.f5462l;
                            }
                            float f34 = a13.f5310p;
                            float f35 = a10.f5310p;
                            obj7.f5310p = a0.a(f34, f35, f28, f35);
                        } else {
                            if (Float.isNaN(iVar.f5461k)) {
                                float f36 = a13.f5309o;
                                float f37 = a10.f5309o;
                                min = a0.a(f36, f37, f28, f37);
                            } else {
                                min = iVar.f5461k * Math.min(f24, f23);
                            }
                            obj7.f5309o = min;
                            if (Float.isNaN(iVar.f5462l)) {
                                float f38 = a13.f5310p;
                                float f39 = a10.f5310p;
                                f25 = a0.a(f38, f39, f28, f39);
                            } else {
                                f25 = iVar.f5462l;
                            }
                            obj7.f5310p = f25;
                        }
                        obj7.f5315u = a10.f5315u;
                        obj7.f5305k = C2162e.c(iVar.f5457f);
                        obj7.f5314t = iVar.g;
                    } else {
                        str21 = str27;
                        str22 = str28;
                        str24 = str30;
                        int i18 = iVar.f5463m;
                        if (i18 != 1) {
                            if (i18 != 2) {
                                if (i18 != 3) {
                                    float f40 = iVar.f5418a / 100.0f;
                                    obj7.f5307m = f40;
                                    obj7.f5306l = iVar.f5458h;
                                    if (Float.isNaN(iVar.f5459i)) {
                                        f17 = f40;
                                    } else {
                                        f17 = iVar.f5459i;
                                    }
                                    if (Float.isNaN(iVar.f5460j)) {
                                        f18 = f40;
                                    } else {
                                        f18 = iVar.f5460j;
                                    }
                                    float f41 = a13.f5311q;
                                    float f42 = a10.f5311q;
                                    float f43 = f41 - f42;
                                    float f44 = a13.f5312r;
                                    float f45 = a10.f5312r;
                                    float f46 = f44 - f45;
                                    obj7.f5308n = obj7.f5307m;
                                    float f47 = (f42 / 2.0f) + a10.f5309o;
                                    float f48 = a10.f5310p;
                                    float f49 = ((f41 / 2.0f) + a13.f5309o) - f47;
                                    float f50 = ((f44 / 2.0f) + a13.f5310p) - ((f45 / 2.0f) + f48);
                                    float f51 = (f43 * f17) / 2.0f;
                                    obj7.f5309o = (int) (((f49 * f40) + r2) - f51);
                                    float f52 = (f46 * f18) / 2.0f;
                                    obj7.f5310p = (int) (((f50 * f40) + f48) - f52);
                                    obj7.f5311q = (int) (f42 + r28);
                                    obj7.f5312r = (int) (f45 + r48);
                                    if (Float.isNaN(iVar.f5461k)) {
                                        f19 = f40;
                                    } else {
                                        f19 = iVar.f5461k;
                                    }
                                    if (Float.isNaN(Float.NaN)) {
                                        f20 = 0.0f;
                                    } else {
                                        f20 = Float.NaN;
                                    }
                                    float f53 = f19;
                                    if (Float.isNaN(iVar.f5462l)) {
                                        f21 = f40;
                                    } else {
                                        f21 = iVar.f5462l;
                                    }
                                    if (Float.isNaN(Float.NaN)) {
                                        f22 = 0.0f;
                                    } else {
                                        f22 = Float.NaN;
                                    }
                                    float f54 = f21;
                                    obj7.f5319y = 0;
                                    obj7.f5309o = (int) (((f22 * f50) + ((f53 * f49) + a10.f5309o)) - f51);
                                    obj7.f5310p = (int) (((f50 * f54) + ((f49 * f20) + a10.f5310p)) - f52);
                                    obj7.f5305k = C2162e.c(iVar.f5457f);
                                    obj7.f5314t = iVar.g;
                                } else {
                                    float f55 = iVar.f5418a / 100.0f;
                                    obj7.f5307m = f55;
                                    obj7.f5306l = iVar.f5458h;
                                    if (Float.isNaN(iVar.f5459i)) {
                                        f11 = f55;
                                    } else {
                                        f11 = iVar.f5459i;
                                    }
                                    if (Float.isNaN(iVar.f5460j)) {
                                        f12 = f55;
                                    } else {
                                        f12 = iVar.f5460j;
                                    }
                                    float f56 = a13.f5311q;
                                    float f57 = a10.f5311q;
                                    float f58 = f56 - f57;
                                    float f59 = a13.f5312r;
                                    float f60 = a10.f5312r;
                                    float f61 = f59 - f60;
                                    obj7.f5308n = obj7.f5307m;
                                    float f62 = (f57 / 2.0f) + a10.f5309o;
                                    float f63 = (f60 / 2.0f) + a10.f5310p;
                                    float f64 = (f56 / 2.0f) + a13.f5309o;
                                    float f65 = (f59 / 2.0f) + a13.f5310p;
                                    if (f62 > f64) {
                                        f62 = f64;
                                        f64 = f62;
                                    }
                                    if (f63 <= f65) {
                                        f63 = f65;
                                        f65 = f63;
                                    }
                                    float f66 = f64 - f62;
                                    float f67 = f63 - f65;
                                    float f68 = (f58 * f11) / 2.0f;
                                    obj7.f5309o = (int) (((f66 * f55) + r2) - f68);
                                    float f69 = (f61 * f12) / 2.0f;
                                    obj7.f5310p = (int) (((f67 * f55) + r2) - f69);
                                    obj7.f5311q = (int) (f57 + r28);
                                    obj7.f5312r = (int) (f60 + r48);
                                    if (Float.isNaN(iVar.f5461k)) {
                                        f13 = f55;
                                    } else {
                                        f13 = iVar.f5461k;
                                    }
                                    if (Float.isNaN(Float.NaN)) {
                                        f14 = 0.0f;
                                    } else {
                                        f14 = Float.NaN;
                                    }
                                    float f70 = f13;
                                    if (Float.isNaN(iVar.f5462l)) {
                                        f15 = f55;
                                    } else {
                                        f15 = iVar.f5462l;
                                    }
                                    if (Float.isNaN(Float.NaN)) {
                                        f16 = 0.0f;
                                    } else {
                                        f16 = Float.NaN;
                                    }
                                    float f71 = f15;
                                    obj7.f5319y = 0;
                                    obj7.f5309o = (int) (((f16 * f67) + ((f70 * f66) + a10.f5309o)) - f68);
                                    obj7.f5310p = (int) (((f67 * f71) + ((f66 * f14) + a10.f5310p)) - f69);
                                    obj7.f5305k = C2162e.c(iVar.f5457f);
                                    obj7.f5314t = iVar.g;
                                }
                            } else {
                                float f72 = iVar.f5418a / 100.0f;
                                obj7.f5307m = f72;
                                obj7.f5306l = iVar.f5458h;
                                if (Float.isNaN(iVar.f5459i)) {
                                    f9 = f72;
                                } else {
                                    f9 = iVar.f5459i;
                                }
                                if (Float.isNaN(iVar.f5460j)) {
                                    f10 = f72;
                                } else {
                                    f10 = iVar.f5460j;
                                }
                                float f73 = a13.f5311q;
                                float f74 = a10.f5311q;
                                float f75 = f73 - f74;
                                float f76 = a13.f5312r;
                                float f77 = a10.f5312r;
                                float f78 = f76 - f77;
                                obj7.f5308n = obj7.f5307m;
                                float f79 = (f74 / 2.0f) + a10.f5309o;
                                float f80 = a10.f5310p;
                                float f81 = (f73 / 2.0f) + a13.f5309o;
                                float f82 = ((f76 / 2.0f) + a13.f5310p) - ((f77 / 2.0f) + f80);
                                float f83 = f75 * f9;
                                obj7.f5309o = (int) ((((f81 - f79) * f72) + r2) - (f83 / 2.0f));
                                float f84 = f78 * f10;
                                obj7.f5310p = (int) (((f82 * f72) + f80) - (f84 / 2.0f));
                                obj7.f5311q = (int) (f74 + f83);
                                obj7.f5312r = (int) (f77 + f84);
                                obj7.f5319y = 2;
                                if (!Float.isNaN(iVar.f5461k)) {
                                    obj7.f5309o = (int) (iVar.f5461k * (i6 - ((int) obj7.f5311q)));
                                }
                                if (!Float.isNaN(iVar.f5462l)) {
                                    obj7.f5310p = (int) (iVar.f5462l * (i7 - ((int) obj7.f5312r)));
                                }
                                obj7.f5315u = obj7.f5315u;
                                obj7.f5305k = C2162e.c(iVar.f5457f);
                                obj7.f5314t = iVar.g;
                            }
                        } else {
                            float f85 = iVar.f5418a / 100.0f;
                            obj7.f5307m = f85;
                            obj7.f5306l = iVar.f5458h;
                            if (Float.isNaN(iVar.f5459i)) {
                                f6 = f85;
                            } else {
                                f6 = iVar.f5459i;
                            }
                            if (Float.isNaN(iVar.f5460j)) {
                                f7 = f85;
                            } else {
                                f7 = iVar.f5460j;
                            }
                            float f86 = a13.f5311q - a10.f5311q;
                            float f87 = f85;
                            float f88 = a13.f5312r - a10.f5312r;
                            obj7.f5308n = obj7.f5307m;
                            if (!Float.isNaN(iVar.f5461k)) {
                                f87 = iVar.f5461k;
                            }
                            float f89 = (a10.f5311q / 2.0f) + a10.f5309o;
                            float f90 = a10.f5310p;
                            float f91 = a10.f5312r;
                            float f92 = ((a13.f5311q / 2.0f) + a13.f5309o) - f89;
                            float f93 = ((a13.f5312r / 2.0f) + a13.f5310p) - ((f91 / 2.0f) + f90);
                            float f94 = f92 * f87;
                            float f95 = (f86 * f6) / 2.0f;
                            obj7.f5309o = (int) ((r2 + f94) - f95);
                            float f96 = f87 * f93;
                            float f97 = (f88 * f7) / 2.0f;
                            obj7.f5310p = (int) ((f90 + f96) - f97);
                            obj7.f5311q = (int) (r2 + r7);
                            obj7.f5312r = (int) (f91 + r9);
                            if (Float.isNaN(iVar.f5462l)) {
                                f8 = 0.0f;
                            } else {
                                f8 = iVar.f5462l;
                            }
                            float f98 = (-f93) * f8;
                            float f99 = f92 * f8;
                            obj7.f5319y = 1;
                            float f100 = (int) ((a10.f5309o + f94) - f95);
                            float f101 = (int) ((a10.f5310p + f96) - f97);
                            obj7.f5309o = f100 + f98;
                            obj7.f5310p = f101 + f99;
                            obj7.f5315u = obj7.f5315u;
                            obj7.f5305k = C2162e.c(iVar.f5457f);
                            obj7.f5314t = iVar.g;
                        }
                        arrayList5.add((-Collections.binarySearch(arrayList5, obj7)) - 1, obj7);
                        i11 = iVar.e;
                        if (i11 != -1) {
                            this.e = i11;
                        }
                        hashMap2 = hashMap3;
                        hashSet9 = hashSet13;
                        hashSet8 = hashSet14;
                    }
                    arrayList5.add((-Collections.binarySearch(arrayList5, obj7)) - 1, obj7);
                    i11 = iVar.e;
                    if (i11 != -1) {
                    }
                    hashMap2 = hashMap3;
                    hashSet9 = hashSet13;
                    hashSet8 = hashSet14;
                } else {
                    str19 = str25;
                    str20 = str26;
                    str21 = str27;
                    str22 = str28;
                    str23 = str29;
                    str24 = str30;
                    a10 = a12;
                    if (abstractC0178b instanceof C0182f) {
                        hashSet8 = hashSet14;
                        abstractC0178b.d(hashSet8);
                        hashMap2 = hashMap3;
                        hashSet9 = hashSet13;
                    } else {
                        hashSet8 = hashSet14;
                        if (abstractC0178b instanceof k) {
                            hashSet9 = hashSet13;
                            abstractC0178b.d(hashSet9);
                        } else {
                            hashSet9 = hashSet13;
                            if (abstractC0178b instanceof m) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                ArrayList arrayList7 = arrayList6;
                                arrayList7.add((m) abstractC0178b);
                                arrayList6 = arrayList7;
                            } else {
                                hashMap2 = hashMap3;
                                abstractC0178b.f(hashMap2);
                                abstractC0178b.d(hashSet11);
                            }
                        }
                        hashMap2 = hashMap3;
                    }
                }
                a12 = a10;
                hashSet14 = hashSet8;
                hashSet13 = hashSet9;
                hashMap3 = hashMap2;
                size = i17;
                i15 = i16;
                str26 = str20;
                str25 = str19;
                str29 = str23;
                str28 = str22;
                str27 = str21;
                str30 = str24;
            }
            arrayList = arrayList6;
        }
        String str31 = str25;
        String str32 = str26;
        String str33 = str27;
        String str34 = str28;
        String str35 = str29;
        String str36 = str30;
        HashMap hashMap4 = hashMap3;
        HashSet hashSet15 = hashSet13;
        HashSet hashSet16 = hashSet14;
        A a14 = a12;
        if (arrayList != null) {
            this.f5517A = (m[]) arrayList.toArray(new m[0]);
        }
        String str37 = "CUSTOM,";
        if (!hashSet11.isEmpty()) {
            this.f5547y = new HashMap();
            Iterator it3 = hashSet11.iterator();
            while (it3.hasNext()) {
                String str38 = (String) it3.next();
                if (str38.startsWith("CUSTOM,")) {
                    hashSet5 = hashSet16;
                    SparseArray sparseArray = new SparseArray();
                    hashSet6 = hashSet15;
                    String str39 = str38.split(",")[1];
                    it2 = it3;
                    int size2 = arrayList4.size();
                    hashSet7 = hashSet11;
                    int i19 = 0;
                    while (i19 < size2) {
                        Object obj8 = arrayList4.get(i19);
                        int i20 = i19 + 1;
                        int i21 = size2;
                        AbstractC0178b abstractC0178b2 = (AbstractC0178b) obj8;
                        HashMap hashMap5 = abstractC0178b2.f5421d;
                        if (hashMap5 != null && (aVar3 = (androidx.constraintlayout.widget.a) hashMap5.get(str39)) != null) {
                            sparseArray.append(abstractC0178b2.f5418a, aVar3);
                        }
                        size2 = i21;
                        i19 = i20;
                    }
                    ?? kVar = new y.k();
                    String str40 = str38.split(",")[1];
                    kVar.f25087f = sparseArray;
                    a8 = a14;
                    a9 = a13;
                    arrayList3 = arrayList5;
                    str14 = str31;
                    str15 = str35;
                    str16 = str34;
                    str18 = str36;
                    gVar2 = kVar;
                    str17 = str33;
                } else {
                    hashSet5 = hashSet16;
                    hashSet6 = hashSet15;
                    it2 = it3;
                    hashSet7 = hashSet11;
                    switch (str38.hashCode()) {
                        case -1249320806:
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            if (str38.equals(obj4)) {
                                c8 = 0;
                                break;
                            }
                            c8 = 65535;
                            break;
                        case -1249320805:
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            Object obj9 = obj;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            if (!str38.equals(obj9)) {
                                obj = obj9;
                                obj4 = obj5;
                                c8 = 65535;
                                break;
                            } else {
                                obj = obj9;
                                obj4 = obj5;
                                c8 = 1;
                                break;
                            }
                        case -1225497657:
                            a8 = a14;
                            a9 = a13;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            if (!str38.equals(str13)) {
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                c8 = 65535;
                                break;
                            } else {
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                c8 = 2;
                                break;
                            }
                        case -1225497656:
                            a8 = a14;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            if (!str38.equals(str14)) {
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                c8 = 65535;
                                break;
                            } else {
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                c8 = 3;
                                break;
                            }
                        case -1225497655:
                            a8 = a14;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            if (str38.equals("translationZ")) {
                                str14 = str31;
                                c8 = 4;
                                break;
                            }
                            str14 = str31;
                            c8 = 65535;
                            break;
                        case -1001078227:
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            if (!str38.equals(str15)) {
                                a8 = a14;
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                str14 = str31;
                                c8 = 65535;
                                break;
                            } else {
                                a8 = a14;
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                str14 = str31;
                                c8 = 5;
                                break;
                            }
                        case -908189618:
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            if (!str38.equals(str16)) {
                                str15 = str35;
                                c8 = 65535;
                                break;
                            } else {
                                str15 = str35;
                                c8 = 6;
                                break;
                            }
                        case -908189617:
                            str17 = str33;
                            str18 = str36;
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            if (!str38.equals(str17)) {
                                str16 = str34;
                                c8 = 65535;
                                break;
                            } else {
                                str16 = str34;
                                c8 = 7;
                                break;
                            }
                        case -797520672:
                            str18 = str36;
                            if (str38.equals("waveVariesBy")) {
                                a8 = a14;
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                str14 = str31;
                                str15 = str35;
                                str16 = str34;
                                str17 = str33;
                                c8 = '\b';
                                break;
                            }
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            c8 = 65535;
                            break;
                        case -760884510:
                            str18 = str36;
                            if (str38.equals("transformPivotX")) {
                                a8 = a14;
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                str14 = str31;
                                str15 = str35;
                                str16 = str34;
                                str17 = str33;
                                c8 = '\t';
                                break;
                            }
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            c8 = 65535;
                            break;
                        case -760884509:
                            str18 = str36;
                            if (str38.equals("transformPivotY")) {
                                a8 = a14;
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                str14 = str31;
                                str15 = str35;
                                str16 = str34;
                                str17 = str33;
                                c8 = '\n';
                                break;
                            }
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            c8 = 65535;
                            break;
                        case -40300674:
                            str18 = str36;
                            if (str38.equals(str18)) {
                                a8 = a14;
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                str14 = str31;
                                str15 = str35;
                                str16 = str34;
                                str17 = str33;
                                c8 = 11;
                                break;
                            }
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            c8 = 65535;
                            break;
                        case -4379043:
                            if (str38.equals("elevation")) {
                                a8 = a14;
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                str14 = str31;
                                str15 = str35;
                                str16 = str34;
                                str17 = str33;
                                str18 = str36;
                                c8 = '\f';
                                break;
                            }
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            c8 = 65535;
                            break;
                        case 37232917:
                            if (str38.equals("transitionPathRotate")) {
                                a8 = a14;
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                str14 = str31;
                                str15 = str35;
                                str16 = str34;
                                str17 = str33;
                                str18 = str36;
                                c8 = '\r';
                                break;
                            }
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            c8 = 65535;
                            break;
                        case 92909918:
                            if (str38.equals("alpha")) {
                                a8 = a14;
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                str14 = str31;
                                str15 = str35;
                                str16 = str34;
                                str17 = str33;
                                str18 = str36;
                                c8 = 14;
                                break;
                            }
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            c8 = 65535;
                            break;
                        case 156108012:
                            if (str38.equals("waveOffset")) {
                                a8 = a14;
                                a9 = a13;
                                arrayList3 = arrayList5;
                                obj4 = obj5;
                                str13 = str32;
                                str14 = str31;
                                str15 = str35;
                                str16 = str34;
                                str17 = str33;
                                str18 = str36;
                                c8 = 15;
                                break;
                            }
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            c8 = 65535;
                            break;
                        default:
                            a8 = a14;
                            a9 = a13;
                            arrayList3 = arrayList5;
                            obj4 = obj5;
                            str13 = str32;
                            str14 = str31;
                            str15 = str35;
                            str16 = str34;
                            str17 = str33;
                            str18 = str36;
                            c8 = 65535;
                            break;
                    }
                    switch (c8) {
                        case 0:
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(5);
                            break;
                        case 1:
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(6);
                            break;
                        case 2:
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(9);
                            break;
                        case 3:
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(10);
                            break;
                        case 4:
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(11);
                            break;
                        case 5:
                            str32 = str13;
                            obj5 = obj4;
                            ?? kVar2 = new y.k();
                            kVar2.f25088f = false;
                            gVar2 = kVar2;
                            break;
                        case 6:
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(7);
                            break;
                        case 7:
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(8);
                            break;
                        case '\b':
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(0);
                            break;
                        case '\t':
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(2);
                            break;
                        case '\n':
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(3);
                            break;
                        case 11:
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(4);
                            break;
                        case '\f':
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.g(1);
                            break;
                        case '\r':
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = new y.k();
                            break;
                        case 14:
                            str32 = str13;
                            obj5 = obj4;
                            gVar = new y.g(0);
                            break;
                        case 15:
                            obj5 = obj4;
                            str32 = str13;
                            gVar = new y.g(0);
                            break;
                        default:
                            str32 = str13;
                            obj5 = obj4;
                            gVar2 = null;
                            break;
                    }
                    gVar2 = gVar;
                }
                if (gVar2 != null) {
                    gVar2.e = str38;
                    this.f5547y.put(str38, gVar2);
                }
                str31 = str14;
                str36 = str18;
                str33 = str17;
                str34 = str16;
                str35 = str15;
                hashSet11 = hashSet7;
                hashSet15 = hashSet6;
                hashSet16 = hashSet5;
                a14 = a8;
                a13 = a9;
                arrayList5 = arrayList3;
                it3 = it2;
            }
            a6 = a14;
            hashSet = hashSet16;
            hashSet2 = hashSet15;
            a7 = a13;
            arrayList2 = arrayList5;
            hashSet3 = hashSet11;
            str = str31;
            str2 = str35;
            str3 = str34;
            str4 = str33;
            str5 = str36;
            if (arrayList4 != null) {
                int size3 = arrayList4.size();
                int i22 = 0;
                while (i22 < size3) {
                    Object obj10 = arrayList4.get(i22);
                    i22++;
                    AbstractC0178b abstractC0178b3 = (AbstractC0178b) obj10;
                    int i23 = size3;
                    if (abstractC0178b3 instanceof C0180d) {
                        abstractC0178b3.a(this.f5547y);
                    }
                    size3 = i23;
                }
            }
            nVar.a(this.f5547y, 0);
            nVar2.a(this.f5547y, 100);
            Iterator it4 = this.f5547y.keySet().iterator();
            while (it4.hasNext()) {
                String str41 = (String) it4.next();
                if (hashMap4.containsKey(str41) && (num = (Integer) hashMap4.get(str41)) != null) {
                    i10 = num.intValue();
                } else {
                    i10 = 0;
                }
                Iterator it5 = it4;
                y.k kVar3 = (y.k) this.f5547y.get(str41);
                if (kVar3 != null) {
                    kVar3.d(i10);
                }
                it4 = it5;
            }
        } else {
            a6 = a14;
            hashSet = hashSet16;
            hashSet2 = hashSet15;
            a7 = a13;
            arrayList2 = arrayList5;
            hashSet3 = hashSet11;
            str = str31;
            str2 = str35;
            str3 = str34;
            str4 = str33;
            str5 = str36;
        }
        if (hashSet2.isEmpty()) {
            str6 = "CUSTOM,";
        } else {
            if (this.f5546x == null) {
                this.f5546x = new HashMap();
            }
            Iterator it6 = hashSet2.iterator();
            while (it6.hasNext()) {
                String str42 = (String) it6.next();
                if (!this.f5546x.containsKey(str42)) {
                    if (str42.startsWith(str37)) {
                        SparseArray sparseArray2 = new SparseArray();
                        it = it6;
                        String str43 = str42.split(",")[1];
                        str9 = str37;
                        int size4 = arrayList4.size();
                        hashMap = hashMap4;
                        int i24 = 0;
                        while (i24 < size4) {
                            Object obj11 = arrayList4.get(i24);
                            int i25 = i24 + 1;
                            AbstractC0178b abstractC0178b4 = (AbstractC0178b) obj11;
                            int i26 = size4;
                            HashMap hashMap6 = abstractC0178b4.f5421d;
                            if (hashMap6 != null && (aVar2 = (androidx.constraintlayout.widget.a) hashMap6.get(str43)) != null) {
                                sparseArray2.append(abstractC0178b4.f5418a, aVar2);
                            }
                            size4 = i26;
                            i24 = i25;
                        }
                        ?? qVar = new y.q();
                        qVar.f25100m = new SparseArray();
                        qVar.f25098k = str42.split(",")[1];
                        qVar.f25099l = sparseArray2;
                        str11 = str;
                        str12 = str5;
                        mVar2 = qVar;
                        obj2 = obj5;
                        obj3 = obj;
                        str10 = str32;
                    } else {
                        hashMap = hashMap4;
                        str9 = str37;
                        it = it6;
                        switch (str42.hashCode()) {
                            case -1249320806:
                                obj2 = obj5;
                                obj3 = obj;
                                str10 = str32;
                                if (str42.equals(obj2)) {
                                    c7 = 0;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1249320805:
                                obj3 = obj;
                                str10 = str32;
                                if (!str42.equals(obj3)) {
                                    obj2 = obj5;
                                    c7 = 65535;
                                    break;
                                } else {
                                    obj2 = obj5;
                                    c7 = 1;
                                    break;
                                }
                            case -1225497657:
                                str10 = str32;
                                if (!str42.equals(str10)) {
                                    obj2 = obj5;
                                    obj3 = obj;
                                    c7 = 65535;
                                    break;
                                } else {
                                    obj2 = obj5;
                                    obj3 = obj;
                                    c7 = 2;
                                    break;
                                }
                            case -1225497656:
                                if (str42.equals(str)) {
                                    obj2 = obj5;
                                    obj3 = obj;
                                    str10 = str32;
                                    c7 = 3;
                                    break;
                                }
                                obj2 = obj5;
                                obj3 = obj;
                                str10 = str32;
                                c7 = 65535;
                                break;
                            case -1225497655:
                                if (str42.equals("translationZ")) {
                                    obj2 = obj5;
                                    obj3 = obj;
                                    str10 = str32;
                                    c7 = 4;
                                    break;
                                }
                                obj2 = obj5;
                                obj3 = obj;
                                str10 = str32;
                                c7 = 65535;
                                break;
                            case -1001078227:
                                if (str42.equals(str2)) {
                                    obj2 = obj5;
                                    obj3 = obj;
                                    str10 = str32;
                                    c7 = 5;
                                    break;
                                }
                                obj2 = obj5;
                                obj3 = obj;
                                str10 = str32;
                                c7 = 65535;
                                break;
                            case -908189618:
                                if (str42.equals(str3)) {
                                    obj2 = obj5;
                                    obj3 = obj;
                                    str10 = str32;
                                    c7 = 6;
                                    break;
                                }
                                obj2 = obj5;
                                obj3 = obj;
                                str10 = str32;
                                c7 = 65535;
                                break;
                            case -908189617:
                                if (str42.equals(str4)) {
                                    obj2 = obj5;
                                    obj3 = obj;
                                    str10 = str32;
                                    c7 = 7;
                                    break;
                                }
                                obj2 = obj5;
                                obj3 = obj;
                                str10 = str32;
                                c7 = 65535;
                                break;
                            case -40300674:
                                if (str42.equals(str5)) {
                                    obj2 = obj5;
                                    obj3 = obj;
                                    str10 = str32;
                                    c7 = '\b';
                                    break;
                                }
                                obj2 = obj5;
                                obj3 = obj;
                                str10 = str32;
                                c7 = 65535;
                                break;
                            case -4379043:
                                if (str42.equals("elevation")) {
                                    obj2 = obj5;
                                    obj3 = obj;
                                    str10 = str32;
                                    c7 = '\t';
                                    break;
                                }
                                obj2 = obj5;
                                obj3 = obj;
                                str10 = str32;
                                c7 = 65535;
                                break;
                            case 37232917:
                                if (str42.equals("transitionPathRotate")) {
                                    obj2 = obj5;
                                    obj3 = obj;
                                    str10 = str32;
                                    c7 = '\n';
                                    break;
                                }
                                obj2 = obj5;
                                obj3 = obj;
                                str10 = str32;
                                c7 = 65535;
                                break;
                            case 92909918:
                                if (str42.equals("alpha")) {
                                    obj2 = obj5;
                                    obj3 = obj;
                                    str10 = str32;
                                    c7 = 11;
                                    break;
                                }
                                obj2 = obj5;
                                obj3 = obj;
                                str10 = str32;
                                c7 = 65535;
                                break;
                            default:
                                obj2 = obj5;
                                obj3 = obj;
                                str10 = str32;
                                c7 = 65535;
                                break;
                        }
                        switch (c7) {
                            case 0:
                                str11 = str;
                                mVar = new y.m(3);
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            case 1:
                                str11 = str;
                                mVar = new y.m(4);
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            case 2:
                                str11 = str;
                                mVar = new y.m(7);
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            case 3:
                                str11 = str;
                                mVar = new y.m(8);
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            case 4:
                                str11 = str;
                                mVar = new y.m(9);
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            case 5:
                                str11 = str;
                                ?? qVar2 = new y.q();
                                qVar2.f25102k = false;
                                mVar = qVar2;
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            case 6:
                                str11 = str;
                                mVar = new y.m(5);
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            case 7:
                                str11 = str;
                                mVar = new y.m(6);
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            case '\b':
                                str11 = str;
                                mVar = new y.m(2);
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            case '\t':
                                str11 = str;
                                mVar = new y.m(1);
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            case '\n':
                                str11 = str;
                                mVar = new y.q();
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            case 11:
                                str11 = str;
                                mVar = new y.m(0);
                                str12 = str5;
                                mVar.f25109i = j6;
                                mVar3 = mVar;
                                break;
                            default:
                                str11 = str;
                                str12 = str5;
                                mVar2 = null;
                                break;
                        }
                        if (mVar3 != null) {
                            mVar3.f25107f = str42;
                            this.f5546x.put(str42, mVar3);
                        }
                        it6 = it;
                        str32 = str10;
                        obj5 = obj2;
                        obj = obj3;
                        hashMap4 = hashMap;
                        str = str11;
                        str5 = str12;
                        str37 = str9;
                    }
                    mVar3 = mVar2;
                    if (mVar3 != null) {
                    }
                    it6 = it;
                    str32 = str10;
                    obj5 = obj2;
                    obj = obj3;
                    hashMap4 = hashMap;
                    str = str11;
                    str5 = str12;
                    str37 = str9;
                }
            }
            HashMap hashMap7 = hashMap4;
            str6 = str37;
            if (arrayList4 != null) {
                int size5 = arrayList4.size();
                int i27 = 0;
                while (i27 < size5) {
                    Object obj12 = arrayList4.get(i27);
                    i27++;
                    AbstractC0178b abstractC0178b5 = (AbstractC0178b) obj12;
                    if (abstractC0178b5 instanceof k) {
                        ((k) abstractC0178b5).g(this.f5546x);
                    }
                }
            }
            for (String str44 : this.f5546x.keySet()) {
                HashMap hashMap8 = hashMap7;
                if (hashMap8.containsKey(str44)) {
                    i9 = ((Integer) hashMap8.get(str44)).intValue();
                } else {
                    i9 = 0;
                }
                ((y.q) this.f5546x.get(str44)).e(i9);
                hashMap7 = hashMap8;
            }
        }
        int size6 = arrayList2.size();
        int i28 = size6 + 2;
        A[] aArr = new A[i28];
        aArr[0] = a6;
        aArr[size6 + 1] = a7;
        if (arrayList2.size() > 0 && this.e == -1) {
            this.e = 0;
        }
        int size7 = arrayList2.size();
        int i29 = 1;
        int i30 = 0;
        while (i30 < size7) {
            Object obj13 = arrayList2.get(i30);
            i30++;
            aArr[i29] = (A) obj13;
            i29++;
        }
        HashSet hashSet17 = new HashSet();
        for (String str45 : a7.f5318x.keySet()) {
            A a15 = a6;
            if (a15.f5318x.containsKey(str45)) {
                str8 = str6;
                hashSet4 = hashSet3;
                if (!hashSet4.contains(str8 + str45)) {
                    hashSet17.add(str45);
                }
            } else {
                str8 = str6;
                hashSet4 = hashSet3;
            }
            a6 = a15;
            str6 = str8;
            hashSet3 = hashSet4;
        }
        String[] strArr = (String[]) hashSet17.toArray(new String[0]);
        this.f5540r = strArr;
        this.f5541s = new int[strArr.length];
        int i31 = 0;
        while (true) {
            String[] strArr2 = this.f5540r;
            if (i31 < strArr2.length) {
                String str46 = strArr2[i31];
                this.f5541s[i31] = 0;
                int i32 = 0;
                while (true) {
                    if (i32 < i28) {
                        if (aArr[i32].f5318x.containsKey(str46) && (aVar = (androidx.constraintlayout.widget.a) aArr[i32].f5318x.get(str46)) != null) {
                            int[] iArr = this.f5541s;
                            iArr[i31] = aVar.c() + iArr[i31];
                        } else {
                            i32++;
                        }
                    }
                }
                i31++;
            } else {
                if (aArr[0].f5314t != -1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int length = 18 + strArr2.length;
                boolean[] zArr = new boolean[length];
                for (int i33 = 1; i33 < i28; i33++) {
                    A a16 = aArr[i33];
                    A a17 = aArr[i33 - 1];
                    boolean b2 = A.b(a16.f5309o, a17.f5309o);
                    boolean b6 = A.b(a16.f5310p, a17.f5310p);
                    zArr[0] = zArr[0] | A.b(a16.f5308n, a17.f5308n);
                    boolean z6 = b2 | b6 | z5;
                    zArr[1] = zArr[1] | z6;
                    zArr[2] = z6 | zArr[2];
                    zArr[3] = zArr[3] | A.b(a16.f5311q, a17.f5311q);
                    zArr[4] = A.b(a16.f5312r, a17.f5312r) | zArr[4];
                }
                int i34 = 0;
                for (int i35 = 1; i35 < length; i35++) {
                    if (zArr[i35]) {
                        i34++;
                    }
                }
                this.f5537o = new int[i34];
                int max = Math.max(2, i34);
                this.f5538p = new double[max];
                this.f5539q = new double[max];
                int i36 = 0;
                for (int i37 = 1; i37 < length; i37++) {
                    if (zArr[i37]) {
                        this.f5537o[i36] = i37;
                        i36++;
                    }
                }
                int[] iArr2 = {i28, this.f5537o.length};
                Class cls = Double.TYPE;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
                double[] dArr2 = new double[i28];
                int i38 = 0;
                while (i38 < i28) {
                    A a18 = aArr[i38];
                    double[] dArr3 = dArr[i38];
                    int[] iArr3 = this.f5537o;
                    A[] aArr2 = aArr;
                    int i39 = i38;
                    int i40 = 6;
                    float[] fArr = {a18.f5308n, a18.f5309o, a18.f5310p, a18.f5311q, a18.f5312r, a18.f5313s};
                    int i41 = 0;
                    int i42 = 0;
                    while (i41 < iArr3.length) {
                        if (iArr3[i41] < i40) {
                            dArr3[i42] = fArr[r11];
                            i42++;
                        }
                        i41++;
                        i40 = 6;
                    }
                    dArr2[i39] = aArr2[i39].f5307m;
                    i38 = i39 + 1;
                    aArr = aArr2;
                }
                A[] aArr3 = aArr;
                int i43 = 0;
                while (true) {
                    int[] iArr4 = this.f5537o;
                    if (i43 < iArr4.length) {
                        if (iArr4[i43] < 6) {
                            String q5 = Up.q(new StringBuilder(), A.f5303B[this.f5537o[i43]], " [");
                            for (int i44 = 0; i44 < i28; i44++) {
                                q5 = q5 + dArr[i44][i43];
                            }
                        }
                        i43++;
                    } else {
                        this.f5532j = new c2.a[this.f5540r.length + 1];
                        int i45 = 0;
                        while (true) {
                            String[] strArr3 = this.f5540r;
                            if (i45 < strArr3.length) {
                                String str47 = strArr3[i45];
                                int i46 = 0;
                                int i47 = 0;
                                double[] dArr4 = null;
                                double[][] dArr5 = null;
                                while (i46 < i28) {
                                    if (aArr3[i46].f5318x.containsKey(str47)) {
                                        if (dArr5 == null) {
                                            dArr4 = new double[i28];
                                            androidx.constraintlayout.widget.a aVar4 = (androidx.constraintlayout.widget.a) aArr3[i46].f5318x.get(str47);
                                            if (aVar4 == null) {
                                                c6 = 0;
                                            } else {
                                                c6 = aVar4.c();
                                            }
                                            dArr5 = (double[][]) Array.newInstance((Class<?>) cls, i28, c6);
                                        }
                                        A a19 = aArr3[i46];
                                        dArr4[i47] = a19.f5307m;
                                        double[] dArr6 = dArr5[i47];
                                        androidx.constraintlayout.widget.a aVar5 = (androidx.constraintlayout.widget.a) a19.f5318x.get(str47);
                                        if (aVar5 == null) {
                                            str7 = str47;
                                            i8 = i46;
                                        } else if (aVar5.c() == 1) {
                                            str7 = str47;
                                            i8 = i46;
                                            dArr6[0] = aVar5.a();
                                        } else {
                                            str7 = str47;
                                            i8 = i46;
                                            int c9 = aVar5.c();
                                            float[] fArr2 = new float[c9];
                                            aVar5.b(fArr2);
                                            int i48 = 0;
                                            int i49 = 0;
                                            while (i48 < c9) {
                                                dArr6[i49] = fArr2[i48];
                                                i48++;
                                                c9 = c9;
                                                i49++;
                                                fArr2 = fArr2;
                                            }
                                        }
                                        i47++;
                                    } else {
                                        str7 = str47;
                                        i8 = i46;
                                    }
                                    i46 = i8 + 1;
                                    str47 = str7;
                                }
                                i45++;
                                this.f5532j[i45] = c2.a.o(this.e, Arrays.copyOf(dArr4, i47), (double[][]) Arrays.copyOf(dArr5, i47));
                            } else {
                                this.f5532j[0] = c2.a.o(this.e, dArr2, dArr);
                                if (aArr3[0].f5314t != -1) {
                                    int[] iArr5 = new int[i28];
                                    double[] dArr7 = new double[i28];
                                    double[][] dArr8 = (double[][]) Array.newInstance((Class<?>) cls, i28, 2);
                                    for (int i50 = 0; i50 < i28; i50++) {
                                        iArr5[i50] = aArr3[i50].f5314t;
                                        dArr7[i50] = r6.f5307m;
                                        double[] dArr9 = dArr8[i50];
                                        dArr9[0] = r6.f5309o;
                                        dArr9[1] = r6.f5310p;
                                    }
                                    this.f5533k = new C2159b(iArr5, dArr7, dArr8);
                                }
                                this.f5548z = new HashMap();
                                if (arrayList4 != null) {
                                    Iterator it7 = hashSet.iterator();
                                    float f102 = Float.NaN;
                                    while (it7.hasNext()) {
                                        String str48 = (String) it7.next();
                                        y.f c10 = y.f.c(str48);
                                        if (c10 != null) {
                                            if (c10.e == 1 && Float.isNaN(f102)) {
                                                f102 = d();
                                            }
                                            c10.f25082b = str48;
                                            this.f5548z.put(str48, c10);
                                        }
                                    }
                                    int size8 = arrayList4.size();
                                    int i51 = 0;
                                    while (i51 < size8) {
                                        Object obj14 = arrayList4.get(i51);
                                        i51++;
                                        AbstractC0178b abstractC0178b6 = (AbstractC0178b) obj14;
                                        if (abstractC0178b6 instanceof C0182f) {
                                            ((C0182f) abstractC0178b6).g(this.f5548z);
                                        }
                                    }
                                    Iterator it8 = this.f5548z.values().iterator();
                                    while (it8.hasNext()) {
                                        ((y.f) it8.next()).f();
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" start: x: ");
        A a6 = this.f5529f;
        sb.append(a6.f5309o);
        sb.append(" y: ");
        sb.append(a6.f5310p);
        sb.append(" end: x: ");
        A a7 = this.g;
        sb.append(a7.f5309o);
        sb.append(" y: ");
        sb.append(a7.f5310p);
        return sb.toString();
    }
}
