package K1;

import android.util.Pair;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1007nl;

/* loaded from: classes.dex */
public final class t extends M1.a {

    /* renamed from: a, reason: collision with root package name */
    public final s f1979a;

    /* renamed from: b, reason: collision with root package name */
    public final C1007nl f1980b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1981c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1982d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final Boolean f1983f;

    public t(s sVar, boolean z5, int i6, Boolean bool, C1007nl c1007nl) {
        this.f1979a = sVar;
        this.f1981c = z5;
        this.f1982d = i6;
        this.f1983f = bool;
        this.f1980b = c1007nl;
        A1.r.f67A.f75j.getClass();
        this.e = System.currentTimeMillis();
    }

    public static long c() {
        A1.r.f67A.f75j.getClass();
        return ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.V8)).longValue() + System.currentTimeMillis();
    }

    @Override // M1.a
    public final void a(String str) {
        String str2;
        Pair pair = new Pair("sgf_reason", str);
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair("ad_format", "BANNER");
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", "true");
        A1.r.f67A.f75j.getClass();
        Pair pair6 = new Pair("lat_ms", Long.toString(System.currentTimeMillis() - this.e));
        Pair pair7 = new Pair("sgpc_rn", Integer.toString(this.f1982d));
        Pair pair8 = new Pair("sgpc_lsu", String.valueOf(this.f1983f));
        boolean z5 = this.f1981c;
        if (true != z5) {
            str2 = "0";
        } else {
            str2 = "1";
        }
        com.bumptech.glide.d.o0(this.f1980b, "sgpcf", pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("tpc", str2));
        this.f1979a.a(z5, new u(null, str, c(), this.f1982d));
    }

    @Override // M1.a
    public final void b(I0.j jVar) {
        String str;
        Pair pair = new Pair("se", "query_g");
        Pair pair2 = new Pair("ad_format", "BANNER");
        Pair pair3 = new Pair("rtype", Integer.toString(6));
        Pair pair4 = new Pair("scar", "true");
        A1.r.f67A.f75j.getClass();
        Pair pair5 = new Pair("lat_ms", Long.toString(System.currentTimeMillis() - this.e));
        Pair pair6 = new Pair("sgpc_rn", Integer.toString(this.f1982d));
        Pair pair7 = new Pair("sgpc_lsu", String.valueOf(this.f1983f));
        boolean z5 = this.f1981c;
        if (true != z5) {
            str = "0";
        } else {
            str = "1";
        }
        com.bumptech.glide.d.o0(this.f1980b, "sgpcs", pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("tpc", str));
        this.f1979a.a(z5, new u(jVar, "", c(), this.f1982d));
    }
}
