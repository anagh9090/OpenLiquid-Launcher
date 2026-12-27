package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.rB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1165rB {

    /* renamed from: a, reason: collision with root package name */
    public static final C1110q f13937a;

    static {
        C0772iB c0772iB = C0772iB.f12463c;
        f13937a = new C1110q(7);
    }

    public static void a(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            boolean z6 = list instanceof YA;
            int i7 = 0;
            AA aa = (AA) cl.f7545l;
            if (z6) {
                YA ya = (YA) list;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < ya.f11029m; i9++) {
                        i8 += AA.a0(ya.d(i9));
                    }
                    aa.p0(i8);
                    while (i7 < ya.f11029m) {
                        aa.r0(ya.d(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < ya.f11029m) {
                    aa.q0(i6, ya.d(i7));
                    i7++;
                }
                return;
            }
            if (z5) {
                aa.n0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += AA.a0(((Long) list.get(i11)).longValue());
                }
                aa.p0(i10);
                while (i7 < list.size()) {
                    aa.r0(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                aa.q0(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
        }
    }

    public static void b(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            boolean z6 = list instanceof KA;
            int i7 = 0;
            AA aa = (AA) cl.f7545l;
            if (z6) {
                KA ka = (KA) list;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < ka.f9046m; i9++) {
                        ka.d(i9);
                        i8 += 4;
                    }
                    aa.p0(i8);
                    while (i7 < ka.f9046m) {
                        aa.g0(ka.d(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < ka.f9046m) {
                    aa.f0(i6, ka.d(i7));
                    i7++;
                }
                return;
            }
            if (z5) {
                aa.n0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    i10 += 4;
                }
                aa.p0(i10);
                while (i7 < list.size()) {
                    aa.g0(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                aa.f0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void c(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            boolean z6 = list instanceof YA;
            int i7 = 0;
            AA aa = (AA) cl.f7545l;
            if (z6) {
                YA ya = (YA) list;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < ya.f11029m; i9++) {
                        ya.d(i9);
                        i8 += 8;
                    }
                    aa.p0(i8);
                    while (i7 < ya.f11029m) {
                        aa.i0(ya.d(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < ya.f11029m) {
                    aa.h0(i6, ya.d(i7));
                    i7++;
                }
                return;
            }
            if (z5) {
                aa.n0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Long) list.get(i11)).getClass();
                    i10 += 8;
                }
                aa.p0(i10);
                while (i7 < list.size()) {
                    aa.i0(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                aa.h0(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
        }
    }

    public static void d(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            boolean z6 = list instanceof KA;
            int i7 = 0;
            AA aa = (AA) cl.f7545l;
            if (z6) {
                KA ka = (KA) list;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < ka.f9046m; i9++) {
                        int d6 = ka.d(i9);
                        i8 += AA.Z((d6 >> 31) ^ (d6 + d6));
                    }
                    aa.p0(i8);
                    while (i7 < ka.f9046m) {
                        int d7 = ka.d(i7);
                        aa.p0((d7 >> 31) ^ (d7 + d7));
                        i7++;
                    }
                    return;
                }
                while (i7 < ka.f9046m) {
                    int d8 = ka.d(i7);
                    aa.o0(i6, (d8 >> 31) ^ (d8 + d8));
                    i7++;
                }
                return;
            }
            if (z5) {
                aa.n0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    int intValue = ((Integer) list.get(i11)).intValue();
                    i10 += AA.Z((intValue >> 31) ^ (intValue + intValue));
                }
                aa.p0(i10);
                while (i7 < list.size()) {
                    int intValue2 = ((Integer) list.get(i7)).intValue();
                    aa.p0((intValue2 >> 31) ^ (intValue2 + intValue2));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                int intValue3 = ((Integer) list.get(i7)).intValue();
                aa.o0(i6, (intValue3 >> 31) ^ (intValue3 + intValue3));
                i7++;
            }
        }
    }

    public static void e(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            boolean z6 = list instanceof YA;
            int i7 = 0;
            AA aa = (AA) cl.f7545l;
            if (z6) {
                YA ya = (YA) list;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < ya.f11029m; i9++) {
                        long d6 = ya.d(i9);
                        i8 += AA.a0((d6 >> 63) ^ (d6 + d6));
                    }
                    aa.p0(i8);
                    while (i7 < ya.f11029m) {
                        long d7 = ya.d(i7);
                        aa.r0((d7 >> 63) ^ (d7 + d7));
                        i7++;
                    }
                    return;
                }
                while (i7 < ya.f11029m) {
                    long d8 = ya.d(i7);
                    aa.q0(i6, (d8 >> 63) ^ (d8 + d8));
                    i7++;
                }
                return;
            }
            if (z5) {
                aa.n0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    long longValue = ((Long) list.get(i11)).longValue();
                    i10 += AA.a0((longValue >> 63) ^ (longValue + longValue));
                }
                aa.p0(i10);
                while (i7 < list.size()) {
                    long longValue2 = ((Long) list.get(i7)).longValue();
                    aa.r0((longValue2 >> 63) ^ (longValue2 + longValue2));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                long longValue3 = ((Long) list.get(i7)).longValue();
                aa.q0(i6, (longValue3 >> 63) ^ (longValue3 + longValue3));
                i7++;
            }
        }
    }

    public static void f(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            boolean z6 = list instanceof KA;
            int i7 = 0;
            AA aa = (AA) cl.f7545l;
            if (z6) {
                KA ka = (KA) list;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < ka.f9046m; i9++) {
                        i8 += AA.Z(ka.d(i9));
                    }
                    aa.p0(i8);
                    while (i7 < ka.f9046m) {
                        aa.p0(ka.d(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < ka.f9046m) {
                    aa.o0(i6, ka.d(i7));
                    i7++;
                }
                return;
            }
            if (z5) {
                aa.n0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += AA.Z(((Integer) list.get(i11)).intValue());
                }
                aa.p0(i10);
                while (i7 < list.size()) {
                    aa.p0(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                aa.o0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void g(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            boolean z6 = list instanceof YA;
            int i7 = 0;
            AA aa = (AA) cl.f7545l;
            if (z6) {
                YA ya = (YA) list;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < ya.f11029m; i9++) {
                        i8 += AA.a0(ya.d(i9));
                    }
                    aa.p0(i8);
                    while (i7 < ya.f11029m) {
                        aa.r0(ya.d(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < ya.f11029m) {
                    aa.q0(i6, ya.d(i7));
                    i7++;
                }
                return;
            }
            if (z5) {
                aa.n0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += AA.a0(((Long) list.get(i11)).longValue());
                }
                aa.p0(i10);
                while (i7 < list.size()) {
                    aa.r0(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                aa.q0(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
        }
    }

    public static boolean h(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static int i(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof KA) {
            KA ka = (KA) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += AA.a0(ka.d(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += AA.a0(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int j(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AA.Z(i6 << 3) + 4) * size;
    }

    public static int k(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AA.Z(i6 << 3) + 8) * size;
    }

    public static int l(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof KA) {
            KA ka = (KA) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += AA.a0(ka.d(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += AA.a0(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int m(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof YA) {
            YA ya = (YA) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += AA.a0(ya.d(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += AA.a0(((Long) list.get(i6)).longValue());
            i6++;
        }
        return i8;
    }

    public static int n(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof KA) {
            KA ka = (KA) list;
            int i7 = 0;
            while (i6 < size) {
                int d6 = ka.d(i6);
                i7 += AA.Z((d6 >> 31) ^ (d6 + d6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            int intValue = ((Integer) list.get(i6)).intValue();
            i8 += AA.Z((intValue >> 31) ^ (intValue + intValue));
            i6++;
        }
        return i8;
    }

    public static int o(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof YA) {
            YA ya = (YA) list;
            int i7 = 0;
            while (i6 < size) {
                long d6 = ya.d(i6);
                i7 += AA.a0((d6 >> 63) ^ (d6 + d6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            long longValue = ((Long) list.get(i6)).longValue();
            i8 += AA.a0((longValue >> 63) ^ (longValue + longValue));
            i6++;
        }
        return i8;
    }

    public static int p(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof KA) {
            KA ka = (KA) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += AA.Z(ka.d(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += AA.Z(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int q(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof YA) {
            YA ya = (YA) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += AA.a0(ya.d(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += AA.a0(((Long) list.get(i6)).longValue());
            i6++;
        }
        return i8;
    }

    public static Object r(Object obj, int i6, QA qa, MA ma, Object obj2, C1110q c1110q) {
        if (ma == null) {
            return obj2;
        }
        if (AbstractC1854a.v(qa)) {
            int size = qa.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                Integer num = (Integer) qa.get(i8);
                int intValue = num.intValue();
                if (ma.b(intValue)) {
                    if (i8 != i7) {
                        qa.set(i7, num);
                    }
                    i7++;
                } else {
                    if (obj2 == null) {
                        c1110q.getClass();
                        obj2 = C1110q.l(obj);
                    }
                    c1110q.getClass();
                    ((C1253tB) obj2).c(i6 << 3, Long.valueOf(intValue));
                }
            }
            if (i7 != size) {
                qa.subList(i7, size).clear();
            }
            return obj2;
        }
        Iterator it = qa.iterator();
        while (it.hasNext()) {
            int intValue2 = ((Integer) it.next()).intValue();
            if (!ma.b(intValue2)) {
                if (obj2 == null) {
                    c1110q.getClass();
                    obj2 = C1110q.l(obj);
                }
                c1110q.getClass();
                ((C1253tB) obj2).c(i6 << 3, Long.valueOf(intValue2));
                it.remove();
            }
        }
        return obj2;
    }

    public static void s(Object obj, Object obj2) {
        JA ja = (JA) obj;
        C1253tB c1253tB = ja.zzt;
        C1253tB c1253tB2 = ((JA) obj2).zzt;
        C1253tB c1253tB3 = C1253tB.f14231f;
        if (!c1253tB3.equals(c1253tB2)) {
            if (c1253tB3.equals(c1253tB)) {
                int i6 = c1253tB.f14232a + c1253tB2.f14232a;
                int[] copyOf = Arrays.copyOf(c1253tB.f14233b, i6);
                System.arraycopy(c1253tB2.f14233b, 0, copyOf, c1253tB.f14232a, c1253tB2.f14232a);
                Object[] copyOf2 = Arrays.copyOf(c1253tB.f14234c, i6);
                System.arraycopy(c1253tB2.f14234c, 0, copyOf2, c1253tB.f14232a, c1253tB2.f14232a);
                c1253tB = new C1253tB(i6, copyOf, copyOf2, true);
            } else {
                c1253tB.getClass();
                if (!c1253tB2.equals(c1253tB3)) {
                    if (c1253tB.e) {
                        int i7 = c1253tB.f14232a + c1253tB2.f14232a;
                        c1253tB.e(i7);
                        System.arraycopy(c1253tB2.f14233b, 0, c1253tB.f14233b, c1253tB.f14232a, c1253tB2.f14232a);
                        System.arraycopy(c1253tB2.f14234c, 0, c1253tB.f14234c, c1253tB.f14232a, c1253tB2.f14232a);
                        c1253tB.f14232a = i7;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        ja.zzt = c1253tB;
    }

    public static void t(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            if (!(list instanceof AbstractC1077pA)) {
                AA aa = (AA) cl.f7545l;
                int i7 = 0;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < list.size(); i9++) {
                        ((Boolean) list.get(i9)).getClass();
                        i8++;
                    }
                    aa.p0(i8);
                    while (i7 < list.size()) {
                        aa.c0(((Boolean) list.get(i7)).booleanValue() ? (byte) 1 : (byte) 0);
                        i7++;
                    }
                    return;
                }
                while (i7 < list.size()) {
                    aa.d0(i6, ((Boolean) list.get(i7)).booleanValue());
                    i7++;
                }
                return;
            }
            throw new ClassCastException();
        }
    }

    public static void u(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            if (!(list instanceof BA)) {
                AA aa = (AA) cl.f7545l;
                int i7 = 0;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < list.size(); i9++) {
                        ((Double) list.get(i9)).getClass();
                        i8 += 8;
                    }
                    aa.p0(i8);
                    while (i7 < list.size()) {
                        aa.i0(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
                        i7++;
                    }
                    return;
                }
                while (i7 < list.size()) {
                    aa.h0(i6, Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
                    i7++;
                }
                return;
            }
            throw new ClassCastException();
        }
    }

    public static void v(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            boolean z6 = list instanceof KA;
            int i7 = 0;
            AA aa = (AA) cl.f7545l;
            if (z6) {
                KA ka = (KA) list;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < ka.f9046m; i9++) {
                        i8 += AA.a0(ka.d(i9));
                    }
                    aa.p0(i8);
                    while (i7 < ka.f9046m) {
                        aa.k0(ka.d(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < ka.f9046m) {
                    aa.j0(i6, ka.d(i7));
                    i7++;
                }
                return;
            }
            if (z5) {
                aa.n0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += AA.a0(((Integer) list.get(i11)).intValue());
                }
                aa.p0(i10);
                while (i7 < list.size()) {
                    aa.k0(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                aa.j0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void w(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            boolean z6 = list instanceof KA;
            int i7 = 0;
            AA aa = (AA) cl.f7545l;
            if (z6) {
                KA ka = (KA) list;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < ka.f9046m; i9++) {
                        ka.d(i9);
                        i8 += 4;
                    }
                    aa.p0(i8);
                    while (i7 < ka.f9046m) {
                        aa.g0(ka.d(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < ka.f9046m) {
                    aa.f0(i6, ka.d(i7));
                    i7++;
                }
                return;
            }
            if (z5) {
                aa.n0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    i10 += 4;
                }
                aa.p0(i10);
                while (i7 < list.size()) {
                    aa.g0(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                aa.f0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void x(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            boolean z6 = list instanceof YA;
            int i7 = 0;
            AA aa = (AA) cl.f7545l;
            if (z6) {
                YA ya = (YA) list;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < ya.f11029m; i9++) {
                        ya.d(i9);
                        i8 += 8;
                    }
                    aa.p0(i8);
                    while (i7 < ya.f11029m) {
                        aa.i0(ya.d(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < ya.f11029m) {
                    aa.h0(i6, ya.d(i7));
                    i7++;
                }
                return;
            }
            if (z5) {
                aa.n0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Long) list.get(i11)).getClass();
                    i10 += 8;
                }
                aa.p0(i10);
                while (i7 < list.size()) {
                    aa.i0(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                aa.h0(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
        }
    }

    public static void y(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            if (!(list instanceof FA)) {
                AA aa = (AA) cl.f7545l;
                int i7 = 0;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < list.size(); i9++) {
                        ((Float) list.get(i9)).getClass();
                        i8 += 4;
                    }
                    aa.p0(i8);
                    while (i7 < list.size()) {
                        aa.g0(Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                        i7++;
                    }
                    return;
                }
                while (i7 < list.size()) {
                    aa.f0(i6, Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                    i7++;
                }
                return;
            }
            throw new ClassCastException();
        }
    }

    public static void z(int i6, List list, Cl cl, boolean z5) {
        if (list != null && !list.isEmpty()) {
            cl.getClass();
            boolean z6 = list instanceof KA;
            int i7 = 0;
            AA aa = (AA) cl.f7545l;
            if (z6) {
                KA ka = (KA) list;
                if (z5) {
                    aa.n0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < ka.f9046m; i9++) {
                        i8 += AA.a0(ka.d(i9));
                    }
                    aa.p0(i8);
                    while (i7 < ka.f9046m) {
                        aa.k0(ka.d(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < ka.f9046m) {
                    aa.j0(i6, ka.d(i7));
                    i7++;
                }
                return;
            }
            if (z5) {
                aa.n0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += AA.a0(((Integer) list.get(i11)).intValue());
                }
                aa.p0(i10);
                while (i7 < list.size()) {
                    aa.k0(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                aa.j0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }
}
