package org.lsposed.hiddenapibypass;

import android.os.Build;
import dalvik.system.VMRuntime;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f23366a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f23367b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f23368c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f23369d;
    public static final long e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f23370f;

    static {
        new HashMap();
        try {
            f23366a = (Unsafe) Unsafe.class.getDeclaredMethod("getUnsafe", null).invoke(null, null);
            long[] jArr = g.f23365b;
            if (jArr == null) {
                jArr = e();
                if (g.f23365b == null) {
                    g.f23365b = jArr;
                } else {
                    throw new IllegalArgumentException();
                }
            }
            f23367b = jArr[0];
            long j6 = jArr[1];
            long j7 = jArr[2];
            f23368c = j7;
            long j8 = jArr[3];
            f23369d = j8;
            long j9 = jArr[4];
            long j10 = jArr[5];
            long[] f6 = f(j7, j8, j9);
            e = f6[0];
            f23370f = f6[1];
            int i6 = Build.VERSION.SDK_INT;
            if (i6 < 37) {
                c("i", "j");
            }
            if (i6 < 37) {
                c("s", "t");
            }
        } catch (ReflectiveOperationException e4) {
            throw new ExceptionInInitializerError(e4);
        }
    }

    public static void a(String... strArr) {
        HashSet hashSet = g.f23364a;
        hashSet.addAll(Arrays.asList(strArr));
        String[] strArr2 = new String[hashSet.size()];
        hashSet.toArray(strArr2);
        g(strArr2);
    }

    public static Object b(Class cls, Object obj, String str, Object... objArr) {
        if (obj != null && !cls.isInstance(obj)) {
            throw new IllegalArgumentException("this object is not an instance of the given class");
        }
        Method declaredMethod = d.class.getDeclaredMethod("invoke", Object[].class);
        declaredMethod.setAccessible(true);
        Unsafe unsafe = f23366a;
        long j6 = unsafe.getLong(cls, f23369d);
        if (j6 != 0) {
            int i6 = unsafe.getInt(j6);
            for (int i7 = 0; i7 < i6; i7++) {
                f23366a.putLong(declaredMethod, f23367b, f23370f + (i7 * e) + j6);
                if (str.equals(declaredMethod.getName())) {
                    Class<?>[] parameterTypes = declaredMethod.getParameterTypes();
                    HashSet hashSet = g.f23364a;
                    if (parameterTypes.length == objArr.length) {
                        for (int i8 = 0; i8 < parameterTypes.length; i8++) {
                            if (parameterTypes[i8].isPrimitive()) {
                                Class<?> cls2 = parameterTypes[i8];
                                if (cls2 == Integer.TYPE) {
                                    if (!(objArr[i8] instanceof Integer)) {
                                        break;
                                    }
                                }
                                if (cls2 == Byte.TYPE) {
                                    if (!(objArr[i8] instanceof Byte)) {
                                        break;
                                    }
                                }
                                if (cls2 == Character.TYPE) {
                                    if (!(objArr[i8] instanceof Character)) {
                                        break;
                                    }
                                }
                                if (cls2 == Boolean.TYPE) {
                                    if (!(objArr[i8] instanceof Boolean)) {
                                        break;
                                    }
                                }
                                if (cls2 == Double.TYPE) {
                                    if (!(objArr[i8] instanceof Double)) {
                                        break;
                                    }
                                }
                                if (cls2 == Float.TYPE) {
                                    if (!(objArr[i8] instanceof Float)) {
                                        break;
                                    }
                                }
                                if (cls2 == Long.TYPE) {
                                    if (!(objArr[i8] instanceof Long)) {
                                        break;
                                    }
                                }
                                if (cls2 == Short.TYPE && !(objArr[i8] instanceof Short)) {
                                    break;
                                }
                            } else {
                                Object obj2 = objArr[i8];
                                if (obj2 != null && !parameterTypes[i8].isInstance(obj2)) {
                                    break;
                                }
                            }
                        }
                        return declaredMethod.invoke(obj, objArr);
                    }
                    continue;
                }
            }
            throw new NoSuchMethodException("Cannot find matching method");
        }
        throw new NoSuchMethodException("Cannot find matching method");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (r14.equals(r13.getName()) != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(String str, String str2) {
        MethodHandles.Lookup lookup;
        MethodHandle unreflectGetter;
        MethodHandles.Lookup lookup2;
        MethodHandle unreflectGetter2;
        long j6;
        Throwable th;
        Member reflectAs;
        try {
            Field declaredField = f.class.getDeclaredField(str);
            Field declaredField2 = f.class.getDeclaredField(str2);
            boolean z5 = true;
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            lookup = MethodHandles.lookup();
            unreflectGetter = lookup.unreflectGetter(declaredField);
            lookup2 = MethodHandles.lookup();
            unreflectGetter2 = lookup2.unreflectGetter(declaredField2);
            Unsafe unsafe = f23366a;
            long j7 = f23368c;
            long j8 = unsafe.getLong(unreflectGetter, j7);
            try {
                unsafe.putLong(unreflectGetter, j7, unsafe.getLong(unreflectGetter2, j7));
                reflectAs = MethodHandles.reflectAs(Field.class, unreflectGetter);
                Field field = (Field) reflectAs;
                if (field.getDeclaringClass() == f.class) {
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                        j6 = j8;
                        f23366a.putLong(unreflectGetter, f23368c, j6);
                        throw th;
                    }
                }
                z5 = false;
                unsafe.putLong(unreflectGetter, j7, j8);
                return z5;
            } catch (Throwable th3) {
                j6 = j8;
                th = th3;
            }
        } catch (LinkageError | ReflectiveOperationException | RuntimeException unused) {
            return false;
        }
    }

    public static boolean d(long j6) {
        Unsafe unsafe = f23366a;
        long j7 = unsafe.getLong(f.class, j6);
        if (j7 != 0 && unsafe.getInt(j7) == 4) {
            return true;
        }
        return false;
    }

    public static long[] e() {
        long objectFieldOffset;
        long j6;
        Unsafe unsafe = f23366a;
        long objectFieldOffset2 = unsafe.objectFieldOffset(c.class.getDeclaredField("artMethod"));
        long objectFieldOffset3 = unsafe.objectFieldOffset(c.class.getDeclaredField("declaringClass"));
        long objectFieldOffset4 = unsafe.objectFieldOffset(e.class.getDeclaredField("artFieldOrMethod"));
        long objectFieldOffset5 = unsafe.objectFieldOffset(b.class.getDeclaredField("methods"));
        try {
            j6 = unsafe.objectFieldOffset(b.class.getDeclaredField("fields"));
            objectFieldOffset = j6;
        } catch (NoSuchFieldException unused) {
            Unsafe unsafe2 = f23366a;
            objectFieldOffset = unsafe2.objectFieldOffset(b.class.getDeclaredField("iFields"));
            long objectFieldOffset6 = unsafe2.objectFieldOffset(b.class.getDeclaredField("sFields"));
            if (d(objectFieldOffset)) {
                j6 = objectFieldOffset;
            } else {
                objectFieldOffset = objectFieldOffset6;
                j6 = objectFieldOffset;
            }
        }
        return new long[]{objectFieldOffset2, objectFieldOffset3, objectFieldOffset4, objectFieldOffset5, j6, objectFieldOffset};
    }

    public static long[] f(long j6, long j7, long j8) {
        MethodHandles.Lookup lookup;
        MethodHandle unreflect;
        MethodHandles.Lookup lookup2;
        MethodHandle unreflect2;
        MethodHandles.Lookup lookup3;
        MethodHandle unreflectGetter;
        MethodHandles.Lookup lookup4;
        MethodHandle unreflectGetter2;
        Method declaredMethod = f.class.getDeclaredMethod("a", null);
        Method declaredMethod2 = f.class.getDeclaredMethod("b", null);
        declaredMethod.setAccessible(true);
        declaredMethod2.setAccessible(true);
        lookup = MethodHandles.lookup();
        unreflect = lookup.unreflect(declaredMethod);
        lookup2 = MethodHandles.lookup();
        unreflect2 = lookup2.unreflect(declaredMethod2);
        Unsafe unsafe = f23366a;
        long j9 = unsafe.getLong(unreflect, j6);
        long j10 = unsafe.getLong(unreflect2, j6) - j9;
        long j11 = (j9 - unsafe.getLong(f.class, j7)) - j10;
        Field declaredField = f.class.getDeclaredField("i");
        Field declaredField2 = f.class.getDeclaredField("j");
        declaredField.setAccessible(true);
        declaredField2.setAccessible(true);
        lookup3 = MethodHandles.lookup();
        unreflectGetter = lookup3.unreflectGetter(declaredField);
        lookup4 = MethodHandles.lookup();
        unreflectGetter2 = lookup4.unreflectGetter(declaredField2);
        long j12 = unsafe.getLong(unreflectGetter, j6);
        return new long[]{j10, j11, unsafe.getLong(unreflectGetter2, j6) - j12, j12 - unsafe.getLong(f.class, j8)};
    }

    public static boolean g(String... strArr) {
        try {
            b(VMRuntime.class, b(VMRuntime.class, null, "getRuntime", new Object[0]), "setHiddenApiExemptions", strArr);
            return true;
        } catch (ReflectiveOperationException unused) {
            return false;
        }
    }
}
