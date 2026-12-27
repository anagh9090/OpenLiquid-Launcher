package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.gms.internal.ads.vx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1370vx {

    /* renamed from: a, reason: collision with root package name */
    public int f15083a;

    /* renamed from: b, reason: collision with root package name */
    public Object f15084b;

    public static int c(int i6) {
        return (i6 >>> 1) ^ (-(i6 & 1));
    }

    public static long d(long j6) {
        return (j6 >>> 1) ^ (-(1 & j6));
    }

    public static C1340vA e(byte[] bArr, int i6, int i7) {
        C1340vA c1340vA = new C1340vA(bArr, i6, i7);
        try {
            c1340vA.l(i7);
            return c1340vA;
        } catch (TA e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract String A();

    public abstract void B();

    public abstract void C(int i6);

    public abstract boolean a();

    public abstract boolean b();

    public abstract double f();

    public abstract int g();

    public abstract float h();

    public abstract int[] i(int[] iArr, int i6);

    public abstract int j();

    public ByteBuffer k(int i6, byte[] bArr) {
        int[] i7 = i(AbstractC1194rx.d(bArr), i6);
        int[] iArr = (int[]) i7.clone();
        AbstractC1194rx.b(iArr);
        for (int i8 = 0; i8 < 16; i8++) {
            i7[i8] = i7[i8] + iArr[i8];
        }
        ByteBuffer order = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        order.asIntBuffer().put(i7, 0, 16);
        return order;
    }

    public abstract int l(int i6);

    public abstract int m();

    public abstract int n();

    public abstract int o();

    public abstract int p();

    public abstract int q();

    public abstract int r();

    public abstract int s();

    public abstract long t();

    public abstract long u();

    public abstract long v();

    public abstract long w();

    public abstract long x();

    public abstract C1208sA y();

    public abstract String z();
}
