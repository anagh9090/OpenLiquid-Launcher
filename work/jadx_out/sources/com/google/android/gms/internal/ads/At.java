package com.google.android.gms.internal.ads;

import P4.C0104l;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.math.RoundingMode;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class At {

    /* renamed from: a, reason: collision with root package name */
    public static String f7244a;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f7245b;

    public static Ru A(Set set, Et et) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (set2 instanceof Ru) {
                Ru ru = (Ru) set2;
                Et et2 = ru.f10031l;
                et2.getClass();
                return new Ru((SortedSet) ru.f10030k, new Ft(Arrays.asList(et2, et)));
            }
            set2.getClass();
            return new Ru(set2, et);
        }
        if (set instanceof Ru) {
            Ru ru2 = (Ru) set;
            Et et3 = ru2.f10031l;
            et3.getClass();
            return new Ru(ru2.f10030k, new Ft(Arrays.asList(et3, et)));
        }
        set.getClass();
        return new Ru(set, et);
    }

    public static final void B(StringBuilder sb, Iterator it, String str) {
        CharSequence obj;
        CharSequence obj2;
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                if (next instanceof CharSequence) {
                    obj = (CharSequence) next;
                } else {
                    obj = next.toString();
                }
                sb.append(obj);
                while (it.hasNext()) {
                    sb.append((CharSequence) str);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    if (next2 instanceof CharSequence) {
                        obj2 = (CharSequence) next2;
                    } else {
                        obj2 = next2.toString();
                    }
                    sb.append(obj2);
                }
            }
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public static int C(byte[] bArr) {
        boolean z5;
        int length = bArr.length;
        if (length >= 4) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            return (bArr[3] & 255) | ((bArr[2] & 255) << 8) | (bArr[0] << 24) | ((bArr[1] & 255) << 16);
        }
        throw new IllegalArgumentException(v("array too small: %s < %s", Integer.valueOf(length), 4));
    }

    public static long D(long j6, long j7) {
        boolean z5;
        boolean z6;
        long j8 = ~j6;
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(~j7) + Long.numberOfLeadingZeros(j7) + Long.numberOfLeadingZeros(j8) + Long.numberOfLeadingZeros(j6);
        if (numberOfLeadingZeros > 65) {
            return j6 * j7;
        }
        long j9 = j6 ^ j7;
        boolean z7 = false;
        if (numberOfLeadingZeros < 64) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (j6 < 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (j7 == Long.MIN_VALUE) {
            z7 = true;
        }
        long j10 = (j9 >>> 63) + Long.MAX_VALUE;
        if (!(z5 | (z7 & z6))) {
            long j11 = j6 * j7;
            if (j6 == 0 || j11 / j6 == j7) {
                return j11;
            }
        }
        return j10;
    }

    public static Object E(int i6) {
        if (i6 >= 2 && i6 <= 1073741824 && Integer.highestOneBit(i6) == i6) {
            if (i6 <= 256) {
                return new byte[i6];
            }
            if (i6 <= 65536) {
                return new short[i6];
            }
            return new int[i6];
        }
        throw new IllegalArgumentException(Up.j(i6, "must be power of 2 between 2^1 and 2^30: "));
    }

    public static boolean F(Set set, Object obj) {
        if (set != obj) {
            if (obj instanceof Set) {
                Set set2 = (Set) obj;
                try {
                    if (set.size() == set2.size()) {
                        if (set.containsAll(set2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public static int G(long j6) {
        if (j6 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j6 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j6;
    }

    public static int H(InterfaceC1122qB interfaceC1122qB, int i6, byte[] bArr, int i7, int i8, QA qa, C0413a2 c0413a2) {
        JA a6 = interfaceC1122qB.a();
        InterfaceC1122qB interfaceC1122qB2 = interfaceC1122qB;
        byte[] bArr2 = bArr;
        int i9 = i8;
        C0413a2 c0413a22 = c0413a2;
        int W3 = W(a6, interfaceC1122qB2, bArr2, i7, i9, c0413a22);
        interfaceC1122qB2.b(a6);
        c0413a22.f11291n = a6;
        qa.add(a6);
        while (W3 < i9) {
            C0413a2 c0413a23 = c0413a22;
            int i10 = i9;
            int P5 = P(bArr2, W3, c0413a23);
            if (i6 != c0413a23.f11289l) {
                break;
            }
            byte[] bArr3 = bArr2;
            InterfaceC1122qB interfaceC1122qB3 = interfaceC1122qB2;
            JA a7 = interfaceC1122qB3.a();
            W3 = W(a7, interfaceC1122qB3, bArr3, P5, i10, c0413a23);
            interfaceC1122qB2 = interfaceC1122qB3;
            bArr2 = bArr3;
            i9 = i10;
            c0413a22 = c0413a23;
            interfaceC1122qB2.b(a7);
            c0413a22.f11291n = a7;
            qa.add(a7);
        }
        return W3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.iv, com.google.android.gms.internal.ads.jv, java.lang.Runnable, com.google.android.gms.internal.ads.Mv] */
    public static C0797iv I(W2.a aVar, Class cls, InterfaceC1542zt interfaceC1542zt, Executor executor) {
        ?? abstractRunnableC0841jv = new AbstractRunnableC0841jv(aVar, cls, interfaceC1542zt);
        aVar.a(abstractRunnableC0841jv, Ct.G(executor, abstractRunnableC0841jv));
        return abstractRunnableC0841jv;
    }

    public static void J(int i6, int i7, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i6] = (byte) i7;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i6] = (short) i7;
        } else {
            ((int[]) obj)[i6] = i7;
        }
    }

    public static boolean K(Tu tu, Collection collection) {
        collection.getClass();
        if (collection instanceof Fu) {
            collection = ((Fu) collection).b();
        }
        boolean z5 = false;
        if ((collection instanceof Set) && collection.size() > tu.size()) {
            Iterator<E> it = tu.iterator();
            collection.getClass();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z5 = true;
                }
            }
            return z5;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            z5 |= tu.remove(it2.next());
        }
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.hv, com.google.android.gms.internal.ads.jv, java.lang.Runnable, com.google.android.gms.internal.ads.Mv] */
    public static C0755hv L(W2.a aVar, Class cls, Gv gv, Executor executor) {
        ?? abstractRunnableC0841jv = new AbstractRunnableC0841jv(aVar, cls, gv);
        aVar.a(abstractRunnableC0841jv, Ct.G(executor, abstractRunnableC0841jv));
        return abstractRunnableC0841jv;
    }

    public static int M(int i6, byte[] bArr, int i7, int i8, C1253tB c1253tB, C0413a2 c0413a2) {
        if ((i6 >>> 3) != 0) {
            int i9 = i6 & 7;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 == 5) {
                                c1253tB.c(i6, Integer.valueOf(p(i7, bArr)));
                                return i7 + 4;
                            }
                            throw new IOException("Protocol message contained an invalid tag (zero).");
                        }
                        int i10 = (i6 & (-8)) | 4;
                        C1253tB b2 = C1253tB.b();
                        int i11 = 0;
                        while (true) {
                            if (i7 >= i8) {
                                break;
                            }
                            int P5 = P(bArr, i7, c0413a2);
                            i11 = c0413a2.f11289l;
                            if (i11 != i10) {
                                i7 = M(i11, bArr, P5, i8, b2, c0413a2);
                            } else {
                                i7 = P5;
                                break;
                            }
                        }
                        if (i7 <= i8 && i11 == i10) {
                            c1253tB.c(i6, b2);
                            return i7;
                        }
                        throw TA.d();
                    }
                    int P6 = P(bArr, i7, c0413a2);
                    int i12 = c0413a2.f11289l;
                    if (i12 >= 0) {
                        if (i12 <= bArr.length - P6) {
                            if (i12 == 0) {
                                c1253tB.c(i6, AbstractC1296uA.f14710l);
                            } else {
                                c1253tB.c(i6, AbstractC1296uA.s(bArr, P6, i12));
                            }
                            return P6 + i12;
                        }
                        throw TA.e();
                    }
                    throw TA.c();
                }
                c1253tB.c(i6, Long.valueOf(Y(i7, bArr)));
                return i7 + 8;
            }
            int U5 = U(bArr, i7, c0413a2);
            c1253tB.c(i6, Long.valueOf(c0413a2.f11290m));
            return U5;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Sv, com.google.android.gms.internal.ads.vv, java.lang.Object] */
    public static Sv N(Throwable th) {
        th.getClass();
        ?? obj = new Object();
        obj.g(th);
        return obj;
    }

    public static List O(int... iArr) {
        int length = iArr.length;
        if (length == 0) {
            return Collections.EMPTY_LIST;
        }
        return new C0667fv(0, length, iArr);
    }

    public static int P(byte[] bArr, int i6, C0413a2 c0413a2) {
        int i7 = i6 + 1;
        byte b2 = bArr[i6];
        if (b2 >= 0) {
            c0413a2.f11289l = b2;
            return i7;
        }
        return S(b2, i7, c0413a2, bArr);
    }

    public static Tv Q(Object obj) {
        if (obj == null) {
            return Tv.f10353l;
        }
        return new Tv(obj);
    }

    public static int[] R(AbstractC1323uu abstractC1323uu) {
        Object[] array = abstractC1323uu.toArray(AbstractC0972mu.f13175k);
        int length = array.length;
        int[] iArr = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            Object obj = array[i6];
            obj.getClass();
            iArr[i6] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static int S(int i6, int i7, C0413a2 c0413a2, byte[] bArr) {
        byte b2 = bArr[i7];
        int i8 = i7 + 1;
        int i9 = i6 & 127;
        if (b2 >= 0) {
            c0413a2.f11289l = i9 | (b2 << 7);
            return i8;
        }
        int i10 = i9 | ((b2 & Byte.MAX_VALUE) << 7);
        int i11 = i7 + 2;
        byte b6 = bArr[i8];
        if (b6 >= 0) {
            c0413a2.f11289l = i10 | (b6 << 14);
            return i11;
        }
        int i12 = i10 | ((b6 & Byte.MAX_VALUE) << 14);
        int i13 = i7 + 3;
        byte b7 = bArr[i11];
        if (b7 >= 0) {
            c0413a2.f11289l = i12 | (b7 << 21);
            return i13;
        }
        int i14 = i12 | ((b7 & Byte.MAX_VALUE) << 21);
        int i15 = i7 + 4;
        byte b8 = bArr[i13];
        if (b8 >= 0) {
            c0413a2.f11289l = i14 | (b8 << 28);
            return i15;
        }
        int i16 = i14 | ((b8 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i17 = i15 + 1;
            if (bArr[i15] < 0) {
                i15 = i17;
            } else {
                c0413a2.f11289l = i16;
                return i17;
            }
        }
    }

    public static int T(int i6, byte[] bArr, int i7, int i8, QA qa, C0413a2 c0413a2) {
        KA ka = (KA) qa;
        int P5 = P(bArr, i7, c0413a2);
        ka.e(c0413a2.f11289l);
        while (P5 < i8) {
            int P6 = P(bArr, P5, c0413a2);
            if (i6 != c0413a2.f11289l) {
                break;
            }
            P5 = P(bArr, P6, c0413a2);
            ka.e(c0413a2.f11289l);
        }
        return P5;
    }

    public static int U(byte[] bArr, int i6, C0413a2 c0413a2) {
        long j6 = bArr[i6];
        int i7 = i6 + 1;
        if (j6 >= 0) {
            c0413a2.f11290m = j6;
            return i7;
        }
        int i8 = i6 + 2;
        byte b2 = bArr[i7];
        long j7 = (j6 & 127) | ((b2 & Byte.MAX_VALUE) << 7);
        int i9 = 7;
        while (b2 < 0) {
            int i10 = i8 + 1;
            i9 += 7;
            j7 |= (r10 & Byte.MAX_VALUE) << i9;
            b2 = bArr[i8];
            i8 = i10;
        }
        c0413a2.f11290m = j7;
        return i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.fw, java.lang.Object, java.lang.Runnable] */
    public static RunnableFutureC0668fw V(Fv fv, Executor executor) {
        ?? obj = new Object();
        obj.f12197r = new C0624ew((RunnableFutureC0668fw) obj, fv);
        executor.execute(obj);
        return obj;
    }

    public static int W(Object obj, InterfaceC1122qB interfaceC1122qB, byte[] bArr, int i6, int i7, C0413a2 c0413a2) {
        int i8 = i6 + 1;
        int i9 = bArr[i6];
        if (i9 < 0) {
            i8 = S(i9, i8, c0413a2, bArr);
            i9 = c0413a2.f11289l;
        }
        int i10 = i8;
        if (i9 >= 0 && i9 <= i7 - i10) {
            int i11 = i10 + i9;
            interfaceC1122qB.c(obj, bArr, i10, i11, c0413a2);
            c0413a2.f11291n = obj;
            return i11;
        }
        throw TA.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Av, java.lang.Runnable, com.google.android.gms.internal.ads.zv, com.google.android.gms.internal.ads.Mv] */
    public static C1544zv X(W2.a aVar, InterfaceC1542zt interfaceC1542zt, Executor executor) {
        ?? av = new Av(aVar, interfaceC1542zt);
        aVar.a(av, Ct.G(executor, av));
        return av;
    }

    public static long Y(int i6, byte[] bArr) {
        return (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 6] & 255) << 48) | ((bArr[i6 + 7] & 255) << 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Av, com.google.android.gms.internal.ads.yv, java.lang.Runnable, com.google.android.gms.internal.ads.Mv] */
    public static C1500yv Z(W2.a aVar, Gv gv, Executor executor) {
        int i6 = Av.f7248t;
        executor.getClass();
        ?? av = new Av(aVar, gv);
        aVar.a(av, Ct.G(executor, av));
        return av;
    }

    public static int a(int i6) {
        return (int) (Integer.rotateLeft((int) (i6 * (-862048943)), 15) * 461845907);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.dw, W2.a, java.lang.Object] */
    public static W2.a a0(W2.a aVar, long j6, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        if (aVar.isDone()) {
            return aVar;
        }
        ?? obj = new Object();
        obj.f11921r = aVar;
        RunnableC0746hm runnableC0746hm = new RunnableC0746hm();
        runnableC0746hm.f12391l = obj;
        obj.f11922s = scheduledExecutorService.schedule(runnableC0746hm, j6, timeUnit);
        aVar.a(runnableC0746hm, Lv.f9260k);
        return obj;
    }

    public static int b(Set set) {
        int i6;
        int i7 = 0;
        for (Object obj : set) {
            if (obj != null) {
                i6 = obj.hashCode();
            } else {
                i6 = 0;
            }
            i7 += i6;
        }
        return i7;
    }

    public static Object b0(Future future) {
        if (future.isDone()) {
            return f(future);
        }
        throw new IllegalStateException(v("Future was expected to be done: %s", future));
    }

    public static int c(byte[] bArr, int i6, C0413a2 c0413a2) {
        int P5 = P(bArr, i6, c0413a2);
        int i7 = c0413a2.f11289l;
        if (i7 >= 0) {
            if (i7 <= bArr.length - P5) {
                if (i7 == 0) {
                    c0413a2.f11291n = AbstractC1296uA.f14710l;
                    return P5;
                }
                c0413a2.f11291n = AbstractC1296uA.s(bArr, P5, i7);
                return P5 + i7;
            }
            throw TA.e();
        }
        throw TA.c();
    }

    public static Object c0(C0264Cd c0264Cd) {
        try {
            return f(c0264Cd);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof Error) {
                throw new Error((Error) cause);
            }
            throw new C0104l(5, cause);
        }
    }

    public static long d(long j6, long j7) {
        boolean z5;
        boolean z6 = false;
        if ((j6 ^ j7) < 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        long j8 = j6 + j7;
        if ((j6 ^ j8) >= 0) {
            z6 = true;
        }
        if (z5 | z6) {
            return j8;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + j6 + ", " + j7 + ")");
    }

    public static AbstractC1193rw e(byte[] bArr) {
        try {
            CA ca = CA.f7448a;
            C0772iB c0772iB = C0772iB.f12463c;
            Bz z5 = Bz.z(bArr, CA.f7449b);
            Tx tx = Tx.f10359b;
            C0857kA a6 = AbstractC1108py.a(z5.C());
            C0800iy c0800iy = new C0800iy(z5, a6);
            C1020ny c1020ny = (C1020ny) tx.f10360a.get();
            c1020ny.getClass();
            if (!c1020ny.f13323d.containsKey(new C0932ly(C0800iy.class, a6))) {
                return new Kx(c0800iy);
            }
            return tx.b(c0800iy);
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }

    public static Object f(Future future) {
        Object obj;
        boolean z5 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z5 = true;
            } catch (Throwable th) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static String g(Context context) {
        String str;
        String str2 = f7244a;
        if (str2 != null) {
            return str2;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
        if (resolveActivity != null) {
            str = resolveActivity.activityInfo.packageName;
        } else {
            str = null;
        }
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            Intent intent2 = new Intent();
            intent2.setAction("android.support.customtabs.action.CustomTabsService");
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            if (packageManager.resolveService(intent2, 0) != null) {
                arrayList.add(resolveInfo.activityInfo.packageName);
            }
        }
        if (arrayList.isEmpty()) {
            f7244a = null;
        } else if (arrayList.size() == 1) {
            f7244a = (String) arrayList.get(0);
        } else {
            if (!TextUtils.isEmpty(str)) {
                try {
                    List<ResolveInfo> queryIntentActivities2 = context.getPackageManager().queryIntentActivities(intent, 64);
                    if (queryIntentActivities2 != null && queryIntentActivities2.size() != 0) {
                        for (ResolveInfo resolveInfo2 : queryIntentActivities2) {
                            IntentFilter intentFilter = resolveInfo2.filter;
                            if (intentFilter != null && intentFilter.countDataAuthorities() != 0 && intentFilter.countDataPaths() != 0 && resolveInfo2.activityInfo != null) {
                                break;
                            }
                        }
                    }
                } catch (RuntimeException unused) {
                }
                if (arrayList.contains(str)) {
                    f7244a = str;
                }
            }
            if (arrayList.contains("com.android.chrome")) {
                f7244a = "com.android.chrome";
            } else if (arrayList.contains("com.chrome.beta")) {
                f7244a = "com.chrome.beta";
            } else if (arrayList.contains("com.chrome.dev")) {
                f7244a = "com.chrome.dev";
            }
        }
        return f7244a;
    }

    public static String h(AbstractC1296uA abstractC1296uA) {
        StringBuilder sb = new StringBuilder(abstractC1296uA.h());
        for (int i6 = 0; i6 < abstractC1296uA.h(); i6++) {
            byte d6 = abstractC1296uA.d(i6);
            if (d6 != 34) {
                if (d6 != 39) {
                    if (d6 != 92) {
                        switch (d6) {
                            case 7:
                                sb.append("\\a");
                                break;
                            case 8:
                                sb.append("\\b");
                                break;
                            case 9:
                                sb.append("\\t");
                                break;
                            case 10:
                                sb.append("\\n");
                                break;
                            case 11:
                                sb.append("\\v");
                                break;
                            case 12:
                                sb.append("\\f");
                                break;
                            case 13:
                                sb.append("\\r");
                                break;
                            default:
                                if (d6 >= 32 && d6 <= 126) {
                                    sb.append((char) d6);
                                    break;
                                } else {
                                    sb.append('\\');
                                    sb.append((char) (((d6 >>> 6) & 3) + 48));
                                    sb.append((char) (((d6 >>> 3) & 7) + 48));
                                    sb.append((char) ((d6 & 7) + 48));
                                    break;
                                }
                                break;
                        }
                    } else {
                        sb.append("\\\\");
                    }
                } else {
                    sb.append("\\'");
                }
            } else {
                sb.append("\\\"");
            }
        }
        return sb.toString();
    }

    public static Date i(long j6) {
        return new Date((j6 - 2082844800) * 1000);
    }

    public static boolean j(int i6) {
        Boolean bool;
        if (i6 - 1 != 0) {
            if (Ax.a()) {
                try {
                    bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
                } catch (Exception unused) {
                    Ax.f7252a.logp(Level.INFO, "com.google.crypto.tink.config.internal.TinkFipsUtil", "checkConscryptIsAvailableAndUsesFipsBoringSsl", "Conscrypt is not available or does not support checking for FIPS build.");
                    bool = Boolean.FALSE;
                }
                if (bool.booleanValue()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        if (!Ax.a()) {
            return true;
        }
        return false;
    }

    public static boolean k(String str) {
        if (str != null && !str.isEmpty()) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ boolean l(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AbstractC1368vv abstractC1368vv, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(abstractC1368vv, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(abstractC1368vv) != obj && atomicReferenceFieldUpdater.get(abstractC1368vv) != obj) {
                return false;
            }
        }
        return true;
    }

    public static byte[] m(String str) {
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = i6 + i6;
                int digit = Character.digit(str.charAt(i7), 16);
                int digit2 = Character.digit(str.charAt(i7 + 1), 16);
                if (digit != -1 && digit2 != -1) {
                    bArr[i6] = (byte) ((digit * 16) + digit2);
                } else {
                    throw new IllegalArgumentException("input is not hexadecimal");
                }
            }
            return bArr;
        }
        throw new IllegalArgumentException("Expected a string of even length");
    }

    public static byte[] n(byte[] bArr) {
        if (bArr.length == 16) {
            byte[] bArr2 = new byte[16];
            int i6 = 0;
            while (i6 < 16) {
                int i7 = i6 + 1;
                byte b2 = bArr[i6];
                byte b6 = (byte) ((b2 + b2) & 254);
                bArr2[i6] = b6;
                if (i6 < 15) {
                    bArr2[i6] = (byte) (((bArr[i7] >> 7) & 1) | b6);
                }
                i6 = i7;
            }
            bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
            return bArr2;
        }
        throw new IllegalArgumentException("value must be a block.");
    }

    public static int o(int i6) {
        if (i6 != 20) {
            if (i6 != 30) {
                switch (i6) {
                    case 5:
                        return 80000;
                    case 6:
                        return 768000;
                    case 7:
                        return 192000;
                    case 8:
                        return 2250000;
                    case 9:
                        return 40000;
                    case 10:
                        return 100000;
                    case 11:
                        return 16000;
                    case 12:
                        return 7000;
                    default:
                        switch (i6) {
                            case 14:
                                return 3062500;
                            case 15:
                                return 8000;
                            case 16:
                                return 256000;
                            case 17:
                                return 336000;
                            case 18:
                                return 768000;
                            default:
                                throw new IllegalArgumentException();
                        }
                }
            }
            return 2250000;
        }
        return 63750;
    }

    public static int p(int i6, byte[] bArr) {
        int i7 = bArr[i6] & 255;
        int i8 = bArr[i6 + 1] & 255;
        int i9 = bArr[i6 + 2] & 255;
        return ((bArr[i6 + 3] & 255) << 24) | (i8 << 8) | i7 | (i9 << 16);
    }

    public static int q(long j6) {
        boolean z5;
        int i6 = (int) j6;
        if (i6 == j6) {
            z5 = true;
        } else {
            z5 = false;
        }
        Ct.S(z5, "Out of range: %s", j6);
        return i6;
    }

    public static int r(Object obj) {
        int hashCode;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return a(hashCode);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        if (r5 != (-1)) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        J(r1, r7, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r12[r5] = (r12[r5] & r4) | (r7 & r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int s(Object obj, Object obj2, int i6, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int r5 = r(obj);
        int i7 = r5 & i6;
        int y5 = y(i7, obj3);
        if (y5 != 0) {
            int i8 = ~i6;
            int i9 = r5 & i8;
            int i10 = -1;
            while (true) {
                int i11 = y5 - 1;
                int i12 = iArr[i11];
                int i13 = i12 & i6;
                if ((i12 & i8) != i9 || !Ct.u(obj, objArr[i11]) || (objArr2 != null && !Ct.u(obj2, objArr2[i11]))) {
                    if (i13 == 0) {
                        break;
                    }
                    i10 = i11;
                    y5 = i13;
                }
            }
        }
        return -1;
    }

    public static long t(long j6, long j7, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j8 = j6 / j7;
        long j9 = j6 - (j7 * j8);
        if (j9 != 0) {
            int i6 = ((int) ((j6 ^ j7) >> 63)) | 1;
            switch (AbstractC0623ev.f12067a[roundingMode.ordinal()]) {
                case 1:
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                case 2:
                    return j8;
                case 3:
                    if (i6 >= 0) {
                        return j8;
                    }
                    break;
                case 4:
                    break;
                case 5:
                    if (i6 <= 0) {
                        return j8;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    long abs = Math.abs(j9);
                    long abs2 = abs - (Math.abs(j7) - abs);
                    if (abs2 == 0) {
                        if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j8) == 0)) {
                            return j8;
                        }
                    } else if (abs2 <= 0) {
                        return j8;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
            return j8 + i6;
        }
        return j8;
    }

    public static Qu u(AbstractC1323uu abstractC1323uu, AbstractC1323uu abstractC1323uu2) {
        Ct.K(abstractC1323uu, "set1");
        Ct.K(abstractC1323uu2, "set2");
        return new Qu(abstractC1323uu, abstractC1323uu2);
    }

    public static String v(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String str2;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            length = objArr.length;
            if (i7 >= length) {
                break;
            }
            Object obj = objArr[i7];
            if (obj == null) {
                str2 = "null";
            } else {
                try {
                    str2 = obj.toString();
                } catch (Exception e) {
                    String o5 = Up.o(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(o5), (Throwable) e);
                    str2 = "<" + o5 + " threw " + e.getClass().getName() + ">";
                }
            }
            objArr[i7] = str2;
            i7++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i8 = 0;
        while (true) {
            length2 = objArr.length;
            if (i6 >= length2 || (indexOf = str.indexOf("%s", i8)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i8, indexOf);
            sb.append(objArr[i6]);
            i6++;
            i8 = indexOf + 2;
        }
        sb.append((CharSequence) str, i8, str.length());
        if (i6 < length2) {
            sb.append(" [");
            sb.append(objArr[i6]);
            for (int i9 = i6 + 1; i9 < objArr.length; i9++) {
                sb.append(", ");
                sb.append(objArr[i9]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static LinkedHashMap w(int i6) {
        int i7;
        if (i6 < 3) {
            i7 = i6 + 1;
        } else if (i6 < 1073741824) {
            i7 = (int) ((i6 / 0.75f) + 1.0f);
        } else {
            i7 = Integer.MAX_VALUE;
        }
        return new LinkedHashMap(i7);
    }

    public static boolean x(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static int y(int i6, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i6] & 255;
        }
        if (obj instanceof short[]) {
            return (char) ((short[]) obj)[i6];
        }
        return ((int[]) obj)[i6];
    }

    public static long z(long j6, long j7) {
        Ct.p("a", j6);
        Ct.p("b", j7);
        if (j6 == 0) {
            return j7;
        }
        if (j7 == 0) {
            return j6;
        }
        int numberOfTrailingZeros = Long.numberOfTrailingZeros(j6);
        long j8 = j6 >> numberOfTrailingZeros;
        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(j7);
        long j9 = j7 >> numberOfTrailingZeros2;
        while (j8 != j9) {
            long j10 = j8 - j9;
            long j11 = (j10 >> 63) & j10;
            long j12 = (j10 - j11) - j11;
            j8 = j12 >> Long.numberOfTrailingZeros(j12);
            j9 += j11;
        }
        return j8 << Math.min(numberOfTrailingZeros, numberOfTrailingZeros2);
    }
}
