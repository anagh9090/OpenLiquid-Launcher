package R;

import O.S;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;
import m.C1909d0;

/* loaded from: classes.dex */
public final class e implements View.OnTouchListener {

    /* renamed from: B, reason: collision with root package name */
    public static final int f2835B = ViewConfiguration.getTapTimeout();

    /* renamed from: A, reason: collision with root package name */
    public final C1909d0 f2836A;

    /* renamed from: k, reason: collision with root package name */
    public final a f2837k;

    /* renamed from: l, reason: collision with root package name */
    public final AccelerateInterpolator f2838l;

    /* renamed from: m, reason: collision with root package name */
    public final ListView f2839m;

    /* renamed from: n, reason: collision with root package name */
    public A3.h f2840n;

    /* renamed from: o, reason: collision with root package name */
    public final float[] f2841o;

    /* renamed from: p, reason: collision with root package name */
    public final float[] f2842p;

    /* renamed from: q, reason: collision with root package name */
    public final int f2843q;

    /* renamed from: r, reason: collision with root package name */
    public final int f2844r;

    /* renamed from: s, reason: collision with root package name */
    public final float[] f2845s;

    /* renamed from: t, reason: collision with root package name */
    public final float[] f2846t;

    /* renamed from: u, reason: collision with root package name */
    public final float[] f2847u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f2848v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f2849w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f2850x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f2851y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f2852z;

    /* JADX WARN: Type inference failed for: r1v0, types: [R.a, java.lang.Object] */
    public e(C1909d0 c1909d0) {
        ?? obj = new Object();
        obj.e = Long.MIN_VALUE;
        obj.g = -1L;
        obj.f2832f = 0L;
        this.f2837k = obj;
        this.f2838l = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f2841o = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f2842p = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f2845s = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f2846t = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f2847u = fArr5;
        this.f2839m = c1909d0;
        float f6 = Resources.getSystem().getDisplayMetrics().density;
        float f7 = ((int) ((1575.0f * f6) + 0.5f)) / 1000.0f;
        fArr5[0] = f7;
        fArr5[1] = f7;
        float f8 = ((int) ((f6 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f8;
        fArr4[1] = f8;
        this.f2843q = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f2844r = f2835B;
        obj.f2828a = 500;
        obj.f2829b = 500;
        this.f2836A = c1909d0;
    }

    public static float b(float f6, float f7, float f8) {
        if (f6 > f8) {
            return f8;
        }
        if (f6 < f7) {
            return f7;
        }
        return f6;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(float f6, float f7, float f8, int i6) {
        float f9;
        float interpolation;
        float b2 = b(this.f2841o[i6] * f7, 0.0f, this.f2842p[i6]);
        float e = e(f7 - f6, b2) - e(f6, b2);
        AccelerateInterpolator accelerateInterpolator = this.f2838l;
        if (e < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-e);
        } else if (e > 0.0f) {
            interpolation = accelerateInterpolator.getInterpolation(e);
        } else {
            f9 = 0.0f;
            if (f9 != 0.0f) {
                return 0.0f;
            }
            float f10 = this.f2845s[i6];
            float f11 = this.f2846t[i6];
            float f12 = this.f2847u[i6];
            float f13 = f10 * f8;
            if (f9 > 0.0f) {
                return b(f9 * f13, f11, f12);
            }
            return -b((-f9) * f13, f11, f12);
        }
        f9 = b(interpolation, -1.0f, 1.0f);
        if (f9 != 0.0f) {
        }
    }

    public final float e(float f6, float f7) {
        if (f7 != 0.0f) {
            int i6 = this.f2843q;
            if (i6 != 0 && i6 != 1) {
                if (i6 == 2 && f6 < 0.0f) {
                    return f6 / (-f7);
                }
            } else if (f6 < f7) {
                if (f6 >= 0.0f) {
                    return 1.0f - (f6 / f7);
                }
                if (this.f2851y && i6 == 1) {
                    return 1.0f;
                }
            }
        }
        return 0.0f;
    }

    public final void f() {
        int i6 = 0;
        if (this.f2849w) {
            this.f2851y = false;
            return;
        }
        a aVar = this.f2837k;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i7 = (int) (currentAnimationTimeMillis - aVar.e);
        int i8 = aVar.f2829b;
        if (i7 > i8) {
            i6 = i8;
        } else if (i7 >= 0) {
            i6 = i7;
        }
        aVar.f2834i = i6;
        aVar.f2833h = aVar.a(currentAnimationTimeMillis);
        aVar.g = currentAnimationTimeMillis;
    }

    public final boolean h() {
        C1909d0 c1909d0;
        int count;
        a aVar = this.f2837k;
        float f6 = aVar.f2831d;
        int abs = (int) (f6 / Math.abs(f6));
        Math.abs(aVar.f2830c);
        if (abs != 0 && (count = (c1909d0 = this.f2836A).getCount()) != 0) {
            int childCount = c1909d0.getChildCount();
            int firstVisiblePosition = c1909d0.getFirstVisiblePosition();
            int i6 = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && c1909d0.getChildAt(0).getTop() >= 0)) : !(i6 >= count && c1909d0.getChildAt(childCount - 1).getBottom() <= c1909d0.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i6;
        if (this.f2852z) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                f();
                return false;
            }
            this.f2850x = true;
            this.f2848v = false;
            float x2 = motionEvent.getX();
            float width = view.getWidth();
            ListView listView = this.f2839m;
            float a6 = a(x2, width, listView.getWidth(), 0);
            float a7 = a(motionEvent.getY(), view.getHeight(), listView.getHeight(), 1);
            a aVar = this.f2837k;
            aVar.f2830c = a6;
            aVar.f2831d = a7;
            if (!this.f2851y && h()) {
                if (this.f2840n == null) {
                    this.f2840n = new A3.h(12, this);
                }
                this.f2851y = true;
                this.f2849w = true;
                if (!this.f2848v && (i6 = this.f2844r) > 0) {
                    A3.h hVar = this.f2840n;
                    long j6 = i6;
                    WeakHashMap weakHashMap = S.f2213a;
                    listView.postOnAnimationDelayed(hVar, j6);
                } else {
                    this.f2840n.run();
                }
                this.f2848v = true;
            }
        }
        return false;
    }
}
