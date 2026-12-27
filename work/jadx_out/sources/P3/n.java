package P3;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import java.util.ArrayList;
import w3.P;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f2564a = new ArrayList(4);

    /* renamed from: b, reason: collision with root package name */
    public String f2565b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f2566c = "sunset_liquid";

    /* renamed from: d, reason: collision with root package name */
    public String f2567d = null;
    public boolean e = false;

    /* renamed from: f, reason: collision with root package name */
    public int f2568f = 1;
    public boolean g = false;

    /* renamed from: h, reason: collision with root package name */
    public int f2569h = -10508056;

    /* renamed from: i, reason: collision with root package name */
    public int f2570i = 148;

    /* renamed from: j, reason: collision with root package name */
    public int f2571j = 88;

    /* renamed from: k, reason: collision with root package name */
    public int f2572k = 70;

    /* renamed from: l, reason: collision with root package name */
    public int f2573l = 45;

    /* renamed from: m, reason: collision with root package name */
    public int f2574m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f2575n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f2576o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f2577p = 100;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2578q = true;

    /* renamed from: r, reason: collision with root package name */
    public int f2579r = 100;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2580s = true;

    /* renamed from: t, reason: collision with root package name */
    public int f2581t = -1;

    /* renamed from: u, reason: collision with root package name */
    public int f2582u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f2583v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f2584w = 50;

    /* renamed from: x, reason: collision with root package name */
    public int f2585x = 62;

    /* renamed from: y, reason: collision with root package name */
    public int f2586y = 45;

    /* renamed from: z, reason: collision with root package name */
    public boolean f2587z = false;

    /* renamed from: A, reason: collision with root package name */
    public int f2560A = 5;

    /* renamed from: B, reason: collision with root package name */
    public int f2561B = 0;

    /* renamed from: C, reason: collision with root package name */
    public boolean f2562C = true;

    /* renamed from: D, reason: collision with root package name */
    public boolean f2563D = true;

    public static int b(int i6, int i7, int i8) {
        return Math.max(i7, Math.min(i8, i6));
    }

    public final void a(l lVar) {
        int i6;
        this.f2565b = lVar.f2536a;
        this.f2566c = lVar.e;
        this.f2567d = null;
        boolean z5 = true;
        this.e = true;
        this.f2568f = lVar.f2541h;
        int i7 = 0;
        this.g = false;
        this.f2582u = lVar.f2542i;
        this.f2572k = b(lVar.f2543j, 0, 100);
        this.f2583v = b(lVar.f2544k, 0, 100);
        this.f2584w = b(lVar.f2545l, 0, 100);
        this.f2585x = b(lVar.f2546m, 0, 100);
        this.f2586y = b(lVar.f2547n, 0, 360);
        this.f2573l = b(lVar.f2548o, 0, 100);
        this.f2569h = lVar.f2549p | (-16777216);
        if (this.f2582u != 0 && this.f2568f != 3) {
            z5 = false;
        }
        if (z5) {
            i6 = lVar.f2550q | (-16777216);
        } else {
            i6 = -1;
        }
        this.f2574m = i6;
        if (z5) {
            i7 = b(lVar.f2551r, 0, 100);
        }
        this.f2575n = i7;
        this.f2576o = lVar.f2552s;
        this.f2561B = lVar.f2553t;
        f(15);
    }

    public final n c() {
        n nVar = new n();
        nVar.f2565b = this.f2565b;
        nVar.f2566c = this.f2566c;
        nVar.f2567d = this.f2567d;
        nVar.e = this.e;
        nVar.f2568f = this.f2568f;
        nVar.g = this.g;
        nVar.f2569h = this.f2569h;
        nVar.f2570i = this.f2570i;
        nVar.f2571j = this.f2571j;
        nVar.f2572k = this.f2572k;
        nVar.f2573l = this.f2573l;
        nVar.f2574m = this.f2574m;
        nVar.f2575n = this.f2575n;
        nVar.f2576o = this.f2576o;
        nVar.f2577p = this.f2577p;
        nVar.f2578q = this.f2578q;
        nVar.f2579r = this.f2579r;
        nVar.f2580s = this.f2580s;
        nVar.f2581t = this.f2581t;
        nVar.f2582u = this.f2582u;
        nVar.f2583v = this.f2583v;
        nVar.f2584w = this.f2584w;
        nVar.f2585x = this.f2585x;
        nVar.f2586y = this.f2586y;
        nVar.f2587z = this.f2587z;
        nVar.f2560A = this.f2560A;
        nVar.f2561B = this.f2561B;
        nVar.f2562C = this.f2562C;
        nVar.f2563D = this.f2563D;
        return nVar;
    }

    public final void d() {
        if (TextUtils.isEmpty(this.f2565b)) {
            return;
        }
        l c6 = g.c(this.f2565b);
        if (c6 != null && this.f2567d == null && TextUtils.equals(this.f2566c, c6.e) && this.f2568f == c6.f2541h && this.f2582u == c6.f2542i && this.f2572k == c6.f2543j && this.f2583v == c6.f2544k && this.f2584w == c6.f2545l && this.f2585x == c6.f2546m && this.f2586y == c6.f2547n && this.f2573l == c6.f2548o && (this.f2574m & 16777215) == (16777215 & c6.f2550q) && this.f2575n == c6.f2551r && this.f2576o == c6.f2552s && this.f2561B == c6.f2553t) {
            return;
        }
        this.f2565b = "";
    }

    public final int e() {
        int i6;
        if ((this.f2582u != 0 && this.f2568f != 3) || (i6 = this.f2575n) <= 0) {
            return 0;
        }
        return P.d(this.f2574m, i6);
    }

    public final void f(int i6) {
        if (i6 != 0) {
            ArrayList arrayList = this.f2564a;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ThemeStudioActivity themeStudioActivity = (ThemeStudioActivity) ((m) arrayList.get(i7));
                themeStudioActivity.f20445n0.a(this, i6);
                themeStudioActivity.f20444m0.a(this);
                if (!themeStudioActivity.f20404C0) {
                    O3.b bVar = themeStudioActivity.f20455x0;
                    if (bVar != null) {
                        bVar.u(this.f2565b);
                    }
                    if ((i6 & 6) != 0) {
                        Q3.n nVar = themeStudioActivity.f20451t0;
                        if (nVar != null) {
                            nVar.b(this);
                        }
                        Q3.g gVar = themeStudioActivity.f20452u0;
                        if (gVar != null) {
                            gVar.b(this);
                        }
                        Q3.e eVar = themeStudioActivity.f20453v0;
                        if (eVar != null) {
                            eVar.c(this);
                        }
                    }
                    if ((i6 & 4) != 0) {
                        themeStudioActivity.P();
                        int i8 = this.f2583v;
                        int i9 = i8 / 5;
                        if (i9 != themeStudioActivity.f20413I0) {
                            themeStudioActivity.f20413I0 = i9;
                            themeStudioActivity.K(i8);
                        }
                    }
                    if ((i6 & 1) != 0) {
                        if (!TextUtils.equals(ThemeStudioActivity.F(this), themeStudioActivity.f20431Y)) {
                            themeStudioActivity.J(false, true);
                        } else {
                            int i10 = this.f2572k;
                            int i11 = i10 / 5;
                            if (i11 != themeStudioActivity.f20430X) {
                                themeStudioActivity.f20430X = i11;
                                Bitmap bitmap = themeStudioActivity.f20433a0;
                                if (bitmap != null && !bitmap.isRecycled()) {
                                    int i12 = themeStudioActivity.f20429W + 1;
                                    themeStudioActivity.f20429W = i12;
                                    try {
                                        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                                        if (copy != null) {
                                            themeStudioActivity.f20408G.execute(new com.luutinhit.launcherios.themestudio.g(themeStudioActivity, i12, copy, i10, 0));
                                        }
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void g(int i6) {
        boolean z5;
        int b2 = b(i6, 0, 360);
        if (this.f2586y == b2 && !this.f2587z) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.f2586y = b2;
        this.f2587z = false;
        if (z5) {
            d();
            f(4);
        }
    }
}
