package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class W6 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    private static final W6 zzg;
    private static volatile InterfaceC0684gB zzh;
    private int zzi;
    private int zzj = 1000;
    private K6 zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private long zzo;

    static {
        W6 w6 = new W6();
        zzg = w6;
        JA.q(W6.class, w6);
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
                return new C0858kB(zzg, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006ဃ\u0005", new Object[]{"zzi", "zzj", C0589e4.f11971r, "zzk", "zzl", "zzm", "zzn", "zzo"});
            case 3:
                return new W6();
            case 4:
                return new HA(zzg);
            case 5:
                return zzg;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzh;
                if (interfaceC0684gB2 == null) {
                    synchronized (W6.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzh;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzh = obj;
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
