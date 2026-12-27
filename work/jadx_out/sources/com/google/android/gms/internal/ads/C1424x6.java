package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.x6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1424x6 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    public static final int zzi = 9;
    public static final int zzj = 10;
    public static final int zzk = 11;
    public static final int zzl = 12;
    public static final int zzm = 13;
    private static final OA zzn = new C1110q(23);
    private static final C1424x6 zzo;
    private static volatile InterfaceC0684gB zzp;
    private C1292u6 zzA;
    private int zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private int zzG;
    private long zzH;
    private int zzu;
    private long zzv;
    private int zzw;
    private long zzx;
    private long zzy;
    private NA zzz = KA.f9044n;

    static {
        C1424x6 c1424x6 = new C1424x6();
        zzo = c1424x6;
        JA.q(C1424x6.class, c1424x6);
    }

    public static void A(C1424x6 c1424x6, long j6) {
        c1424x6.zzu |= 8;
        c1424x6.zzy = j6;
    }

    public static void B(C1424x6 c1424x6, ArrayList arrayList) {
        int i6;
        List list = c1424x6.zzz;
        if (!((AbstractC0945mA) list).f13095k) {
            int size = list.size();
            if (size == 0) {
                i6 = 10;
            } else {
                i6 = size + size;
            }
            KA ka = (KA) list;
            if (i6 >= ka.f9046m) {
                c1424x6.zzz = new KA(ka.f9046m, true, Arrays.copyOf(ka.f9045l, i6));
            } else {
                throw new IllegalArgumentException();
            }
        }
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj = arrayList.get(i7);
            i7++;
            ((KA) c1424x6.zzz).e(((EnumC0462b7) obj).f11448k);
        }
    }

    public static void C(C1424x6 c1424x6, C1292u6 c1292u6) {
        c1424x6.getClass();
        c1424x6.zzA = c1292u6;
        c1424x6.zzu |= 16;
    }

    public static void D(C1424x6 c1424x6, int i6) {
        c1424x6.getClass();
        c1424x6.zzB = AbstractC1854a.h(i6);
        c1424x6.zzu |= 32;
    }

    public static void E(C1424x6 c1424x6, int i6) {
        c1424x6.getClass();
        c1424x6.zzC = AbstractC1854a.h(i6);
        c1424x6.zzu |= 64;
    }

    public static void F(C1424x6 c1424x6, int i6) {
        c1424x6.getClass();
        c1424x6.zzD = AbstractC1854a.h(i6);
        c1424x6.zzu |= 128;
    }

    public static void G(C1424x6 c1424x6, int i6) {
        c1424x6.zzu |= 256;
        c1424x6.zzE = i6;
    }

    public static void H(C1424x6 c1424x6, int i6) {
        c1424x6.getClass();
        c1424x6.zzF = AbstractC1854a.h(i6);
        c1424x6.zzu |= 512;
    }

    public static void I(C1424x6 c1424x6, EnumC1512z6 enumC1512z6) {
        c1424x6.getClass();
        c1424x6.zzG = enumC1512z6.f15743k;
        c1424x6.zzu |= 1024;
    }

    public static void J(C1424x6 c1424x6, long j6) {
        c1424x6.zzu |= 2048;
        c1424x6.zzH = j6;
    }

    public static C1380w6 M() {
        return (C1380w6) zzo.g();
    }

    public static C1424x6 N(byte[] bArr) {
        C1424x6 c1424x6 = zzo;
        int length = bArr.length;
        CA ca = CA.f7448a;
        C0772iB c0772iB = C0772iB.f12463c;
        JA w5 = JA.w(c1424x6, bArr, length, CA.f7449b);
        JA.v(w5);
        return (C1424x6) w5;
    }

    public static void x(C1424x6 c1424x6, long j6) {
        c1424x6.zzu |= 1;
        c1424x6.zzv = j6;
    }

    public static void y(C1424x6 c1424x6, int i6) {
        c1424x6.getClass();
        c1424x6.zzw = AbstractC1854a.h(i6);
        c1424x6.zzu |= 2;
    }

    public static void z(C1424x6 c1424x6, long j6) {
        c1424x6.zzu |= 4;
        c1424x6.zzx = j6;
    }

    public final long K() {
        return this.zzv;
    }

    public final int L() {
        int i6;
        int i7 = this.zzw;
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 != 1000) {
                    i6 = 0;
                } else {
                    i6 = 3;
                }
            } else {
                i6 = 2;
            }
        } else {
            i6 = 1;
        }
        if (i6 == 0) {
            return 1;
        }
        return i6;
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
                C0589e4 c0589e4 = C0589e4.f11971r;
                return new C0858kB(zzo, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ࠞ\u0006ဉ\u0004\u0007᠌\u0005\b᠌\u0006\t᠌\u0007\nင\b\u000b᠌\t\f᠌\n\rဂ\u000b", new Object[]{"zzu", "zzv", "zzw", c0589e4, "zzx", "zzy", "zzz", C0589e4.f11969p, "zzA", "zzB", c0589e4, "zzC", c0589e4, "zzD", c0589e4, "zzE", "zzF", c0589e4, "zzG", C0589e4.f11966m, "zzH"});
            case 3:
                return new C1424x6();
            case 4:
                return new HA(zzo);
            case 5:
                return zzo;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzp;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1424x6.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzp;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzp = obj;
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
