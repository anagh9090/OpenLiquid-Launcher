package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.t5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1247t5 extends JA {
    private static final C1247t5 zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private C1335v5 zzd;
    private AbstractC1296uA zze;
    private AbstractC1296uA zzf;

    static {
        C1247t5 c1247t5 = new C1247t5();
        zza = c1247t5;
        JA.q(C1247t5.class, c1247t5);
    }

    public C1247t5() {
        C1208sA c1208sA = AbstractC1296uA.f14710l;
        this.zze = c1208sA;
        this.zzf = c1208sA;
    }

    public static C1247t5 x(C1208sA c1208sA, CA ca) {
        return (C1247t5) JA.o(zza, c1208sA, ca);
    }

    public final AbstractC1296uA A() {
        return this.zze;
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
                return new C0858kB(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
            case 3:
                return new C1247t5();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1247t5.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzb;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzb = obj;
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

    public final C1335v5 y() {
        C1335v5 c1335v5 = this.zzd;
        if (c1335v5 == null) {
            return C1335v5.B();
        }
        return c1335v5;
    }

    public final AbstractC1296uA z() {
        return this.zzf;
    }
}
