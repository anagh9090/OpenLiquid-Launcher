package com.google.android.gms.internal.ads;

import B1.C0011d;
import B1.C0031n;
import B1.C0035p;
import B1.C0053y0;
import W1.InterfaceC0138c;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.JsonReader;
import android.view.View;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import m3.C1956d;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Ob, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0339Ob implements InterfaceC1505z, InterfaceC0632f3, InterfaceC0138c, InterfaceC0271Dd, Vs, Qv, InterfaceC0402Ye, Fv, InterfaceC0837jr, InterfaceC0881kr {

    /* renamed from: n, reason: collision with root package name */
    public static InterfaceC0911ld f9611n;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9612k;

    /* renamed from: l, reason: collision with root package name */
    public Object f9613l;

    /* renamed from: m, reason: collision with root package name */
    public Object f9614m;

    public /* synthetic */ C0339Ob(int i6) {
        this.f9612k = i6;
    }

    @Override // com.google.android.gms.internal.ads.Fv, com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public W2.a mo5b() {
        C1956d c1956d = (C1956d) this.f9613l;
        C0405Zb c0405Zb = (C0405Zb) this.f9614m;
        c1956d.getClass();
        long longValue = ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.Ea)).longValue();
        C1271tm c1271tm = (C1271tm) c1956d.f22834n;
        synchronized (c1271tm) {
            if (c1271tm.f14334l) {
                return At.a0(c1271tm.f14333k, longValue, TimeUnit.MILLISECONDS, c1271tm.f14339q);
            }
            c1271tm.f14334l = true;
            c1271tm.f14341s = c0405Zb;
            c1271tm.c();
            W2.a a02 = At.a0(c1271tm.f14333k, longValue, TimeUnit.MILLISECONDS, c1271tm.f14339q);
            a02.a(new RunnableC0746hm(1, c1271tm), AbstractC0257Bd.f7313f);
            return a02;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0632f3
    public void c(C0660fo c0660fo) {
        if (c0660fo.u() == 0 && (c0660fo.u() & 128) != 0) {
            c0660fo.j(6);
            int n2 = c0660fo.n() / 4;
            int i6 = 0;
            while (true) {
                C0764i3 c0764i3 = (C0764i3) this.f9614m;
                if (i6 < n2) {
                    C0542d0 c0542d0 = (C0542d0) this.f9613l;
                    c0660fo.e(c0542d0.f11680b, 0, 4);
                    c0542d0.r(0);
                    int f6 = c0542d0.f(16);
                    c0542d0.t(3);
                    if (f6 == 0) {
                        c0542d0.t(13);
                    } else {
                        int f7 = c0542d0.f(13);
                        if (c0764i3.f12448f.get(f7) == null) {
                            c0764i3.f12448f.put(f7, new C0676g3(new C1039oG(c0764i3, f7)));
                        }
                    }
                    i6++;
                } else {
                    c0764i3.f12448f.remove(0);
                    return;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1505z
    public C1461y d(B b2, long j6) {
        long j7 = b2.f7257n;
        int min = (int) Math.min(20000L, b2.f7256m - j7);
        C0660fo c0660fo = (C0660fo) this.f9614m;
        c0660fo.f(min);
        b2.D(c0660fo.f12171a, 0, min, false);
        int i6 = -1;
        long j8 = -9223372036854775807L;
        int i7 = -1;
        while (c0660fo.n() >= 4) {
            if (C1154r0.d(c0660fo.f12172b, c0660fo.f12171a) != 442) {
                c0660fo.j(1);
            } else {
                c0660fo.j(4);
                long a6 = C0501c3.a(c0660fo);
                if (a6 != -9223372036854775807L) {
                    long b6 = ((C1055op) this.f9613l).b(a6);
                    if (b6 > j6) {
                        if (j8 == -9223372036854775807L) {
                            return new C1461y(-1, b6, j7);
                        }
                        return new C1461y(0, -9223372036854775807L, j7 + i7);
                    }
                    if (b6 + 100000 > j6) {
                        return new C1461y(0, -9223372036854775807L, j7 + c0660fo.f12172b);
                    }
                    j8 = b6;
                    i7 = c0660fo.f12172b;
                }
                int i8 = c0660fo.f12173c;
                if (c0660fo.n() < 10) {
                    c0660fo.i(i8);
                } else {
                    c0660fo.j(9);
                    int u4 = c0660fo.u() & 7;
                    if (c0660fo.n() < u4) {
                        c0660fo.i(i8);
                    } else {
                        c0660fo.j(u4);
                        if (c0660fo.n() < 4) {
                            c0660fo.i(i8);
                        } else {
                            if (C1154r0.d(c0660fo.f12172b, c0660fo.f12171a) == 443) {
                                c0660fo.j(4);
                                int y5 = c0660fo.y();
                                if (c0660fo.n() < y5) {
                                    c0660fo.i(i8);
                                } else {
                                    c0660fo.j(y5);
                                }
                            }
                            while (true) {
                                if (c0660fo.n() < 4) {
                                    break;
                                }
                                int d6 = C1154r0.d(c0660fo.f12172b, c0660fo.f12171a);
                                if (d6 == 442 || d6 == 441 || (d6 >>> 8) != 1) {
                                    break;
                                }
                                c0660fo.j(4);
                                if (c0660fo.n() < 2) {
                                    c0660fo.i(i8);
                                    break;
                                }
                                c0660fo.i(Math.min(c0660fo.f12173c, c0660fo.f12172b + c0660fo.y()));
                            }
                        }
                    }
                }
                i6 = c0660fo.f12172b;
            }
        }
        if (j8 != -9223372036854775807L) {
            return new C1461y(-2, j8, j7 + i6);
        }
        return C1461y.f15475d;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1505z
    public void e() {
        byte[] bArr = AbstractC1230sp.f14162f;
        int length = bArr.length;
        ((C0660fo) this.f9614m).g(0, bArr);
    }

    @Override // W1.InterfaceC0138c
    public void f0(T1.b bVar) {
        synchronized (((com.bumptech.glide.manager.w) this.f9614m).f6886l) {
            ((C0897l6) this.f9613l).c(new RuntimeException("Connection failed."));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x01fc, code lost:
    
        E1.k.h("Received error HTTP response code: " + r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0223, code lost:
    
        throw new com.google.android.gms.internal.ads.Xl(1, "Received error HTTP response code: " + r15);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Dm i(Cm cm) {
        InputStreamReader inputStreamReader;
        BufferedOutputStream bufferedOutputStream;
        C0339Ob c0339Ob = this;
        String str = (String) c0339Ob.f9614m;
        String str2 = cm.f7546a;
        int i6 = cm.f7547b;
        HashMap hashMap = cm.f7548c;
        byte[] bArr = cm.f7549d;
        String str3 = cm.e;
        A1.r.f67A.f75j.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            Dm dm = new Dm();
            E1.k.g("SDK version: " + str);
            E1.k.d("AdRequestServiceImpl: Sending request: " + str2);
            URL url = new URL(str2);
            HashMap hashMap2 = new HashMap();
            int i7 = 0;
            while (true) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                try {
                    try {
                        A1.r.f67A.f70c.y((Context) c0339Ob.f9613l, str, httpURLConnection, i6);
                        for (Map.Entry entry : hashMap.entrySet()) {
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            httpURLConnection.setRequestProperty("Content-Type", str3);
                        }
                        int length = bArr.length;
                        if (length > 0) {
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            try {
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream2.write(bArr);
                                    a2.b.b(bufferedOutputStream2);
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    a2.b.b(bufferedOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedOutputStream = null;
                            }
                        }
                        E1.j jVar = new E1.j();
                        jVar.a(httpURLConnection, bArr);
                        int responseCode = httpURLConnection.getResponseCode();
                        for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                            String key = entry2.getKey();
                            String str4 = str3;
                            List<String> value = entry2.getValue();
                            if (hashMap2.containsKey(key)) {
                                ((List) hashMap2.get(key)).addAll(value);
                            } else {
                                hashMap2.put(key, new ArrayList(value));
                            }
                            str3 = str4;
                        }
                        String str5 = str3;
                        jVar.b(httpURLConnection, responseCode);
                        dm.f7815a = responseCode;
                        dm.f7816b = hashMap2;
                        dm.f7817c = "";
                        if (responseCode >= 200 && responseCode < 300) {
                            try {
                                InputStreamReader inputStreamReader2 = new InputStreamReader(httpURLConnection.getInputStream());
                                try {
                                    A1.r rVar = A1.r.f67A;
                                    com.google.android.gms.ads.internal.util.J j6 = rVar.f70c;
                                    StringBuilder sb = new StringBuilder(8192);
                                    char[] cArr = new char[2048];
                                    while (true) {
                                        int read = inputStreamReader2.read(cArr);
                                        if (read == -1) {
                                            break;
                                        }
                                        sb.append(cArr, 0, read);
                                    }
                                    String sb2 = sb.toString();
                                    a2.b.b(inputStreamReader2);
                                    if (E1.j.c() && sb2 != null) {
                                        jVar.d("onNetworkResponseBody", new R0.f(3, sb2.getBytes()));
                                    }
                                    dm.f7817c = sb2;
                                    if (TextUtils.isEmpty(sb2)) {
                                        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14510R4)).booleanValue()) {
                                            throw new Xl(3);
                                        }
                                    }
                                    rVar.f75j.getClass();
                                    dm.f7818d = SystemClock.elapsedRealtime() - elapsedRealtime;
                                    httpURLConnection.disconnect();
                                    return dm;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStreamReader = inputStreamReader2;
                                    a2.b.b(inputStreamReader);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                inputStreamReader = null;
                            }
                        } else {
                            if (responseCode < 300 || responseCode >= 400) {
                                break;
                            }
                            String headerField = httpURLConnection.getHeaderField("Location");
                            if (!TextUtils.isEmpty(headerField)) {
                                URL url2 = new URL(headerField);
                                i7++;
                                if (i7 <= ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.f14701y4)).intValue()) {
                                    httpURLConnection.disconnect();
                                    url = url2;
                                    str3 = str5;
                                    c0339Ob = this;
                                } else {
                                    E1.k.h("Too many redirects.");
                                    throw new Xl(1, "Too many redirects");
                                }
                            } else {
                                E1.k.h("No location header to follow redirect.");
                                throw new Xl(1, "No location header to follow redirect");
                            }
                        }
                    } catch (Xl e) {
                        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.v7)).booleanValue()) {
                            A1.r.f67A.f75j.getClass();
                            dm.f7818d = SystemClock.elapsedRealtime() - elapsedRealtime;
                            httpURLConnection.disconnect();
                            return dm;
                        }
                        throw e;
                    }
                } finally {
                    httpURLConnection.disconnect();
                }
            }
        } catch (IOException e4) {
            String concat = "Error while connecting to ad server: ".concat(String.valueOf(e4.getMessage()));
            E1.k.h(concat);
            throw new Xl(concat, e4);
        }
    }

    public synchronized String j() {
        return (String) this.f9614m;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0837jr
    public Object k(Object obj) {
        switch (this.f9612k) {
            case 22:
                InputStreamReader inputStreamReader = new InputStreamReader((InputStream) obj);
                try {
                    try {
                        JsonReader jsonReader = new JsonReader(inputStreamReader);
                        HashMap hashMap = new HashMap();
                        String str = "";
                        jsonReader.beginObject();
                        long j6 = -1;
                        int i6 = 0;
                        while (jsonReader.hasNext()) {
                            String nextName = jsonReader.nextName();
                            if ("response".equals(nextName)) {
                                i6 = jsonReader.nextInt();
                            } else if ("body".equals(nextName)) {
                                str = jsonReader.nextString();
                            } else if ("latency".equals(nextName)) {
                                j6 = jsonReader.nextLong();
                            } else if ("headers".equals(nextName)) {
                                hashMap = new HashMap();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    hashMap.put(jsonReader.nextName(), android.support.v4.media.session.i.g0(jsonReader));
                                }
                                jsonReader.endObject();
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        Dm dm = new Dm();
                        dm.f7815a = i6;
                        if (str != null) {
                            dm.f7817c = str;
                        }
                        dm.f7818d = j6;
                        dm.f7816b = hashMap;
                        a2.b.b(inputStreamReader);
                        return new C1535zm(dm, (JSONObject) this.f9613l, (C0954mc) this.f9614m);
                    } catch (Throwable th) {
                        a2.b.b(inputStreamReader);
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    throw new Xl("Unable to parse Response", e);
                } catch (AssertionError e4) {
                    e = e4;
                    throw new Xl("Unable to parse Response", e);
                } catch (IllegalStateException e6) {
                    e = e6;
                    throw new Xl("Unable to parse Response", e);
                } catch (NumberFormatException e7) {
                    e = e7;
                    throw new Xl("Unable to parse Response", e);
                }
            case 23:
                return i((Cm) obj);
            default:
                Qm qm = (Qm) this.f9613l;
                qm.getClass();
                ContentValues contentValues = new ContentValues();
                P3.h hVar = (P3.h) this.f9614m;
                contentValues.put("timestamp", Long.valueOf(hVar.f2523a));
                contentValues.put("gws_query_id", (String) hVar.f2524b);
                contentValues.put("url", (String) hVar.f2525c);
                contentValues.put("event_state", Integer.valueOf(hVar.f2526d - 1));
                ((SQLiteDatabase) obj).insert("offline_buffered_pings", null, contentValues);
                com.google.android.gms.ads.internal.util.J j7 = A1.r.f67A.f70c;
                Context context = qm.f9883k;
                com.google.android.gms.ads.internal.util.v J2 = com.google.android.gms.ads.internal.util.J.J(context);
                if (J2 != null) {
                    try {
                        J2.zze(new d2.b(context));
                    } catch (RemoteException unused) {
                        com.google.android.gms.ads.internal.util.E.l();
                    }
                }
                return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        switch (this.f9612k) {
            case 12:
                String str = (String) obj;
                C0783ig c0783ig = (C0783ig) this.f9614m;
                Lq lq = c0783ig.f12519r;
                List e = c0783ig.e();
                lq.a(c0783ig.f12518q.b(c0783ig.f12516o, c0783ig.f12517p, false, (String) this.f9613l, str, e));
                return;
            case 14:
                List list = ((Wg) obj).f10838a;
                C0031n c0031n = (C0031n) this.f9613l;
                Zg zg = (Zg) this.f9614m;
                Wv wv = zg.f11210a;
                if (list != null && !list.isEmpty()) {
                    W2.a aVar = Tv.f10353l;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        aVar = At.Z(At.L(aVar, Throwable.class, new D9(3, c0031n), wv), new Yg(zg, c0031n, (W2.a) it.next(), 0), wv);
                    }
                    aVar.a(new Rv(0, aVar, new C1049oj(zg, c0031n, 13, false)), wv);
                    return;
                }
                wv.execute(new Xg(c0031n, 0));
                return;
            case 16:
                ((Cj) this.f9614m).u((View) this.f9613l, (C0528cn) obj);
                return;
            case 19:
                ((InterfaceC0306Ie) obj).l0((String) this.f9613l, (InterfaceC0944m9) this.f9614m);
                return;
            case 20:
                ((Il) obj).f8759w = true;
                ((Vl) this.f9614m).f10704n.b((String) this.f9613l);
                return;
            case 25:
                Un un = (Un) obj;
                synchronized (((Q0.j) this.f9614m)) {
                    ((Ln) ((Q0.j) this.f9614m).f2697h).c(un, (C1539zq) this.f9613l);
                    C1539zq a6 = ((Ln) ((Q0.j) this.f9614m).f2697h).a();
                    if (a6 != null) {
                        ((Q0.j) this.f9614m).r(a6);
                    }
                }
                return;
            case 28:
                ((C1188rr) ((C0679g6) this.f9614m).f12243p).f14025c.g1(new C1101pr((C0925lr) this.f9613l, 0));
                return;
            default:
                return;
        }
    }

    public void m(M1.a aVar) {
        InterfaceC0911ld interfaceC0911ld;
        InterfaceC0911ld interfaceC0911ld2;
        d2.b bVar;
        B1.V0 a6;
        String str;
        long currentTimeMillis = System.currentTimeMillis();
        Context context = (Context) this.f9613l;
        synchronized (C0339Ob.class) {
            try {
                if (f9611n == null) {
                    C0031n c0031n = C0035p.f435f.f437b;
                    BinderC1479ya binderC1479ya = new BinderC1479ya();
                    c0031n.getClass();
                    f9611n = (InterfaceC0911ld) new C0011d(context, binderC1479ya).d(context, false);
                }
                interfaceC0911ld = f9611n;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC0911ld == null) {
            aVar.a("Internal Error, query info generator is null.");
            return;
        }
        Context context2 = (Context) this.f9613l;
        C0053y0 c0053y0 = (C0053y0) this.f9614m;
        d2.b bVar2 = new d2.b(context2);
        if (c0053y0 == null) {
            bVar = bVar2;
            interfaceC0911ld2 = interfaceC0911ld;
            a6 = new B1.V0(8, -1L, new Bundle(), -1, new ArrayList(), false, -1, false, null, null, null, null, new Bundle(), new Bundle(), new ArrayList(), null, null, false, null, -1, null, new ArrayList(), 60000, null, 0, currentTimeMillis);
        } else {
            interfaceC0911ld2 = interfaceC0911ld;
            bVar = bVar2;
            c0053y0.f462j = currentTimeMillis;
            a6 = B1.X0.a((Context) this.f9613l, (C0053y0) this.f9614m);
        }
        switch (1) {
            case 1:
                str = "BANNER";
                break;
            case 2:
                str = "INTERSTITIAL";
                break;
            case 3:
                str = "REWARDED";
                break;
            case 4:
                str = "REWARDED_INTERSTITIAL";
                break;
            case 5:
                str = "NATIVE";
                break;
            case 6:
                str = "APP_OPEN_AD";
                break;
            default:
                throw null;
        }
        try {
            interfaceC0911ld2.T2(bVar, new C1087pd(null, str, null, a6), new BinderC0333Nb(aVar));
        } catch (RemoteException unused) {
            aVar.a("Internal Error.");
        }
    }

    public Set o(C1266th c1266th) {
        return Collections.singleton(new Oi(c1266th, AbstractC0257Bd.f7313f));
    }

    public Set p(C1266th c1266th) {
        return Collections.singleton(new Oi(c1266th, AbstractC0257Bd.f7313f));
    }

    public void q(String str) {
        try {
            JSONObject put = new JSONObject().put("message", str).put("action", (String) this.f9614m);
            InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f9613l;
            if (interfaceC0306Ie != null) {
                interfaceC0306Ie.b("onError", put);
            }
        } catch (JSONException unused) {
            E1.k.f();
        }
    }

    public void r(int i6, int i7, int i8, int i9, float f6, int i10) {
        try {
            ((InterfaceC0306Ie) this.f9613l).b("onScreenInfoChanged", new JSONObject().put("width", i6).put("height", i7).put("maxSizeWidth", i8).put("maxSizeHeight", i9).put("density", f6).put("rotation", i10));
        } catch (JSONException unused) {
            E1.k.f();
        }
    }

    public void s(String str) {
        try {
            ((InterfaceC0306Ie) this.f9613l).b("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException unused) {
            E1.k.f();
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        switch (this.f9612k) {
            case 12:
                C0783ig c0783ig = (C0783ig) this.f9614m;
                Lq lq = c0783ig.f12519r;
                List e = c0783ig.e();
                lq.a(c0783ig.f12518q.b(c0783ig.f12516o, c0783ig.f12517p, false, (String) this.f9613l, null, e));
                return;
            case 14:
                ((C0031n) this.f9613l).w(th);
                AbstractC0257Bd.e.execute(new G4(21, (Zg) this.f9614m));
                return;
            case 16:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14460I4)).booleanValue()) {
                    A1.r.f67A.g.h("omid native display exp", th);
                    return;
                }
                return;
            case 19:
            case 20:
                return;
            case 25:
                synchronized (((Q0.j) this.f9614m)) {
                    try {
                        ((Ln) ((Q0.j) this.f9614m).f2697h).b((C1539zq) this.f9613l);
                        C1539zq a6 = ((Ln) ((Q0.j) this.f9614m).f2697h).a();
                        if (((C1539zq) this.f9613l).f15983v0) {
                            while (a6 != null) {
                                ((Q0.j) this.f9614m).r(a6);
                                a6 = ((Ln) ((Q0.j) this.f9614m).f2697h).a();
                            }
                        } else if (a6 != null) {
                            ((Q0.j) this.f9614m).r(a6);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 28:
                ((C1188rr) ((C0679g6) this.f9614m).f12243p).f14025c.g1(new C1049oj(27, (C0925lr) this.f9613l, th));
                return;
            default:
                InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f9614m;
                interfaceC1320ur.f(th);
                interfaceC1320ur.g(false);
                ((RunnableC1496yr) this.f9613l).a(interfaceC1320ur);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0402Ye
    public void y(String str, int i6, String str2, boolean z5) {
        Uj uj = (Uj) this.f9613l;
        uj.getClass();
        HashMap hashMap = new HashMap();
        hashMap.put("messageType", "htmlLoaded");
        hashMap.put("id", (String) ((Map) this.f9614m).get("id"));
        uj.f10460b.b(hashMap);
    }

    public /* synthetic */ C0339Ob(int i6, Object obj, Object obj2) {
        this.f9612k = i6;
        this.f9613l = obj;
        this.f9614m = obj2;
    }

    public C0339Ob(C0764i3 c0764i3) {
        this.f9612k = 4;
        this.f9614m = c0764i3;
        this.f9613l = new C0542d0(4, new byte[4]);
    }

    public /* synthetic */ C0339Ob(Object obj, Object obj2, int i6, boolean z5) {
        this.f9612k = i6;
        this.f9613l = obj2;
        this.f9614m = obj;
    }

    public /* synthetic */ C0339Ob(C1308uf c1308uf, Context context, String str) {
        this.f9612k = 11;
        C1518zC a6 = C1518zC.a(context);
        C1430xC c1430xC = c1308uf.f14843k0;
        C1404wn c1404wn = new C1404wn(a6, c1430xC, c1308uf.f14845l0, 5);
        C1430xC b2 = C1430xC.b(new C1139ql(c1430xC, 19));
        C1430xC b6 = C1430xC.b(GA.f8281K);
        C1430xC b7 = C1430xC.b(new C0565dg(a6, c1308uf.f14829c, c1308uf.f14862z, c1404wn, b2, b6));
        this.f9613l = C1430xC.b(new Vn(b7, b2, b6, 2));
        this.f9614m = C1430xC.b(new Pj(C1518zC.b(str), b7, a6, b2, b6, c1308uf.f14840j, c1308uf.f14800B, c1308uf.f14860x));
    }

    public /* synthetic */ C0339Ob(C1055op c1055op) {
        this.f9612k = 3;
        this.f9613l = c1055op;
        this.f9614m = new C0660fo();
    }

    @Override // com.google.android.gms.internal.ads.Vs
    /* renamed from: b, reason: collision with other method in class */
    public InterfaceC0447at mo2b() {
        C0258Be c0258Be = (C0258Be) this.f9613l;
        c0258Be.getClass();
        InterfaceC0447at mo2b = ((Vs) this.f9614m).mo2b();
        C0922lo c0922lo = new C0922lo(17, c0258Be);
        return new C1483ye(c0258Be.f7320k, mo2b, c0258Be.f7333x, c0258Be.f7334y, c0258Be, c0922lo);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0271Dd, com.google.android.gms.internal.ads.InterfaceC0881kr
    /* renamed from: b, reason: collision with other method in class */
    public void mo3b() {
        switch (this.f9612k) {
            case 7:
                com.google.android.gms.ads.internal.util.E.k("callJs > getEngine: Promise rejected");
                ((C0264Cd) this.f9613l).c(new Exception("Unable to obtain a JavascriptEngine."));
                ((C0646fa) this.f9614m).l();
                return;
            default:
                B7 b7 = (B7) ((An) this.f9613l).f7221b;
                A7 a7 = (A7) this.f9614m;
                Parcel Q5 = b7.Q();
                AbstractC1467y5.e(Q5, a7);
                b7.s2(Q5, 1);
                return;
        }
    }

    private final void g(Throwable th) {
    }

    private final void h(Throwable th) {
    }

    private final void n(Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0632f3
    public void a(C1055op c1055op, H h6, C0850k3 c0850k3) {
    }
}
