package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class L6 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final L6 zze;
    private static volatile InterfaceC0684gB zzf;
    private int zzg;
    private H6 zzh;
    private int zzi = 1000;
    private K6 zzj;
    private F6 zzk;

    static {
        L6 l6 = new L6();
        zze = l6;
        JA.q(L6.class, l6);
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
                return new C0858kB(zze, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzg", "zzh", "zzi", C0589e4.f11971r, "zzj", "zzk"});
            case 3:
                return new L6();
            case 4:
                return new HA(zze);
            case 5:
                return zze;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzf;
                if (interfaceC0684gB2 == null) {
                    synchronized (L6.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzf;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzf = obj;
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
