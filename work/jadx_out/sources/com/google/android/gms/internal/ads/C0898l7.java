package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.l7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0898l7 extends JA {
    public static final int zza = 9;
    public static final int zzb = 10;
    public static final int zzc = 11;
    public static final int zzd = 12;
    public static final int zze = 13;
    public static final int zzf = 14;
    public static final int zzg = 15;
    public static final int zzh = 16;
    public static final int zzi = 17;
    public static final int zzj = 18;
    public static final int zzk = 19;
    public static final int zzl = 20;
    public static final int zzm = 21;
    private static final C0898l7 zzn;
    private static volatile InterfaceC0684gB zzo;
    private C0768i7 zzA;
    private C0810j7 zzB;
    private C1292u6 zzC;
    private C1204s6 zzD;
    private A6 zzE;
    private C0418a7 zzF;
    private T6 zzG;
    private int zzp;
    private int zzu;
    private int zzw;
    private H6 zzy;
    private String zzv = "";
    private int zzx = 1000;
    private PA zzz = YA.f11027n;

    static {
        C0898l7 c0898l7 = new C0898l7();
        zzn = c0898l7;
        JA.q(C0898l7.class, c0898l7);
    }

    public static void A(C0898l7 c0898l7, C0768i7 c0768i7) {
        c0898l7.getClass();
        c0898l7.zzA = c0768i7;
        c0898l7.zzp |= 32;
    }

    public static void B(C0898l7 c0898l7, C1204s6 c1204s6) {
        c0898l7.getClass();
        c0898l7.zzD = c1204s6;
        c0898l7.zzp |= 256;
    }

    public static void C(C0898l7 c0898l7, T6 t6) {
        c0898l7.getClass();
        c0898l7.zzG = t6;
        c0898l7.zzp |= 2048;
    }

    public static void E(C0898l7 c0898l7, A6 a6) {
        c0898l7.getClass();
        c0898l7.zzE = a6;
        c0898l7.zzp |= 512;
    }

    public static void F(C0898l7 c0898l7, C0418a7 c0418a7) {
        c0898l7.getClass();
        c0898l7.zzF = c0418a7;
        c0898l7.zzp |= 1024;
    }

    public static C0854k7 I() {
        return (C0854k7) zzn.g();
    }

    public static void x(C0898l7 c0898l7, String str) {
        c0898l7.getClass();
        str.getClass();
        c0898l7.zzp |= 2;
        c0898l7.zzv = str;
    }

    public static void y(C0898l7 c0898l7, ArrayList arrayList) {
        int i6;
        List list = c0898l7.zzz;
        if (!((AbstractC0945mA) list).f13095k) {
            int size = list.size();
            if (size == 0) {
                i6 = 10;
            } else {
                i6 = size + size;
            }
            YA ya = (YA) list;
            if (i6 >= ya.f11029m) {
                c0898l7.zzz = new YA(Arrays.copyOf(ya.f11028l, i6), ya.f11029m, true);
            } else {
                throw new IllegalArgumentException();
            }
        }
        AbstractC0901lA.c(arrayList, c0898l7.zzz);
    }

    public static void z(C0898l7 c0898l7) {
        c0898l7.getClass();
        c0898l7.zzz = YA.f11027n;
    }

    public final String D() {
        return this.zzv;
    }

    public final C1204s6 G() {
        C1204s6 c1204s6 = this.zzD;
        if (c1204s6 == null) {
            return C1204s6.z();
        }
        return c1204s6;
    }

    public final C0768i7 H() {
        C0768i7 c0768i7 = this.zzA;
        if (c0768i7 == null) {
            return C0768i7.y();
        }
        return c0768i7;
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
                return new C0858kB(zzn, "\u0001\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\tင\u0000\nဈ\u0001\u000bဋ\u0002\f᠌\u0003\rဉ\u0004\u000e\u0015\u000fဉ\u0005\u0010ဉ\u0006\u0011ဉ\u0007\u0012ဉ\b\u0013ဉ\t\u0014ဉ\n\u0015ဉ\u000b", new Object[]{"zzp", "zzu", "zzv", "zzw", "zzx", C0589e4.f11971r, "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzG"});
            case 3:
                return new C0898l7();
            case 4:
                return new HA(zzn);
            case 5:
                return zzn;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzo;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0898l7.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzo;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzo = obj;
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
