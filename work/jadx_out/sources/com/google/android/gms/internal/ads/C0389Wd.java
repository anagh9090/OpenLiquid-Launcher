package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.C0246o;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.Wd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0389Wd {

    /* renamed from: r, reason: collision with root package name */
    public static final boolean f10788r;

    /* renamed from: a, reason: collision with root package name */
    public final Context f10789a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10790b;

    /* renamed from: c, reason: collision with root package name */
    public final E1.a f10791c;

    /* renamed from: d, reason: collision with root package name */
    public final C1425x7 f10792d;
    public final C1513z7 e;

    /* renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.p f10793f;
    public final long[] g;

    /* renamed from: h, reason: collision with root package name */
    public final String[] f10794h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10795i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10796j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10797k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f10798l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10799m;

    /* renamed from: n, reason: collision with root package name */
    public AbstractC0329Md f10800n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f10801o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f10802p;

    /* renamed from: q, reason: collision with root package name */
    public long f10803q;

    static {
        boolean z5;
        if (C0035p.f435f.e.nextInt(100) < ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.Hb)).intValue()) {
            z5 = true;
        } else {
            z5 = false;
        }
        f10788r = z5;
    }

    public C0389Wd(Context context, E1.a aVar, String str, C1513z7 c1513z7, C1425x7 c1425x7) {
        g2.e eVar = new g2.e(18);
        eVar.K("min_1", Double.MIN_VALUE, 1.0d);
        eVar.K("1_5", 1.0d, 5.0d);
        eVar.K("5_10", 5.0d, 10.0d);
        eVar.K("10_20", 10.0d, 20.0d);
        eVar.K("20_30", 20.0d, 30.0d);
        eVar.K("30_max", 30.0d, Double.MAX_VALUE);
        this.f10793f = new com.google.android.gms.ads.internal.util.p(eVar);
        this.f10795i = false;
        this.f10796j = false;
        this.f10797k = false;
        this.f10798l = false;
        this.f10803q = -1L;
        this.f10789a = context;
        this.f10791c = aVar;
        this.f10790b = str;
        this.e = c1513z7;
        this.f10792d = c1425x7;
        String str2 = (String) B1.r.f441d.f444c.a(AbstractC1293u7.f14675u);
        if (str2 == null) {
            this.f10794h = new String[0];
            this.g = new long[0];
            return;
        }
        String[] split = TextUtils.split(str2, ",");
        int length = split.length;
        this.f10794h = new String[length];
        this.g = new long[length];
        for (int i6 = 0; i6 < split.length; i6++) {
            try {
                this.g[i6] = Long.parseLong(split[i6]);
            } catch (NumberFormatException unused) {
                E1.k.j(5);
                this.g[i6] = -1;
            }
        }
    }

    public final void a() {
        Bundle V5;
        if (f10788r && !this.f10801o) {
            Bundle bundle = new Bundle();
            bundle.putString("type", "native-player-metrics");
            bundle.putString("request", this.f10790b);
            bundle.putString("player", this.f10800n.r());
            com.google.android.gms.ads.internal.util.p pVar = this.f10793f;
            pVar.getClass();
            String[] strArr = (String[]) pVar.f7057c;
            ArrayList arrayList = new ArrayList(strArr.length);
            int i6 = 0;
            while (i6 < strArr.length) {
                String str = strArr[i6];
                double d6 = ((double[]) pVar.e)[i6];
                double d7 = ((double[]) pVar.f7058d)[i6];
                int i7 = ((int[]) pVar.f7059f)[i6];
                arrayList.add(new C0246o(str, d6, d7, i7 / pVar.f7056b, i7));
                i6++;
                bundle = bundle;
            }
            Bundle bundle2 = bundle;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                C0246o c0246o = (C0246o) obj;
                bundle2.putString("fps_c_".concat(String.valueOf(c0246o.f7051a)), Integer.toString(c0246o.e));
                bundle2.putString("fps_p_".concat(String.valueOf(c0246o.f7051a)), Double.toString(c0246o.f7054d));
            }
            int i9 = 0;
            while (true) {
                long[] jArr = this.g;
                if (i9 >= jArr.length) {
                    break;
                }
                String str2 = this.f10794h[i9];
                if (str2 != null) {
                    bundle2.putString("fh_".concat(Long.valueOf(jArr[i9]).toString()), str2);
                }
                i9++;
            }
            final com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            String str3 = this.f10791c.f1050k;
            j6.getClass();
            bundle2.putString("device", com.google.android.gms.ads.internal.util.J.G());
            C1161r7 c1161r7 = AbstractC1293u7.f14557a;
            B1.r rVar = B1.r.f441d;
            bundle2.putString("eids", TextUtils.join(",", rVar.f442a.o()));
            boolean isEmpty = bundle2.isEmpty();
            final Context context = this.f10789a;
            if (isEmpty) {
                E1.k.d("Empty or null bundle.");
            } else {
                final String str4 = (String) rVar.f444c.a(AbstractC1293u7.D9);
                boolean andSet = j6.f7001d.getAndSet(true);
                AtomicReference atomicReference = j6.f7000c;
                if (!andSet) {
                    SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.ads.internal.util.I
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str5) {
                            J.this.f7000c.set(e5.b.V(context, str4));
                        }
                    };
                    if (TextUtils.isEmpty(str4)) {
                        V5 = Bundle.EMPTY;
                    } else {
                        PreferenceManager.getDefaultSharedPreferences(context).registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                        V5 = e5.b.V(context, str4);
                    }
                    atomicReference.set(V5);
                }
                bundle2.putAll((Bundle) atomicReference.get());
            }
            E1.f fVar = C0035p.f435f.f436a;
            E1.f.m(context, str3, bundle2, new g2.g(17, context, str3));
            this.f10801o = true;
        }
    }

    public final void b(AbstractC0329Md abstractC0329Md) {
        long j6;
        if (this.f10797k && !this.f10798l) {
            if (com.google.android.gms.ads.internal.util.E.l() && !this.f10798l) {
                com.google.android.gms.ads.internal.util.E.k("VideoMetricsMixin first frame");
            }
            L.s(this.e, this.f10792d, "vff2");
            this.f10798l = true;
        }
        A1.r.f67A.f75j.getClass();
        long nanoTime = System.nanoTime();
        if (this.f10799m && this.f10802p && this.f10803q != -1) {
            double nanos = TimeUnit.SECONDS.toNanos(1L) / (nanoTime - this.f10803q);
            com.google.android.gms.ads.internal.util.p pVar = this.f10793f;
            pVar.f7056b++;
            int i6 = 0;
            while (true) {
                double[] dArr = (double[]) pVar.e;
                if (i6 >= dArr.length) {
                    break;
                }
                double d6 = dArr[i6];
                if (d6 <= nanos && nanos < ((double[]) pVar.f7058d)[i6]) {
                    int[] iArr = (int[]) pVar.f7059f;
                    iArr[i6] = iArr[i6] + 1;
                }
                if (nanos < d6) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        this.f10802p = this.f10799m;
        this.f10803q = nanoTime;
        long longValue = ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14680v)).longValue();
        long i7 = abstractC0329Md.i();
        int i8 = 0;
        while (true) {
            String[] strArr = this.f10794h;
            if (i8 < strArr.length) {
                if (strArr[i8] == null && longValue > Math.abs(i7 - this.g[i8])) {
                    int i9 = 8;
                    Bitmap bitmap = abstractC0329Md.getBitmap(8, 8);
                    long j7 = 63;
                    long j8 = 0;
                    int i10 = 0;
                    while (i10 < i9) {
                        int i11 = 0;
                        while (i11 < i9) {
                            int pixel = bitmap.getPixel(i11, i10);
                            if (Color.green(pixel) + Color.red(pixel) + Color.blue(pixel) > 128) {
                                j6 = 1;
                            } else {
                                j6 = 0;
                            }
                            j8 |= j6 << ((int) j7);
                            j7--;
                            i11++;
                            i9 = 8;
                        }
                        i10++;
                        i9 = 8;
                    }
                    strArr[i8] = String.format("%016X", Long.valueOf(j8));
                    return;
                }
                i8++;
            } else {
                return;
            }
        }
    }
}
