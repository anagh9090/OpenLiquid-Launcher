package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.d7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0549d7 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final C0549d7 zzd;
    private static volatile InterfaceC0684gB zze;
    private int zzf;
    private String zzg = "";
    private QA zzh = C0814jB.f12612n;
    private int zzi;

    static {
        C0549d7 c0549d7 = new C0549d7();
        zzd = c0549d7;
        JA.q(C0549d7.class, c0549d7);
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
                return new C0858kB(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001", new Object[]{"zzf", "zzg", "zzh", C0505c7.class, "zzi", C0589e4.f11971r});
            case 3:
                return new C0549d7();
            case 4:
                return new HA(zzd);
            case 5:
                return zzd;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zze;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0549d7.class) {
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
