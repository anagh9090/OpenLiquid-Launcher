package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class N6 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final N6 zzd;
    private static volatile InterfaceC0684gB zze;
    private int zzf;
    private int zzg;
    private Q6 zzh;
    private S6 zzi;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.N6] */
    static {
        ?? ja = new JA();
        zzd = ja;
        JA.q(N6.class, ja);
    }

    public static void A(N6 n6) {
        n6.getClass();
        n6.zzg = u.f.a(2);
        n6.zzf |= 1;
    }

    public static void x(N6 n6, Q6 q6) {
        n6.getClass();
        q6.getClass();
        n6.zzh = q6;
        n6.zzf |= 2;
    }

    public static void y(N6 n6, S6 s6) {
        n6.getClass();
        n6.zzi = s6;
        n6.zzf |= 4;
    }

    public static M6 z() {
        return (M6) zzd.g();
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
                return new C0858kB(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", C0589e4.f11968o, "zzh", "zzi"});
            case 3:
                return new JA();
            case 4:
                return new HA(zzd);
            case 5:
                return zzd;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zze;
                if (interfaceC0684gB2 == null) {
                    synchronized (N6.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zze;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zze = obj;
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
