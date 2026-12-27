package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class U6 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final U6 zzf;
    private static volatile InterfaceC0684gB zzg;
    private int zzh;
    private int zzi = 1000;
    private K6 zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    static {
        U6 u6 = new U6();
        zzf = u6;
        JA.q(U6.class, u6);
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
                return new C0858kB(zzf, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzh", "zzi", C0589e4.f11971r, "zzj", "zzk", "zzl", "zzm"});
            case 3:
                return new U6();
            case 4:
                return new HA(zzf);
            case 5:
                return zzf;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzg;
                if (interfaceC0684gB2 == null) {
                    synchronized (U6.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzg;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzg = obj;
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
