package com.google.android.gms.internal.ads;

import O.C0083p;
import W1.InterfaceC0137b;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractC0189f;
import b1.C0217d;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.internal.ads.lo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0922lo implements Y1, InterfaceC1201s3, D3, InterfaceC0137b, InterfaceC0433af, G1.c, Qv, InterfaceC1531zi, InterfaceC1029o6 {

    /* renamed from: m, reason: collision with root package name */
    public static C0922lo f13022m;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13023k;

    /* renamed from: l, reason: collision with root package name */
    public Object f13024l;

    public /* synthetic */ C0922lo(int i6, Object obj) {
        this.f13023k = i6;
        this.f13024l = obj;
    }

    @Override // W1.InterfaceC0137b
    public void O(int i6) {
        synchronized (((C0679g6) this.f13024l).f12240m) {
            C0679g6 c0679g6 = (C0679g6) this.f13024l;
            c0679g6.f12243p = null;
            c0679g6.f12240m.notifyAll();
        }
    }

    @Override // W1.InterfaceC0137b
    public void Q() {
        synchronized (((C0679g6) this.f13024l).f12240m) {
            try {
                C0679g6 c0679g6 = (C0679g6) this.f13024l;
                C0767i6 c0767i6 = (C0767i6) c0679g6.f12241n;
                if (c0767i6 != null) {
                    c0679g6.f12243p = (C0853k6) c0767i6.u();
                }
            } catch (DeadObjectException unused) {
                E1.k.f();
                C0679g6.t((C0679g6) this.f13024l);
            }
            ((C0679g6) this.f13024l).f12240m.notifyAll();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1201s3
    public void a(MessageDigest[] messageDigestArr, long j6, int i6) {
        ByteBuffer slice;
        synchronized (((ByteBuffer) this.f13024l)) {
            int i7 = (int) j6;
            ((ByteBuffer) this.f13024l).position(i7);
            ((ByteBuffer) this.f13024l).limit(i7 + i6);
            slice = ((ByteBuffer) this.f13024l).slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            slice.position(0);
            messageDigest.update(slice);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1201s3
    public long b() {
        return ((ByteBuffer) this.f13024l).capacity();
    }

    @Override // com.google.android.gms.internal.ads.Y1
    public void c(int i6, int i7, C0413a2 c0413a2, byte[] bArr) {
        boolean z5;
        C0916li a6;
        boolean z6;
        C0660fo c0660fo = (C0660fo) this.f13024l;
        c0660fo.g(i6 + i7, bArr);
        c0660fo.i(i6);
        ArrayList arrayList = new ArrayList();
        while (c0660fo.n() > 0) {
            if (c0660fo.n() >= 8) {
                z5 = true;
            } else {
                z5 = false;
            }
            K.S("Incomplete Mp4Webvtt Top Level box header found.", z5);
            int p5 = c0660fo.p() - 8;
            if (c0660fo.p() == 1987343459) {
                CharSequence charSequence = null;
                C0567di c0567di = null;
                while (p5 > 0) {
                    if (p5 >= 8) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    K.S("Incomplete vtt cue box header found.", z6);
                    int p6 = c0660fo.p();
                    int p7 = c0660fo.p();
                    int i8 = p5 - 8;
                    int i9 = p6 - 8;
                    byte[] bArr2 = c0660fo.f12171a;
                    int i10 = c0660fo.f12172b;
                    int i11 = AbstractC1230sp.f14158a;
                    String str = new String(bArr2, i10, i9, AbstractC1498yt.f15670c);
                    c0660fo.j(i9);
                    if (p7 == 1937011815) {
                        F2 f22 = new F2();
                        G2.f(str, f22);
                        c0567di = f22.a();
                    } else if (p7 == 1885436268) {
                        charSequence = G2.a(null, str.trim(), Collections.EMPTY_LIST);
                    }
                    p5 = i8 - i9;
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (c0567di != null) {
                    c0567di.f11874a = charSequence;
                    a6 = c0567di.a();
                } else {
                    F2 f23 = new F2();
                    f23.f7954c = charSequence;
                    a6 = f23.a().a();
                }
                arrayList.add(a6);
            } else {
                c0660fo.j(p5);
            }
        }
        c0413a2.mo1k(new T1(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // G1.c
    public void d(D1.g gVar) {
        switch (this.f13023k) {
            case 11:
                try {
                    ((InterfaceC0392Xa) this.f13024l).q(gVar.d());
                    return;
                } catch (RemoteException unused) {
                    E1.k.f();
                    return;
                }
            case 12:
                try {
                    ((InterfaceC0516cb) this.f13024l).q(gVar.d());
                    return;
                } catch (RemoteException unused2) {
                    E1.k.f();
                    return;
                }
            default:
                try {
                    ((InterfaceC0380Va) this.f13024l).q(gVar.d());
                    return;
                } catch (RemoteException unused3) {
                    E1.k.f();
                    return;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x02f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03b9 A[LOOP:0: B:2:0x0012->B:55:0x03b9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03d7 A[EDGE_INSN: B:56:0x03d7->B:57:0x03d7 BREAK  A[LOOP:0: B:2:0x0012->B:55:0x03b9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0313  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public G3 f(I3 i32) {
        String str;
        C1199s1 c1199s1;
        byte[] bArr;
        C0339Ob c0339Ob;
        String str2;
        int i6;
        int i7;
        char c6;
        Map map;
        boolean z5;
        byte[] bArr2;
        Object obj;
        O3 o32;
        T3 t32;
        S3 s32;
        byte[] bArr3;
        byte[] i8;
        T3 t33;
        C0083p c0083p = i32.f8702v;
        String str3 = i32.f8693m;
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            try {
                C1421x3 c1421x3 = i32.f8700t;
                if (c1421x3 == null) {
                    map = Collections.EMPTY_MAP;
                    c6 = 2;
                } else {
                    HashMap hashMap = new HashMap();
                    c6 = 2;
                    String str4 = c1421x3.f15267b;
                    if (str4 != null) {
                        hashMap.put("If-None-Match", str4);
                    }
                    long j6 = c1421x3.f15269d;
                    if (j6 > 0) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                        hashMap.put("If-Modified-Since", simpleDateFormat.format(new Date(j6)));
                    }
                    map = hashMap;
                }
                try {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.putAll(map);
                    hashMap2.putAll(i32.c());
                    URL url = new URL(str3);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
                    int i9 = c0083p.f2280a;
                    httpURLConnection.setConnectTimeout(i9);
                    httpURLConnection.setReadTimeout(i9);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setDoInput(true);
                    "https".equals(url.getProtocol());
                    try {
                        for (String str5 : hashMap2.keySet()) {
                            httpURLConnection.setRequestProperty(str5, (String) hashMap2.get(str5));
                        }
                        if (i32.f8692l != 0) {
                            httpURLConnection.setRequestMethod("POST");
                            byte[] m5 = i32.m();
                            if (m5 != null) {
                                httpURLConnection.setDoOutput(true);
                                if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
                                    httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                                }
                                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                                dataOutputStream.write(m5);
                                dataOutputStream.close();
                            }
                        } else {
                            httpURLConnection.setRequestMethod("GET");
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode != -1) {
                            if ((responseCode < 100 || responseCode >= 200) && responseCode != 204 && responseCode != 304) {
                                try {
                                    c1199s1 = new C1199s1(responseCode, K.l(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new S3(httpURLConnection));
                                } catch (Throwable th) {
                                    th = th;
                                    str = str3;
                                    z5 = true;
                                    if (!z5) {
                                        try {
                                            httpURLConnection.disconnect();
                                        } catch (IOException e) {
                                            e = e;
                                            c1199s1 = null;
                                            bArr = null;
                                            if (!(e instanceof SocketTimeoutException)) {
                                                c0339Ob = new C0339Ob(5, "socket", new Exception());
                                            } else if (!(e instanceof MalformedURLException)) {
                                                if (c1199s1 != null) {
                                                    int i10 = c1199s1.f14058a;
                                                    N3.b("Unexpected response code %d for %s", Integer.valueOf(i10), str);
                                                    if (bArr != null) {
                                                        List<B3> unmodifiableList = Collections.unmodifiableList((ArrayList) c1199s1.f14060c);
                                                        SystemClock.elapsedRealtime();
                                                        if (unmodifiableList != null) {
                                                            if (unmodifiableList.isEmpty()) {
                                                                Map map2 = Collections.EMPTY_MAP;
                                                            } else {
                                                                TreeMap treeMap = new TreeMap(comparator);
                                                                for (B3 b32 : unmodifiableList) {
                                                                    treeMap.put(b32.f7288a, b32.f7289b);
                                                                }
                                                            }
                                                        }
                                                        if (unmodifiableList != null) {
                                                            Collections.unmodifiableList(unmodifiableList);
                                                        }
                                                        if (i10 != 401 && i10 != 403) {
                                                            if (i10 >= 400 && i10 <= 499) {
                                                                throw new Exception();
                                                            }
                                                            throw new Exception();
                                                        }
                                                        c0339Ob = new C0339Ob(5, "auth", new Exception());
                                                    } else {
                                                        c0339Ob = new C0339Ob(5, "network", new Exception());
                                                    }
                                                } else {
                                                    throw new Exception(e);
                                                }
                                            } else {
                                                throw new RuntimeException("Bad URL ".concat(String.valueOf(str)), e);
                                            }
                                            str2 = (String) c0339Ob.f9613l;
                                            i6 = c0083p.f2280a;
                                            try {
                                                K3 k32 = (K3) c0339Ob.f9614m;
                                                i7 = c0083p.f2281b + 1;
                                                c0083p.f2281b = i7;
                                                c0083p.f2280a = i6 + i6;
                                                if (i7 > 1) {
                                                    i32.d(str2 + "-retry [timeout=" + i6 + "]");
                                                    str3 = str;
                                                } else {
                                                    throw k32;
                                                }
                                            } catch (K3 e4) {
                                                i32.d(str2 + "-timeout-giveup [timeout=" + i6 + "]");
                                                throw e4;
                                            }
                                        }
                                    }
                                    throw th;
                                    break;
                                }
                            } else {
                                c1199s1 = new C1199s1(responseCode, K.l(httpURLConnection.getHeaderFields()), -1, null);
                                httpURLConnection.disconnect();
                            }
                            try {
                                int i11 = c1199s1.f14058a;
                                List unmodifiableList2 = Collections.unmodifiableList((ArrayList) c1199s1.f14060c);
                                if (i11 == 304) {
                                    SystemClock.elapsedRealtime();
                                    C1421x3 c1421x32 = i32.f8700t;
                                    if (c1421x32 == null) {
                                        try {
                                            return new G3(304, null, true, unmodifiableList2);
                                        } catch (IOException e6) {
                                            e = e6;
                                            str = str3;
                                            bArr = null;
                                            if (!(e instanceof SocketTimeoutException)) {
                                            }
                                            str2 = (String) c0339Ob.f9613l;
                                            i6 = c0083p.f2280a;
                                            K3 k322 = (K3) c0339Ob.f9614m;
                                            i7 = c0083p.f2281b + 1;
                                            c0083p.f2281b = i7;
                                            c0083p.f2280a = i6 + i6;
                                            if (i7 > 1) {
                                            }
                                        }
                                    } else {
                                        TreeSet treeSet = new TreeSet(comparator);
                                        if (!unmodifiableList2.isEmpty()) {
                                            Iterator it = unmodifiableList2.iterator();
                                            while (it.hasNext()) {
                                                treeSet.add(((B3) it.next()).f7288a);
                                            }
                                        }
                                        ArrayList arrayList = new ArrayList(unmodifiableList2);
                                        List list = c1421x32.f15271h;
                                        if (list != null) {
                                            if (!list.isEmpty()) {
                                                for (B3 b33 : c1421x32.f15271h) {
                                                    if (!treeSet.contains(b33.f7288a)) {
                                                        arrayList.add(b33);
                                                    }
                                                }
                                            }
                                        } else if (!c1421x32.g.isEmpty()) {
                                            for (Map.Entry entry : c1421x32.g.entrySet()) {
                                                if (!treeSet.contains(entry.getKey())) {
                                                    arrayList.add(new B3((String) entry.getKey(), (String) entry.getValue()));
                                                    treeSet = treeSet;
                                                }
                                            }
                                        }
                                        return new G3(304, c1421x32.f15266a, true, arrayList);
                                    }
                                } else {
                                    S3 s33 = (S3) c1199s1.f14061d;
                                    if (s33 == null) {
                                        s33 = null;
                                    }
                                    try {
                                        if (s33 != null) {
                                            int i12 = c1199s1.f14059b;
                                            o32 = (O3) this.f13024l;
                                            T3 t34 = new T3(o32, i12);
                                            try {
                                                i8 = o32.i(1024);
                                                str = str3;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                t32 = t34;
                                                s32 = s33;
                                                str = str3;
                                                bArr3 = null;
                                            }
                                            while (true) {
                                                try {
                                                    int read = s33.read(i8);
                                                    s32 = s33;
                                                    if (read == -1) {
                                                        break;
                                                    }
                                                    try {
                                                        t34.write(i8, 0, read);
                                                        s33 = s32;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                    }
                                                    t32 = t34;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    t32 = t34;
                                                    s32 = s33;
                                                }
                                                bArr3 = i8;
                                                try {
                                                    s32.close();
                                                    break;
                                                } catch (IOException unused) {
                                                    N3.a("Error occurred when closing InputStream", new Object[0]);
                                                }
                                            }
                                            try {
                                                byte[] byteArray = t34.toByteArray();
                                                try {
                                                    s32.close();
                                                    t33 = t34;
                                                } catch (IOException unused2) {
                                                    t33 = t34;
                                                    N3.a("Error occurred when closing InputStream", new Object[0]);
                                                }
                                                o32.f(i8);
                                                t33.close();
                                                bArr2 = byteArray;
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                        } else {
                                            str = str3;
                                            bArr2 = new byte[0];
                                        }
                                    } catch (IOException e7) {
                                        e = e7;
                                        bArr = null;
                                        if (!(e instanceof SocketTimeoutException)) {
                                        }
                                        str2 = (String) c0339Ob.f9613l;
                                        i6 = c0083p.f2280a;
                                        K3 k3222 = (K3) c0339Ob.f9614m;
                                        i7 = c0083p.f2281b + 1;
                                        c0083p.f2281b = i7;
                                        c0083p.f2280a = i6 + i6;
                                        if (i7 > 1) {
                                        }
                                    }
                                    try {
                                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                        if (!N3.f9418a) {
                                            if (elapsedRealtime2 > 3000) {
                                            }
                                            if (i11 < 200 && i11 <= 299) {
                                                SystemClock.elapsedRealtime();
                                                return new G3(i11, bArr2, false, unmodifiableList2);
                                            }
                                            throw new IOException();
                                        }
                                        Long valueOf = Long.valueOf(elapsedRealtime2);
                                        if (bArr2 != null) {
                                            obj = Integer.valueOf(bArr2.length);
                                        } else {
                                            obj = "null";
                                        }
                                        Integer valueOf2 = Integer.valueOf(i11);
                                        Integer valueOf3 = Integer.valueOf(c0083p.f2281b);
                                        Object obj2 = obj;
                                        Object[] objArr = new Object[5];
                                        objArr[0] = i32;
                                        objArr[1] = valueOf;
                                        objArr[c6] = obj2;
                                        objArr[3] = valueOf2;
                                        objArr[4] = valueOf3;
                                        N3.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
                                        if (i11 < 200) {
                                        }
                                        throw new IOException();
                                    } catch (IOException e8) {
                                        e = e8;
                                        bArr = bArr2;
                                        if (!(e instanceof SocketTimeoutException)) {
                                        }
                                        str2 = (String) c0339Ob.f9613l;
                                        i6 = c0083p.f2280a;
                                        K3 k32222 = (K3) c0339Ob.f9614m;
                                        i7 = c0083p.f2281b + 1;
                                        c0083p.f2281b = i7;
                                        c0083p.f2280a = i6 + i6;
                                        if (i7 > 1) {
                                        }
                                    }
                                }
                            } catch (IOException e9) {
                                e = e9;
                            }
                        } else {
                            str = str3;
                            try {
                                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
                                break;
                            } catch (Throwable th6) {
                                th = th6;
                                z5 = false;
                                if (!z5) {
                                }
                                throw th;
                                break;
                                break;
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        str = str3;
                    }
                } catch (IOException e10) {
                    e = e10;
                    str = str3;
                }
            } catch (IOException e11) {
                e = e11;
                str = str3;
            }
            i32.d(str2 + "-retry [timeout=" + i6 + "]");
            str3 = str;
        }
        o32.f(bArr3);
        t32.close();
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1029o6
    public void h(C0854k7 c0854k7) {
        C1160r6 c1160r6 = (C1160r6) ((C0898l7) c0854k7.f8546l).G().l();
        C0592e7 c0592e7 = (C0592e7) ((C0898l7) c0854k7.f8546l).G().y().l();
        String str = ((Bq) ((Eq) this.f13024l).f7933b.f23488l).f7398b;
        c0592e7.e();
        C0636f7.x((C0636f7) c0592e7.f8546l, str);
        c1160r6.e();
        C1204s6.x((C1204s6) c1160r6.f8546l, (C0636f7) c0592e7.b());
        c0854k7.e();
        C0898l7.B((C0898l7) c0854k7.f8546l, (C1204s6) c1160r6.b());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        switch (this.f13023k) {
            case 22:
                ((Ih) obj).p((B1.A0) this.f13024l);
                return;
            case 23:
                ((Mh) obj).p(K.G(12, ((C0743hj) this.f13024l).getMessage(), null));
                return;
            case 24:
                ((InterfaceC0610ei) obj).l(((C0523ci) this.f13024l).f11631m.f15951e0);
                return;
            case 25:
                ((InterfaceC0828ji) obj).k0((C0910lc) this.f13024l);
                return;
            default:
                ((InterfaceC1383w9) obj).G0((C1481yc) this.f13024l);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        switch (this.f13023k) {
            case 16:
                ((AtomicInteger) ((AbstractC0189f) this.f13024l).f6136l).set(1);
                return;
            case 20:
                ((C0653fh) this.f13024l).f12137f.n0(true);
                return;
            case C0898l7.zzm /* 21 */:
                ((C1266th) this.f13024l).f14315k.f();
                return;
            default:
                ((InterfaceC0306Ie) obj).a("sendMessageToNativeJs", (Map) this.f13024l);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        switch (this.f13023k) {
            case 16:
                ((AtomicInteger) ((AbstractC0189f) this.f13024l).f6136l).set(-1);
                return;
            case 20:
                ((C0653fh) this.f13024l).f12137f.n0(false);
                return;
            case C0898l7.zzm /* 21 */:
            default:
                return;
        }
    }

    public C0922lo(InterfaceC1250t8 interfaceC1250t8) {
        this.f13023k = 14;
        this.f13024l = new ArrayList();
        try {
            interfaceC1250t8.h();
        } catch (RemoteException unused) {
            E1.k.f();
        }
        try {
            ArrayList g = interfaceC1250t8.g();
            int size = g.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = g.get(i6);
                i6++;
                InterfaceC1470y8 G32 = obj instanceof IBinder ? BinderC1031o8.G3((IBinder) obj) : null;
                if (G32 != null) {
                    ((ArrayList) this.f13024l).add(new O4(G32));
                }
            }
        } catch (RemoteException unused2) {
            E1.k.f();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0433af
    /* renamed from: b */
    public void mo4b() {
        A1.r.f67A.f75j.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C0217d c0217d = (C0217d) this.f13024l;
        long j6 = c0217d.f6677k;
        Long valueOf = Long.valueOf(currentTimeMillis - j6);
        ArrayList arrayList = (ArrayList) c0217d.f6679m;
        arrayList.add(valueOf);
        com.google.android.gms.ads.internal.util.E.k("LoadNewJavascriptEngine(onEngLoaded) latency is " + String.valueOf(arrayList.get(0)) + " ms.");
        com.google.android.gms.ads.internal.util.J.f6997l.postDelayed(new X9((W4.h) c0217d.f6678l, (C0690ga) c0217d.f6680n, (V9) c0217d.f6681o, arrayList, j6, 0), (long) ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.f14564b)).intValue());
    }

    public C0922lo(int i6) {
        this.f13023k = i6;
        switch (i6) {
            case 5:
                this.f13024l = new O3(0, (byte) 0);
                return;
            case 6:
                this.f13024l = Collections.EMPTY_LIST;
                return;
            case 10:
                this.f13024l = new AtomicBoolean(false);
                return;
            case 15:
                this.f13024l = new WeakHashMap();
                return;
            default:
                this.f13024l = new C0660fo();
                return;
        }
    }

    public C0922lo(J8 j8) {
        Context context;
        this.f13023k = 8;
        this.f13024l = j8;
        try {
            context = (Context) d2.b.U2(j8.g());
        } catch (RemoteException | NullPointerException unused) {
            E1.k.f();
            context = null;
        }
        if (context != null) {
            try {
                ((J8) this.f13024l).N(new d2.b(new FrameLayout(context)));
            } catch (RemoteException unused2) {
                E1.k.f();
            }
        }
    }

    public /* synthetic */ C0922lo(C1308uf c1308uf, Context context, String str, B1.Y0 y02) {
        this.f13023k = 18;
        C1518zC a6 = C1518zC.a(context);
        C1518zC a7 = C1518zC.a(y02);
        C1518zC a8 = C1518zC.a(str);
        C1430xC b2 = C1430xC.b(new C1139ql(c1308uf.f14860x, 9));
        C1430xC b6 = C1430xC.b(new C1139ql(c1308uf.f14843k0, 19));
        this.f13024l = C1430xC.b(new C1003nh(a6, a7, a8, C1430xC.b(new C1090pg(a6, c1308uf.f14829c, c1308uf.f14862z, b2, b6, 17)), b2, b6, c1308uf.f14840j, c1308uf.f14800B, c1308uf.f14860x));
    }

    public C0922lo(ByteBuffer byteBuffer) {
        this.f13023k = 4;
        this.f13024l = byteBuffer.slice();
    }

    @Override // com.google.android.gms.internal.ads.Y1
    /* renamed from: e */
    public /* synthetic */ void mo9e() {
    }

    private final void g(Throwable th) {
    }

    private final void i(Throwable th) {
    }
}
