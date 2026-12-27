package g0;

import android.content.pm.ApplicationInfo;
import androidx.multidex.MultiDexApplication;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.StringTokenizer;
import k0.AbstractC1854a;

/* renamed from: g0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1744a {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f21419a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f21420b;

    static {
        String str;
        String property = System.getProperty("java.vm.version");
        boolean z5 = false;
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ".");
            String str2 = null;
            if (stringTokenizer.hasMoreTokens()) {
                str = stringTokenizer.nextToken();
            } else {
                str = null;
            }
            if (stringTokenizer.hasMoreTokens()) {
                str2 = stringTokenizer.nextToken();
            }
            if (str != null && str2 != null) {
                try {
                    int parseInt = Integer.parseInt(str);
                    int parseInt2 = Integer.parseInt(str2);
                    if (parseInt > 2 || (parseInt == 2 && parseInt2 >= 1)) {
                        z5 = true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        f21420b = z5;
    }

    public static void a(MultiDexApplication multiDexApplication) {
        File file = new File(multiDexApplication.getFilesDir(), "secondary-dexes");
        if (file.isDirectory()) {
            file.getPath();
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                file.getPath();
                return;
            }
            for (File file2 : listFiles) {
                file2.getPath();
                file2.length();
                if (!file2.delete()) {
                    file2.getPath();
                } else {
                    file2.getPath();
                }
            }
            if (!file.delete()) {
                file.getPath();
            } else {
                file.getPath();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027 A[Catch: all -> 0x000d, DONT_GENERATE, TRY_LEAVE, TryCatch #6 {all -> 0x000d, blocks: (B:4:0x0005, B:6:0x000b, B:9:0x000f, B:12:0x0018, B:13:0x001c, B:17:0x0027, B:21:0x002c, B:23:0x0033, B:24:0x0043, B:32:0x0068, B:34:0x006f, B:36:0x0071, B:43:0x0072, B:44:0x0075, B:48:0x0037, B:27:0x0051, B:29:0x0055, B:40:0x005f), top: B:3:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0029 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(MultiDexApplication multiDexApplication, File file, File file2) {
        ClassLoader classLoader;
        HashSet hashSet = f21419a;
        synchronized (hashSet) {
            try {
                if (hashSet.contains(file)) {
                    return;
                }
                hashSet.add(file);
                System.getProperty("java.vm.version");
                IOException e = null;
                try {
                    classLoader = multiDexApplication.getClassLoader();
                } catch (RuntimeException unused) {
                }
                if (classLoader instanceof BaseDexClassLoader) {
                    if (classLoader == null) {
                        try {
                            a(multiDexApplication);
                        } catch (Throwable unused2) {
                        }
                        File file3 = new File(file2, "code_cache");
                        try {
                            f(file3);
                        } catch (IOException unused3) {
                            file3 = new File(multiDexApplication.getFilesDir(), "code_cache");
                            f(file3);
                        }
                        File file4 = new File(file3, "secondary-dexes");
                        f(file4);
                        C1747d c1747d = new C1747d(file, file4);
                        try {
                            try {
                                e((BaseDexClassLoader) classLoader, file4, c1747d.g(multiDexApplication, false));
                            } catch (IOException unused4) {
                                e((BaseDexClassLoader) classLoader, file4, c1747d.g(multiDexApplication, true));
                            }
                            try {
                                c1747d.close();
                            } catch (IOException e4) {
                                e = e4;
                            }
                            if (e == null) {
                                return;
                            } else {
                                throw e;
                            }
                        } catch (Throwable th) {
                            try {
                                c1747d.close();
                            } catch (IOException unused5) {
                            }
                            throw th;
                        }
                    }
                    return;
                }
                classLoader = null;
                if (classLoader == null) {
                }
            } finally {
            }
        }
    }

    public static Field c(Object obj, String str) {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        StringBuilder p5 = AbstractC1854a.p("Field ", str, " not found in ");
        p5.append(obj.getClass());
        throw new NoSuchFieldException(p5.toString());
    }

    public static void d(MultiDexApplication multiDexApplication) {
        ApplicationInfo applicationInfo;
        if (!f21420b) {
            try {
                try {
                    applicationInfo = multiDexApplication.getApplicationInfo();
                } catch (Exception e) {
                    throw new RuntimeException("MultiDex installation failed (" + e.getMessage() + ").");
                }
            } catch (RuntimeException unused) {
                applicationInfo = null;
            }
            if (applicationInfo != null) {
                b(multiDexApplication, new File(applicationInfo.sourceDir), new File(applicationInfo.dataDir));
            }
        }
    }

    public static void e(BaseDexClassLoader baseDexClassLoader, File file, ArrayList arrayList) {
        IOException[] iOExceptionArr;
        if (!arrayList.isEmpty()) {
            Object obj = c(baseDexClassLoader, "pathList").get(baseDexClassLoader);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(arrayList);
            Class<?>[] clsArr = {ArrayList.class, File.class, ArrayList.class};
            for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("makeDexElements", clsArr);
                    if (!declaredMethod.isAccessible()) {
                        declaredMethod.setAccessible(true);
                    }
                    Object[] objArr = (Object[]) declaredMethod.invoke(obj, arrayList3, file, arrayList2);
                    Field c6 = c(obj, "dexElements");
                    Object[] objArr2 = (Object[]) c6.get(obj);
                    Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
                    System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
                    System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
                    c6.set(obj, objArr3);
                    if (arrayList2.size() > 0) {
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList2.get(i6);
                            i6++;
                        }
                        Field c7 = c(obj, "dexElementsSuppressedExceptions");
                        IOException[] iOExceptionArr2 = (IOException[]) c7.get(obj);
                        if (iOExceptionArr2 == null) {
                            iOExceptionArr = (IOException[]) arrayList2.toArray(new IOException[arrayList2.size()]);
                        } else {
                            IOException[] iOExceptionArr3 = new IOException[arrayList2.size() + iOExceptionArr2.length];
                            arrayList2.toArray(iOExceptionArr3);
                            System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList2.size(), iOExceptionArr2.length);
                            iOExceptionArr = iOExceptionArr3;
                        }
                        c7.set(obj, iOExceptionArr);
                        IOException iOException = new IOException("I/O exception during makeDexElement");
                        iOException.initCause((Throwable) arrayList2.get(0));
                        throw iOException;
                    }
                    return;
                } catch (NoSuchMethodException unused) {
                }
            }
            throw new NoSuchMethodException("Method makeDexElements with parameters " + Arrays.asList(clsArr) + " not found in " + obj.getClass());
        }
    }

    public static void f(File file) {
        file.mkdir();
        if (!file.isDirectory()) {
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                file.getPath();
            } else {
                file.getPath();
                parentFile.isDirectory();
                parentFile.isFile();
                parentFile.exists();
                parentFile.canRead();
                parentFile.canWrite();
            }
            throw new IOException("Failed to create directory " + file.getPath());
        }
    }
}
