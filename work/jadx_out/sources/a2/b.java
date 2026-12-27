package a2;

import T1.d;
import W1.w;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f4605a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f4606b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f4607c;

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f4608d;
    public static Boolean e;

    /* renamed from: f, reason: collision with root package name */
    public static Boolean f4609f;
    public static Boolean g;

    public static String a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i6 = 0;
        for (byte b2 : bArr) {
            char[] cArr2 = f4605a;
            cArr[i6] = cArr2[(b2 & 255) >>> 4];
            cArr[i6 + 1] = cArr2[b2 & 15];
            i6 += 2;
        }
        return new String(cArr);
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static boolean c(Object[] objArr, d dVar) {
        int i6;
        if (objArr != null) {
            i6 = objArr.length;
        } else {
            i6 = 0;
        }
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                break;
            }
            if (w.g(objArr[i7], dVar)) {
                if (i7 >= 0) {
                    return true;
                }
            } else {
                i7++;
            }
        }
        return false;
    }

    public static long d(InputStream inputStream, OutputStream outputStream, boolean z5) {
        byte[] bArr = new byte[1024];
        long j6 = 0;
        while (true) {
            try {
                int read = inputStream.read(bArr, 0, 1024);
                if (read == -1) {
                    break;
                }
                j6 += read;
                outputStream.write(bArr, 0, read);
            } catch (Throwable th) {
                if (z5) {
                    b(inputStream);
                    b(outputStream);
                }
                throw th;
            }
        }
        if (z5) {
            b(inputStream);
            b(outputStream);
        }
        return j6;
    }

    public static boolean e() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    public static boolean f() {
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    public static boolean g(Context context) {
        if (f4608d == null) {
            PackageManager packageManager = context.getPackageManager();
            boolean z5 = false;
            if (packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("cn.google.services")) {
                z5 = true;
            }
            f4608d = Boolean.valueOf(z5);
        }
        return f4608d.booleanValue();
    }

    public static boolean h(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f4606b == null) {
            f4606b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (!f4606b.booleanValue() || Build.VERSION.SDK_INT >= 24) {
            if (j(context)) {
                if (!e() || f()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static byte[] i(String str) {
        int length = str.length();
        if (length % 2 == 0) {
            byte[] bArr = new byte[length / 2];
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6 + 2;
                bArr[i6 / 2] = (byte) Integer.parseInt(str.substring(i6, i7), 16);
                i6 = i7;
            }
            return bArr;
        }
        throw new IllegalArgumentException("Hex string has odd number of characters");
    }

    public static boolean j(Context context) {
        if (f4607c == null) {
            f4607c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f4607c.booleanValue();
    }
}
