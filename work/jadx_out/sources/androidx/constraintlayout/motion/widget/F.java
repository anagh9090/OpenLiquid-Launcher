package androidx.constraintlayout.motion.widget;

import B1.C0031n;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final int f5388a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5389b;

    /* renamed from: c, reason: collision with root package name */
    public final p f5390c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5391d;

    /* renamed from: f, reason: collision with root package name */
    public final C0031n f5392f;
    public final Interpolator g;

    /* renamed from: i, reason: collision with root package name */
    public float f5394i;

    /* renamed from: j, reason: collision with root package name */
    public float f5395j;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f5398m;
    public final v.f e = new v.f();

    /* renamed from: h, reason: collision with root package name */
    public boolean f5393h = false;

    /* renamed from: l, reason: collision with root package name */
    public final Rect f5397l = new Rect();

    /* renamed from: k, reason: collision with root package name */
    public long f5396k = System.nanoTime();

    public F(C0031n c0031n, p pVar, int i6, int i7, int i8, Interpolator interpolator, int i9, int i10) {
        float f6;
        this.f5398m = false;
        this.f5392f = c0031n;
        this.f5390c = pVar;
        this.f5391d = i7;
        if (((ArrayList) c0031n.f432o) == null) {
            c0031n.f432o = new ArrayList();
        }
        ((ArrayList) c0031n.f432o).add(this);
        this.g = interpolator;
        this.f5388a = i9;
        this.f5389b = i10;
        if (i8 == 3) {
            this.f5398m = true;
        }
        if (i6 == 0) {
            f6 = Float.MAX_VALUE;
        } else {
            f6 = 1.0f / i6;
        }
        this.f5395j = f6;
        a();
    }

    public final void a() {
        float interpolation;
        float interpolation2;
        boolean z5 = this.f5393h;
        C0031n c0031n = this.f5392f;
        Interpolator interpolator = this.g;
        p pVar = this.f5390c;
        int i6 = this.f5389b;
        int i7 = this.f5388a;
        if (z5) {
            long nanoTime = System.nanoTime();
            long j6 = nanoTime - this.f5396k;
            this.f5396k = nanoTime;
            float f6 = this.f5394i - (((float) (j6 * 1.0E-6d)) * this.f5395j);
            this.f5394i = f6;
            if (f6 < 0.0f) {
                this.f5394i = 0.0f;
            }
            if (interpolator == null) {
                interpolation2 = this.f5394i;
            } else {
                interpolation2 = interpolator.getInterpolation(this.f5394i);
            }
            boolean e = pVar.e(interpolation2, nanoTime, pVar.f5526b, this.e);
            if (this.f5394i <= 0.0f) {
                if (i7 != -1) {
                    pVar.f5526b.setTag(i7, Long.valueOf(System.nanoTime()));
                }
                if (i6 != -1) {
                    pVar.f5526b.setTag(i6, null);
                }
                ((ArrayList) c0031n.f433p).add(this);
            }
            if (this.f5394i > 0.0f || e) {
                ((MotionLayout) c0031n.f429l).invalidate();
                return;
            }
            return;
        }
        long nanoTime2 = System.nanoTime();
        long j7 = nanoTime2 - this.f5396k;
        this.f5396k = nanoTime2;
        float f7 = (((float) (j7 * 1.0E-6d)) * this.f5395j) + this.f5394i;
        this.f5394i = f7;
        if (f7 >= 1.0f) {
            this.f5394i = 1.0f;
        }
        if (interpolator == null) {
            interpolation = this.f5394i;
        } else {
            interpolation = interpolator.getInterpolation(this.f5394i);
        }
        boolean e4 = pVar.e(interpolation, nanoTime2, pVar.f5526b, this.e);
        if (this.f5394i >= 1.0f) {
            if (i7 != -1) {
                pVar.f5526b.setTag(i7, Long.valueOf(System.nanoTime()));
            }
            if (i6 != -1) {
                pVar.f5526b.setTag(i6, null);
            }
            if (!this.f5398m) {
                ((ArrayList) c0031n.f433p).add(this);
            }
        }
        if (this.f5394i >= 1.0f && !e4) {
            return;
        }
        ((MotionLayout) c0031n.f429l).invalidate();
    }

    public final void b() {
        float f6;
        this.f5393h = true;
        int i6 = this.f5391d;
        if (i6 != -1) {
            if (i6 == 0) {
                f6 = Float.MAX_VALUE;
            } else {
                f6 = 1.0f / i6;
            }
            this.f5395j = f6;
        }
        ((MotionLayout) this.f5392f.f429l).invalidate();
        this.f5396k = System.nanoTime();
    }
}
