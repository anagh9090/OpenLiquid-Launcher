package H;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class f extends com.bumptech.glide.e {
    public static Class e = null;

    /* renamed from: f, reason: collision with root package name */
    public static Constructor f1420f = null;
    public static Method g = null;

    /* renamed from: h, reason: collision with root package name */
    public static Method f1421h = null;

    /* renamed from: i, reason: collision with root package name */
    public static boolean f1422i = false;

    public static boolean a0(Object obj, String str, int i6, boolean z5) {
        b0();
        try {
            try {
                return ((Boolean) g.invoke(obj, str, Integer.valueOf(i6), Boolean.valueOf(z5))).booleanValue();
            } catch (InvocationTargetException e4) {
                e = e4;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e6) {
            e = e6;
        }
    }

    public static void b0() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f1422i) {
            return;
        }
        f1422i = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        f1420f = constructor;
        e = cls;
        g = method2;
        f1421h = method;
    }

    @Override // com.bumptech.glide.e
    public Typeface t(Context context, G.f fVar, Resources resources, int i6) {
        b0();
        try {
            Object newInstance = f1420f.newInstance(null);
            for (G.g gVar : fVar.f1221a) {
                File w5 = e2.e.w(context);
                if (w5 == null) {
                    return null;
                }
                try {
                    if (!e2.e.i(w5, resources, gVar.f1226f)) {
                        return null;
                    }
                    if (!a0(newInstance, w5.getPath(), gVar.f1223b, gVar.f1224c)) {
                        return null;
                    }
                    w5.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    w5.delete();
                }
            }
            b0();
            try {
                Object newInstance2 = Array.newInstance((Class<?>) e, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f1421h.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e4) {
                throw new RuntimeException(e4);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // com.bumptech.glide.e
    public Typeface u(Context context, L.i[] iVarArr, int i6) {
        File file;
        String readlink;
        if (iVarArr.length >= 1) {
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(F(iVarArr, i6).f2035a, "r", null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                        return null;
                    }
                } else {
                    try {
                        try {
                            readlink = Os.readlink("/proc/self/fd/" + openFileDescriptor.getFd());
                        } catch (Throwable th) {
                            try {
                                openFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (ErrnoException unused) {
                    }
                    try {
                        if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                            file = new File(readlink);
                            if (file != null && file.canRead()) {
                                Typeface createFromFile = Typeface.createFromFile(file);
                                openFileDescriptor.close();
                                return createFromFile;
                            }
                            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                            Typeface w5 = w(context, fileInputStream);
                            fileInputStream.close();
                            openFileDescriptor.close();
                            return w5;
                        }
                        Typeface w52 = w(context, fileInputStream);
                        fileInputStream.close();
                        openFileDescriptor.close();
                        return w52;
                    } finally {
                    }
                    file = null;
                    if (file != null) {
                        Typeface createFromFile2 = Typeface.createFromFile(file);
                        openFileDescriptor.close();
                        return createFromFile2;
                    }
                    FileInputStream fileInputStream2 = new FileInputStream(openFileDescriptor.getFileDescriptor());
                }
            } catch (IOException unused2) {
            }
        }
        return null;
    }
}
