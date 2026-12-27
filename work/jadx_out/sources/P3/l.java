package P3;

import android.text.TextUtils;
import com.google.android.gms.internal.ads.Up;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final String f2536a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2537b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2538c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2539d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2540f;
    public final String g;

    /* renamed from: h, reason: collision with root package name */
    public final int f2541h;

    /* renamed from: i, reason: collision with root package name */
    public final int f2542i;

    /* renamed from: j, reason: collision with root package name */
    public final int f2543j;

    /* renamed from: k, reason: collision with root package name */
    public final int f2544k;

    /* renamed from: l, reason: collision with root package name */
    public final int f2545l;

    /* renamed from: m, reason: collision with root package name */
    public final int f2546m;

    /* renamed from: n, reason: collision with root package name */
    public final int f2547n;

    /* renamed from: o, reason: collision with root package name */
    public final int f2548o;

    /* renamed from: p, reason: collision with root package name */
    public final int f2549p;

    /* renamed from: q, reason: collision with root package name */
    public final int f2550q;

    /* renamed from: r, reason: collision with root package name */
    public final int f2551r;

    /* renamed from: s, reason: collision with root package name */
    public final int f2552s;

    /* renamed from: t, reason: collision with root package name */
    public final int f2553t;

    /* renamed from: u, reason: collision with root package name */
    public final int f2554u;

    /* renamed from: v, reason: collision with root package name */
    public final int f2555v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f2556w;

    /* renamed from: x, reason: collision with root package name */
    public final int f2557x;

    /* renamed from: y, reason: collision with root package name */
    public final int f2558y;

    /* renamed from: z, reason: collision with root package name */
    public final long f2559z;

    public l(String str, int i6, String str2, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z5, int i17, int i18) {
        this(str, i6, null, str2, i7, null, i8, 0, i9, 0, 50, 62, i10, 45, i11, i12, i13, i14, 0, i15, i16, z5, i17, i18, 0L);
    }

    public final String a() {
        String str = this.g;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return Up.q(new StringBuilder("bg_theme_"), this.f2536a, ".webp");
    }

    public final boolean b() {
        if (this.f2540f == 0 && !TextUtils.isEmpty(this.g)) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        if (this.f2540f != 0) {
            return true;
        }
        return false;
    }

    public l(String str, int i6, String str2, String str3, int i7, String str4, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, boolean z5, int i23, int i24, long j6) {
        this.f2536a = str;
        this.f2537b = i6;
        this.f2538c = str2;
        this.f2539d = str3;
        this.e = str;
        this.f2540f = i7;
        this.g = str4;
        this.f2541h = i8;
        this.f2542i = i9;
        this.f2543j = i10;
        this.f2544k = i11;
        this.f2545l = i12;
        this.f2546m = i13;
        this.f2547n = i14;
        this.f2548o = i15;
        this.f2549p = i16;
        this.f2550q = i17 | (-16777216);
        this.f2551r = i18;
        this.f2552s = i19;
        this.f2553t = i20;
        this.f2554u = i21;
        this.f2555v = i22;
        this.f2556w = z5;
        this.f2557x = i23;
        this.f2558y = i24;
        this.f2559z = j6;
    }
}
