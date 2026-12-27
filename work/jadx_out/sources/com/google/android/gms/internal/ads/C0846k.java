package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.LauncherModel;
import h5.RunnableC1812p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import m3.C1956d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s3.C2113b;
import u1.C2148d;

/* renamed from: com.google.android.gms.internal.ads.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0846k {

    /* renamed from: a, reason: collision with root package name */
    public long f12727a;

    /* renamed from: b, reason: collision with root package name */
    public long f12728b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12729c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f12730d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f12731f;
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public Object f12732h;

    /* renamed from: i, reason: collision with root package name */
    public Object f12733i;

    /* renamed from: j, reason: collision with root package name */
    public Object f12734j;

    public C0846k(ScheduledExecutorService scheduledExecutorService, K1.s sVar) {
        this.f12727a = 0L;
        this.f12729c = scheduledExecutorService;
        this.f12730d = sVar;
    }

    public static C0846k c(Context context, com.luutinhit.launcher6.compat.q qVar) {
        if (com.luutinhit.launcher6.f3.f18258k && !com.luutinhit.launcher6.compat.q.b().equals(qVar)) {
            return new C0846k(context, qVar);
        }
        return null;
    }

    public static void e(Context context, List list) {
        if (!com.luutinhit.launcher6.f3.f18258k) {
            return;
        }
        com.luutinhit.launcher6.compat.r e = com.luutinhit.launcher6.compat.r.e(context);
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long f6 = e.f((com.luutinhit.launcher6.compat.q) it.next());
            hashSet.add("installed_packages_for_user_" + f6);
            hashSet.add("user_folder_" + f6);
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.luutinhit.launcher6.managedusers.prefs", 0);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        for (String str : sharedPreferences.getAll().keySet()) {
            if (!hashSet.contains(str)) {
                edit.remove(str);
            }
        }
        edit.apply();
    }

    public void a(boolean z5) {
        try {
            b();
            if (z5 && !((ArrayList) this.f12732h).isEmpty()) {
                Collections.sort((ArrayList) this.f12732h, new C2113b(1, this));
                ((LauncherModel) this.e).b((Context) this.f12729c, (ArrayList) this.f12732h);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void b() {
        com.luutinhit.launcher6.P0 p02;
        if (((ArrayList) this.f12733i).isEmpty()) {
            return;
        }
        Collections.sort((ArrayList) this.f12733i, new C2113b(1, this));
        String str = "user_folder_" + this.f12727a;
        if (((SharedPreferences) this.f12731f).contains(str)) {
            long j6 = ((SharedPreferences) this.f12731f).getLong(str, 0L);
            ((LauncherModel) this.e).getClass();
            synchronized (LauncherModel.f17123E) {
                p02 = (com.luutinhit.launcher6.P0) LauncherModel.f17127I.get(j6);
            }
            if (p02 != null && (2 & p02.f18368v) != 0) {
                f(p02.f17265B.size(), j6);
                new com.luutinhit.launcher6.H2().execute(new RunnableC1812p(12, (ArrayList) this.f12733i, p02));
                return;
            }
            ((ArrayList) this.f12732h).addAll((ArrayList) this.f12733i);
            return;
        }
        com.luutinhit.launcher6.P0 p03 = new com.luutinhit.launcher6.P0();
        p03.f18371y = ((Context) this.f12729c).getText(R.string.work_folder_name);
        p03.h(2, null, true);
        ArrayList arrayList = (ArrayList) this.f12733i;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            p03.f((com.luutinhit.launcher6.W2) obj);
        }
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(p03);
        ((LauncherModel) this.e).b((Context) this.f12729c, arrayList2);
        ((SharedPreferences) this.f12731f).edit().putLong("user_folder_" + this.f12727a, p03.f18357k).apply();
        f(0, p03.f18357k);
    }

    public void d(com.luutinhit.launcher6.compat.f fVar, long j6) {
        Object obj;
        if (j6 <= this.f12728b + 28800000) {
            obj = this.f12733i;
        } else {
            obj = this.f12732h;
        }
        ArrayList arrayList = (ArrayList) obj;
        com.luutinhit.launcher6.W2 f6 = com.luutinhit.launcher6.W2.f(fVar, (Context) this.f12729c);
        ((HashMap) this.f12734j).put(f6, Long.valueOf(j6));
        arrayList.add(f6);
    }

    public void f(int i6, long j6) {
        ArrayList arrayList = (ArrayList) this.f12733i;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
            abstractC1584i1.f18367u = i6;
            LauncherModel.c((Context) this.f12729c, abstractC1584i1, j6, 0L, 0, 0);
            i6++;
        }
    }

    public void g() {
        boolean z5;
        Im im = (Im) this.g;
        boolean z6 = false;
        im.f8762a = 0;
        im.f8763b = 0;
        this.f12728b = -9223372036854775807L;
        C1199s1 c1199s1 = (C1199s1) this.f12731f;
        if (c1199s1.a() > 0) {
            if (c1199s1.a() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            K.M(z5);
            while (c1199s1.a() > 1) {
                c1199s1.b();
            }
            Object b2 = c1199s1.b();
            b2.getClass();
            c1199s1.e(0L, (Long) b2);
        }
        C1265tg c1265tg = (C1265tg) this.f12732h;
        C1199s1 c1199s12 = (C1199s1) this.e;
        if (c1265tg == null) {
            if (c1199s12.a() > 0) {
                if (c1199s12.a() > 0) {
                    z6 = true;
                }
                K.M(z6);
                while (c1199s12.a() > 1) {
                    c1199s12.b();
                }
                Object b6 = c1199s12.b();
                b6.getClass();
                this.f12732h = (C1265tg) b6;
                return;
            }
            return;
        }
        c1199s12.f();
    }

    public JSONObject h(String str, String str2) {
        long j6;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("error", str2);
        if (((Boolean) AbstractC0419a8.f11300a.t()).booleanValue()) {
            j6 = ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.V8)).longValue();
        } else {
            j6 = 0;
        }
        jSONObject.put("sdk_ttl_ms", j6);
        l(jSONObject);
        return jSONObject;
    }

    public JSONObject i(String str, String str2) {
        long j6;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("signal", str2);
        if (((Boolean) AbstractC0419a8.f11300a.t()).booleanValue()) {
            j6 = ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.V8)).longValue();
        } else {
            j6 = 0;
        }
        jSONObject.put("sdk_ttl_ms", j6);
        l(jSONObject);
        return jSONObject;
    }

    public void j(String str) {
        try {
            C1956d c1956d = (C1956d) this.g;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gsppack", true);
            jSONObject.put("fpt", new Date(this.f12728b).toString());
            l(jSONObject);
            c1956d.e(jSONObject.toString());
            K1.r rVar = new K1.r(1, this, str);
            if (((Boolean) AbstractC0419a8.f11300a.t()).booleanValue()) {
                ((K1.s) this.f12730d).b((C1956d) this.g, rVar);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("query_info_type", "requester_type_6");
            Context context = (Context) this.f12734j;
            androidx.media.j jVar = new androidx.media.j(22);
            jVar.n(bundle);
            I0.j.h(context, new C2148d(jVar), rVar);
        } catch (JSONException unused) {
            E1.k.f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (android.os.SystemClock.elapsedRealtime() <= r6.f12727a) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        r1 = (m3.C1956d) r6.g;
        r2 = android.net.Uri.parse((java.lang.String) r6.f12732h);
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        ((a.d) r1.f22833m).K0((p.BinderC1995c) r1.f22834n, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        if (((java.lang.Boolean) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.R8)).booleanValue() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void k() {
        ScheduledExecutorService scheduledExecutorService;
        D7 d7 = (D7) this.f12731f;
        if (d7 == null) {
            E1.k.e("PACT callback is not present, please initialize the PawCustomTabsImpl.");
            return;
        }
        if (d7.f7603a.get()) {
            return;
        }
        if (((String) this.f12732h) != null && ((C1956d) this.g) != null && (scheduledExecutorService = (ScheduledExecutorService) this.f12729c) != null) {
            if (this.f12727a != 0) {
                A1.r.f67A.f75j.getClass();
            }
        }
        com.google.android.gms.ads.internal.util.E.k("PACT max retry connection duration timed out");
        return;
        scheduledExecutorService.schedule((G4) this.e, ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.S8)).longValue(), TimeUnit.MILLISECONDS);
    }

    public void l(JSONObject jSONObject) {
        try {
            if (((JSONArray) this.f12733i) == null) {
                this.f12733i = new JSONArray((String) B1.r.f441d.f444c.a(AbstractC1293u7.U8));
            }
            jSONObject.put("eids", (JSONArray) this.f12733i);
        } catch (JSONException unused) {
            E1.k.f();
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.google.android.gms.internal.ads.Im, java.lang.Object] */
    public C0846k(C0513cF c0513cF, C0628f c0628f) {
        this.f12734j = c0513cF;
        this.f12729c = c0628f;
        this.f12730d = new C0584e();
        this.e = new C1199s1();
        this.f12731f = new C1199s1();
        ?? obj = new Object();
        int i6 = 16;
        if (Integer.bitCount(16) != 1) {
            int highestOneBit = Integer.highestOneBit(15);
            i6 = highestOneBit + highestOneBit;
        }
        obj.f8762a = 0;
        obj.f8763b = 0;
        obj.f8765d = new long[i6];
        obj.f8764c = i6 - 1;
        this.g = obj;
        this.f12733i = C1265tg.f14311d;
        this.f12728b = -9223372036854775807L;
    }

    public C0846k(Context context, com.luutinhit.launcher6.compat.q qVar) {
        this.f12729c = context;
        this.f12730d = qVar;
        this.e = com.luutinhit.launcher6.T1.b().f17365a;
        com.luutinhit.launcher6.compat.r e = com.luutinhit.launcher6.compat.r.e(context);
        long f6 = e.f(qVar);
        this.f12727a = f6;
        this.f12728b = e.g(qVar);
        this.g = Up.m("installed_packages_for_user_", f6);
        this.f12731f = context.getSharedPreferences("com.luutinhit.launcher6.managedusers.prefs", 0);
    }
}
