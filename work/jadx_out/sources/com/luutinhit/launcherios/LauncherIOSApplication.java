package com.luutinhit.launcherios;

import A1.o;
import O.C0075h;
import W1.w;
import android.app.Application;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Looper;
import android.support.v4.media.session.i;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.multidex.MultiDexApplication;
import com.luutinhit.launcher6.core.NativeSecurityVault;
import com.luutinhit.launcher6.leftpage.widgets.D;
import com.luutinhit.launcher6.leftpage.widgets.N;
import com.luutinhit.launcher6.leftpage.widgets.W;
import com.luutinhit.launcher6.leftpage.widgets.m0;
import com.luutinhit.weather.network.n;
import g0.AbstractC1744a;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.Thread;
import java.util.concurrent.ConcurrentHashMap;
import o2.AbstractC1984a;
import w3.AbstractC2185g;

/* loaded from: classes.dex */
public class LauncherIOSApplication extends MultiDexApplication {

    /* renamed from: l, reason: collision with root package name */
    public static volatile String f19646l;

    /* renamed from: k, reason: collision with root package name */
    public boolean f19647k;

    public static String a(Context context) {
        String str;
        String str2 = f19646l;
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            str = Application.getProcessName();
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/cmdline"));
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        str = readLine.trim();
                    }
                    bufferedReader.close();
                } finally {
                }
            } catch (Throwable unused) {
            }
        }
        if (TextUtils.isEmpty(str) && context != null) {
            str = context.getPackageName();
        }
        f19646l = str;
        return str;
    }

    public static boolean b(Context context) {
        String a6 = a(context);
        if (a6 != null && a6.endsWith(":ios_launcher")) {
            return true;
        }
        return false;
    }

    public static boolean c(Throwable th) {
        while (true) {
            if (th == null) {
                return false;
            }
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                if (!"android.os.LooperMessageSuperviser".equals(stackTraceElement.getClassName())) {
                    if ("android.os.Process".equals(stackTraceElement.getClassName()) && "getProcessGroup".equals(stackTraceElement.getMethodName())) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            th = th.getCause();
        }
    }

    public static boolean d(Throwable th) {
        while (th != null) {
            if (th instanceof IllegalStateException) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                if (stackTrace.length > 0) {
                    StackTraceElement stackTraceElement = stackTrace[0];
                    if ("android.os.MessageQueue".equals(stackTraceElement.getClassName()) && "nativePollOnce".equals(stackTraceElement.getMethodName())) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
            th = th.getCause();
        }
        return false;
    }

    @Override // androidx.multidex.MultiDexApplication, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        AbstractC1744a.d(this);
    }

    @Override // android.app.Application
    public final void onCreate() {
        boolean z5;
        super.onCreate();
        try {
            NativeSecurityVault.nativeInitSecurity(this);
        } catch (Throwable unused) {
        }
        String a6 = a(this);
        if (a6 != null && a6.endsWith(":ios_launcher")) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f19647k = z5;
        if (Build.VERSION.SDK_INT >= 28 && z5) {
            try {
                WebView.setDataDirectorySuffix("ios_launcher");
            } catch (Throwable unused2) {
            }
        }
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler(this) { // from class: com.luutinhit.launcherios.d
            /* JADX WARN: Removed duplicated region for block: B:27:0x003c  */
            /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Thread.UncaughtExceptionHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void uncaughtException(Thread thread, Throwable th) {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler2;
                String str = LauncherIOSApplication.f19646l;
                if (!LauncherIOSApplication.c(th) && !LauncherIOSApplication.d(th)) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                        return;
                    }
                    return;
                }
                thread.getName();
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    while (true) {
                        try {
                            Looper.loop();
                        } catch (Throwable th2) {
                            if (LauncherIOSApplication.c(th2)) {
                                continue;
                            } else if (!LauncherIOSApplication.d(th2)) {
                                defaultUncaughtExceptionHandler2 = Thread.getDefaultUncaughtExceptionHandler();
                                if (defaultUncaughtExceptionHandler2 == null) {
                                }
                            }
                        }
                    }
                    defaultUncaughtExceptionHandler2 = Thread.getDefaultUncaughtExceptionHandler();
                    if (defaultUncaughtExceptionHandler2 == null) {
                        defaultUncaughtExceptionHandler2.uncaughtException(Thread.currentThread(), th2);
                    }
                }
            }
        });
        if (!this.f19647k || Build.VERSION.SDK_INT < 24) {
            try {
                com.bumptech.glide.manager.d dVar = new com.bumptech.glide.manager.d(5);
                T1.f fVar = AbstractC1984a.f23309a;
                w.b("Must be called on the UI thread");
                new o(this, dVar).execute(new Void[0]);
            } catch (Throwable unused3) {
            }
        }
        if (!this.f19647k) {
            n.B(this);
        }
        i.f4775h = new C0075h(4);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        try {
            SQLiteDatabase.releaseMemory();
            com.bumptech.glide.c.b(this).a();
            if (this.f19647k) {
                AbstractC2185g.f(15);
            }
            n.L(15);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i6) {
        super.onTrimMemory(i6);
        try {
            SQLiteDatabase.releaseMemory();
        } catch (Throwable unused) {
        }
        try {
            com.bumptech.glide.c b2 = com.bumptech.glide.c.b(this);
            b2.e(i6);
            if ((!this.f19647k && i6 >= 20) || i6 >= 60 || i6 == 15) {
                b2.a();
            }
            if (this.f19647k && (i6 >= 60 || i6 == 15)) {
                N.p(i6);
                ConcurrentHashMap concurrentHashMap = W.f18798a;
                if (i6 >= 60 || i6 == 15) {
                    W.f18798a.clear();
                }
                ConcurrentHashMap concurrentHashMap2 = D.f18611a;
                if (i6 >= 60 || i6 == 15) {
                    D.f18611a.clear();
                }
                String[] strArr = m0.f18916a;
                if (i6 >= 60 || i6 == 15) {
                    m0.f18917b.clear();
                }
                AbstractC2185g.f(i6);
            }
            n.L(i6);
        } catch (Throwable unused2) {
        }
    }
}
