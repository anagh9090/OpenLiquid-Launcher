package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.s1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1199s1 {

    /* renamed from: a, reason: collision with root package name */
    public int f14058a;

    /* renamed from: b, reason: collision with root package name */
    public int f14059b;

    /* renamed from: c, reason: collision with root package name */
    public Object f14060c;

    /* renamed from: d, reason: collision with root package name */
    public Object f14061d;

    public C1199s1() {
        this.f14060c = new long[10];
        this.f14061d = new Object[10];
    }

    public synchronized int a() {
        return this.f14059b;
    }

    public synchronized Object b() {
        if (this.f14059b == 0) {
            return null;
        }
        return g();
    }

    public synchronized Object c(long j6) {
        Object obj;
        obj = null;
        while (this.f14059b > 0 && j6 - ((long[]) this.f14060c)[this.f14058a] >= 0) {
            obj = g();
        }
        return obj;
    }

    public synchronized void d() {
        try {
            Qs qs = (Qs) this.f14061d;
            if (qs.f9910b) {
                qs.f9909a.C2((byte[]) this.f14060c);
                ((Qs) this.f14061d).f9909a.L0(this.f14058a);
                ((Qs) this.f14061d).f9909a.y(this.f14059b);
                ((Qs) this.f14061d).f9909a.Q2();
                ((Qs) this.f14061d).f9909a.c();
            }
        } catch (RemoteException unused) {
        }
    }

    public synchronized void e(long j6, Object obj) {
        try {
            if (this.f14059b > 0) {
                if (j6 <= ((long[]) this.f14060c)[((this.f14058a + r0) - 1) % ((Object[]) this.f14061d).length]) {
                    f();
                }
            }
            int length = ((Object[]) this.f14061d).length;
            if (this.f14059b >= length) {
                int i6 = length + length;
                long[] jArr = new long[i6];
                Object[] objArr = new Object[i6];
                int i7 = this.f14058a;
                int i8 = length - i7;
                System.arraycopy((long[]) this.f14060c, i7, jArr, 0, i8);
                System.arraycopy((Object[]) this.f14061d, this.f14058a, objArr, 0, i8);
                int i9 = this.f14058a;
                if (i9 > 0) {
                    System.arraycopy((long[]) this.f14060c, 0, jArr, i8, i9);
                    System.arraycopy((Object[]) this.f14061d, 0, objArr, i8, this.f14058a);
                }
                this.f14060c = jArr;
                this.f14061d = objArr;
                this.f14058a = 0;
            }
            int i10 = this.f14058a;
            int i11 = this.f14059b;
            Object[] objArr2 = (Object[]) this.f14061d;
            int length2 = (i10 + i11) % objArr2.length;
            ((long[]) this.f14060c)[length2] = j6;
            objArr2[length2] = obj;
            this.f14059b = i11 + 1;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void f() {
        this.f14058a = 0;
        this.f14059b = 0;
        Arrays.fill((Object[]) this.f14061d, (Object) null);
    }

    public Object g() {
        boolean z5;
        if (this.f14059b > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        Object[] objArr = (Object[]) this.f14061d;
        int i6 = this.f14058a;
        Object obj = objArr[i6];
        objArr[i6] = null;
        this.f14058a = (i6 + 1) % objArr.length;
        this.f14059b--;
        return obj;
    }

    public C1199s1(int i6, ArrayList arrayList, int i7, S3 s32) {
        this.f14058a = i6;
        this.f14060c = arrayList;
        this.f14059b = i7;
        this.f14061d = s32;
    }

    public /* synthetic */ C1199s1(Qs qs, byte[] bArr) {
        this.f14061d = qs;
        this.f14060c = bArr;
    }
}
