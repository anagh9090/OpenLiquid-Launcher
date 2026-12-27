package g1;

import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class v {
    public static final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f21476f;
    public static final File g;

    /* renamed from: h, reason: collision with root package name */
    public static volatile v f21477h;

    /* renamed from: b, reason: collision with root package name */
    public int f21479b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f21480c = true;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f21481d = new AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    public final int f21478a = 20000;

    static {
        boolean z5;
        int i6 = Build.VERSION.SDK_INT;
        boolean z6 = false;
        if (i6 < 29) {
            z5 = true;
        } else {
            z5 = false;
        }
        e = z5;
        if (i6 >= 28) {
            z6 = true;
        }
        f21476f = z6;
        g = new File("/proc/self/fd");
    }

    public static v a() {
        if (f21477h == null) {
            synchronized (v.class) {
                try {
                    if (f21477h == null) {
                        f21477h = new v();
                    }
                } finally {
                }
            }
        }
        return f21477h;
    }

    public final int b() {
        if (Build.VERSION.SDK_INT == 28) {
            Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
            while (it.hasNext()) {
                if (Build.MODEL.startsWith((String) it.next())) {
                    return 500;
                }
            }
        }
        return this.f21478a;
    }

    public final boolean c(int i6, int i7, boolean z5, boolean z6) {
        boolean z7;
        boolean z8;
        if (!z5) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (!f21476f) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (e && !this.f21481d.get()) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (z6) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (i6 >= 0 && i7 >= 0) {
            synchronized (this) {
                try {
                    int i8 = this.f21479b + 1;
                    this.f21479b = i8;
                    if (i8 >= 50) {
                        this.f21479b = 0;
                        if (g.list().length < b()) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        this.f21480c = z8;
                        if (!z8) {
                            Log.isLoggable("Downsampler", 5);
                        }
                    }
                    z7 = this.f21480c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z7) {
                return true;
            }
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        Log.isLoggable("HardwareConfig", 2);
        return false;
    }
}
