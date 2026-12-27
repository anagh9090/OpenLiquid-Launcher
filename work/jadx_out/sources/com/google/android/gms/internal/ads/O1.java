package com.google.android.gms.internal.ads;

import java.io.EOFException;

/* loaded from: classes.dex */
public final class O1 {

    /* renamed from: a, reason: collision with root package name */
    public int f9532a;

    /* renamed from: b, reason: collision with root package name */
    public long f9533b;

    /* renamed from: c, reason: collision with root package name */
    public int f9534c;

    /* renamed from: d, reason: collision with root package name */
    public int f9535d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f9536f = new int[255];
    public final C0660fo g = new C0660fo(255);

    public final boolean a(B b2, boolean z5) {
        boolean z6;
        boolean z7;
        this.f9532a = 0;
        this.f9533b = 0L;
        this.f9534c = 0;
        this.f9535d = 0;
        this.e = 0;
        C0660fo c0660fo = this.g;
        c0660fo.f(27);
        try {
            z6 = b2.D(c0660fo.f12171a, 0, 27, z5);
        } catch (EOFException e) {
            if (z5) {
                z6 = false;
            } else {
                throw e;
            }
        }
        if (z6 && c0660fo.C() == 1332176723) {
            if (c0660fo.u() != 0) {
                if (!z5) {
                    throw C1303ua.b("unsupported bit stream revision");
                }
            } else {
                this.f9532a = c0660fo.u();
                this.f9533b = c0660fo.z();
                c0660fo.A();
                c0660fo.A();
                c0660fo.A();
                int u4 = c0660fo.u();
                this.f9534c = u4;
                this.f9535d = u4 + 27;
                c0660fo.f(u4);
                try {
                    z7 = b2.D(c0660fo.f12171a, 0, this.f9534c, z5);
                } catch (EOFException e4) {
                    if (z5) {
                        z7 = false;
                    } else {
                        throw e4;
                    }
                }
                if (z7) {
                    for (int i6 = 0; i6 < this.f9534c; i6++) {
                        int u5 = c0660fo.u();
                        this.f9536f[i6] = u5;
                        this.e += u5;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        if (r13 == (-1)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        if (r12.f7257n >= r13) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0076, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        r1 = java.lang.Math.min(r12.f7260q, 1);
        r12.m(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        if (r1 != 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        r1 = r12.k(r12.f7254k, 0, java.lang.Math.min(1, 4096), 0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        if (r1 == (-1)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        r12.f7257n += r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r1 != (-1)) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(B b2, long j6) {
        boolean z5;
        boolean z6;
        if (b2.f7257n == b2.a()) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        C0660fo c0660fo = this.g;
        c0660fo.f(4);
        while (true) {
            if (j6 != -1 && b2.f7257n + 4 >= j6) {
                break;
            }
            try {
                z6 = b2.D(c0660fo.f12171a, 0, 4, true);
            } catch (EOFException unused) {
                z6 = false;
            }
            if (!z6) {
                break;
            }
            c0660fo.i(0);
            if (c0660fo.C() != 1332176723) {
                b2.h(1);
            } else {
                b2.f7259p = 0;
                return true;
            }
        }
    }
}
