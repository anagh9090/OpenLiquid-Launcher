package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.m7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0942m7 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final C0942m7 zze;
    private static volatile InterfaceC0684gB zzf;
    private int zzg;
    private int zzi;
    private F6 zzk;
    private String zzh = "";
    private NA zzj = KA.f9044n;

    static {
        C0942m7 c0942m7 = new C0942m7();
        zze = c0942m7;
        JA.q(C0942m7.class, c0942m7);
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
                return new C0858kB(zze, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003\u0016\u0004ဉ\u0002", new Object[]{"zzg", "zzh", "zzi", C0589e4.f11971r, "zzj", "zzk"});
            case 3:
                return new C0942m7();
            case 4:
                return new HA(zze);
            case 5:
                return zze;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzf;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0942m7.class) {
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
