package d4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import com.luutinhit.weather.network.n;
import java.util.Random;

/* renamed from: d4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1725a {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f21115a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Random f21116b = new Random();

    /* renamed from: c, reason: collision with root package name */
    public static volatile boolean f21117c = false;

    /* renamed from: d, reason: collision with root package name */
    public static volatile long f21118d = 0;
    public static volatile long e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static volatile long f21119f = 0;
    public static volatile long g = -1;

    public static void a(Context context, long j6, long j7, long j8) {
        boolean z5;
        if (j6 > 0 || j7 > 0 || j8 > 0) {
            synchronized (f21115a) {
                try {
                    d(context);
                    SharedPreferences.Editor edit = e(context).edit();
                    boolean z6 = true;
                    if (j6 > f21118d) {
                        f21118d = j6;
                        edit.putLong("cb_global_cooldown_until", j6);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j7 > e) {
                        e = j7;
                        edit.putLong("cb_vc_cooldown_until", j7);
                        z5 = true;
                    }
                    if (j8 > f21119f) {
                        f21119f = j8;
                        edit.putLong("cb_owm_cooldown_until", j8);
                    } else {
                        z6 = z5;
                    }
                    if (z6) {
                        try {
                            edit.apply();
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static boolean b(Context context) {
        d(context);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis >= f21118d) {
            if (currentTimeMillis >= e || currentTimeMillis >= f21119f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static long c() {
        return System.currentTimeMillis() + 600000 + ((long) (f21116b.nextDouble() * 300000.0d));
    }

    public static void d(Context context) {
        if (!f21117c && Looper.myLooper() != Looper.getMainLooper()) {
            synchronized (f21115a) {
                if (f21117c) {
                    return;
                }
                try {
                    SharedPreferences e4 = e(context);
                    f21118d = e4.getLong("cb_global_cooldown_until", 0L);
                    e = e4.getLong("cb_vc_cooldown_until", 0L);
                    f21119f = e4.getLong("cb_owm_cooldown_until", 0L);
                    if (e4.contains("device_refresh_jitter_ms")) {
                        g = Math.max(0L, Math.min(900000L, e4.getLong("device_refresh_jitter_ms", 0L)));
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                f21117c = true;
            }
        }
    }

    public static SharedPreferences e(Context context) {
        return context.getApplicationContext().getSharedPreferences("weather_shared_cache_meta", 0);
    }

    public static void f(Context context) {
        long j6;
        long j7;
        long j8;
        long c6 = c();
        synchronized (f21115a) {
            d(context);
            f21118d = Math.max(f21118d, c6);
            e = Math.max(e, f21118d);
            f21119f = Math.max(f21119f, f21118d);
            j6 = f21118d;
            j7 = e;
            j8 = f21119f;
            try {
                e(context).edit().putLong("cb_global_cooldown_until", j6).putLong("cb_vc_cooldown_until", j7).putLong("cb_owm_cooldown_until", j8).apply();
            } catch (Throwable unused) {
            }
        }
        n.a(context, j6, j7, j8);
    }

    public static void g(Context context) {
        long j6;
        long j7;
        long j8;
        synchronized (f21115a) {
            d(context);
            f21119f = Math.max(f21119f, c());
            j6 = f21118d;
            j7 = e;
            j8 = f21119f;
            try {
                e(context).edit().putLong("cb_owm_cooldown_until", j8).apply();
            } catch (Throwable unused) {
            }
        }
        n.a(context, j6, j7, j8);
    }

    public static void h(Context context) {
        long j6;
        long j7;
        long j8;
        synchronized (f21115a) {
            d(context);
            e = Math.max(e, c());
            j6 = f21118d;
            j7 = e;
            j8 = f21119f;
            try {
                e(context).edit().putLong("cb_vc_cooldown_until", j7).apply();
            } catch (Throwable unused) {
            }
        }
        n.a(context, j6, j7, j8);
    }
}
