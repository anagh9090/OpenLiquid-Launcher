package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.gu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0710gu extends AbstractMap implements Serializable {

    /* renamed from: t, reason: collision with root package name */
    public static final Object f12300t = new Object();

    /* renamed from: k, reason: collision with root package name */
    public transient Object f12301k;

    /* renamed from: l, reason: collision with root package name */
    public transient int[] f12302l;

    /* renamed from: m, reason: collision with root package name */
    public transient Object[] f12303m;

    /* renamed from: n, reason: collision with root package name */
    public transient Object[] f12304n;

    /* renamed from: o, reason: collision with root package name */
    public transient int f12305o = Math.min(Math.max(8, 1), 1073741823);

    /* renamed from: p, reason: collision with root package name */
    public transient int f12306p;

    /* renamed from: q, reason: collision with root package name */
    public transient C0622eu f12307q;

    /* renamed from: r, reason: collision with root package name */
    public transient C0622eu f12308r;

    /* renamed from: s, reason: collision with root package name */
    public transient C0492bu f12309s;

    public final int[] a() {
        int[] iArr = this.f12302l;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] b() {
        Object[] objArr = this.f12303m;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] c() {
        Object[] objArr = this.f12304n;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f()) {
            return;
        }
        this.f12305o += 32;
        Map d6 = d();
        if (d6 != null) {
            this.f12305o = Math.min(Math.max(size(), 3), 1073741823);
            d6.clear();
            this.f12301k = null;
            this.f12306p = 0;
            return;
        }
        Arrays.fill(b(), 0, this.f12306p, (Object) null);
        Arrays.fill(c(), 0, this.f12306p, (Object) null);
        Object obj = this.f12301k;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.f12306p, 0);
        this.f12306p = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map d6 = d();
        if (d6 != null) {
            return d6.containsKey(obj);
        }
        if (h(obj) == -1) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map d6 = d();
        if (d6 == null) {
            for (int i6 = 0; i6 < this.f12306p; i6++) {
                if (Ct.u(obj, c()[i6])) {
                    return true;
                }
            }
            return false;
        }
        return d6.containsValue(obj);
    }

    public final Map d() {
        Object obj = this.f12301k;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void e(int i6, int i7) {
        Object obj = this.f12301k;
        Objects.requireNonNull(obj);
        int[] a6 = a();
        Object[] b2 = b();
        Object[] c6 = c();
        int size = size();
        int i8 = size - 1;
        if (i6 < i8) {
            int i9 = i6 + 1;
            Object obj2 = b2[i8];
            b2[i6] = obj2;
            c6[i6] = c6[i8];
            b2[i8] = null;
            c6[i8] = null;
            a6[i6] = a6[i8];
            a6[i8] = 0;
            int r5 = At.r(obj2) & i7;
            int y5 = At.y(r5, obj);
            if (y5 == size) {
                At.J(r5, i9, obj);
                return;
            }
            while (true) {
                int i10 = y5 - 1;
                int i11 = a6[i10];
                int i12 = i11 & i7;
                if (i12 != size) {
                    y5 = i12;
                } else {
                    a6[i10] = (i11 & (~i7)) | (i7 & i9);
                    return;
                }
            }
        } else {
            b2[i6] = null;
            c6[i6] = null;
            a6[i6] = 0;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0622eu c0622eu = this.f12308r;
        if (c0622eu == null) {
            C0622eu c0622eu2 = new C0622eu(this, 0);
            this.f12308r = c0622eu2;
            return c0622eu2;
        }
        return c0622eu;
    }

    public final boolean f() {
        return this.f12301k == null;
    }

    public final int g() {
        return (1 << (this.f12305o & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map d6 = d();
        if (d6 != null) {
            return d6.get(obj);
        }
        int h6 = h(obj);
        if (h6 == -1) {
            return null;
        }
        return c()[h6];
    }

    public final int h(Object obj) {
        if (f()) {
            return -1;
        }
        int r5 = At.r(obj);
        int g = g();
        Object obj2 = this.f12301k;
        Objects.requireNonNull(obj2);
        int y5 = At.y(r5 & g, obj2);
        if (y5 != 0) {
            int i6 = ~g;
            int i7 = r5 & i6;
            do {
                int i8 = y5 - 1;
                int i9 = a()[i8];
                if ((i9 & i6) == i7 && Ct.u(obj, b()[i8])) {
                    return i8;
                }
                y5 = i9 & g;
            } while (y5 != 0);
        }
        return -1;
    }

    public final int i(int i6, int i7, int i8, int i9) {
        int i10 = i7 - 1;
        Object E5 = At.E(i7);
        if (i9 != 0) {
            At.J(i8 & i10, i9 + 1, E5);
        }
        Object obj = this.f12301k;
        Objects.requireNonNull(obj);
        int[] a6 = a();
        for (int i11 = 0; i11 <= i6; i11++) {
            int y5 = At.y(i11, obj);
            while (y5 != 0) {
                int i12 = y5 - 1;
                int i13 = a6[i12];
                int i14 = ((~i6) & i13) | i11;
                int i15 = i14 & i10;
                int y6 = At.y(i15, E5);
                At.J(i15, y5, E5);
                a6[i12] = ((~i10) & i14) | (y6 & i10);
                y5 = i13 & i6;
            }
        }
        this.f12301k = E5;
        this.f12305o = ((32 - Integer.numberOfLeadingZeros(i10)) & 31) | (this.f12305o & (-32));
        return i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public final Object j(Object obj) {
        if (!f()) {
            int g = g();
            Object obj2 = this.f12301k;
            Objects.requireNonNull(obj2);
            int s4 = At.s(obj, null, g, obj2, a(), b(), null);
            if (s4 != -1) {
                Object obj3 = c()[s4];
                e(s4, g);
                this.f12306p--;
                this.f12305o += 32;
                return obj3;
            }
        }
        return f12300t;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C0622eu c0622eu = this.f12307q;
        if (c0622eu == null) {
            C0622eu c0622eu2 = new C0622eu(this, 1);
            this.f12307q = c0622eu2;
            return c0622eu2;
        }
        return c0622eu;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i6;
        int min;
        int i7;
        if (f()) {
            Ct.W("Arrays already allocated", f());
            int i8 = this.f12305o;
            int max = Math.max(i8 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.f12301k = At.E(max2);
            this.f12305o = ((32 - Integer.numberOfLeadingZeros(max2 - 1)) & 31) | (this.f12305o & (-32));
            this.f12302l = new int[i8];
            this.f12303m = new Object[i8];
            this.f12304n = new Object[i8];
        }
        Map d6 = d();
        if (d6 != null) {
            return d6.put(obj, obj2);
        }
        int[] a6 = a();
        Object[] b2 = b();
        Object[] c6 = c();
        int i9 = this.f12306p;
        int i10 = i9 + 1;
        int r5 = At.r(obj);
        int g = g();
        int i11 = r5 & g;
        Object obj3 = this.f12301k;
        Objects.requireNonNull(obj3);
        int y5 = At.y(i11, obj3);
        if (y5 == 0) {
            if (i10 > g) {
                if (g < 32) {
                    i7 = 4;
                } else {
                    i7 = 2;
                }
                g = i(g, (g + 1) * i7, r5, i9);
            } else {
                Object obj4 = this.f12301k;
                Objects.requireNonNull(obj4);
                At.J(i11, i10, obj4);
            }
        } else {
            int i12 = ~g;
            int i13 = r5 & i12;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                int i16 = y5 - 1;
                int i17 = a6[i16];
                int i18 = i17 & i12;
                if (i18 == i13 && Ct.u(obj, b2[i16])) {
                    Object obj5 = c6[i16];
                    c6[i16] = obj2;
                    return obj5;
                }
                int i19 = i17 & g;
                int i20 = i15 + 1;
                if (i19 == 0) {
                    if (i20 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(g() + 1, 1.0f);
                        if (isEmpty()) {
                            i14 = -1;
                        }
                        while (i14 >= 0) {
                            linkedHashMap.put(b()[i14], c()[i14]);
                            int i21 = i14 + 1;
                            if (i21 >= this.f12306p) {
                                i14 = -1;
                            } else {
                                i14 = i21;
                            }
                        }
                        this.f12301k = linkedHashMap;
                        this.f12302l = null;
                        this.f12303m = null;
                        this.f12304n = null;
                        this.f12305o += 32;
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i10 > g) {
                        if (g < 32) {
                            i6 = 4;
                        } else {
                            i6 = 2;
                        }
                        g = i(g, (g + 1) * i6, r5, i9);
                    } else {
                        a6[i16] = i18 | (i10 & g);
                    }
                } else {
                    i15 = i20;
                    y5 = i19;
                }
            }
        }
        int length = a().length;
        if (i10 > length && (min = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.f12302l = Arrays.copyOf(a(), min);
            this.f12303m = Arrays.copyOf(b(), min);
            this.f12304n = Arrays.copyOf(c(), min);
        }
        a()[i9] = (~g) & r5;
        b()[i9] = obj;
        c()[i9] = obj2;
        this.f12306p = i10;
        this.f12305o += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map d6 = d();
        if (d6 != null) {
            return d6.remove(obj);
        }
        Object j6 = j(obj);
        if (j6 == f12300t) {
            return null;
        }
        return j6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map d6 = d();
        if (d6 != null) {
            return d6.size();
        }
        return this.f12306p;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0492bu c0492bu = this.f12309s;
        if (c0492bu == null) {
            C0492bu c0492bu2 = new C0492bu(1, this);
            this.f12309s = c0492bu2;
            return c0492bu2;
        }
        return c0492bu;
    }
}
