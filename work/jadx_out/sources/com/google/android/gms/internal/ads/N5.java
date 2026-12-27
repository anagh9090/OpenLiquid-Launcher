package com.google.android.gms.internal.ads;

import O.C0083p;
import android.app.ActivityManager;
import android.app.Application;
import android.app.KeyguardManager;
import android.graphics.Rect;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class N5 extends Thread {

    /* renamed from: k, reason: collision with root package name */
    public boolean f9423k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f9424l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f9425m;

    /* renamed from: n, reason: collision with root package name */
    public final O3 f9426n;

    /* renamed from: o, reason: collision with root package name */
    public final int f9427o;

    /* renamed from: p, reason: collision with root package name */
    public final int f9428p;

    /* renamed from: q, reason: collision with root package name */
    public final int f9429q;

    /* renamed from: r, reason: collision with root package name */
    public final int f9430r;

    /* renamed from: s, reason: collision with root package name */
    public final int f9431s;

    /* renamed from: t, reason: collision with root package name */
    public final int f9432t;

    /* renamed from: u, reason: collision with root package name */
    public final int f9433u;

    /* renamed from: v, reason: collision with root package name */
    public final int f9434v;

    /* renamed from: w, reason: collision with root package name */
    public final String f9435w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f9436x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f9437y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f9438z;

    public N5() {
        O3 o32 = new O3(4, (byte) 0);
        this.f9423k = false;
        this.f9424l = false;
        this.f9426n = o32;
        this.f9425m = new Object();
        this.f9428p = ((Long) M7.f9288d.t()).intValue();
        this.f9429q = ((Long) M7.f9285a.t()).intValue();
        this.f9430r = ((Long) M7.e.t()).intValue();
        this.f9431s = ((Long) M7.f9287c.t()).intValue();
        C1161r7 c1161r7 = AbstractC1293u7.f14472L;
        B1.r rVar = B1.r.f441d;
        this.f9432t = ((Integer) rVar.f444c.a(c1161r7)).intValue();
        C1161r7 c1161r72 = AbstractC1293u7.f14477M;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        this.f9433u = ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).intValue();
        this.f9434v = ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14483N)).intValue();
        this.f9427o = ((Long) M7.f9289f.t()).intValue();
        this.f9435w = (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14494P);
        this.f9436x = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14500Q)).booleanValue();
        this.f9437y = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14506R)).booleanValue();
        this.f9438z = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14511S)).booleanValue();
        setName("ContentFetchTask");
    }

    public final J5 a() {
        int i6;
        O3 o32 = this.f9426n;
        boolean z5 = this.f9438z;
        synchronized (o32.f9555m) {
            try {
                J5 j52 = null;
                if (((LinkedList) o32.f9556n).isEmpty()) {
                    E1.k.d("Queue empty");
                    return null;
                }
                int i7 = 0;
                if (((LinkedList) o32.f9556n).size() >= 2) {
                    int i8 = Integer.MIN_VALUE;
                    int i9 = 0;
                    for (J5 j53 : (LinkedList) o32.f9556n) {
                        int i10 = j53.f8844n;
                        if (i10 > i8) {
                            i7 = i9;
                        }
                        if (i10 > i8) {
                            i6 = i10;
                        } else {
                            i6 = i8;
                        }
                        if (i10 > i8) {
                            j52 = j53;
                        }
                        i9++;
                        i8 = i6;
                    }
                    ((LinkedList) o32.f9556n).remove(i7);
                    return j52;
                }
                J5 j54 = (J5) ((LinkedList) o32.f9556n).get(0);
                if (z5) {
                    ((LinkedList) o32.f9556n).remove(0);
                } else {
                    j54.a();
                }
                return j54;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C0083p b(View view, J5 j52) {
        if (view != null) {
            boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
            if ((view instanceof TextView) && !(view instanceof EditText)) {
                CharSequence text = ((TextView) view).getText();
                if (!TextUtils.isEmpty(text)) {
                    j52.f(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
                    return new C0083p(1, 0);
                }
            } else {
                if ((view instanceof WebView) && !(view instanceof InterfaceC0306Ie)) {
                    WebView webView = (WebView) view;
                    synchronized (j52.g) {
                        j52.f8843m++;
                    }
                    webView.post(new RunnableC1022o(this, j52, webView, globalVisibleRect));
                    return new C0083p(0, 1);
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int i6 = 0;
                    int i7 = 0;
                    for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                        C0083p b2 = b(viewGroup.getChildAt(i8), j52);
                        i6 += b2.f2280a;
                        i7 += b2.f2281b;
                    }
                    return new C0083p(i6, i7);
                }
            }
        }
        return new C0083p(0, 0);
    }

    public final void c() {
        synchronized (this.f9425m) {
            try {
                if (this.f9423k) {
                    E1.k.d("Content hash thread already started, quitting...");
                } else {
                    this.f9423k = true;
                    start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.f9425m) {
            this.f9424l = true;
            E1.k.d("ContentFetchThread: paused, pause = true");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d4, code lost:
    
        E1.k.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c7, code lost:
    
        E1.k.f();
        A1.r.f67A.g.i("ContentFetchTask.run", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0042, code lost:
    
        if (r3.importance != 100) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0048, code lost:
    
        if (r2.inKeyguardRestrictedInputMode() != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x004a, code lost:
    
        r0 = (android.os.PowerManager) r0.getSystemService("power");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0052, code lost:
    
        if (r0 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0058, code lost:
    
        if (r0.isScreenOn() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x005a, code lost:
    
        r0 = A1.r.f67A.f72f.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0062, code lost:
    
        if (r0 != null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0064, code lost:
    
        E1.k.d("ContentFetchThread: no activity. Sleeping.");
        d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x006f, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0074, code lost:
    
        if (r0.getWindow() == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x007e, code lost:
    
        if (r0.getWindow().getDecorView() == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0080, code lost:
    
        r1 = r0.getWindow().getDecorView().findViewById(android.R.id.content);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0090, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0091, code lost:
    
        A1.r.f67A.g.i("ContentFetchTask.extractContent", r0);
        E1.k.d("Failed getting root view of activity. Content not extracted.");
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00da A[EXC_TOP_SPLITTER, LOOP:1: B:9:0x00da->B:16:0x00da, LOOP_START, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        View view;
        while (true) {
            try {
                Application i6 = A1.r.f67A.f72f.i();
                if (i6 != null) {
                    ActivityManager activityManager = (ActivityManager) i6.getSystemService("activity");
                    KeyguardManager keyguardManager = (KeyguardManager) i6.getSystemService("keyguard");
                    if (activityManager != null && keyguardManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ActivityManager.RunningAppProcessInfo next = it.next();
                            if (Process.myPid() == next.pid) {
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                A1.r.f67A.g.i("ContentFetchTask.isInForeground", th);
            }
            E1.k.d("ContentFetchTask: sleeping");
            d();
            Thread.sleep(this.f9427o * 1000);
            synchronized (this.f9425m) {
                while (this.f9424l) {
                    try {
                        E1.k.d("ContentFetchTask: waiting");
                        this.f9425m.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
        if (view != null) {
            view.post(new Rv(this, view, 4, false));
        }
        Thread.sleep(this.f9427o * 1000);
        synchronized (this.f9425m) {
        }
    }
}
