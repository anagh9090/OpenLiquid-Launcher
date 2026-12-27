package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.j7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0810j7 extends JA {
    public static final int zza = 5;
    public static final int zzb = 6;
    public static final int zzc = 7;
    public static final int zzd = 8;
    private static final C0810j7 zze;
    private static volatile InterfaceC0684gB zzf;
    private int zzg;
    private int zzh;
    private H6 zzi;
    private String zzj = "";
    private String zzk = "";

    static {
        C0810j7 c0810j7 = new C0810j7();
        zze = c0810j7;
        JA.q(C0810j7.class, c0810j7);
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
                return new C0858kB(zze, "\u0001\u0004\u0000\u0001\u0005\b\u0004\u0000\u0000\u0000\u0005᠌\u0000\u0006ဉ\u0001\u0007ဈ\u0002\bဈ\u0003", new Object[]{"zzg", "zzh", C0589e4.f11970q, "zzi", "zzj", "zzk"});
            case 3:
                return new C0810j7();
            case 4:
                return new HA(zze);
            case 5:
                return zze;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzf;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0810j7.class) {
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
