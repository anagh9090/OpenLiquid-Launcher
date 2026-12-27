package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class A6 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final A6 zzi;
    private static volatile InterfaceC0684gB zzj;
    private int zzk;
    private int zzm;
    private int zzn;
    private long zzo;
    private long zzv;
    private int zzw;
    private QA zzl = C0814jB.f12612n;
    private String zzp = "";
    private String zzu = "";

    static {
        A6 a6 = new A6();
        zzi = a6;
        JA.q(A6.class, a6);
    }

    public static void A(A6 a6, long j6) {
        a6.zzk |= 4;
        a6.zzo = j6;
    }

    public static void B(A6 a6, String str) {
        a6.getClass();
        str.getClass();
        a6.zzk |= 8;
        a6.zzp = str;
    }

    public static void C(A6 a6) {
        String str = Build.MODEL;
        a6.getClass();
        str.getClass();
        a6.zzk |= 16;
        a6.zzu = str;
    }

    public static void D(A6 a6, long j6) {
        a6.zzk |= 32;
        a6.zzv = j6;
    }

    public static void E(A6 a6, int i6) {
        a6.zzk |= 64;
        a6.zzw = i6;
    }

    public static C1468y6 F() {
        return (C1468y6) zzi.g();
    }

    public static void x(A6 a6, ArrayList arrayList) {
        QA qa = a6.zzl;
        if (!((AbstractC0945mA) qa).f13095k) {
            a6.zzl = JA.h(qa);
        }
        AbstractC0901lA.c(arrayList, a6.zzl);
    }

    public static void y(A6 a6, int i6) {
        a6.zzk |= 1;
        a6.zzm = i6;
    }

    public static void z(A6 a6, int i6) {
        a6.zzk |= 2;
        a6.zzn = i6;
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object, com.google.android.gms.internal.ads.gB] */
    @Override // com.google.android.gms.internal.ads.JA
    public final Object u(int i6, JA ja) {
        InterfaceC0684gB interfaceC0684gB;
        switch (u.f.a(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0858kB(zzi, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002င\u0000\u0003င\u0001\u0004ဂ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဂ\u0005\bင\u0006", new Object[]{"zzk", "zzl", C1424x6.class, "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw"});
            case 3:
                return new A6();
            case 4:
                return new HA(zzi);
            case 5:
                return zzi;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzj;
                if (interfaceC0684gB2 == null) {
                    synchronized (A6.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzj;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzj = obj;
                                interfaceC0684gB = obj;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return interfaceC0684gB;
                }
                return interfaceC0684gB2;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
