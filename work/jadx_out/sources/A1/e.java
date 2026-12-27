package A1;

import a2.C0162a;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC0996na;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.B;
import com.google.android.gms.internal.ads.B0;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.C0264Cd;
import com.google.android.gms.internal.ads.C0515ca;
import com.google.android.gms.internal.ads.C0875kl;
import com.google.android.gms.internal.ads.C0974mw;
import com.google.android.gms.internal.ads.C1040oa;
import com.google.android.gms.internal.ads.C1049oj;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.C1218sd;
import com.google.android.gms.internal.ads.C1380w6;
import com.google.android.gms.internal.ads.C1424x6;
import com.google.android.gms.internal.ads.C1500yv;
import com.google.android.gms.internal.ads.G;
import com.google.android.gms.internal.ads.H;
import com.google.android.gms.internal.ads.InterfaceC0455b0;
import com.google.android.gms.internal.ads.InterfaceC0837jr;
import com.google.android.gms.internal.ads.InterfaceC1320ur;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.L;
import com.google.android.gms.internal.ads.Lm;
import com.google.android.gms.internal.ads.RunnableC0313Jf;
import com.google.android.gms.internal.ads.RunnableC1540zr;
import com.google.android.gms.internal.ads.Rv;
import com.google.android.gms.internal.ads.V;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e implements G, H, InterfaceC0837jr {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13k;

    /* renamed from: l, reason: collision with root package name */
    public long f14l;

    /* renamed from: m, reason: collision with root package name */
    public Object f15m;

    public /* synthetic */ e(int i6, boolean z5) {
        this.f13k = i6;
    }

    public static final void w(C0875kl c0875kl, String str, long j6) {
        if (c0875kl != null) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Fb)).booleanValue()) {
                C1049oj a6 = c0875kl.a();
                a6.p("action", "lat_init");
                a6.p(str, Long.toString(j6));
                a6.q();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.G
    public void A(byte[] bArr, int i6, int i7) {
        ((B) this.f15m).C(bArr, i6, i7, false);
    }

    @Override // com.google.android.gms.internal.ads.G
    public void B(byte[] bArr, int i6, int i7) {
        ((B) this.f15m).D(bArr, i6, i7, false);
    }

    @Override // com.google.android.gms.internal.ads.G
    public boolean C(byte[] bArr, int i6, int i7, boolean z5) {
        return ((B) this.f15m).C(bArr, 0, 8, true);
    }

    @Override // com.google.android.gms.internal.ads.G
    public boolean D(byte[] bArr, int i6, int i7, boolean z5) {
        return ((B) this.f15m).D(bArr, 0, 8, true);
    }

    @Override // com.google.android.gms.internal.ads.G
    public long a() {
        return ((B) this.f15m).a() - this.f14l;
    }

    @Override // com.google.android.gms.internal.ads.G
    public long c() {
        return ((B) this.f15m).f7257n - this.f14l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public int e(byte[] bArr, int i6, int i7) {
        return ((B) this.f15m).e(bArr, i6, i7);
    }

    public void g(int i6) {
        if (i6 >= 64) {
            e eVar = (e) this.f15m;
            if (eVar != null) {
                eVar.g(i6 - 64);
                return;
            }
            return;
        }
        this.f14l &= ~(1 << i6);
    }

    public int h(int i6) {
        e eVar = (e) this.f15m;
        if (eVar == null) {
            if (i6 >= 64) {
                return Long.bitCount(this.f14l);
            }
            return Long.bitCount(this.f14l & ((1 << i6) - 1));
        }
        if (i6 < 64) {
            return Long.bitCount(this.f14l & ((1 << i6) - 1));
        }
        return Long.bitCount(this.f14l) + eVar.h(i6 - 64);
    }

    @Override // com.google.android.gms.internal.ads.G
    public void i() {
        ((B) this.f15m).f7259p = 0;
    }

    @Override // com.google.android.gms.internal.ads.G
    public long j() {
        return ((B) this.f15m).f7256m - this.f14l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0837jr
    public Object k(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (!((com.google.android.gms.ads.internal.util.H) ((Lm) this.f15m).f6135k).r()) {
            C1380w6 M5 = C1424x6.M();
            M5.e();
            C1424x6 c1424x6 = (C1424x6) M5.f8546l;
            long j6 = this.f14l;
            C1424x6.J(c1424x6, j6);
            byte[] d6 = ((C1424x6) M5.b()).d();
            sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'total_requests'");
            K.C(sQLiteDatabase, j6, d6);
            return null;
        }
        return null;
    }

    public void l() {
        if (((e) this.f15m) == null) {
            this.f15m = new e(8);
        }
    }

    public boolean m(int i6) {
        if (i6 >= 64) {
            l();
            return ((e) this.f15m).m(i6 - 64);
        }
        if ((this.f14l & (1 << i6)) != 0) {
            return true;
        }
        return false;
    }

    public void n(int i6, boolean z5) {
        boolean z6;
        if (i6 >= 64) {
            l();
            ((e) this.f15m).n(i6 - 64, z5);
            return;
        }
        long j6 = this.f14l;
        if ((Long.MIN_VALUE & j6) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        long j7 = (1 << i6) - 1;
        this.f14l = ((j6 & (~j7)) << 1) | (j6 & j7);
        if (z5) {
            s(i6);
        } else {
            g(i6);
        }
        if (!z6 && ((e) this.f15m) == null) {
            return;
        }
        l();
        ((e) this.f15m).n(0, z6);
    }

    public boolean o(int i6) {
        boolean z5;
        if (i6 >= 64) {
            l();
            return ((e) this.f15m).o(i6 - 64);
        }
        long j6 = 1 << i6;
        long j7 = this.f14l;
        if ((j7 & j6) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        long j8 = j7 & (~j6);
        this.f14l = j8;
        long j9 = j6 - 1;
        this.f14l = (j8 & j9) | Long.rotateRight((~j9) & j8, 1);
        e eVar = (e) this.f15m;
        if (eVar != null) {
            if (eVar.m(0)) {
                s(63);
            }
            ((e) this.f15m).o(0);
        }
        return z5;
    }

    public void p() {
        this.f14l = 0L;
        e eVar = (e) this.f15m;
        if (eVar != null) {
            eVar.p();
        }
    }

    @Override // com.google.android.gms.internal.ads.H
    public void q() {
        ((H) this.f15m).q();
    }

    @Override // com.google.android.gms.internal.ads.H
    public InterfaceC0455b0 r(int i6, int i7) {
        return ((H) this.f15m).r(i6, i7);
    }

    public void s(int i6) {
        if (i6 >= 64) {
            l();
            ((e) this.f15m).s(i6 - 64);
        } else {
            this.f14l |= 1 << i6;
        }
    }

    @Override // com.google.android.gms.internal.ads.H
    public void t(V v5) {
        ((H) this.f15m).t(new B0(this, v5, v5));
    }

    public String toString() {
        switch (this.f13k) {
            case 8:
                if (((e) this.f15m) == null) {
                    return Long.toBinaryString(this.f14l);
                }
                return ((e) this.f15m).toString() + "xx" + Long.toBinaryString(this.f14l);
            default:
                return super.toString();
        }
    }

    public void u(Context context, E1.a aVar, boolean z5, C1218sd c1218sd, String str, String str2, RunnableC0313Jf runnableC0313Jf, RunnableC1540zr runnableC1540zr, C0875kl c0875kl, Long l2) {
        InterfaceC1320ur interfaceC1320ur;
        Exception exc;
        JSONObject jSONObject;
        PackageInfo e;
        RunnableC1540zr runnableC1540zr2 = runnableC1540zr;
        int i6 = 0;
        r rVar = r.f67A;
        rVar.f75j.getClass();
        if (SystemClock.elapsedRealtime() - this.f14l < 5000) {
            E1.k.h("Not retrying to fetch app settings");
            return;
        }
        C0162a c0162a = rVar.f75j;
        c0162a.getClass();
        this.f14l = SystemClock.elapsedRealtime();
        if (c1218sd != null && !TextUtils.isEmpty(c1218sd.e)) {
            long j6 = c1218sd.f14100f;
            c0162a.getClass();
            if (System.currentTimeMillis() - j6 <= ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14464J3)).longValue() && c1218sd.f14101h) {
                return;
            }
        }
        if (context == null) {
            E1.k.h("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            E1.k.h("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.f15m = applicationContext;
        InterfaceC1320ur j7 = K.j(context, 4);
        j7.d();
        C1040oa p5 = rVar.f81p.p((Context) this.f15m, aVar, runnableC1540zr2);
        C0515ca c0515ca = AbstractC0996na.f13248b;
        c a6 = p5.a("google.afma.config.fetchAppSettings", c0515ca, c0515ca);
        try {
            jSONObject = new JSONObject();
        } catch (Exception e4) {
            e = e4;
            interfaceC1320ur = j7;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("app_id", str);
            } else if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("ad_unit_id", str2);
            }
            jSONObject.put("is_init", z5);
            jSONObject.put("pn", context.getPackageName());
            C1161r7 c1161r7 = AbstractC1293u7.f14557a;
            jSONObject.put("experiment_ids", TextUtils.join(",", B1.r.f441d.f442a.o()));
            jSONObject.put("js", aVar.f1050k);
            try {
                ApplicationInfo applicationInfo = ((Context) this.f15m).getApplicationInfo();
                if (applicationInfo != null && (e = c2.b.a(context).e(0, applicationInfo.packageName)) != null) {
                    jSONObject.put("version", e.versionCode);
                }
            } catch (PackageManager.NameNotFoundException unused) {
                E.k("Error fetching PackageInfo.");
            }
            W2.a b2 = a6.b(jSONObject);
            try {
                c cVar = new c(l2, c0875kl, runnableC1540zr2, j7, 0);
                interfaceC1320ur = j7;
                try {
                    C0250Ad c0250Ad = AbstractC0257Bd.f7313f;
                    C1500yv Z5 = At.Z(b2, cVar, c0250Ad);
                    if (runnableC0313Jf != null) {
                        ((C0264Cd) b2).f7474k.a(runnableC0313Jf, c0250Ad);
                    }
                    if (l2 != null) {
                        ((C0264Cd) b2).f7474k.a(new d(i6, c0875kl, l2), c0250Ad);
                    }
                    String str3 = "ConfigLoader.maybeFetchNewAppSettings";
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.T6)).booleanValue()) {
                        Z5.a(new Rv(i6, Z5, new C0974mw(str3, 6)), c0250Ad);
                    } else {
                        L.n(Z5, "ConfigLoader.maybeFetchNewAppSettings");
                    }
                } catch (Exception e6) {
                    e = e6;
                    exc = e;
                    E1.k.f();
                    interfaceC1320ur.f(exc);
                    interfaceC1320ur.g(false);
                    runnableC1540zr2.b(interfaceC1320ur.o());
                }
            } catch (Exception e7) {
                e = e7;
                runnableC1540zr2 = runnableC1540zr2;
                interfaceC1320ur = j7;
            }
        } catch (Exception e8) {
            exc = e8;
            interfaceC1320ur = j7;
            E1.k.f();
            interfaceC1320ur.f(exc);
            interfaceC1320ur.g(false);
            runnableC1540zr2.b(interfaceC1320ur.o());
        }
    }

    public void v(Exception exc) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.f15m) == null) {
            this.f15m = exc;
            this.f14l = 100 + elapsedRealtime;
        }
        if (elapsedRealtime >= this.f14l) {
            Exception exc2 = (Exception) this.f15m;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.f15m;
            this.f15m = null;
            throw exc3;
        }
    }

    @Override // com.google.android.gms.internal.ads.G
    public void y(int i6) {
        ((B) this.f15m).g(i6, false);
    }

    @Override // com.google.android.gms.internal.ads.G
    public void z(int i6) {
        ((B) this.f15m).h(i6);
    }

    public /* synthetic */ e(long j6, Object obj, int i6) {
        this.f13k = i6;
        this.f14l = j6;
        this.f15m = obj;
    }

    public e(B b2, long j6) {
        this.f13k = 2;
        this.f15m = b2;
        K.M(b2.f7257n >= j6);
        this.f14l = j6;
    }

    public /* synthetic */ e(Object obj, long j6, int i6) {
        this.f13k = i6;
        this.f15m = obj;
        this.f14l = j6;
    }

    public e(int i6) {
        this.f13k = i6;
        switch (i6) {
            case 6:
                this.f15m = null;
                this.f14l = -1L;
                return;
            case 7:
            default:
                this.f15m = new ArrayList();
                return;
            case 8:
                this.f14l = 0L;
                return;
        }
    }
}
