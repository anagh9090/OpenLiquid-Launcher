package m3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import com.google.android.renderscript.Range2d;
import com.luutinhit.launcher6.A0;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.lang.ref.WeakReference;

/* renamed from: m3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1963k {

    /* renamed from: G, reason: collision with root package name */
    public WeakReference f22870G;

    /* renamed from: H, reason: collision with root package name */
    public A0 f22871H;

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f22875a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f22876b;

    /* renamed from: c, reason: collision with root package name */
    public final View[] f22877c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f22878d;

    /* renamed from: i, reason: collision with root package name */
    public Bitmap f22881i;

    /* renamed from: j, reason: collision with root package name */
    public Bitmap f22882j;

    /* renamed from: k, reason: collision with root package name */
    public Canvas f22883k;

    /* renamed from: l, reason: collision with root package name */
    public Bitmap f22884l;

    /* renamed from: m, reason: collision with root package name */
    public Canvas f22885m;

    /* renamed from: n, reason: collision with root package name */
    public Bitmap f22886n;

    /* renamed from: o, reason: collision with root package name */
    public Canvas f22887o;

    /* renamed from: p, reason: collision with root package name */
    public Bitmap f22888p;

    /* renamed from: q, reason: collision with root package name */
    public Canvas f22889q;

    /* renamed from: v, reason: collision with root package name */
    public Range2d f22894v;
    public final int[] e = new int[2];

    /* renamed from: f, reason: collision with root package name */
    public final int[] f22879f = new int[2];
    public final Rect g = new Rect();

    /* renamed from: h, reason: collision with root package name */
    public final Rect f22880h = new Rect();

    /* renamed from: r, reason: collision with root package name */
    public int f22890r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f22891s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f22892t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f22893u = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f22895w = -1;

    /* renamed from: x, reason: collision with root package name */
    public int f22896x = -1;

    /* renamed from: y, reason: collision with root package name */
    public int f22897y = 0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f22898z = false;

    /* renamed from: A, reason: collision with root package name */
    public boolean f22864A = false;

    /* renamed from: B, reason: collision with root package name */
    public boolean f22865B = false;

    /* renamed from: C, reason: collision with root package name */
    public boolean f22866C = false;

    /* renamed from: D, reason: collision with root package name */
    public boolean f22867D = false;

    /* renamed from: E, reason: collision with root package name */
    public int f22868E = 6;

    /* renamed from: F, reason: collision with root package name */
    public int f22869F = 4;

    /* renamed from: I, reason: collision with root package name */
    public long f22872I = 0;

    /* renamed from: J, reason: collision with root package name */
    public long f22873J = 0;

    /* renamed from: K, reason: collision with root package name */
    public final B3.l f22874K = new B3.l(22, this);

    public C1963k(LiquidGlassView liquidGlassView, DragLayer dragLayer, Bitmap bitmap, View[] viewArr) {
        int i6;
        int i7;
        this.f22875a = new WeakReference(liquidGlassView);
        this.f22876b = new WeakReference(dragLayer);
        this.f22881i = bitmap;
        this.f22877c = viewArr;
        this.f22878d = new int[viewArr.length];
        if (dragLayer != null && dragLayer.getWidth() > 0) {
            i6 = dragLayer.getWidth();
        } else {
            i6 = 0;
        }
        if (dragLayer != null && dragLayer.getHeight() > 0) {
            i7 = dragLayer.getHeight();
        } else {
            i7 = 0;
        }
        if (bitmap != null && !bitmap.isRecycled() && liquidGlassView.getBackdropBitmap() == null) {
            liquidGlassView.R(bitmap, 0, 0, false, i6, i7);
        }
    }

    public final synchronized void a() {
        View view;
        try {
            this.f22866C = true;
            this.f22864A = false;
            this.f22865B = false;
            this.f22898z = false;
            this.f22871H = null;
            LiquidGlassView liquidGlassView = (LiquidGlassView) this.f22875a.get();
            if (liquidGlassView != null) {
                liquidGlassView.removeCallbacks(this.f22874K);
            }
            WeakReference weakReference = this.f22870G;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            if (view != null && view != liquidGlassView) {
                view.removeCallbacks(this.f22874K);
            }
            this.f22870G = null;
            b();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        Bitmap bitmap = this.f22886n;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f22886n.recycle();
            this.f22886n = null;
        }
        this.f22887o = null;
        Bitmap bitmap2 = this.f22888p;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f22888p.recycle();
            this.f22888p = null;
        }
        this.f22889q = null;
        Bitmap bitmap3 = this.f22882j;
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            this.f22882j.recycle();
            this.f22882j = null;
        }
        this.f22883k = null;
        Bitmap bitmap4 = this.f22884l;
        if (bitmap4 != null && !bitmap4.isRecycled()) {
            this.f22884l.recycle();
            this.f22884l = null;
        }
        this.f22885m = null;
        this.f22894v = null;
        this.f22895w = -1;
        this.f22896x = -1;
        this.f22890r = 0;
        this.f22891s = 0;
    }

    public final void c() {
        d(0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View] */
    public final void d(long j6) {
        View view;
        if (!this.f22866C) {
            long j7 = 0;
            long max = Math.max(0L, j6);
            if (this.f22898z) {
                this.f22864A = true;
                long j8 = this.f22873J;
                if (j8 != 0 && max != 0) {
                    j7 = Math.min(j8, max);
                }
                this.f22873J = j7;
                return;
            }
            LiquidGlassView liquidGlassView = (LiquidGlassView) this.f22875a.get();
            ?? r42 = (View) this.f22876b.get();
            if (liquidGlassView != null) {
                if (!liquidGlassView.isAttachedToWindow()) {
                    liquidGlassView = r42;
                }
                if (liquidGlassView != null && liquidGlassView.isAttachedToWindow()) {
                    WeakReference weakReference = this.f22870G;
                    if (weakReference != null) {
                        view = (View) weakReference.get();
                    } else {
                        view = null;
                    }
                    B3.l lVar = this.f22874K;
                    if (view != null && view != liquidGlassView) {
                        view.removeCallbacks(lVar);
                    }
                    this.f22870G = new WeakReference(liquidGlassView);
                    if (max == 0) {
                        if (this.f22865B) {
                            liquidGlassView.removeCallbacks(lVar);
                        }
                        this.f22865B = true;
                        liquidGlassView.postOnAnimation(lVar);
                        return;
                    }
                    if (!this.f22865B) {
                        long uptimeMillis = max - (SystemClock.uptimeMillis() - this.f22872I);
                        this.f22865B = true;
                        if (uptimeMillis <= 0) {
                            liquidGlassView.postOnAnimation(lVar);
                        } else {
                            liquidGlassView.postOnAnimationDelayed(lVar, uptimeMillis);
                        }
                    }
                }
            }
        }
    }
}
