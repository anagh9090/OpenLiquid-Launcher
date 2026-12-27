package s1;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f23994a = "0123456789abcdef".toCharArray();

    /* renamed from: b, reason: collision with root package name */
    public static final char[] f23995b = new char[64];

    /* renamed from: c, reason: collision with root package name */
    public static volatile Handler f23996c;

    public static void a() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
        } else {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 == null) {
                return true;
            }
            return false;
        }
        return obj.equals(obj2);
    }

    public static int c(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    public static int d(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i6 = l.f23993a[config.ordinal()];
        int i7 = 1;
        if (i6 != 1) {
            i7 = 2;
            if (i6 != 2 && i6 != 3) {
                if (i6 != 4) {
                    return 4;
                }
                return 8;
            }
        }
        return i7;
    }

    public static ArrayList e(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Handler f() {
        if (f23996c == null) {
            synchronized (m.class) {
                try {
                    if (f23996c == null) {
                        f23996c = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f23996c;
    }

    public static int g(int i6, int i7) {
        return (i7 * 31) + i6;
    }

    public static int h(int i6, Object obj) {
        int hashCode;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return g(hashCode, i6);
    }

    public static boolean i(int i6, int i7) {
        if (i6 > 0 || i6 == Integer.MIN_VALUE) {
            if (i7 <= 0 && i7 != Integer.MIN_VALUE) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static void j(Runnable runnable) {
        f().post(runnable);
    }
}
