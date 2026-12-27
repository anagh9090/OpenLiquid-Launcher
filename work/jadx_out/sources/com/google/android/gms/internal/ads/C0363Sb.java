package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.Sb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0363Sb implements InterfaceC0369Tb, InterfaceC0786ij {

    /* renamed from: u, reason: collision with root package name */
    public static final Object f10123u = new Object();

    /* renamed from: v, reason: collision with root package name */
    public static InterfaceC0369Tb f10124v;

    /* renamed from: w, reason: collision with root package name */
    public static InterfaceC0369Tb f10125w;

    /* renamed from: x, reason: collision with root package name */
    public static InterfaceC0369Tb f10126x;

    /* renamed from: y, reason: collision with root package name */
    public static Boolean f10127y;

    /* renamed from: k, reason: collision with root package name */
    public final Context f10128k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f10129l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f10130m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f10131n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f10132o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f10133p;

    /* renamed from: q, reason: collision with root package name */
    public Object f10134q;

    /* renamed from: r, reason: collision with root package name */
    public Object f10135r;

    /* renamed from: s, reason: collision with root package name */
    public Object f10136s;

    /* renamed from: t, reason: collision with root package name */
    public Object f10137t;

    public C0363Sb(Context context, Rk rk, Iq iq, E1.a aVar, C1539zq c1539zq, C0264Cd c0264Cd, C0354Qe c0354Qe, C1076p9 c1076p9, boolean z5, Vm vm) {
        this.f10128k = context;
        this.f10130m = rk;
        this.f10131n = iq;
        this.f10133p = aVar;
        this.f10132o = c1539zq;
        this.f10134q = c0264Cd;
        this.f10135r = c0354Qe;
        this.f10136s = c1076p9;
        this.f10129l = z5;
        this.f10137t = vm;
    }

    public static InterfaceC0369Tb b(Context context) {
        synchronized (f10123u) {
            try {
                if (f10124v == null) {
                    if (l()) {
                        f10124v = new C0363Sb(context, E1.a.b());
                    } else {
                        f10124v = new C0515ca(10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f10124v;
    }

    public static InterfaceC0369Tb e(Context context, E1.a aVar) {
        synchronized (f10123u) {
            try {
                if (f10126x == null) {
                    boolean z5 = false;
                    if (((Boolean) N7.f9441c.t()).booleanValue()) {
                        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Q6)).booleanValue() || ((Boolean) N7.f9439a.t()).booleanValue()) {
                            z5 = true;
                        }
                    }
                    if (l()) {
                        C0363Sb c0363Sb = new C0363Sb(context, aVar);
                        c0363Sb.k();
                        Thread.setDefaultUncaughtExceptionHandler(new C0357Rb(c0363Sb, Thread.getDefaultUncaughtExceptionHandler(), 0));
                        f10126x = c0363Sb;
                    } else if (z5) {
                        C0363Sb c0363Sb2 = new C0363Sb(context, aVar);
                        c0363Sb2.f10129l = true;
                        c0363Sb2.k();
                        Thread.setDefaultUncaughtExceptionHandler(new C0357Rb(c0363Sb2, Thread.getDefaultUncaughtExceptionHandler(), 0));
                        f10126x = c0363Sb2;
                    } else {
                        f10126x = new C0515ca(10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f10126x;
    }

    public static InterfaceC0369Tb f(Context context) {
        synchronized (f10123u) {
            try {
                if (f10125w == null) {
                    C1161r7 c1161r7 = AbstractC1293u7.R6;
                    B1.r rVar = B1.r.f441d;
                    if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                        if (!((Boolean) rVar.f444c.a(AbstractC1293u7.Q6)).booleanValue()) {
                            f10125w = new C0363Sb(context, E1.a.b());
                        }
                    }
                    f10125w = new C0515ca(10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f10125w;
    }

    public static String g(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0079 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean l() {
        boolean z5;
        C1161r7 c1161r7 = AbstractC1293u7.Lb;
        B1.r rVar = B1.r.f441d;
        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            if (((Boolean) AbstractC0593e8.e.t()).booleanValue()) {
                if (!((Boolean) rVar.f444c.a(AbstractC1293u7.Q6)).booleanValue()) {
                    return true;
                }
            }
            return false;
        }
        synchronized (f10123u) {
            try {
                if (f10127y == null) {
                    if (C0035p.f435f.e.nextInt(100) < ((Integer) rVar.f444c.a(AbstractC1293u7.Ib)).intValue()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    f10127y = Boolean.valueOf(z5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (f10127y.booleanValue()) {
            if (!((Boolean) rVar.f444c.a(AbstractC1293u7.Q6)).booleanValue()) {
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0786ij
    public void a(boolean z5, Context context, Lh lh) {
        C1076p9 c1076p9;
        boolean z6;
        boolean z7;
        float f6;
        boolean z8;
        C0354Qe c0354Qe = (C0354Qe) this.f10135r;
        C0287Ff c0287Ff = (C0287Ff) At.c0((C0264Cd) this.f10134q);
        try {
            boolean z9 = c0354Qe.f9852m.get();
            Iq iq = (Iq) this.f10131n;
            C1539zq c1539zq = (C1539zq) this.f10132o;
            C1076p9 c1076p92 = (C1076p9) this.f10136s;
            boolean z10 = this.f10129l;
            Vm vm = null;
            if (z9) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14434E0)).booleanValue()) {
                    c0354Qe = ((Rk) this.f10130m).a(iq.e, null, null);
                    c0354Qe.K0("/reward", new C0594e9(4, (Vi) c0287Ff.f8178K.e()));
                    Si si = new Si(8, (byte) 0);
                    Qk qk = (Qk) c0287Ff.f8179L.e();
                    if (z10) {
                        c1076p9 = c1076p92;
                    } else {
                        c1076p9 = null;
                    }
                    qk.a(c0354Qe, true, c1076p9);
                    C0390We c0390We = c0354Qe.f9850k.f10198x;
                    c0390We.f10826q = new Yi(si, c0354Qe);
                    c0390We.f10827r = new C0348Pe(c0354Qe);
                    Cq cq = c1539zq.f15976s;
                    c0354Qe.H(cq.f7560b, cq.f7559a);
                }
            }
            C0354Qe c0354Qe2 = c0354Qe;
            c0354Qe2.o0(true);
            if (z10) {
                z6 = c1076p92.c(false);
            } else {
                z6 = false;
            }
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            boolean g = com.google.android.gms.ads.internal.util.J.g(this.f10128k);
            if (z10) {
                synchronized (c1076p92) {
                    z8 = c1076p92.f13517b;
                }
                z7 = z8;
            } else {
                z7 = false;
            }
            if (z10) {
                f6 = c1076p92.a();
            } else {
                f6 = 0.0f;
            }
            A1.i iVar = new A1.i(z6, g, z7, f6, z5, c1539zq.f15931O, c1539zq.f15932P);
            if (lh != null) {
                lh.c();
            }
            C0699gj c0699gj = (C0699gj) c0287Ff.f8177J.e();
            int i6 = c1539zq.f15933Q;
            Cq cq2 = c1539zq.f15976s;
            String str = cq2.f7560b;
            if (c1539zq.f15957i0) {
                vm = (Vm) this.f10137t;
            }
            P2.e.l(context, new AdOverlayInfoParcel(c0699gj, c0354Qe2, i6, (E1.a) this.f10133p, c1539zq.f15918B, iVar, str, cq2.f7559a, iq.f8778f, lh, vm), true);
        } catch (C0336Ne unused) {
            E1.k.f();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0369Tb
    public void c(String str, Throwable th) {
        if (this.f10129l) {
            return;
        }
        d(th, str, 1.0f);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0369Tb
    public void d(Throwable th, String str, float f6) {
        Throwable th2;
        boolean z5;
        Throwable th3;
        int i6;
        boolean z6;
        String str2;
        String str3;
        PackageInfo e;
        ActivityManager activityManager;
        ActivityManager.MemoryInfo memoryInfo;
        String a6;
        Context context = this.f10128k;
        if (!this.f10129l) {
            Xs xs = E1.f.f1061b;
            if (((Boolean) AbstractC0593e8.f11991f.t()).booleanValue()) {
                th2 = th;
            } else {
                LinkedList linkedList = new LinkedList();
                for (Throwable th4 = th; th4 != null; th4 = th4.getCause()) {
                    linkedList.push(th4);
                }
                th2 = null;
                while (!linkedList.isEmpty()) {
                    Throwable th5 = (Throwable) linkedList.pop();
                    StackTraceElement[] stackTrace = th5.getStackTrace();
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14547Y1)).booleanValue() && stackTrace != null && stackTrace.length == 0 && E1.f.j(th5.getClass().getName())) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new StackTraceElement(th5.getClass().getName(), "<filtered>", "<filtered>", 1));
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        if (E1.f.j(stackTraceElement.getClassName())) {
                            arrayList.add(stackTraceElement);
                            z5 = true;
                        } else {
                            String className = stackTraceElement.getClassName();
                            if (TextUtils.isEmpty(className) || (!className.startsWith("android.") && !className.startsWith("java."))) {
                                arrayList.add(new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1));
                            } else {
                                arrayList.add(stackTraceElement);
                            }
                        }
                    }
                    if (z5) {
                        if (th2 == null) {
                            th3 = new Throwable(th5.getMessage());
                        } else {
                            th3 = new Throwable(th5.getMessage(), th2);
                        }
                        th2 = th3;
                        th2.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                    }
                }
            }
            if (th2 != null) {
                String name = th.getClass().getName();
                String g = g(th);
                String str4 = "";
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.T7)).booleanValue() && (a6 = E1.f.a(g(th), "SHA-256")) != null) {
                    str4 = a6;
                }
                double d6 = f6;
                double random = Math.random();
                if (f6 > 0.0f) {
                    i6 = (int) (1.0f / f6);
                } else {
                    i6 = 1;
                }
                if (random < d6) {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        z6 = c2.b.a(context).f();
                    } catch (Throwable unused) {
                        E1.k.f();
                        z6 = false;
                    }
                    try {
                        str2 = context.getPackageName();
                    } catch (Throwable unused2) {
                        E1.k.h("Cannot obtain package name, proceeding.");
                        str2 = "unknown";
                    }
                    Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(z6)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE);
                    int i7 = Build.VERSION.SDK_INT;
                    Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("api", String.valueOf(i7));
                    String str5 = Build.MANUFACTURER;
                    String str6 = Build.MODEL;
                    if (!str6.startsWith(str5)) {
                        str6 = Up.o(str5, " ", str6);
                    }
                    Uri.Builder appendQueryParameter3 = appendQueryParameter2.appendQueryParameter("device", str6);
                    E1.a aVar = (E1.a) this.f10133p;
                    Uri.Builder appendQueryParameter4 = appendQueryParameter3.appendQueryParameter("js", aVar.f1050k).appendQueryParameter("appid", str2).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", g);
                    B1.r rVar = B1.r.f441d;
                    Uri.Builder appendQueryParameter5 = appendQueryParameter4.appendQueryParameter("eids", TextUtils.join(",", rVar.f442a.o())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "661295874").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(i6)).appendQueryParameter("pb_tm", String.valueOf(AbstractC0593e8.f11989c.t()));
                    T1.f.f3189b.getClass();
                    Uri.Builder appendQueryParameter6 = appendQueryParameter5.appendQueryParameter("gmscv", String.valueOf(T1.f.a(context)));
                    String str7 = "1";
                    if (true == aVar.f1054o) {
                        str3 = "1";
                    } else {
                        str3 = "0";
                    }
                    Uri.Builder appendQueryParameter7 = appendQueryParameter6.appendQueryParameter("lite", str3);
                    if (!TextUtils.isEmpty(str4)) {
                        appendQueryParameter7.appendQueryParameter("hash", str4);
                    }
                    C1161r7 c1161r7 = AbstractC1293u7.W6;
                    SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                    if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r7)).booleanValue()) {
                        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
                            memoryInfo = null;
                        } else {
                            memoryInfo = new ActivityManager.MemoryInfo();
                            try {
                                activityManager.getMemoryInfo(memoryInfo);
                            } catch (NullPointerException unused3) {
                                E1.k.h("Error retrieving the memory information.");
                            }
                        }
                        if (memoryInfo != null) {
                            appendQueryParameter7.appendQueryParameter("available_memory", Long.toString(memoryInfo.availMem));
                            appendQueryParameter7.appendQueryParameter("total_memory", Long.toString(memoryInfo.totalMem));
                            if (true != memoryInfo.lowMemory) {
                                str7 = "0";
                            }
                            appendQueryParameter7.appendQueryParameter("is_low_memory", str7);
                        }
                    }
                    if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.V6)).booleanValue()) {
                        String str8 = (String) this.f10135r;
                        if (!TextUtils.isEmpty(str8)) {
                            appendQueryParameter7.appendQueryParameter("countrycode", str8);
                        }
                        String str9 = (String) this.f10136s;
                        if (!TextUtils.isEmpty(str9)) {
                            appendQueryParameter7.appendQueryParameter("psv", str9);
                        }
                        if (i7 >= 26) {
                            e = WebView.getCurrentWebViewPackage();
                        } else {
                            if (context != null) {
                                try {
                                    e = c2.b.a(context).e(128, "com.android.webview");
                                } catch (PackageManager.NameNotFoundException unused4) {
                                }
                            }
                            e = null;
                        }
                        if (e != null) {
                            appendQueryParameter7.appendQueryParameter("wvvc", Integer.toString(e.versionCode));
                            appendQueryParameter7.appendQueryParameter("wvvn", e.versionName);
                            appendQueryParameter7.appendQueryParameter("wvpn", e.packageName);
                        }
                    }
                    PackageInfo packageInfo = (PackageInfo) this.f10134q;
                    if (packageInfo != null) {
                        appendQueryParameter7.appendQueryParameter("appvc", String.valueOf(packageInfo.versionCode));
                        appendQueryParameter7.appendQueryParameter("appvn", packageInfo.versionName);
                    }
                    arrayList2.add(appendQueryParameter7.toString());
                    int size = arrayList2.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList2.get(i8);
                        i8++;
                        ((ExecutorService) this.f10132o).execute(new Rv(10, new E1.m(null), (String) obj));
                    }
                }
            }
        }
    }

    public void h(Throwable th) {
        Context context;
        SharedPreferences sharedPreferences;
        if (th != null) {
            boolean z5 = false;
            boolean z6 = false;
            for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
                for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                    z5 |= E1.f.j(stackTraceElement.getClassName());
                    z6 |= C0363Sb.class.getName().equals(stackTraceElement.getClassName());
                }
            }
            if (z5 && !z6) {
                if (!this.f10129l) {
                    c("", th);
                }
                if (!((AtomicBoolean) this.f10137t).getAndSet(true) && ((Boolean) N7.f9441c.t()).booleanValue() && (sharedPreferences = (context = this.f10128k).getSharedPreferences("admob", 0)) != null) {
                    sharedPreferences.edit().putInt("crash_without_write", K.T(context, "crash_without_write") + 1).commit();
                }
            }
        }
    }

    public void i(AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfo audioDeviceInfo2;
        YD yd = (YD) this.f10135r;
        YD yd2 = null;
        if (yd == null) {
            audioDeviceInfo2 = null;
        } else {
            audioDeviceInfo2 = yd.f11037a;
        }
        if (AbstractC1230sp.c(audioDeviceInfo, audioDeviceInfo2)) {
            return;
        }
        if (audioDeviceInfo != null) {
            yd2 = new YD(audioDeviceInfo);
        }
        this.f10135r = yd2;
        j(UD.b(this.f10128k, (C0946mB) this.f10136s, yd2));
    }

    public void j(UD ud) {
        C0863kG c0863kG;
        String name;
        String name2;
        if (this.f10129l && !ud.equals((UD) this.f10134q)) {
            this.f10134q = ud;
            C1300uE c1300uE = (C1300uE) ((C1103pt) this.f10137t).f13715l;
            c1300uE.getClass();
            Looper myLooper = Looper.myLooper();
            Looper looper = c1300uE.f14746U;
            if (looper != myLooper) {
                if (looper == null) {
                    name = "null";
                } else {
                    name = looper.getThread().getName();
                }
                if (myLooper == null) {
                    name2 = "null";
                } else {
                    name2 = myLooper.getThread().getName();
                }
                throw new IllegalStateException("Current looper (" + name2 + ") is not the playback looper (" + name + ")");
            }
            if (!ud.equals(c1300uE.f14767r)) {
                c1300uE.f14767r = ud;
                C1103pt c1103pt = c1300uE.f14762m;
                if (c1103pt != null) {
                    C1388wE c1388wE = (C1388wE) c1103pt.f13715l;
                    synchronized (c1388wE.f10579k) {
                        c0863kG = c1388wE.f10539A;
                    }
                    if (c0863kG != null) {
                        c0863kG.a();
                    }
                }
            }
        }
    }

    public void k() {
        Thread thread = Looper.getMainLooper().getThread();
        if (thread == null) {
            return;
        }
        synchronized (this.f10130m) {
            ((WeakHashMap) this.f10131n).put(thread, Boolean.TRUE);
        }
        thread.setUncaughtExceptionHandler(new C0357Rb(this, thread.getUncaughtExceptionHandler(), 1));
    }

    public void m(Runnable runnable) {
        ((Handler) ((Lt) this.f10130m).mo5b()).post(new RunnableC1278tt(this, runnable, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0363Sb(Context context, E1.a aVar) {
        PackageInfo packageInfo;
        C1161r7 c1161r7;
        B1.r rVar;
        this.f10130m = new Object();
        this.f10131n = new WeakHashMap();
        this.f10132o = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        this.f10137t = new AtomicBoolean();
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f10128k = context;
        this.f10133p = aVar;
        String str = null;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.X6)).booleanValue()) {
            Xs xs = E1.f.f1061b;
            if (context != null && context.getApplicationInfo() != null) {
                try {
                    packageInfo = c2.b.a(context).e(0, context.getApplicationInfo().packageName);
                } catch (PackageManager.NameNotFoundException unused) {
                }
                this.f10134q = packageInfo;
                c1161r7 = AbstractC1293u7.V6;
                rVar = B1.r.f441d;
                this.f10135r = !((Boolean) rVar.f444c.a(c1161r7)).booleanValue() ? Locale.getDefault().getCountry() : "unknown";
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    str = "unknown";
                } else {
                    Context context2 = this.f10128k;
                    Xs xs2 = E1.f.f1061b;
                    if (context2 != null) {
                        try {
                            PackageInfo e = c2.b.a(context2).e(128, "com.android.vending");
                            if (e != null) {
                                str = Integer.toString(e.versionCode);
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                    }
                }
                this.f10136s = str;
            }
        }
        packageInfo = null;
        this.f10134q = packageInfo;
        c1161r7 = AbstractC1293u7.V6;
        rVar = B1.r.f441d;
        this.f10135r = !((Boolean) rVar.f444c.a(c1161r7)).booleanValue() ? Locale.getDefault().getCountry() : "unknown";
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
        }
        this.f10136s = str;
    }

    public C0363Sb(Context context, C1103pt c1103pt, C0946mB c0946mB, YD yd) {
        Context applicationContext = context.getApplicationContext();
        this.f10128k = applicationContext;
        this.f10137t = c1103pt;
        this.f10136s = c0946mB;
        this.f10135r = yd;
        int i6 = AbstractC1230sp.f14158a;
        Looper myLooper = Looper.myLooper();
        Handler handler = new Handler(myLooper == null ? Looper.getMainLooper() : myLooper, null);
        this.f10130m = handler;
        this.f10131n = AbstractC1230sp.f14158a >= 23 ? new WD(this) : null;
        this.f10132o = new zzol(this);
        UD ud = UD.f10401c;
        String str = AbstractC1230sp.f14160c;
        Uri uriFor = ("Amazon".equals(str) || "Xiaomi".equals(str)) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f10133p = uriFor != null ? new XD(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.android.gms.internal.ads.Nt, java.lang.Object] */
    public C0363Sb(Context context, Gw gw, Intent intent) {
        Mt mt;
        this.f10132o = new ArrayList();
        this.f10128k = context;
        this.f10131n = gw;
        this.f10135r = "OverlayDisplayService";
        this.f10133p = intent;
        C1189rs c1189rs = new C1189rs(3);
        if (c1189rs instanceof Serializable) {
            mt = new Mt(c1189rs);
        } else {
            ?? obj = new Object();
            obj.f9514k = c1189rs;
            mt = obj;
        }
        this.f10130m = mt;
        this.f10134q = new IBinder.DeathRecipient() { // from class: com.google.android.gms.internal.ads.st
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                C0363Sb c0363Sb = C0363Sb.this;
                ((Gw) c0363Sb.f10131n).d("%s : Binder has died.", (String) c0363Sb.f10135r);
                synchronized (((ArrayList) c0363Sb.f10132o)) {
                    ((ArrayList) c0363Sb.f10132o).clear();
                }
            }
        };
    }
}
