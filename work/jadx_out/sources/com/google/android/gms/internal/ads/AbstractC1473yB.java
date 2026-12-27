package com.google.android.gms.internal.ads;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.ads.yB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1473yB {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f15517a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f15518b;

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC1429xB f15519c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f15520d;
    public static final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f15521f;
    public static final long g;

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f15522h;

    /* JADX WARN: Can't wrap try/catch for region: R(20:1|(18:(1:66)(1:(1:68))|4|(7:44|45|46|47|48|(4:52|53|(1:55)|58)|(15:51|7|(15:37|38|39|40|10|11|12|(3:27|28|(7:32|15|(1:19)|20|(1:22)(1:26)|23|24))|14|15|(2:17|19)|20|(0)(0)|23|24)|9|10|11|12|(0)|14|15|(0)|20|(0)(0)|23|24))|6|7|(0)|9|10|11|12|(0)|14|15|(0)|20|(0)(0)|23|24)|3|4|(0)|6|7|(0)|9|10|11|12|(0)|14|15|(0)|20|(0)(0)|23|24) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x016f, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x007b, code lost:
    
        if (r0.getType() == r6) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x004d  */
    static {
        AbstractC1429xB abstractC1429xB;
        Field field;
        boolean z5;
        AbstractC1429xB abstractC1429xB2;
        boolean z6;
        Field field2;
        Field field3;
        long j6;
        boolean z7;
        AbstractC1429xB abstractC1429xB3;
        Unsafe j7 = j();
        f15517a = j7;
        int i6 = AbstractC0989nA.f13233a;
        f15518b = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean q5 = q(cls);
        Class<?> cls2 = Integer.TYPE;
        boolean q6 = q(cls2);
        if (j7 != null) {
            if (q5) {
                abstractC1429xB = new AbstractC1429xB(j7);
            } else if (q6) {
                abstractC1429xB = new AbstractC1429xB(j7);
            }
            f15519c = abstractC1429xB;
            if (abstractC1429xB != null) {
                try {
                    Class<?> cls3 = ((Unsafe) abstractC1429xB.f15282k).getClass();
                    cls3.getMethod("objectFieldOffset", Field.class);
                    cls3.getMethod("getLong", Object.class, cls);
                    try {
                        field = Buffer.class.getDeclaredField("effectiveDirectAddress");
                    } catch (Throwable unused) {
                        field = null;
                    }
                    if (field == null) {
                        try {
                            field = Buffer.class.getDeclaredField("address");
                        } catch (Throwable unused2) {
                            field = null;
                        }
                        if (field != null) {
                        }
                        field = null;
                    }
                } catch (Throwable th) {
                    Logger.getLogger(AbstractC1473yB.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
                }
                if (field != null) {
                    z5 = true;
                    f15520d = z5;
                    abstractC1429xB2 = f15519c;
                    if (abstractC1429xB2 != null) {
                        try {
                            Class<?> cls4 = ((Unsafe) abstractC1429xB2.f15282k).getClass();
                            cls4.getMethod("objectFieldOffset", Field.class);
                            cls4.getMethod("arrayBaseOffset", Class.class);
                            cls4.getMethod("arrayIndexScale", Class.class);
                            cls4.getMethod("getInt", Object.class, cls);
                            cls4.getMethod("putInt", Object.class, cls, cls2);
                            cls4.getMethod("getLong", Object.class, cls);
                            cls4.getMethod("putLong", Object.class, cls, cls);
                            cls4.getMethod("getObject", Object.class, cls);
                            cls4.getMethod("putObject", Object.class, cls, Object.class);
                            z6 = true;
                        } catch (Throwable th2) {
                            Logger.getLogger(AbstractC1473yB.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                        }
                        e = z6;
                        f15521f = a(byte[].class);
                        a(boolean[].class);
                        b(boolean[].class);
                        a(int[].class);
                        b(int[].class);
                        a(long[].class);
                        b(long[].class);
                        a(float[].class);
                        b(float[].class);
                        a(double[].class);
                        b(double[].class);
                        a(Object[].class);
                        b(Object[].class);
                        int i7 = AbstractC0989nA.f13233a;
                        field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
                        if (field2 == null) {
                            try {
                                field2 = Buffer.class.getDeclaredField("address");
                            } catch (Throwable unused3) {
                                field2 = null;
                            }
                            if (field2 == null || field2.getType() != cls) {
                                field3 = null;
                                j6 = -1;
                                if (field3 != null && (abstractC1429xB3 = f15519c) != null) {
                                    j6 = ((Unsafe) abstractC1429xB3.f15282k).objectFieldOffset(field3);
                                }
                                g = j6;
                                if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                f15522h = z7;
                            }
                        }
                        field3 = field2;
                        j6 = -1;
                        if (field3 != null) {
                            j6 = ((Unsafe) abstractC1429xB3.f15282k).objectFieldOffset(field3);
                        }
                        g = j6;
                        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                        }
                        f15522h = z7;
                    }
                    z6 = false;
                    e = z6;
                    f15521f = a(byte[].class);
                    a(boolean[].class);
                    b(boolean[].class);
                    a(int[].class);
                    b(int[].class);
                    a(long[].class);
                    b(long[].class);
                    a(float[].class);
                    b(float[].class);
                    a(double[].class);
                    b(double[].class);
                    a(Object[].class);
                    b(Object[].class);
                    int i72 = AbstractC0989nA.f13233a;
                    field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
                    if (field2 == null) {
                    }
                    field3 = field2;
                    j6 = -1;
                    if (field3 != null) {
                    }
                    g = j6;
                    if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                    }
                    f15522h = z7;
                }
            }
            z5 = false;
            f15520d = z5;
            abstractC1429xB2 = f15519c;
            if (abstractC1429xB2 != null) {
            }
            z6 = false;
            e = z6;
            f15521f = a(byte[].class);
            a(boolean[].class);
            b(boolean[].class);
            a(int[].class);
            b(int[].class);
            a(long[].class);
            b(long[].class);
            a(float[].class);
            b(float[].class);
            a(double[].class);
            b(double[].class);
            a(Object[].class);
            b(Object[].class);
            int i722 = AbstractC0989nA.f13233a;
            field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            if (field2 == null) {
            }
            field3 = field2;
            j6 = -1;
            if (field3 != null) {
            }
            g = j6;
            if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
            }
            f15522h = z7;
        }
        abstractC1429xB = null;
        f15519c = abstractC1429xB;
        if (abstractC1429xB != null) {
        }
        z5 = false;
        f15520d = z5;
        abstractC1429xB2 = f15519c;
        if (abstractC1429xB2 != null) {
        }
        z6 = false;
        e = z6;
        f15521f = a(byte[].class);
        a(boolean[].class);
        b(boolean[].class);
        a(int[].class);
        b(int[].class);
        a(long[].class);
        b(long[].class);
        a(float[].class);
        b(float[].class);
        a(double[].class);
        b(double[].class);
        a(Object[].class);
        b(Object[].class);
        int i7222 = AbstractC0989nA.f13233a;
        field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
        if (field2 == null) {
        }
        field3 = field2;
        j6 = -1;
        if (field3 != null) {
        }
        g = j6;
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
        }
        f15522h = z7;
    }

    public static int a(Class cls) {
        if (e) {
            return ((Unsafe) f15519c.f15282k).arrayBaseOffset(cls);
        }
        return -1;
    }

    public static void b(Class cls) {
        if (e) {
            ((Unsafe) f15519c.f15282k).arrayIndexScale(cls);
        }
    }

    public static void c(Object obj, long j6, byte b2) {
        AbstractC1429xB abstractC1429xB = f15519c;
        long j7 = (-4) & j6;
        int i6 = ((Unsafe) abstractC1429xB.f15282k).getInt(obj, j7);
        int i7 = ((~((int) j6)) & 3) << 3;
        ((Unsafe) abstractC1429xB.f15282k).putInt(obj, j7, ((255 & b2) << i7) | (i6 & (~(255 << i7))));
    }

    public static void d(Object obj, long j6, byte b2) {
        AbstractC1429xB abstractC1429xB = f15519c;
        long j7 = (-4) & j6;
        int i6 = (((int) j6) & 3) << 3;
        ((Unsafe) abstractC1429xB.f15282k).putInt(obj, j7, ((255 & b2) << i6) | (((Unsafe) abstractC1429xB.f15282k).getInt(obj, j7) & (~(255 << i6))));
    }

    public static int e(long j6, Object obj) {
        return ((Unsafe) f15519c.f15282k).getInt(obj, j6);
    }

    public static long f(ByteBuffer byteBuffer) {
        return ((Unsafe) f15519c.f15282k).getLong(byteBuffer, g);
    }

    public static long g(long j6, Object obj) {
        return ((Unsafe) f15519c.f15282k).getLong(obj, j6);
    }

    public static Object h(Class cls) {
        try {
            return f15517a.allocateInstance(cls);
        } catch (InstantiationException e4) {
            throw new IllegalStateException(e4);
        }
    }

    public static Object i(long j6, Object obj) {
        return ((Unsafe) f15519c.f15282k).getObject(obj, j6);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction) new Object());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(byte[] bArr, long j6, byte b2) {
        f15519c.Z0(bArr, f15521f + j6, b2);
    }

    public static void l(long j6, Object obj, int i6) {
        ((Unsafe) f15519c.f15282k).putInt(obj, j6, i6);
    }

    public static void m(Object obj, long j6, long j7) {
        ((Unsafe) f15519c.f15282k).putLong(obj, j6, j7);
    }

    public static void n(Object obj, long j6, Object obj2) {
        ((Unsafe) f15519c.f15282k).putObject(obj, j6, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean o(long j6, Object obj) {
        if (((byte) ((((Unsafe) f15519c.f15282k).getInt(obj, (-4) & j6) >>> ((int) (((~j6) & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ boolean p(long j6, Object obj) {
        if (((byte) ((((Unsafe) f15519c.f15282k).getInt(obj, (-4) & j6) >>> ((int) ((j6 & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean q(Class cls) {
        int i6 = AbstractC0989nA.f13233a;
        try {
            Class cls2 = f15518b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
