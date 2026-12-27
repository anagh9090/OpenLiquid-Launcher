package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class Tn {

    /* renamed from: a, reason: collision with root package name */
    public final C0162a f10331a;

    /* renamed from: b, reason: collision with root package name */
    public final Qq f10332b;

    /* renamed from: c, reason: collision with root package name */
    public final Nr f10333c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f10334d = new LinkedHashMap();
    public final boolean e = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.h6)).booleanValue();

    /* renamed from: f, reason: collision with root package name */
    public final C0833jn f10335f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public long f10336h;

    /* renamed from: i, reason: collision with root package name */
    public long f10337i;

    public Tn(C0162a c0162a, Qq qq, C0833jn c0833jn, Nr nr) {
        this.f10331a = c0162a;
        this.f10332b = qq;
        this.f10335f = c0833jn;
        this.f10333c = nr;
    }

    public static boolean h(Tn tn, C1539zq c1539zq) {
        synchronized (tn) {
            Sn sn = (Sn) tn.f10334d.get(c1539zq);
            if (sn == null) {
                return false;
            }
            int i6 = sn.f10239c;
            if (i6 != 8) {
                return false;
            }
            return true;
        }
    }

    public final synchronized long a() {
        return this.f10336h;
    }

    public final synchronized void b(Eq eq, C1539zq c1539zq, W2.a aVar, Mr mr) {
        Bq bq = (Bq) eq.f7933b.f23488l;
        this.f10331a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String str = c1539zq.f15984w;
        if (str != null) {
            this.f10334d.put(c1539zq, new Sn(str, c1539zq.f0, 9, 0L, null));
            Rn rn = new Rn(this, elapsedRealtime, bq, c1539zq, str, mr, eq);
            aVar.a(new Rv(0, aVar, rn), AbstractC0257Bd.f7313f);
        }
    }

    public final synchronized String c() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f10334d.entrySet().iterator();
            while (it.hasNext()) {
                Sn sn = (Sn) ((Map.Entry) it.next()).getValue();
                if (sn.f10239c != Integer.MAX_VALUE) {
                    arrayList.add(sn.toString());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return TextUtils.join("_", arrayList);
    }

    public final synchronized void d(C1539zq c1539zq) {
        try {
            this.f10331a.getClass();
            this.f10336h = SystemClock.elapsedRealtime() - this.f10337i;
            if (c1539zq != null) {
                this.f10335f.a(c1539zq);
            }
            this.g = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(List list) {
        this.f10331a.getClass();
        this.f10337i = SystemClock.elapsedRealtime();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1539zq c1539zq = (C1539zq) it.next();
            if (!TextUtils.isEmpty(c1539zq.f15984w)) {
                this.f10334d.put(c1539zq, new Sn(c1539zq.f15984w, c1539zq.f0, Integer.MAX_VALUE, 0L, null));
            }
        }
    }

    public final synchronized void f() {
        this.f10331a.getClass();
        this.f10337i = SystemClock.elapsedRealtime();
    }

    public final synchronized void g(C1539zq c1539zq) {
        Sn sn = (Sn) this.f10334d.get(c1539zq);
        if (sn != null && !this.g) {
            sn.f10239c = 8;
        }
    }
}
