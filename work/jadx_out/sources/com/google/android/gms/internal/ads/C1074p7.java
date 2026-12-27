package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.p7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1074p7 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final C1074p7 zze;
    private static volatile InterfaceC0684gB zzf;
    private int zzg;
    private C0942m7 zzh;
    private QA zzi = C0814jB.f12612n;
    private int zzj;
    private F6 zzk;

    static {
        C1074p7 c1074p7 = new C1074p7();
        zze = c1074p7;
        JA.q(C1074p7.class, c1074p7);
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
                return new C0858kB(zze, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003᠌\u0001\u0004ဉ\u0002", new Object[]{"zzg", "zzh", "zzi", E6.class, "zzj", C0589e4.f11971r, "zzk"});
            case 3:
                return new C1074p7();
            case 4:
                return new HA(zze);
            case 5:
                return zze;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzf;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1074p7.class) {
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
