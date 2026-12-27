package m3;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import com.google.android.gms.internal.ads.Up;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: E, reason: collision with root package name */
    public static final ExecutorService f22937E = Executors.newSingleThreadExecutor(new com.luutinhit.launcher6.appslibrary.b(7));

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f22942a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f22943b;

    /* renamed from: d, reason: collision with root package name */
    public final int f22945d;
    public int e;

    /* renamed from: j, reason: collision with root package name */
    public BitmapShader f22949j;

    /* renamed from: k, reason: collision with root package name */
    public Bitmap f22950k;

    /* renamed from: l, reason: collision with root package name */
    public Bitmap f22951l;

    /* renamed from: o, reason: collision with root package name */
    public Bitmap f22954o;

    /* renamed from: p, reason: collision with root package name */
    public Canvas f22955p;

    /* renamed from: q, reason: collision with root package name */
    public Bitmap f22956q;

    /* renamed from: r, reason: collision with root package name */
    public Bitmap f22957r;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f22944c = new Handler(Looper.getMainLooper());

    /* renamed from: f, reason: collision with root package name */
    public final int[] f22946f = new int[2];
    public final int[] g = new int[2];

    /* renamed from: h, reason: collision with root package name */
    public final Paint f22947h = new Paint(2);

    /* renamed from: i, reason: collision with root package name */
    public final Matrix f22948i = new Matrix();

    /* renamed from: m, reason: collision with root package name */
    public int f22952m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f22953n = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f22958s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f22959t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f22960u = 0;

    /* renamed from: v, reason: collision with root package name */
    public boolean f22961v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f22962w = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f22963x = false;

    /* renamed from: y, reason: collision with root package name */
    public boolean f22964y = false;

    /* renamed from: z, reason: collision with root package name */
    public boolean f22965z = false;

    /* renamed from: A, reason: collision with root package name */
    public boolean f22938A = false;

    /* renamed from: B, reason: collision with root package name */
    public boolean f22939B = false;

    /* renamed from: C, reason: collision with root package name */
    public long f22940C = 0;

    /* renamed from: D, reason: collision with root package name */
    public final B3.l f22941D = new B3.l(24, this);

    public t(LiquidGlassView liquidGlassView, View view, float f6) {
        float f7;
        WeakReference weakReference = new WeakReference(liquidGlassView);
        this.f22942a = weakReference;
        this.f22943b = new WeakReference(view);
        this.f22945d = Up.d(4, liquidGlassView.getResources().getDisplayMetrics().density, 16.0f);
        LiquidGlassView liquidGlassView2 = (LiquidGlassView) weakReference.get();
        if (liquidGlassView2 != null && liquidGlassView2.getResources() != null) {
            f7 = liquidGlassView2.getResources().getDisplayMetrics().density;
        } else {
            f7 = 2.0f;
        }
        e(f6 * f7);
    }

    public final void a(C1957e c1957e) {
        this.f22961v = false;
        this.f22964y = false;
        this.f22963x = false;
        this.f22965z = false;
        LiquidGlassView liquidGlassView = (LiquidGlassView) this.f22942a.get();
        if (liquidGlassView != null) {
            liquidGlassView.removeCallbacks(this.f22941D);
            if (!this.f22938A) {
                if (c1957e != null) {
                    if (liquidGlassView.getBackdropManager() != c1957e) {
                        liquidGlassView.setBackdropManager(c1957e);
                        return;
                    }
                    return;
                }
                liquidGlassView.R(null, 0, 0, false, 0, 0);
            }
        }
    }

    public final void b() {
        Bitmap bitmap = this.f22954o;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f22954o.recycle();
            this.f22954o = null;
        }
        this.f22955p = null;
        Bitmap bitmap2 = this.f22956q;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f22956q.recycle();
            this.f22956q = null;
        }
        Bitmap bitmap3 = this.f22957r;
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            this.f22957r.recycle();
            this.f22957r = null;
        }
        this.f22958s = 0;
        this.f22959t = 0;
    }

    public final synchronized void c() {
        try {
            this.f22938A = true;
            this.f22961v = false;
            this.f22964y = false;
            this.f22965z = false;
            this.f22962w = false;
            LiquidGlassView liquidGlassView = (LiquidGlassView) this.f22942a.get();
            if (liquidGlassView != null) {
                liquidGlassView.removeCallbacks(this.f22941D);
                if (liquidGlassView.getBackdropManager() == null) {
                    Bitmap backdropBitmap = liquidGlassView.getBackdropBitmap();
                    if (backdropBitmap != this.f22956q) {
                        if (backdropBitmap == this.f22957r) {
                        }
                    }
                    liquidGlassView.R(null, 0, 0, false, 0, 0);
                }
            }
            this.f22944c.removeCallbacksAndMessages(null);
            this.f22950k = null;
            this.f22949j = null;
            this.f22947h.setShader(null);
            b();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d(boolean z5) {
        if (!this.f22938A) {
            this.f22961v = true;
            if (this.f22962w) {
                this.f22964y = true;
                if (z5) {
                    this.f22963x = true;
                    return;
                }
                return;
            }
            LiquidGlassView liquidGlassView = (LiquidGlassView) this.f22942a.get();
            if (liquidGlassView != null && liquidGlassView.isAttachedToWindow()) {
                B3.l lVar = this.f22941D;
                if (z5) {
                    if (this.f22965z) {
                        liquidGlassView.removeCallbacks(lVar);
                    }
                    this.f22965z = true;
                    liquidGlassView.postOnAnimation(lVar);
                    return;
                }
                if (!this.f22965z) {
                    long uptimeMillis = 24 - (SystemClock.uptimeMillis() - this.f22940C);
                    this.f22965z = true;
                    if (uptimeMillis <= 0) {
                        liquidGlassView.postOnAnimation(lVar);
                    } else {
                        liquidGlassView.postOnAnimationDelayed(lVar, uptimeMillis);
                    }
                }
            }
        }
    }

    public final void e(float f6) {
        if (f6 <= 0.5f) {
            this.e = 0;
        } else {
            this.e = Math.max(1, Math.min(12, Math.round(f6 / 4.0f)));
        }
    }
}
