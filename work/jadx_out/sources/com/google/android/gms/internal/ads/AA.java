package com.google.android.gms.internal.ads;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class AA extends Ct {

    /* renamed from: m, reason: collision with root package name */
    public static final Logger f7166m = Logger.getLogger(AA.class.getName());

    /* renamed from: n, reason: collision with root package name */
    public static final boolean f7167n = AbstractC1473yB.e;

    /* renamed from: l, reason: collision with root package name */
    public Cl f7168l;

    public static int Y(String str) {
        int length;
        try {
            length = BB.c(str);
        } catch (AB unused) {
            length = str.getBytes(RA.f9955a).length;
        }
        return Z(length) + length;
    }

    public static int Z(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public static int a0(long j6) {
        return (640 - (Long.numberOfLeadingZeros(j6) * 9)) >>> 6;
    }

    public final void b0(String str, AB ab) {
        f7166m.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) ab);
        byte[] bytes = str.getBytes(RA.f9955a);
        try {
            int length = bytes.length;
            p0(length);
            s(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new X0.c(e);
        }
    }

    public abstract void c0(byte b2);

    public abstract void d0(int i6, boolean z5);

    public abstract void e0(int i6, AbstractC1296uA abstractC1296uA);

    public abstract void f0(int i6, int i7);

    public abstract void g0(int i6);

    public abstract void h0(int i6, long j6);

    public abstract void i0(long j6);

    public abstract void j0(int i6, int i7);

    public abstract void k0(int i6);

    public abstract void l0(int i6, AbstractC0901lA abstractC0901lA, InterfaceC1122qB interfaceC1122qB);

    public abstract void m0(int i6, String str);

    public abstract void n0(int i6, int i7);

    public abstract void o0(int i6, int i7);

    public abstract void p0(int i6);

    public abstract void q0(int i6, long j6);

    public abstract void r0(long j6);
}
