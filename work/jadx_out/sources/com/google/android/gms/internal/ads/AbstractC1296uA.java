package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.uA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1296uA implements Iterable, Serializable {

    /* renamed from: l, reason: collision with root package name */
    public static final C1208sA f14710l = new C1208sA(RA.f9956b);

    /* renamed from: k, reason: collision with root package name */
    public int f14711k = 0;

    static {
        int i6 = AbstractC0989nA.f13233a;
    }

    public static AbstractC1296uA g(Iterator it, int i6) {
        if (i6 > 0) {
            if (i6 == 1) {
                return (AbstractC1296uA) it.next();
            }
            int i7 = i6 >>> 1;
            AbstractC1296uA g = g(it, i7);
            AbstractC1296uA g5 = g(it, i6 - i7);
            if (Integer.MAX_VALUE - g.h() >= g5.h()) {
                if (g5.h() == 0) {
                    return g;
                }
                if (g.h() == 0) {
                    return g5;
                }
                int h6 = g5.h() + g.h();
                if (h6 < 128) {
                    int h7 = g.h();
                    int h8 = g5.h();
                    int i8 = h7 + h8;
                    byte[] bArr = new byte[i8];
                    p(0, h7, g.h());
                    p(0, h7, i8);
                    if (h7 > 0) {
                        g.i(0, 0, h7, bArr);
                    }
                    p(0, h8, g5.h());
                    p(h7, i8, i8);
                    if (h8 > 0) {
                        g5.i(0, h7, h8, bArr);
                    }
                    return new C1208sA(bArr);
                }
                if (g instanceof C1078pB) {
                    C1078pB c1078pB = (C1078pB) g;
                    AbstractC1296uA abstractC1296uA = c1078pB.f13523o;
                    int h9 = g5.h() + abstractC1296uA.h();
                    AbstractC1296uA abstractC1296uA2 = c1078pB.f13522n;
                    if (h9 < 128) {
                        int h10 = abstractC1296uA.h();
                        int h11 = g5.h();
                        int i9 = h10 + h11;
                        byte[] bArr2 = new byte[i9];
                        p(0, h10, abstractC1296uA.h());
                        p(0, h10, i9);
                        if (h10 > 0) {
                            abstractC1296uA.i(0, 0, h10, bArr2);
                        }
                        p(0, h11, g5.h());
                        p(h10, i9, i9);
                        if (h11 > 0) {
                            g5.i(0, h10, h11, bArr2);
                        }
                        return new C1078pB(abstractC1296uA2, new C1208sA(bArr2));
                    }
                    if (abstractC1296uA2.j() > abstractC1296uA.j() && c1078pB.f13525q > g5.j()) {
                        return new C1078pB(abstractC1296uA2, new C1078pB(abstractC1296uA, g5));
                    }
                }
                if (h6 >= C1078pB.u(Math.max(g.j(), g5.j()) + 1)) {
                    return new C1078pB(g, g5);
                }
                Cl cl = new Cl(21);
                cl.s(g);
                cl.s(g5);
                ArrayDeque arrayDeque = (ArrayDeque) cl.f7545l;
                AbstractC1296uA abstractC1296uA3 = (AbstractC1296uA) arrayDeque.pop();
                while (!arrayDeque.isEmpty()) {
                    abstractC1296uA3 = new C1078pB((AbstractC1296uA) arrayDeque.pop(), abstractC1296uA3);
                }
                return abstractC1296uA3;
            }
            throw new IllegalArgumentException(Up.i(g.h(), g5.h(), "ByteString would be too long: ", "+"));
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i6, "length (", ") must be >= 1"));
    }

    public static int p(int i6, int i7, int i8) {
        int i9 = i7 - i6;
        if ((i6 | i7 | i9 | (i8 - i7)) < 0) {
            if (i6 >= 0) {
                if (i7 < i6) {
                    throw new IndexOutOfBoundsException(Up.i(i6, i7, "Beginning index larger than ending index: ", ", "));
                }
                throw new IndexOutOfBoundsException(Up.i(i7, i8, "End index: ", " >= "));
            }
            throw new IndexOutOfBoundsException(AbstractC1854a.n(i6, "Beginning index: ", " < 0"));
        }
        return i9;
    }

    public static AbstractC1296uA r(ArrayList arrayList) {
        int size;
        if (!AbstractC1854a.v(arrayList)) {
            int size2 = arrayList.size();
            size = 0;
            int i6 = 0;
            while (i6 < size2) {
                arrayList.get(i6);
                i6++;
                size++;
            }
        } else {
            size = arrayList.size();
        }
        if (size == 0) {
            return f14710l;
        }
        return g(arrayList.iterator(), size);
    }

    public static C1208sA s(byte[] bArr, int i6, int i7) {
        p(i6, i6 + i7, bArr.length);
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, i6, bArr2, 0, i7);
        return new C1208sA(bArr2);
    }

    public static void t(int i6, int i7) {
        if (((i7 - (i6 + 1)) | i6) < 0) {
            if (i6 < 0) {
                throw new ArrayIndexOutOfBoundsException(Up.j(i6, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(Up.i(i6, i7, "Index > length: ", ", "));
        }
    }

    public final byte[] c() {
        int h6 = h();
        if (h6 == 0) {
            return RA.f9956b;
        }
        byte[] bArr = new byte[h6];
        i(0, 0, h6, bArr);
        return bArr;
    }

    public abstract byte d(int i6);

    public abstract byte e(int i6);

    public abstract boolean equals(Object obj);

    public abstract int h();

    public final int hashCode() {
        int i6 = this.f14711k;
        if (i6 == 0) {
            int h6 = h();
            i6 = l(h6, 0, h6);
            if (i6 == 0) {
                i6 = 1;
            }
            this.f14711k = i6;
        }
        return i6;
    }

    public abstract void i(int i6, int i7, int i8, byte[] bArr);

    public abstract int j();

    public abstract boolean k();

    public abstract int l(int i6, int i7, int i8);

    public abstract AbstractC1296uA m(int i6, int i7);

    public abstract AbstractC1370vx n();

    public abstract void o(AA aa);

    @Override // java.lang.Iterable
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Wu iterator() {
        return new C1121qA(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int h6 = h();
        if (h() <= 50) {
            concat = At.h(this);
        } else {
            concat = At.h(m(0, 47)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(h6);
        sb.append(" contents=\"");
        return Up.q(sb, concat, "\">");
    }
}
