package m3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.os.Build;
import android.util.SparseArray;
import com.luutinhit.launcher6.BubbleTextView;
import w3.AbstractC2180b;
import w3.P;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final int f22966a;

    /* renamed from: b, reason: collision with root package name */
    public final m[] f22967b;
    public final int[] g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f22971h;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f22972i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f22973j;

    /* renamed from: k, reason: collision with root package name */
    public final float[] f22974k;

    /* renamed from: l, reason: collision with root package name */
    public final float[] f22975l;

    /* renamed from: m, reason: collision with root package name */
    public final float[] f22976m;

    /* renamed from: n, reason: collision with root package name */
    public final int[] f22977n;

    /* renamed from: o, reason: collision with root package name */
    public final int[] f22978o;

    /* renamed from: p, reason: collision with root package name */
    public final int[] f22979p;

    /* renamed from: q, reason: collision with root package name */
    public final Bitmap[] f22980q;

    /* renamed from: c, reason: collision with root package name */
    public final Path f22968c = new Path();

    /* renamed from: d, reason: collision with root package name */
    public int f22969d = -1;
    public int e = -1;

    /* renamed from: f, reason: collision with root package name */
    public float f22970f = -1.0f;

    /* renamed from: r, reason: collision with root package name */
    public final int[] f22981r = new int[2];

    public u(Context context, int i6) {
        context.getApplicationContext();
        int max = Math.max(1, i6);
        this.f22966a = max;
        this.f22967b = new m[max];
        this.g = new int[max];
        this.f22971h = new int[max];
        this.f22972i = new float[max];
        this.f22973j = new float[max];
        this.f22974k = new float[max];
        this.f22975l = new float[max];
        this.f22976m = new float[max];
        this.f22977n = new int[max];
        this.f22978o = new int[max];
        this.f22979p = new int[max];
        this.f22980q = new Bitmap[max];
        d();
    }

    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v3 */
    public final boolean a(Canvas canvas, int i6, float f6, float f7, int i7, int i8, float f8, float f9, float f10, float f11, C1957e c1957e) {
        Bitmap bitmap;
        m mVar;
        ?? r24;
        float f12;
        boolean z5;
        boolean z6;
        int i9;
        int i10 = i6;
        SparseArray sparseArray = BubbleTextView.f16569x1;
        boolean z7 = false;
        if (AbstractC2180b.q() && i7 > 0 && i8 > 0 && (bitmap = c1957e.f22836a) != null && !bitmap.isRecycled()) {
            if (i10 < 0 || i10 >= this.f22966a) {
                i10 = 0;
            }
            if (i10 >= 0 && i10 < this.f22966a) {
                m[] mVarArr = this.f22967b;
                mVar = mVarArr[i10];
                if (mVar == null) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        i9 = 1;
                    } else {
                        i9 = 2;
                    }
                    mVar = n.e(i9);
                    if (mVar instanceof y) {
                        ((y) mVar).A(c1957e.c());
                    }
                    mVar.a();
                    mVar.f();
                    mVar.g(p.f22916k);
                    mVarArr[i10] = mVar;
                }
            } else {
                mVar = null;
            }
            m mVar2 = mVar;
            if (mVar2 != null) {
                float min = Math.min(i7, i8);
                float f13 = com.luutinhit.launcher6.ioslauncher.j.f18400c * 0.5f * min;
                if (i7 == this.f22969d && i8 == this.e && f13 == this.f22970f) {
                    f12 = f13;
                    r24 = 1;
                } else {
                    this.f22969d = i7;
                    this.e = i8;
                    this.f22970f = f13;
                    r24 = 1;
                    f12 = f13;
                    w.b(this.f22968c, 0.0f, 0.0f, i7, i8, f12, f13);
                }
                if (this.g[i10] == i7 && this.f22971h[i10] == i8) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (Math.abs(this.f22972i[i10] - f12) > 0.25f) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z5 || z6) {
                    this.g[i10] = i7;
                    this.f22971h[i10] = i8;
                    this.f22972i[i10] = f12;
                    if (z5) {
                        mVar2.h(i7, i8);
                    }
                    mVar2.k(Math.max(1.2f, min * 0.038f));
                    mVar2.b(f12, 0.28f, P.b(0.28f), 1.0f, 0.45f, P.f24693c);
                }
                c1957e.b(this.f22981r);
                int[] iArr = this.f22981r;
                float f14 = f8 - iArr[0];
                float f15 = f9 - iArr[r24];
                int i11 = c1957e.f22841h;
                int i12 = c1957e.f22842i;
                int i13 = c1957e.f22843j;
                float[] fArr = this.f22973j;
                if (f14 != fArr[i10] || f15 != this.f22974k[i10] || f10 != this.f22975l[i10] || f11 != this.f22976m[i10] || i11 != this.f22977n[i10] || i12 != this.f22978o[i10] || bitmap != this.f22980q[i10] || i13 != this.f22979p[i10]) {
                    fArr[i10] = f14;
                    this.f22974k[i10] = f15;
                    this.f22975l[i10] = f10;
                    this.f22976m[i10] = f11;
                    this.f22977n[i10] = i11;
                    this.f22978o[i10] = i12;
                    this.f22980q[i10] = bitmap;
                    this.f22979p[i10] = i13;
                    mVar2.j(bitmap, i13, f8, f9, iArr[0], iArr[r24], i11, i12, f10, f11);
                }
                if (f6 != 0.0f || f7 != 0.0f) {
                    z7 = true;
                }
                if (z7) {
                    canvas.save();
                    canvas.translate(f6, f7);
                }
                mVar2.n(canvas, this.f22968c);
                if (z7) {
                    canvas.restore();
                }
                return r24;
            }
        }
        return false;
    }

    public final void b() {
        for (int i6 = 0; i6 < this.f22966a; i6++) {
            this.f22973j[i6] = Float.NaN;
            this.f22974k[i6] = Float.NaN;
            this.f22975l[i6] = Float.NaN;
            this.f22976m[i6] = Float.NaN;
            this.f22980q[i6] = null;
        }
    }

    public final void c() {
        for (int i6 = 0; i6 < this.f22966a; i6++) {
            m[] mVarArr = this.f22967b;
            m mVar = mVarArr[i6];
            if (mVar != null) {
                mVar.c();
                mVarArr[i6] = null;
            }
        }
        d();
        this.f22969d = -1;
        this.e = -1;
        this.f22970f = -1.0f;
    }

    public final void d() {
        for (int i6 = 0; i6 < this.f22966a; i6++) {
            this.g[i6] = -1;
            this.f22971h[i6] = -1;
            this.f22972i[i6] = -1.0f;
            this.f22973j[i6] = Float.NaN;
            this.f22974k[i6] = Float.NaN;
            this.f22975l[i6] = Float.NaN;
            this.f22976m[i6] = Float.NaN;
            this.f22977n[i6] = 0;
            this.f22978o[i6] = 0;
            this.f22979p[i6] = 0;
            this.f22980q[i6] = null;
        }
    }
}
