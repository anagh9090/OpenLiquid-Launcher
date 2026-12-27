package p0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import t.k;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final k f23412a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f23413b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static com.bumptech.glide.manager.d f23414c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            return e.a(packageManager, context).lastUpdateTime;
        }
        return packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static com.bumptech.glide.manager.d b() {
        com.bumptech.glide.manager.d dVar = new com.bumptech.glide.manager.d(19);
        f23414c = dVar;
        f23412a.j(dVar);
        return f23414c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:33|34|35|(2:76|77)(1:37)|38|(9:45|(1:49)|(1:69)(1:56)|57|(2:65|66)|61|62|63|64)|(1:73)(1:(1:75))|(1:49)|(1:51)|69|57|(1:59)|65|66|61|62|63|64) */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c5, code lost:
    
        r5 = 327680;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(Context context, boolean z5) {
        boolean z6;
        boolean z7;
        boolean z8;
        f a6;
        int i6;
        f fVar;
        int i7;
        if (z5 || f23414c == null) {
            synchronized (f23413b) {
                if (!z5) {
                    if (f23414c != null) {
                        return;
                    }
                }
                int i8 = 0;
                try {
                    AssetFileDescriptor openFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        if (openFd.getLength() > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        openFd.close();
                    } finally {
                    }
                } catch (IOException unused) {
                    z6 = false;
                }
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 28 && i9 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    if (file.exists() && length > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    if (file2.exists() && length2 > 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    try {
                        long a7 = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                a6 = f.a(file3);
                            } catch (IOException unused2) {
                                b();
                                return;
                            }
                        } else {
                            a6 = null;
                        }
                        if (a6 != null && a6.f23410c == a7 && (i7 = a6.f23409b) != 2) {
                            i8 = i7;
                            if (z5 && z8 && i8 != 1) {
                                i8 = 2;
                            }
                            if (a6 == null && a6.f23409b == 2 && i8 == 1 && length < a6.f23411d) {
                                i6 = 3;
                            } else {
                                i6 = i8;
                            }
                            fVar = new f(1, i6, a7, length2);
                            if (a6 != null || !a6.equals(fVar)) {
                                fVar.b(file3);
                            }
                            b();
                            return;
                        }
                        if (z7) {
                            i8 = 1;
                        } else if (z8) {
                            i8 = 2;
                        }
                        if (z5) {
                            i8 = 2;
                        }
                        if (a6 == null) {
                        }
                        i6 = i8;
                        fVar = new f(1, i6, a7, length2);
                        if (a6 != null) {
                        }
                        fVar.b(file3);
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
