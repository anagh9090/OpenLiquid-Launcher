package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.ads.vB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1341vB extends AbstractC1429xB {
    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final byte R0(long j6) {
        return Memory.peekByte((int) j6);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final double U0(long j6, Object obj) {
        return Double.longBitsToDouble(((Unsafe) this.f15282k).getLong(obj, j6));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final float V0(long j6, Object obj) {
        return Float.intBitsToFloat(((Unsafe) this.f15282k).getInt(obj, j6));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final void X0(long j6, byte[] bArr, long j7, long j8) {
        Memory.peekByteArray((int) j6, bArr, (int) j7, (int) j8);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final void Y0(Object obj, long j6, boolean z5) {
        if (AbstractC1473yB.f15522h) {
            AbstractC1473yB.c(obj, j6, z5 ? (byte) 1 : (byte) 0);
        } else {
            AbstractC1473yB.d(obj, j6, z5 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final void Z0(Object obj, long j6, byte b2) {
        if (AbstractC1473yB.f15522h) {
            AbstractC1473yB.c(obj, j6, b2);
        } else {
            AbstractC1473yB.d(obj, j6, b2);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final void a1(Object obj, long j6, double d6) {
        ((Unsafe) this.f15282k).putLong(obj, j6, Double.doubleToLongBits(d6));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final void b1(Object obj, long j6, float f6) {
        ((Unsafe) this.f15282k).putInt(obj, j6, Float.floatToIntBits(f6));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final boolean c1(long j6, Object obj) {
        if (AbstractC1473yB.f15522h) {
            return AbstractC1473yB.o(j6, obj);
        }
        return AbstractC1473yB.p(j6, obj);
    }
}
