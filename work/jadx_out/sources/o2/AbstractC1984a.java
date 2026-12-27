package o2;

import T1.f;
import T1.g;
import T1.h;
import T1.i;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.luutinhit.launcherios.LauncherIOSApplication;
import e2.C1731a;
import e2.d;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: o2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1984a {

    /* renamed from: a, reason: collision with root package name */
    public static final f f23309a = f.f3189b;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f23310b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static Method f23311c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f23312d;

    public static void a(LauncherIOSApplication launcherIOSApplication) {
        Context context;
        f23309a.getClass();
        AtomicBoolean atomicBoolean = i.f3192a;
        f fVar = f.f3189b;
        int c6 = fVar.c(launcherIOSApplication, 11925000);
        if (c6 != 0) {
            if (fVar.b(c6, launcherIOSApplication, "e") == null) {
                throw new g(c6);
            }
            throw new h(c6);
        }
        synchronized (f23310b) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                context = d.c(launcherIOSApplication, d.f21281d, "com.google.android.gms.providerinstaller.dynamite").f21290a;
            } catch (C1731a e) {
                "Failed to load providerinstaller module: ".concat(String.valueOf(e.getMessage()));
                context = null;
            }
            if (context != null) {
                b(context, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
                return;
            }
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            Context a6 = i.a(launcherIOSApplication);
            if (a6 != null) {
                try {
                    if (f23312d == null) {
                        Class<?> cls = Long.TYPE;
                        f23312d = a6.getClassLoader().loadClass("com.google.android.gms.common.security.ProviderInstallerImpl").getMethod("reportRequestStats", Context.class, cls, cls);
                    }
                    f23312d.invoke(null, launcherIOSApplication, Long.valueOf(elapsedRealtime), Long.valueOf(elapsedRealtime2));
                } catch (Exception e4) {
                    "Failed to report request stats: ".concat(String.valueOf(e4.getMessage()));
                }
            }
            if (a6 != null) {
                b(a6, "com.google.android.gms.common.security.ProviderInstallerImpl");
                return;
            }
            throw new g(8);
        }
    }

    public static void b(Context context, String str) {
        String message;
        try {
            if (f23311c == null) {
                f23311c = context.getClassLoader().loadClass(str).getMethod("insertProvider", Context.class);
            }
            f23311c.invoke(null, context);
        } catch (Exception e) {
            Throwable cause = e.getCause();
            if (Log.isLoggable("ProviderInstaller", 6)) {
                if (cause == null) {
                    message = e.getMessage();
                } else {
                    message = cause.getMessage();
                }
                "Failed to install provider: ".concat(String.valueOf(message));
            }
            throw new g(8);
        }
    }
}
