package com.google.android.gms.internal.ads;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.pB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1078pB extends AbstractC1296uA {

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f13520r = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* renamed from: m, reason: collision with root package name */
    public final int f13521m;

    /* renamed from: n, reason: collision with root package name */
    public final AbstractC1296uA f13522n;

    /* renamed from: o, reason: collision with root package name */
    public final AbstractC1296uA f13523o;

    /* renamed from: p, reason: collision with root package name */
    public final int f13524p;

    /* renamed from: q, reason: collision with root package name */
    public final int f13525q;

    public C1078pB(AbstractC1296uA abstractC1296uA, AbstractC1296uA abstractC1296uA2) {
        this.f13522n = abstractC1296uA;
        this.f13523o = abstractC1296uA2;
        int h6 = abstractC1296uA.h();
        this.f13524p = h6;
        this.f13521m = abstractC1296uA2.h() + h6;
        this.f13525q = Math.max(abstractC1296uA.j(), abstractC1296uA2.j()) + 1;
    }

    public static int u(int i6) {
        int[] iArr = f13520r;
        if (i6 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i6];
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final byte d(int i6) {
        AbstractC1296uA.t(i6, this.f13521m);
        return e(i6);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final byte e(int i6) {
        int i7 = this.f13524p;
        if (i6 < i7) {
            return this.f13522n.e(i6);
        }
        return this.f13523o.e(i6 - i7);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final boolean equals(Object obj) {
        boolean v5;
        if (obj != this) {
            if (obj instanceof AbstractC1296uA) {
                AbstractC1296uA abstractC1296uA = (AbstractC1296uA) obj;
                int h6 = abstractC1296uA.h();
                int i6 = this.f13521m;
                if (i6 == h6) {
                    if (i6 != 0) {
                        int i7 = this.f14711k;
                        int i8 = abstractC1296uA.f14711k;
                        if (i7 == 0 || i8 == 0 || i7 == i8) {
                            C1034oB c1034oB = new C1034oB(this);
                            C1208sA next = c1034oB.next();
                            C1034oB c1034oB2 = new C1034oB(abstractC1296uA);
                            C1208sA next2 = c1034oB2.next();
                            int i9 = 0;
                            int i10 = 0;
                            int i11 = 0;
                            while (true) {
                                int h7 = next.h() - i9;
                                int h8 = next2.h() - i10;
                                int min = Math.min(h7, h8);
                                if (i9 == 0) {
                                    v5 = next.v(next2, i10, min);
                                } else {
                                    v5 = next2.v(next, i9, min);
                                }
                                if (!v5) {
                                    break;
                                }
                                i11 += min;
                                if (i11 >= i6) {
                                    if (i11 == i6) {
                                        return true;
                                    }
                                    throw new IllegalStateException();
                                }
                                if (min == h7) {
                                    next = c1034oB.next();
                                    i9 = 0;
                                } else {
                                    i9 += min;
                                }
                                if (min == h8) {
                                    next2 = c1034oB2.next();
                                    i10 = 0;
                                } else {
                                    i10 += min;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final int h() {
        return this.f13521m;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final void i(int i6, int i7, int i8, byte[] bArr) {
        int i9 = i6 + i8;
        AbstractC1296uA abstractC1296uA = this.f13522n;
        int i10 = this.f13524p;
        if (i9 <= i10) {
            abstractC1296uA.i(i6, i7, i8, bArr);
            return;
        }
        AbstractC1296uA abstractC1296uA2 = this.f13523o;
        if (i6 >= i10) {
            abstractC1296uA2.i(i6 - i10, i7, i8, bArr);
            return;
        }
        int i11 = i10 - i6;
        abstractC1296uA.i(i6, i7, i11, bArr);
        abstractC1296uA2.i(0, i7 + i11, i8 - i11, bArr);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C0902lB(this);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final int j() {
        return this.f13525q;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final boolean k() {
        if (this.f13521m >= u(this.f13525q)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final int l(int i6, int i7, int i8) {
        int i9 = i7 + i8;
        AbstractC1296uA abstractC1296uA = this.f13522n;
        int i10 = this.f13524p;
        if (i9 <= i10) {
            return abstractC1296uA.l(i6, i7, i8);
        }
        AbstractC1296uA abstractC1296uA2 = this.f13523o;
        if (i7 >= i10) {
            return abstractC1296uA2.l(i6, i7 - i10, i8);
        }
        int i11 = i10 - i7;
        return abstractC1296uA2.l(abstractC1296uA.l(i6, i7, i11), 0, i8 - i11);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final AbstractC1296uA m(int i6, int i7) {
        int i8 = this.f13521m;
        int p5 = AbstractC1296uA.p(i6, i7, i8);
        if (p5 == 0) {
            return AbstractC1296uA.f14710l;
        }
        if (p5 == i8) {
            return this;
        }
        AbstractC1296uA abstractC1296uA = this.f13522n;
        int i9 = this.f13524p;
        if (i7 <= i9) {
            return abstractC1296uA.m(i6, i7);
        }
        AbstractC1296uA abstractC1296uA2 = this.f13523o;
        if (i6 >= i9) {
            return abstractC1296uA2.m(i6 - i9, i7 - i9);
        }
        return new C1078pB(abstractC1296uA.m(i6, abstractC1296uA.h()), abstractC1296uA2.m(0, i7 - i9));
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.gms.internal.ads.UA, java.io.InputStream] */
    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final AbstractC1370vx n() {
        boolean z5;
        C1208sA c1208sA;
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(this.f13525q);
        arrayDeque.push(this);
        AbstractC1296uA abstractC1296uA = this.f13522n;
        while (abstractC1296uA instanceof C1078pB) {
            C1078pB c1078pB = (C1078pB) abstractC1296uA;
            arrayDeque.push(c1078pB);
            abstractC1296uA = c1078pB.f13522n;
        }
        C1208sA c1208sA2 = (C1208sA) abstractC1296uA;
        while (true) {
            if (c1208sA2 != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                if (c1208sA2 == null) {
                    throw new NoSuchElementException();
                }
                while (true) {
                    if (arrayDeque.isEmpty()) {
                        c1208sA = null;
                        break;
                    }
                    AbstractC1296uA abstractC1296uA2 = ((C1078pB) arrayDeque.pop()).f13523o;
                    while (abstractC1296uA2 instanceof C1078pB) {
                        C1078pB c1078pB2 = (C1078pB) abstractC1296uA2;
                        arrayDeque.push(c1078pB2);
                        abstractC1296uA2 = c1078pB2.f13522n;
                    }
                    c1208sA = (C1208sA) abstractC1296uA2;
                    if (c1208sA.h() != 0) {
                        break;
                    }
                }
                arrayList.add(ByteBuffer.wrap(c1208sA2.f14074m, c1208sA2.u(), c1208sA2.h()).asReadOnlyBuffer());
                c1208sA2 = c1208sA;
            } else {
                int size = arrayList.size();
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    ByteBuffer byteBuffer = (ByteBuffer) obj;
                    i7 += byteBuffer.remaining();
                    if (byteBuffer.hasArray()) {
                        i6 |= 1;
                    } else if (byteBuffer.isDirect()) {
                        i6 |= 2;
                    } else {
                        i6 |= 4;
                    }
                }
                if (i6 == 2) {
                    return new C1384wA(i7, arrayList);
                }
                ?? inputStream = new InputStream();
                inputStream.f10390k = arrayList.iterator();
                inputStream.f10392m = 0;
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    inputStream.f10392m++;
                }
                inputStream.f10393n = -1;
                if (!inputStream.c()) {
                    inputStream.f10391l = RA.f9957c;
                    inputStream.f10393n = 0;
                    inputStream.f10394o = 0;
                    inputStream.f10398s = 0L;
                }
                return new C1428xA(inputStream);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final void o(AA aa) {
        this.f13522n.o(aa);
        this.f13523o.o(aa);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    /* renamed from: q */
    public final Wu iterator() {
        return new C0902lB(this);
    }
}
