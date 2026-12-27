package S4;

import J0.n;
import R4.r;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final String f3159a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f3160b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f3161c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f3162d;
    public static final long e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f3163f;
    public static final n g;

    /* renamed from: h, reason: collision with root package name */
    public static final n f3164h;

    static {
        String str;
        int i6 = r.f3002a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f3159a = str;
        f3160b = R4.a.d("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i7 = r.f3002a;
        if (i7 < 2) {
            i7 = 2;
        }
        f3161c = R4.a.e("kotlinx.coroutines.scheduler.core.pool.size", i7, 8);
        f3162d = R4.a.e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 4);
        e = TimeUnit.SECONDS.toNanos(R4.a.d("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f3163f = f.f3154a;
        g = new n(0, 1);
        f3164h = new n(1, 1);
    }
}
