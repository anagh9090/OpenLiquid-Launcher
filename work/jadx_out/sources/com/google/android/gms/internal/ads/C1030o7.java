package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.o7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1030o7 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final C1030o7 zzc;
    private static volatile InterfaceC0684gB zzd;
    private int zze;
    private int zzf;
    private NA zzg = KA.f9044n;

    static {
        C1030o7 c1030o7 = new C1030o7();
        zzc = c1030o7;
        JA.q(C1030o7.class, c1030o7);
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
                return new C0858kB(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u0016", new Object[]{"zze", "zzf", C0589e4.f11971r, "zzg"});
            case 3:
                return new C1030o7();
            case 4:
                return new HA(zzc);
            case 5:
                return zzc;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzd;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1030o7.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzd;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzd = obj;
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
