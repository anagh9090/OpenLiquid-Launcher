package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toolbar;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import m3.C1956d;

/* renamed from: com.google.android.gms.internal.ads.We, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0390We extends WebViewClient implements InterfaceC0005a, Ri {

    /* renamed from: P, reason: collision with root package name */
    public static final /* synthetic */ int f10804P = 0;

    /* renamed from: A, reason: collision with root package name */
    public boolean f10805A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f10806B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f10807C;

    /* renamed from: D, reason: collision with root package name */
    public D1.a f10808D;

    /* renamed from: E, reason: collision with root package name */
    public C1260tb f10809E;

    /* renamed from: F, reason: collision with root package name */
    public A1.a f10810F;

    /* renamed from: H, reason: collision with root package name */
    public InterfaceC0376Uc f10812H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f10813I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10814J;

    /* renamed from: K, reason: collision with root package name */
    public int f10815K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f10816L;

    /* renamed from: N, reason: collision with root package name */
    public final Vm f10818N;

    /* renamed from: O, reason: collision with root package name */
    public ViewOnAttachStateChangeListenerC0312Je f10819O;

    /* renamed from: k, reason: collision with root package name */
    public final C0354Qe f10820k;

    /* renamed from: l, reason: collision with root package name */
    public final C1073p6 f10821l;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC0005a f10824o;

    /* renamed from: p, reason: collision with root package name */
    public D1.j f10825p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC0402Ye f10826q;

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC0433af f10827r;

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC0638f9 f10828s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC0682g9 f10829t;

    /* renamed from: u, reason: collision with root package name */
    public Ri f10830u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f10831v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f10832w;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f10822m = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public final Object f10823n = new Object();

    /* renamed from: x, reason: collision with root package name */
    public int f10833x = 0;

    /* renamed from: y, reason: collision with root package name */
    public String f10834y = "";

    /* renamed from: z, reason: collision with root package name */
    public String f10835z = "";

    /* renamed from: G, reason: collision with root package name */
    public C1129qb f10811G = null;

    /* renamed from: M, reason: collision with root package name */
    public final HashSet f10817M = new HashSet(Arrays.asList(((String) B1.r.f441d.f444c.a(AbstractC1293u7.f14569b5)).split(",")));

    public C0390We(C0354Qe c0354Qe, C1073p6 c1073p6, boolean z5, C1260tb c1260tb, Vm vm) {
        this.f10821l = c1073p6;
        this.f10820k = c0354Qe;
        this.f10805A = z5;
        this.f10809E = c1260tb;
        this.f10818N = vm;
    }

    public static final boolean O(boolean z5, C0354Qe c0354Qe) {
        if (z5 && !c0354Qe.f9850k.P().b() && !c0354Qe.f9850k.E0().equals("interstitial_mb")) {
            return true;
        }
        return false;
    }

    public static WebResourceResponse w() {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14417B0)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    public final WebResourceResponse B(String str, Map map) {
        HttpURLConnection httpURLConnection;
        WebResourceResponse webResourceResponse;
        String trim;
        C0354Qe c0354Qe = this.f10820k;
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i6 = 0;
            while (true) {
                i6++;
                if (i6 <= 20) {
                    URLConnection openConnection = url.openConnection();
                    openConnection.setConnectTimeout(10000);
                    openConnection.setReadTimeout(10000);
                    for (Map.Entry entry : map.entrySet()) {
                        openConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                    if (openConnection instanceof HttpURLConnection) {
                        httpURLConnection = (HttpURLConnection) openConnection;
                        A1.r.f67A.f70c.y(c0354Qe.getContext(), c0354Qe.f9850k.f10189o.f1050k, httpURLConnection, 60000);
                        E1.j jVar = new E1.j();
                        webResourceResponse = null;
                        jVar.a(httpURLConnection, null);
                        int responseCode = httpURLConnection.getResponseCode();
                        jVar.b(httpURLConnection, responseCode);
                        if (responseCode < 300 || responseCode >= 400) {
                            break;
                        }
                        String headerField = httpURLConnection.getHeaderField("Location");
                        if (headerField != null) {
                            if (!headerField.startsWith("tel:")) {
                                URL url2 = new URL(url, headerField);
                                String protocol = url2.getProtocol();
                                if (protocol == null) {
                                    E1.k.h("Protocol is null");
                                    webResourceResponse = w();
                                    break;
                                }
                                if (!protocol.equals("http") && !protocol.equals("https")) {
                                    E1.k.h("Unsupported scheme: " + protocol);
                                    webResourceResponse = w();
                                    break;
                                }
                                E1.k.d("Redirecting to " + headerField);
                                httpURLConnection.disconnect();
                                url = url2;
                            }
                        } else {
                            throw new IOException("Missing Location header in redirect");
                        }
                    } else {
                        throw new IOException("Invalid protocol.");
                    }
                } else {
                    TrafficStats.clearThreadStatsTag();
                    throw new IOException("Too many redirects (20)");
                }
            }
            String contentType = httpURLConnection.getContentType();
            String str2 = "";
            if (TextUtils.isEmpty(contentType)) {
                trim = "";
            } else {
                trim = contentType.split(";")[0].trim();
            }
            String contentType2 = httpURLConnection.getContentType();
            if (!TextUtils.isEmpty(contentType2)) {
                String[] split = contentType2.split(";");
                if (split.length != 1) {
                    int i7 = 1;
                    while (true) {
                        if (i7 >= split.length) {
                            break;
                        }
                        if (split[i7].trim().startsWith("charset")) {
                            String[] split2 = split[i7].trim().split("=");
                            if (split2.length > 1) {
                                str2 = split2[1].trim();
                                break;
                            }
                        }
                        i7++;
                    }
                }
            }
            String str3 = str2;
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            HashMap hashMap = new HashMap(headerFields.size());
            for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                if (entry2.getKey() != null && entry2.getValue() != null && !entry2.getValue().isEmpty()) {
                    hashMap.put(entry2.getKey(), entry2.getValue().get(0));
                }
            }
            com.bumptech.glide.manager.e eVar = A1.r.f67A.e;
            int responseCode2 = httpURLConnection.getResponseCode();
            String responseMessage = httpURLConnection.getResponseMessage();
            InputStream inputStream = httpURLConnection.getInputStream();
            eVar.getClass();
            webResourceResponse = new WebResourceResponse(trim, str3, responseCode2, responseMessage, hashMap, inputStream);
            return webResourceResponse;
        } finally {
            TrafficStats.clearThreadStatsTag();
        }
    }

    public final void H(Map map, List list, String str) {
        if (com.google.android.gms.ads.internal.util.E.l()) {
            com.google.android.gms.ads.internal.util.E.k("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                com.google.android.gms.ads.internal.util.E.k("  " + str2 + ": " + ((String) map.get(str2)));
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC0944m9) it.next()).f(this.f10820k, map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K(View view, InterfaceC0376Uc interfaceC0376Uc, int i6) {
        boolean z5;
        Bitmap bitmap;
        C0364Sc c0364Sc = (C0364Sc) interfaceC0376Uc;
        boolean z6 = c0364Sc.g.f10304m;
        if (z6 && !(z5 = c0364Sc.f10146j) && i6 > 0) {
            if (z6 && !z5) {
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                Bitmap bitmap2 = null;
                if (view != null) {
                    try {
                        boolean isDrawingCacheEnabled = view.isDrawingCacheEnabled();
                        view.setDrawingCacheEnabled(true);
                        Bitmap drawingCache = view.getDrawingCache();
                        if (drawingCache != null) {
                            bitmap = Bitmap.createBitmap(drawingCache);
                        } else {
                            bitmap = null;
                        }
                        try {
                            view.setDrawingCacheEnabled(isDrawingCacheEnabled);
                        } catch (RuntimeException unused) {
                            E1.k.f();
                            if (bitmap != null) {
                            }
                            if (bitmap2 != null) {
                            }
                            if (!c0364Sc.g.f10304m) {
                            } else {
                                return;
                            }
                        }
                    } catch (RuntimeException unused2) {
                        bitmap = null;
                    }
                    if (bitmap != null) {
                        try {
                            int width = view.getWidth();
                            int height = view.getHeight();
                            if (width != 0 && height != 0) {
                                Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                                Canvas canvas = new Canvas(createBitmap);
                                view.layout(0, 0, width, height);
                                view.draw(canvas);
                                bitmap2 = createBitmap;
                            }
                            E1.k.h("Width or height of view is zero");
                        } catch (RuntimeException unused3) {
                            E1.k.f();
                        }
                    } else {
                        bitmap2 = bitmap;
                    }
                }
                if (bitmap2 != null) {
                    L.u("Failed to capture the webview bitmap.");
                } else {
                    c0364Sc.f10146j = true;
                    Rv rv = new Rv(11, c0364Sc, bitmap2);
                    if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                        rv.run();
                    } else {
                        AbstractC0257Bd.f7309a.execute(rv);
                    }
                }
            }
            if (!c0364Sc.g.f10304m && !c0364Sc.f10146j) {
                com.google.android.gms.ads.internal.util.J.f6997l.postDelayed(new RunnableC1000ne(this, view, c0364Sc, i6), 100L);
            }
        }
    }

    public final void U() {
        synchronized (this.f10823n) {
        }
    }

    public final void a(String str, InterfaceC0944m9 interfaceC0944m9) {
        synchronized (this.f10823n) {
            try {
                List list = (List) this.f10822m.get(str);
                if (list == null) {
                    list = new CopyOnWriteArrayList();
                    this.f10822m.put(str, list);
                }
                list.add(interfaceC0944m9);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a0() {
        synchronized (this.f10823n) {
        }
    }

    public final void b(boolean z5) {
        synchronized (this.f10823n) {
            this.f10807C = z5;
        }
    }

    public final void e(C0521cg c0521cg, Qm qm, Nr nr) {
        j("/click");
        if (qm != null && nr != null) {
            a("/click", new Ck(this.f10830u, c0521cg, nr, qm));
        } else {
            a("/click", new C0812j9(0, this.f10830u, c0521cg));
        }
    }

    public final void f(C0521cg c0521cg, Qm qm, C0875kl c0875kl) {
        j("/open");
        a("/open", new C1251t9(this.f10810F, this.f10811G, qm, c0875kl, c0521cg));
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0264 A[Catch: NoClassDefFoundError -> 0x001e, Exception -> 0x0021, TryCatch #13 {Exception -> 0x0021, NoClassDefFoundError -> 0x001e, blocks: (B:3:0x000e, B:5:0x0017, B:7:0x001b, B:8:0x0024, B:10:0x0034, B:13:0x003b, B:15:0x0047, B:17:0x0066, B:19:0x0080, B:21:0x0097, B:22:0x009a, B:23:0x009d, B:26:0x00b7, B:29:0x00bf, B:32:0x00cd, B:33:0x00de, B:44:0x0144, B:45:0x016c, B:48:0x02b6, B:50:0x02c8, B:52:0x02ce, B:54:0x02dc, B:81:0x020b, B:71:0x0237, B:72:0x0263, B:66:0x01be, B:107:0x00d6, B:108:0x0264, B:110:0x026e, B:112:0x0274, B:114:0x02a7), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7 A[Catch: NoClassDefFoundError -> 0x001e, Exception -> 0x0021, TRY_ENTER, TryCatch #13 {Exception -> 0x0021, NoClassDefFoundError -> 0x001e, blocks: (B:3:0x000e, B:5:0x0017, B:7:0x001b, B:8:0x0024, B:10:0x0034, B:13:0x003b, B:15:0x0047, B:17:0x0066, B:19:0x0080, B:21:0x0097, B:22:0x009a, B:23:0x009d, B:26:0x00b7, B:29:0x00bf, B:32:0x00cd, B:33:0x00de, B:44:0x0144, B:45:0x016c, B:48:0x02b6, B:50:0x02c8, B:52:0x02ce, B:54:0x02dc, B:81:0x020b, B:71:0x0237, B:72:0x0263, B:66:0x01be, B:107:0x00d6, B:108:0x0264, B:110:0x026e, B:112:0x0274, B:114:0x02a7), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02b6 A[Catch: NoClassDefFoundError -> 0x001e, Exception -> 0x0021, TryCatch #13 {Exception -> 0x0021, NoClassDefFoundError -> 0x001e, blocks: (B:3:0x000e, B:5:0x0017, B:7:0x001b, B:8:0x0024, B:10:0x0034, B:13:0x003b, B:15:0x0047, B:17:0x0066, B:19:0x0080, B:21:0x0097, B:22:0x009a, B:23:0x009d, B:26:0x00b7, B:29:0x00bf, B:32:0x00cd, B:33:0x00de, B:44:0x0144, B:45:0x016c, B:48:0x02b6, B:50:0x02c8, B:52:0x02ce, B:54:0x02dc, B:81:0x020b, B:71:0x0237, B:72:0x0263, B:66:0x01be, B:107:0x00d6, B:108:0x0264, B:110:0x026e, B:112:0x0274, B:114:0x02a7), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02ce A[Catch: NoClassDefFoundError -> 0x001e, Exception -> 0x0021, TryCatch #13 {Exception -> 0x0021, NoClassDefFoundError -> 0x001e, blocks: (B:3:0x000e, B:5:0x0017, B:7:0x001b, B:8:0x0024, B:10:0x0034, B:13:0x003b, B:15:0x0047, B:17:0x0066, B:19:0x0080, B:21:0x0097, B:22:0x009a, B:23:0x009d, B:26:0x00b7, B:29:0x00bf, B:32:0x00cd, B:33:0x00de, B:44:0x0144, B:45:0x016c, B:48:0x02b6, B:50:0x02c8, B:52:0x02ce, B:54:0x02dc, B:81:0x020b, B:71:0x0237, B:72:0x0263, B:66:0x01be, B:107:0x00d6, B:108:0x0264, B:110:0x026e, B:112:0x0274, B:114:0x02a7), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01fe A[Catch: all -> 0x0206, TryCatch #1 {all -> 0x0206, blocks: (B:77:0x01ec, B:79:0x01fe, B:80:0x0208), top: B:76:0x01ec }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WebResourceResponse f0(String str, Map map) {
        WebResourceResponse webResourceResponse;
        int i6;
        C1161r7 c1161r7;
        B1.r rVar;
        InputStream inputStream;
        InputStream c6;
        Long l2;
        Throwable th;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        String str2;
        C0354Qe c0354Qe = this.f10820k;
        try {
            HashMap hashMap = new HashMap();
            ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
            ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se2 = c0354Qe.f9850k;
            C1539zq c1539zq = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10194t;
            if (c1539zq != null) {
                hashMap = c1539zq.f15985w0;
            }
            String B5 = K.B(str, c0354Qe.getContext(), this.f10816L, hashMap);
            if (!B5.equals(str)) {
                return B(B5, map);
            }
            C0809j6 b2 = C0809j6.b(Uri.parse(str));
            if (b2 != null) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("Access-Control-Allow-Origin", "*");
                Uri parse = Uri.parse(str);
                webResourceResponse = null;
                if (parse.getQueryParameterNames().contains("range")) {
                    List v5 = Cl.q(new C1454xt('-')).v(parse.getQueryParameter("range"));
                    if (v5.size() == 2) {
                        int parseInt = Integer.parseInt((String) v5.get(0));
                        int parseInt2 = Integer.parseInt((String) v5.get(1)) + 1;
                        if (parseInt > 0) {
                            b2.f12601r = parseInt;
                        }
                        i6 = parseInt2 - parseInt;
                        c1161r7 = AbstractC1293u7.f14504Q3;
                        rVar = B1.r.f441d;
                        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                            String s4 = viewTreeObserverOnGlobalLayoutListenerC0366Se2.s();
                            if (s4 == null) {
                                s4 = "";
                            }
                            b2.f12602s = s4;
                            b2.f12603t = viewTreeObserverOnGlobalLayoutListenerC0366Se2.c();
                            boolean z9 = b2.f12600q;
                            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                            if (z9) {
                                l2 = (Long) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14515S3);
                            } else {
                                l2 = (Long) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14509R3);
                            }
                            long longValue = l2.longValue();
                            A1.r rVar2 = A1.r.f67A;
                            rVar2.f75j.getClass();
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            C0897l6 k5 = C1110q.k(c0354Qe.getContext(), b2);
                            try {
                                C0985n6 c0985n6 = (C0985n6) k5.f7474k.get(longValue, TimeUnit.MILLISECONDS);
                                try {
                                    try {
                                        hashMap2.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(c0985n6.f13226b));
                                        hashMap2.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(c0985n6.f13227c));
                                        hashMap2.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(c0985n6.e));
                                        hashMap2.put("X-Afma-Gcache-CachedBytes", Long.toString(c0985n6.f13228d));
                                        InputStream inputStream2 = c0985n6.f13225a;
                                        if (i6 != -1) {
                                            long j6 = i6;
                                            try {
                                                int i7 = Zu.f11270a;
                                                c6 = new Q3(inputStream2, j6);
                                            } catch (InterruptedException e) {
                                                e = e;
                                                c6 = inputStream2;
                                                z8 = true;
                                                z7 = true;
                                                try {
                                                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14532V3)).booleanValue()) {
                                                        A1.r.f67A.g.i("AdWebViewClient.interceptRequest.gcache", e);
                                                    }
                                                    k5.cancel(z8);
                                                    Thread.currentThread().interrupt();
                                                    A1.r.f67A.f75j.getClass();
                                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                                    com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, z7, elapsedRealtime2, 2));
                                                    str2 = "Cache connection took " + elapsedRealtime2 + "ms";
                                                    com.google.android.gms.ads.internal.util.E.k(str2);
                                                    inputStream = c6;
                                                    if (inputStream != null) {
                                                    }
                                                    if (!E1.j.c()) {
                                                    }
                                                    return webResourceResponse;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    z5 = z7;
                                                    th = th;
                                                    A1.r.f67A.f75j.getClass();
                                                    long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                                    com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, z5, elapsedRealtime3, 2));
                                                    com.google.android.gms.ads.internal.util.E.k("Cache connection took " + elapsedRealtime3 + "ms");
                                                    throw th;
                                                }
                                            } catch (ExecutionException e4) {
                                                e = e4;
                                                c6 = inputStream2;
                                                z6 = true;
                                                z7 = true;
                                                try {
                                                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14532V3)).booleanValue()) {
                                                    }
                                                    k5.cancel(z6);
                                                    A1.r.f67A.f75j.getClass();
                                                    long elapsedRealtime4 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                                    com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, z7, elapsedRealtime4, 2));
                                                    str2 = "Cache connection took " + elapsedRealtime4 + "ms";
                                                    com.google.android.gms.ads.internal.util.E.k(str2);
                                                    inputStream = c6;
                                                    if (inputStream != null) {
                                                    }
                                                    if (!E1.j.c()) {
                                                    }
                                                    return webResourceResponse;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    z5 = z7;
                                                    th = th;
                                                    A1.r.f67A.f75j.getClass();
                                                    long elapsedRealtime32 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                                    com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, z5, elapsedRealtime32, 2));
                                                    com.google.android.gms.ads.internal.util.E.k("Cache connection took " + elapsedRealtime32 + "ms");
                                                    throw th;
                                                }
                                            } catch (TimeoutException e6) {
                                                e = e6;
                                                c6 = inputStream2;
                                                z6 = true;
                                                z7 = true;
                                                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14532V3)).booleanValue()) {
                                                }
                                                k5.cancel(z6);
                                                A1.r.f67A.f75j.getClass();
                                                long elapsedRealtime42 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                                com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, z7, elapsedRealtime42, 2));
                                                str2 = "Cache connection took " + elapsedRealtime42 + "ms";
                                                com.google.android.gms.ads.internal.util.E.k(str2);
                                                inputStream = c6;
                                                if (inputStream != null) {
                                                }
                                                if (!E1.j.c()) {
                                                }
                                                return webResourceResponse;
                                            }
                                        } else {
                                            c6 = inputStream2;
                                        }
                                        rVar2.f75j.getClass();
                                        long elapsedRealtime5 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, true, elapsedRealtime5, 2));
                                        str2 = "Cache connection took " + elapsedRealtime5 + "ms";
                                    } catch (Throwable th4) {
                                        th = th4;
                                        z5 = true;
                                        th = th;
                                        A1.r.f67A.f75j.getClass();
                                        long elapsedRealtime322 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, z5, elapsedRealtime322, 2));
                                        com.google.android.gms.ads.internal.util.E.k("Cache connection took " + elapsedRealtime322 + "ms");
                                        throw th;
                                    }
                                } catch (InterruptedException e7) {
                                    e = e7;
                                    z8 = true;
                                    c6 = null;
                                } catch (ExecutionException e8) {
                                    e = e8;
                                    z6 = true;
                                    c6 = null;
                                    z7 = true;
                                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14532V3)).booleanValue()) {
                                        A1.r.f67A.g.i("AdWebViewClient.interceptRequest.gcache", e);
                                    }
                                    k5.cancel(z6);
                                    A1.r.f67A.f75j.getClass();
                                    long elapsedRealtime422 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                    com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, z7, elapsedRealtime422, 2));
                                    str2 = "Cache connection took " + elapsedRealtime422 + "ms";
                                    com.google.android.gms.ads.internal.util.E.k(str2);
                                    inputStream = c6;
                                    if (inputStream != null) {
                                    }
                                    if (!E1.j.c()) {
                                    }
                                    return webResourceResponse;
                                } catch (TimeoutException e9) {
                                    e = e9;
                                    z6 = true;
                                    c6 = null;
                                    z7 = true;
                                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14532V3)).booleanValue()) {
                                    }
                                    k5.cancel(z6);
                                    A1.r.f67A.f75j.getClass();
                                    long elapsedRealtime4222 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                    com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, z7, elapsedRealtime4222, 2));
                                    str2 = "Cache connection took " + elapsedRealtime4222 + "ms";
                                    com.google.android.gms.ads.internal.util.E.k(str2);
                                    inputStream = c6;
                                    if (inputStream != null) {
                                    }
                                    if (!E1.j.c()) {
                                    }
                                    return webResourceResponse;
                                }
                            } catch (InterruptedException e10) {
                                e = e10;
                                z8 = true;
                                c6 = null;
                                z7 = false;
                            } catch (ExecutionException e11) {
                                e = e11;
                                z6 = true;
                                c6 = null;
                                z7 = false;
                                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14532V3)).booleanValue()) {
                                }
                                k5.cancel(z6);
                                A1.r.f67A.f75j.getClass();
                                long elapsedRealtime42222 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, z7, elapsedRealtime42222, 2));
                                str2 = "Cache connection took " + elapsedRealtime42222 + "ms";
                                com.google.android.gms.ads.internal.util.E.k(str2);
                                inputStream = c6;
                                if (inputStream != null) {
                                }
                                if (!E1.j.c()) {
                                }
                                return webResourceResponse;
                            } catch (TimeoutException e12) {
                                e = e12;
                                z6 = true;
                                c6 = null;
                                z7 = false;
                                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14532V3)).booleanValue()) {
                                }
                                k5.cancel(z6);
                                A1.r.f67A.f75j.getClass();
                                long elapsedRealtime422222 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, z7, elapsedRealtime422222, 2));
                                str2 = "Cache connection took " + elapsedRealtime422222 + "ms";
                                com.google.android.gms.ads.internal.util.E.k(str2);
                                inputStream = c6;
                                if (inputStream != null) {
                                }
                                if (!E1.j.c()) {
                                }
                                return webResourceResponse;
                            } catch (Throwable th5) {
                                th = th5;
                                z5 = false;
                                A1.r.f67A.f75j.getClass();
                                long elapsedRealtime3222 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0432ae(this, z5, elapsedRealtime3222, 2));
                                com.google.android.gms.ads.internal.util.E.k("Cache connection took " + elapsedRealtime3222 + "ms");
                                throw th;
                            }
                            com.google.android.gms.ads.internal.util.E.k(str2);
                        } else {
                            C0723h6 d6 = A1.r.f67A.f74i.d(b2);
                            if (d6 != null && d6.e()) {
                                hashMap2.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(d6.d()));
                                hashMap2.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(d6.g()));
                                hashMap2.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(d6.f()));
                                hashMap2.put("X-Afma-Gcache-CachedBytes", Long.toString(d6.b()));
                                c6 = d6.c();
                                if (i6 != -1) {
                                    int i8 = Zu.f11270a;
                                    inputStream = new Q3(c6, i6);
                                }
                            } else {
                                inputStream = null;
                            }
                            if (inputStream != null) {
                                return new WebResourceResponse("", "", 200, "OK", hashMap2, inputStream);
                            }
                        }
                        inputStream = c6;
                        if (inputStream != null) {
                        }
                    }
                }
                i6 = -1;
                c1161r7 = AbstractC1293u7.f14504Q3;
                rVar = B1.r.f441d;
                if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                }
                inputStream = c6;
                if (inputStream != null) {
                }
            } else {
                webResourceResponse = null;
            }
            if (!E1.j.c() && ((Boolean) R7.f9954b.t()).booleanValue()) {
                return B(str, map);
            }
            return webResourceResponse;
        } catch (Exception e13) {
            e = e13;
            A1.r.f67A.g.i("AdWebViewClient.interceptRequest", e);
            return w();
        } catch (NoClassDefFoundError e14) {
            e = e14;
            A1.r.f67A.g.i("AdWebViewClient.interceptRequest", e);
            return w();
        }
    }

    public final void j(String str) {
        synchronized (this.f10823n) {
            try {
                List list = (List) this.f10822m.get(str);
                if (list == null) {
                    return;
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void j0() {
        Ri ri = this.f10830u;
        if (ri != null) {
            ri.j0();
        }
    }

    public final boolean k() {
        boolean z5;
        synchronized (this.f10823n) {
            z5 = this.f10807C;
        }
        return z5;
    }

    public final void k0() {
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se;
        C1049oj c1049oj;
        InterfaceC0402Ye interfaceC0402Ye = this.f10826q;
        C0354Qe c0354Qe = this.f10820k;
        if (interfaceC0402Ye != null && ((this.f10813I && this.f10815K <= 0) || this.f10814J || this.f10832w)) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14446G1)).booleanValue() && (c1049oj = (viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k).f10173V) != null) {
                L.s((C1513z7) c1049oj.f13420m, viewTreeObserverOnGlobalLayoutListenerC0366Se.f10171T, "awfllc");
            }
            InterfaceC0402Ye interfaceC0402Ye2 = this.f10826q;
            boolean z5 = false;
            if (!this.f10814J && !this.f10832w) {
                z5 = true;
            }
            interfaceC0402Ye2.y(this.f10834y, this.f10833x, this.f10835z, z5);
            this.f10826q = null;
        }
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se2 = c0354Qe.f9850k;
        if (viewTreeObserverOnGlobalLayoutListenerC0366Se2.f10172U == null) {
            C1049oj c1049oj2 = viewTreeObserverOnGlobalLayoutListenerC0366Se2.f10173V;
            c1049oj2.getClass();
            C1425x7 d6 = C1513z7.d();
            viewTreeObserverOnGlobalLayoutListenerC0366Se2.f10172U = d6;
            ((HashMap) c1049oj2.f13419l).put("native:view_load", d6);
        }
    }

    public final boolean l() {
        boolean z5;
        synchronized (this.f10823n) {
            z5 = this.f10805A;
        }
        return z5;
    }

    public final void n0() {
        InterfaceC0376Uc interfaceC0376Uc = this.f10812H;
        if (interfaceC0376Uc != null) {
            ((C0364Sc) interfaceC0376Uc).b();
            this.f10812H = null;
        }
        ViewOnAttachStateChangeListenerC0312Je viewOnAttachStateChangeListenerC0312Je = this.f10819O;
        if (viewOnAttachStateChangeListenerC0312Je != null) {
            this.f10820k.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0312Je);
        }
        synchronized (this.f10823n) {
            try {
                this.f10822m.clear();
                this.f10824o = null;
                this.f10825p = null;
                this.f10826q = null;
                this.f10827r = null;
                this.f10828s = null;
                this.f10829t = null;
                this.f10831v = false;
                this.f10805A = false;
                this.f10806B = false;
                this.f10808D = null;
                this.f10810F = null;
                this.f10809E = null;
                C1129qb c1129qb = this.f10811G;
                if (c1129qb != null) {
                    c1129qb.t(true);
                    this.f10811G = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.E.k("Loading resource: ".concat(String.valueOf(str)));
        Uri parse = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(parse.getScheme()) && "mobileads.google.com".equalsIgnoreCase(parse.getHost())) {
            q0(parse);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Toolbar toolbar;
        synchronized (this.f10823n) {
            try {
                if (this.f10820k.f9850k.N()) {
                    com.google.android.gms.ads.internal.util.E.k("Blank page loaded, 1...");
                    this.f10820k.p();
                    return;
                }
                this.f10813I = true;
                InterfaceC0433af interfaceC0433af = this.f10827r;
                if (interfaceC0433af != null) {
                    interfaceC0433af.mo4b();
                    this.f10827r = null;
                }
                k0();
                if (this.f10820k.f9850k.Z() != null) {
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Sa)).booleanValue() && (toolbar = this.f10820k.f9850k.Z().f829F) != null) {
                        toolbar.setSubtitle(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i6, String str, String str2) {
        this.f10832w = true;
        this.f10833x = i6;
        this.f10834y = str;
        this.f10835z = str2;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        final boolean didCrash;
        final int rendererPriorityAtExit;
        didCrash = renderProcessGoneDetail.didCrash();
        rendererPriorityAtExit = renderProcessGoneDetail.rendererPriorityAtExit();
        C0354Qe c0354Qe = this.f10820k;
        if (c0354Qe.f9852m.compareAndSet(false, true)) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14428D0)).booleanValue()) {
                return false;
            }
            ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
            if (viewTreeObserverOnGlobalLayoutListenerC0366Se.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewTreeObserverOnGlobalLayoutListenerC0366Se.getParent()).removeView(viewTreeObserverOnGlobalLayoutListenerC0366Se);
            }
            viewTreeObserverOnGlobalLayoutListenerC0366Se.destroy();
            InterfaceC1029o6 interfaceC1029o6 = new InterfaceC1029o6() { // from class: com.google.android.gms.internal.ads.Re
                @Override // com.google.android.gms.internal.ads.InterfaceC1029o6
                public final void h(C0854k7 c0854k7) {
                    int i6 = ViewTreeObserverOnGlobalLayoutListenerC0366Se.f10151l0;
                    Z6 x2 = C0418a7.x();
                    boolean y5 = ((C0418a7) x2.f8546l).y();
                    boolean z5 = didCrash;
                    if (y5 != z5) {
                        x2.e();
                        C0418a7.z((C0418a7) x2.f8546l, z5);
                    }
                    x2.e();
                    C0418a7.A((C0418a7) x2.f8546l, rendererPriorityAtExit);
                    C0418a7 c0418a7 = (C0418a7) x2.b();
                    c0854k7.e();
                    C0898l7.F((C0898l7) c0854k7.f8546l, c0418a7);
                }
            };
            C1073p6 c1073p6 = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10183j0;
            c1073p6.a(interfaceC1029o6);
            c1073p6.b(10003);
        }
        return true;
    }

    public final boolean p() {
        boolean z5;
        synchronized (this.f10823n) {
            z5 = this.f10806B;
        }
        return z5;
    }

    public final void q0(Uri uri) {
        String str;
        com.google.android.gms.ads.internal.util.E.k("Received GMSG: ".concat(String.valueOf(uri)));
        HashMap hashMap = this.f10822m;
        String path = uri.getPath();
        List list = (List) hashMap.get(path);
        if (path != null && list != null) {
            String encodedQuery = uri.getEncodedQuery();
            C1161r7 c1161r7 = AbstractC1293u7.f14563a5;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && this.f10817M.contains(path) && encodedQuery != null) {
                if (encodedQuery.length() >= ((Integer) rVar.f444c.a(AbstractC1293u7.f14576c5)).intValue()) {
                    com.google.android.gms.ads.internal.util.E.k("Parsing gmsg query params on BG thread: ".concat(path));
                    com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                    j6.getClass();
                    RunnableFutureC0668fw runnableFutureC0668fw = new RunnableFutureC0668fw(new A1.n(4, uri));
                    j6.f7006k.execute(runnableFutureC0668fw);
                    C1956d c1956d = new C1956d(this, list, path, uri, 5);
                    runnableFutureC0668fw.a(new Rv(0, runnableFutureC0668fw, c1956d), AbstractC0257Bd.e);
                    return;
                }
            }
            com.google.android.gms.ads.internal.util.J j7 = A1.r.f67A.f70c;
            H(com.google.android.gms.ads.internal.util.J.l(uri), list, path);
            return;
        }
        com.google.android.gms.ads.internal.util.E.k("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.b6)).booleanValue() && A1.r.f67A.g.c() != null) {
            if (path != null && path.length() >= 2) {
                str = path.substring(1);
            } else {
                str = "null";
            }
            AbstractC0257Bd.f7309a.execute(new G4(15, str));
        }
    }

    public final void r(InterfaceC0005a interfaceC0005a, InterfaceC0638f9 interfaceC0638f9, D1.j jVar, InterfaceC0682g9 interfaceC0682g9, D1.a aVar, boolean z5, C1076p9 c1076p9, A1.a aVar2, Yi yi, InterfaceC0376Uc interfaceC0376Uc, Qm qm, Nr nr, C0875kl c0875kl, C0988n9 c0988n9, Ri ri, C0594e9 c0594e9, C0594e9 c0594e92, C0988n9 c0988n92, C0521cg c0521cg) {
        C1539zq c1539zq;
        C0354Qe c0354Qe = this.f10820k;
        A1.a aVar3 = aVar2 == null ? new A1.a(c0354Qe.getContext(), interfaceC0376Uc) : aVar2;
        this.f10811G = new C1129qb(c0354Qe, yi);
        this.f10812H = interfaceC0376Uc;
        C1161r7 c1161r7 = AbstractC1293u7.f14456I0;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            a("/adMetadata", new C0594e9(0, interfaceC0638f9));
        }
        if (interfaceC0682g9 != null) {
            a("/appEvent", new C0594e9(1, interfaceC0682g9));
        }
        a("/backButton", AbstractC0900l9.f12899j);
        a("/refresh", AbstractC0900l9.f12900k);
        a("/canOpenApp", AbstractC0900l9.f12893b);
        a("/canOpenURLs", AbstractC0900l9.f12892a);
        a("/canOpenIntents", AbstractC0900l9.f12894c);
        a("/close", AbstractC0900l9.f12895d);
        a("/customClose", AbstractC0900l9.e);
        a("/instrument", AbstractC0900l9.f12903n);
        a("/delayPageLoaded", AbstractC0900l9.f12905p);
        a("/delayPageClosed", AbstractC0900l9.f12906q);
        a("/getLocationInfo", AbstractC0900l9.f12907r);
        a("/log", AbstractC0900l9.g);
        a("/mraid", new C1120q9(aVar3, this.f10811G, yi));
        C1260tb c1260tb = this.f10809E;
        if (c1260tb != null) {
            a("/mraidLoaded", c1260tb);
        }
        A1.a aVar4 = aVar3;
        a("/open", new C1251t9(aVar4, this.f10811G, qm, c0875kl, c0521cg));
        a("/precache", new C0726h9(27));
        a("/touch", AbstractC0900l9.f12898i);
        a("/video", AbstractC0900l9.f12901l);
        a("/videoMeta", AbstractC0900l9.f12902m);
        if (qm != null && nr != null) {
            a("/click", new Ck(ri, c0521cg, nr, qm));
            a("/httpTrack", new C0812j9(5, nr, qm));
        } else {
            a("/click", new C0812j9(0, ri, c0521cg));
            a("/httpTrack", AbstractC0900l9.f12896f);
        }
        boolean g = A1.r.f67A.f88w.g(c0354Qe.getContext());
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
        if (g) {
            HashMap hashMap = new HashMap();
            C1539zq c1539zq2 = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10194t;
            if (c1539zq2 != null) {
                hashMap = c1539zq2.f15985w0;
            }
            a("/logScionEvent", new C0812j9(1, c0354Qe.getContext(), hashMap));
        }
        if (c1076p9 != null) {
            a("/setInterstitialProperties", new C0594e9(2, c1076p9));
        }
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        if (c0988n9 != null && ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.Y7)).booleanValue()) {
            a("/inspectorNetworkExtras", c0988n9);
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.r8)).booleanValue() && c0594e9 != null) {
            a("/shareSheet", c0594e9);
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.w8)).booleanValue() && c0594e92 != null) {
            a("/inspectorOutOfContextTest", c0594e92);
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.A8)).booleanValue() && c0988n92 != null) {
            a("/inspectorStorage", c0988n92);
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.Aa)).booleanValue()) {
            a("/bindPlayStoreOverlay", AbstractC0900l9.f12910u);
            a("/presentPlayStoreOverlay", AbstractC0900l9.f12911v);
            a("/expandPlayStoreOverlay", AbstractC0900l9.f12912w);
            a("/collapsePlayStoreOverlay", AbstractC0900l9.f12913x);
            a("/closePlayStoreOverlay", AbstractC0900l9.f12914y);
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14520T2)).booleanValue()) {
            a("/setPAIDPersonalizationEnabled", AbstractC0900l9.f12889A);
            a("/resetPAID", AbstractC0900l9.f12915z);
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.Ra)).booleanValue() && (c1539zq = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10194t) != null && c1539zq.f15975r0) {
            a("/writeToLocalStorage", AbstractC0900l9.f12890B);
            a("/clearLocalStorageKeys", AbstractC0900l9.f12891C);
        }
        this.f10824o = interfaceC0005a;
        this.f10825p = jVar;
        this.f10828s = interfaceC0638f9;
        this.f10829t = interfaceC0682g9;
        this.f10808D = aVar;
        this.f10810F = aVar4;
        this.f10830u = ri;
        this.f10831v = z5;
    }

    public final void r0(int i6, int i7) {
        C1260tb c1260tb = this.f10809E;
        if (c1260tb != null) {
            c1260tb.t(i6, i7);
        }
        C1129qb c1129qb = this.f10811G;
        if (c1129qb != null) {
            synchronized (c1129qb.f13827w) {
                c1129qb.f13821q = i6;
                c1129qb.f13822r = i7;
            }
        }
    }

    public final void s0() {
        InterfaceC0376Uc interfaceC0376Uc = this.f10812H;
        if (interfaceC0376Uc != null) {
            C0354Qe c0354Qe = this.f10820k;
            ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
            WeakHashMap weakHashMap = O.S.f2213a;
            if (viewTreeObserverOnGlobalLayoutListenerC0366Se.isAttachedToWindow()) {
                K(viewTreeObserverOnGlobalLayoutListenerC0366Se, interfaceC0376Uc, 10);
                return;
            }
            ViewOnAttachStateChangeListenerC0312Je viewOnAttachStateChangeListenerC0312Je = this.f10819O;
            if (viewOnAttachStateChangeListenerC0312Je != null) {
                c0354Qe.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0312Je);
            }
            ViewOnAttachStateChangeListenerC0312Je viewOnAttachStateChangeListenerC0312Je2 = new ViewOnAttachStateChangeListenerC0312Je(this, interfaceC0376Uc);
            this.f10819O = viewOnAttachStateChangeListenerC0312Je2;
            c0354Qe.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0312Je2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String str;
        if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
            String uri = webResourceRequest.getUrl().toString();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (!(webView instanceof InterfaceC0306Ie)) {
                E1.k.h("Tried to intercept request from a WebView that wasn't an AdWebView.");
                return null;
            }
            InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) webView;
            InterfaceC0376Uc interfaceC0376Uc = this.f10812H;
            if (interfaceC0376Uc != null) {
                ((C0364Sc) interfaceC0376Uc).a(uri, requestHeaders, 1);
            }
            int i6 = Us.f10477a;
            if (!"mraid.js".equalsIgnoreCase(new File(uri).getName())) {
                if (requestHeaders == null) {
                    requestHeaders = Collections.EMPTY_MAP;
                }
                return f0(uri, requestHeaders);
            }
            if (interfaceC0306Ie.J() != null) {
                C0390We J2 = interfaceC0306Ie.J();
                synchronized (J2.f10823n) {
                    J2.f10831v = false;
                    J2.f10805A = true;
                    AbstractC0257Bd.e.execute(new G4(14, J2));
                }
            }
            if (interfaceC0306Ie.P().b()) {
                str = (String) B1.r.f441d.f444c.a(AbstractC1293u7.f14449H);
            } else if (interfaceC0306Ie.p0()) {
                str = (String) B1.r.f441d.f444c.a(AbstractC1293u7.f14444G);
            } else {
                str = (String) B1.r.f441d.f444c.a(AbstractC1293u7.f14439F);
            }
            A1.r rVar = A1.r.f67A;
            com.google.android.gms.ads.internal.util.J j6 = rVar.f70c;
            Context context = interfaceC0306Ie.getContext();
            String str2 = interfaceC0306Ie.m().f1050k;
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("User-Agent", rVar.f70c.w(context, str2));
                hashMap.put("Cache-Control", "max-stale=3600");
                new com.google.android.gms.ads.internal.util.t(context);
                com.google.android.gms.ads.internal.util.r a6 = com.google.android.gms.ads.internal.util.t.a(0, str, hashMap, null);
                String str3 = (String) a6.f7474k.get(60L, TimeUnit.SECONDS);
                if (str3 != null) {
                    return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(str3.getBytes("UTF-8")));
                }
            } catch (IOException | InterruptedException | ExecutionException | TimeoutException unused) {
                E1.k.j(5);
            }
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.E.k("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri parse = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(parse.getScheme()) && "mobileads.google.com".equalsIgnoreCase(parse.getHost())) {
            q0(parse);
            return true;
        }
        boolean z5 = this.f10831v;
        C0354Qe c0354Qe = this.f10820k;
        if (z5 && webView == c0354Qe.f9850k) {
            String scheme = parse.getScheme();
            if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                InterfaceC0005a interfaceC0005a = this.f10824o;
                if (interfaceC0005a != null) {
                    interfaceC0005a.y();
                    InterfaceC0376Uc interfaceC0376Uc = this.f10812H;
                    if (interfaceC0376Uc != null) {
                        ((C0364Sc) interfaceC0376Uc).c(str);
                    }
                    this.f10824o = null;
                }
                Ri ri = this.f10830u;
                if (ri != null) {
                    ri.j0();
                    this.f10830u = null;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        }
        if (!c0354Qe.f9850k.willNotDraw()) {
            try {
                ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
                L4 l42 = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10186l;
                Jq jq = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10187m;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Xa)).booleanValue() && jq != null) {
                    if (l42 != null && l42.c(parse)) {
                        parse = jq.a(parse, c0354Qe.getContext(), c0354Qe, c0354Qe.d());
                    }
                } else if (l42 != null && l42.c(parse)) {
                    parse = l42.a(parse, c0354Qe.getContext(), c0354Qe, c0354Qe.d());
                }
            } catch (M4 unused) {
                E1.k.h("Unable to append parameter to URL: ".concat(String.valueOf(str)));
            }
            A1.a aVar = this.f10810F;
            if (aVar != null && !aVar.b()) {
                this.f10810F.a(str);
            } else {
                t0(new D1.c("android.intent.action.VIEW", parse.toString(), null, null, null, null, null, null), true, false);
            }
            return true;
        }
        E1.k.h("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
        return true;
    }

    public final void t0(D1.c cVar, boolean z5, boolean z6) {
        boolean z7;
        boolean z8;
        InterfaceC0005a interfaceC0005a;
        D1.j jVar;
        C0354Qe c0354Qe = this.f10820k;
        boolean p02 = c0354Qe.f9850k.p0();
        boolean z9 = false;
        if (O(p02, c0354Qe) || z6) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7 || !z5) {
            z8 = p02;
            z9 = true;
        } else {
            z8 = p02;
        }
        Ri ri = null;
        if (z7) {
            interfaceC0005a = null;
        } else {
            interfaceC0005a = this.f10824o;
        }
        if (z8) {
            jVar = null;
        } else {
            jVar = this.f10825p;
        }
        D1.a aVar = this.f10808D;
        E1.a aVar2 = c0354Qe.f9850k.f10189o;
        if (!z9) {
            ri = this.f10830u;
        }
        z0(new AdOverlayInfoParcel(cVar, interfaceC0005a, jVar, aVar, aVar2, c0354Qe, ri));
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void v0() {
        Ri ri = this.f10830u;
        if (ri != null) {
            ri.v0();
        }
    }

    @Override // B1.InterfaceC0005a
    public final void y() {
        InterfaceC0005a interfaceC0005a = this.f10824o;
        if (interfaceC0005a != null) {
            interfaceC0005a.y();
        }
    }

    public final void z0(AdOverlayInfoParcel adOverlayInfoParcel) {
        D1.c cVar;
        C1129qb c1129qb = this.f10811G;
        boolean z5 = false;
        if (c1129qb != null) {
            synchronized (c1129qb.f13827w) {
                if (c1129qb.f13816D != null) {
                    z5 = true;
                }
            }
        }
        P2.e eVar = A1.r.f67A.f69b;
        P2.e.l(this.f10820k.getContext(), adOverlayInfoParcel, !z5);
        InterfaceC0376Uc interfaceC0376Uc = this.f10812H;
        if (interfaceC0376Uc != null) {
            String str = adOverlayInfoParcel.f6944v;
            if (str == null && (cVar = adOverlayInfoParcel.f6933k) != null) {
                str = cVar.f848l;
            }
            ((C0364Sc) interfaceC0376Uc).c(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return f0(str, Collections.EMPTY_MAP);
    }
}
