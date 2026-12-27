package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class K6 extends JA {
    public static final int zza = 1;
    private static final K6 zzb;
    private static volatile InterfaceC0684gB zzc;
    private int zzd;
    private int zze;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.K6] */
    static {
        ?? ja = new JA();
        zzb = ja;
        JA.q(K6.class, ja);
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
                return new C0858kB(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C0589e4.f11967n});
            case 3:
                return new JA();
            case 4:
                return new HA(zzb);
            case 5:
                return zzb;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzc;
                if (interfaceC0684gB2 == null) {
                    synchronized (K6.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzc;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzc = obj;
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
