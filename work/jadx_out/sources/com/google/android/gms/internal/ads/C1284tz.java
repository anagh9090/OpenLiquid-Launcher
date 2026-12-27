package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.tz */
/* loaded from: classes.dex */
public final class C1284tz extends JA {
    private static final C1284tz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private int zzd;
    private C1460xz zze;
    private AbstractC1296uA zzf = AbstractC1296uA.f14710l;

    static {
        C1284tz c1284tz = new C1284tz();
        zza = c1284tz;
        JA.q(C1284tz.class, c1284tz);
    }

    public static C1284tz A(AbstractC1296uA abstractC1296uA, CA ca) {
        return (C1284tz) JA.o(zza, abstractC1296uA, ca);
    }

    public static InterfaceC0684gB D() {
        return zza.i();
    }

    public static /* synthetic */ void E(C1284tz c1284tz, C1460xz c1460xz) {
        c1284tz.zze = c1460xz;
        c1284tz.zzc |= 1;
    }

    public static /* synthetic */ void F(C1284tz c1284tz, C1208sA c1208sA) {
        c1284tz.zzf = c1208sA;
    }

    public static C1240sz y() {
        return (C1240sz) zza.g();
    }

    public static C1284tz z() {
        return zza;
    }

    public final C1460xz B() {
        C1460xz c1460xz = this.zze;
        if (c1460xz == null) {
            return C1460xz.A();
        }
        return c1460xz;
    }

    public final AbstractC1296uA C() {
        return this.zzf;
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
                return new C0858kB(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzc", "zzd", "zze", "zzf"});
            case 3:
                return new C1284tz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1284tz.class) {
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

    public final int x() {
        return this.zzd;
    }
}
