package K1;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.C1007nl;
import com.google.android.gms.internal.ads.Wv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import u1.C2148d;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f1975a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f1976b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Context f1977c;

    /* renamed from: d, reason: collision with root package name */
    public final C1007nl f1978d;
    public final Wv e;

    public s(Context context, C1007nl c1007nl, Wv wv) {
        this.f1977c = context;
        this.f1978d = c1007nl;
        this.e = wv;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r11.f1984a == null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void a(final boolean z5, u uVar) {
        Integer num;
        boolean z6;
        try {
            HashMap hashMap = this.f1975a;
            Boolean valueOf = Boolean.valueOf(z5);
            u uVar2 = (u) hashMap.get(valueOf);
            final boolean z7 = true;
            if (uVar2 != null) {
                A1.r.f67A.f75j.getClass();
                if (uVar2.f1986c <= System.currentTimeMillis()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6) {
                    if (uVar2.f1984a != null) {
                    }
                }
            }
            this.f1975a.put(valueOf, uVar);
            if (uVar.f1984a != null) {
                num = (Integer) B1.r.f441d.f444c.a(AbstractC1293u7.W8);
            } else {
                num = (Integer) B1.r.f441d.f444c.a(AbstractC1293u7.X8);
            }
            int intValue = num.intValue();
            if (uVar.f1984a != null) {
                z7 = false;
            }
            AbstractC0257Bd.f7312d.schedule(new Runnable() { // from class: K1.o
                @Override // java.lang.Runnable
                public final void run() {
                    s.this.e(z5, z7);
                }
            }, intValue, TimeUnit.SECONDS);
            List list = (List) this.f1976b.get(valueOf);
            this.f1976b.put(valueOf, new ArrayList());
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    d(uVar, (Pair) it.next(), false);
                }
            }
        } finally {
        }
    }

    public final synchronized void b(Object obj, M1.a aVar) {
        try {
            try {
                A1.r.f67A.f75j.getClass();
                Pair pair = new Pair(aVar, Long.valueOf(System.currentTimeMillis()));
                AbstractC0257Bd.e.execute(new B3.g(this, obj, pair, 4, false));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(boolean z5) {
        HashMap hashMap = this.f1976b;
        Boolean valueOf = Boolean.valueOf(z5);
        if (!hashMap.containsKey(valueOf)) {
            hashMap.put(valueOf, new ArrayList());
            ((C0250Ad) this.e).submit(new A1.g(this, z5, 1));
        }
    }

    public final void d(u uVar, Pair pair, boolean z5) {
        boolean z6;
        uVar.e.set(true);
        I0.j jVar = uVar.f1984a;
        if (jVar != null) {
            ((M1.a) pair.first).b(jVar);
        } else {
            ((M1.a) pair.first).a(uVar.f1985b);
        }
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair("ad_format", "BANNER");
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", "true");
        A1.r.f67A.f75j.getClass();
        Pair pair6 = new Pair("lat_ms", Long.toString(System.currentTimeMillis() - ((Long) pair.second).longValue()));
        Pair pair7 = new Pair("sgpc_h", Boolean.toString(z5));
        if (jVar != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        com.bumptech.glide.d.o0(this.f1978d, "sgpcr", pair2, pair3, pair4, pair5, pair6, pair7, new Pair("sgpc_rs", Boolean.toString(z6)));
    }

    public final synchronized void e(boolean z5, boolean z6) {
        Throwable th;
        int i6;
        Boolean valueOf;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("query_info_type", "requester_type_6");
                bundle.putBoolean("accept_3p_cookie", z5);
                HashMap hashMap = this.f1975a;
                Boolean valueOf2 = Boolean.valueOf(z5);
                u uVar = (u) hashMap.get(valueOf2);
                if (!z6 || uVar == null) {
                    i6 = 0;
                } else {
                    try {
                        i6 = uVar.f1987d + 1;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                u uVar2 = (u) this.f1975a.get(valueOf2);
                if (uVar2 == null) {
                    valueOf = null;
                } else {
                    valueOf = Boolean.valueOf(uVar2.e.get());
                }
                t tVar = new t(this, z5, i6, valueOf, this.f1978d);
                androidx.media.j jVar = new androidx.media.j(22);
                jVar.n(bundle);
                C2148d c2148d = new C2148d(jVar);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.da)).booleanValue()) {
                    ((C0250Ad) this.e).submit(new CallableC0065b(this, c2148d, tVar, 2));
                    return;
                }
                I0.j.h(this.f1977c, c2148d, tVar);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }
}
