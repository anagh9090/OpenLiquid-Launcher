package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class S6 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final S6 zzd;
    private static volatile InterfaceC0684gB zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.S6] */
    static {
        ?? ja = new JA();
        zzd = ja;
        JA.q(S6.class, ja);
    }

    public static void A(S6 s6, boolean z5) {
        s6.zzf |= 1;
        s6.zzg = z5;
    }

    public static void x(S6 s6, boolean z5) {
        s6.zzf |= 2;
        s6.zzh = z5;
    }

    public static void y(S6 s6, int i6) {
        s6.zzf |= 4;
        s6.zzi = i6;
    }

    public static R6 z() {
        return (R6) zzd.g();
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
                return new C0858kB(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi"});
            case 3:
                return new JA();
            case 4:
                return new HA(zzd);
            case 5:
                return zzd;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zze;
                if (interfaceC0684gB2 == null) {
                    synchronized (S6.class) {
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
