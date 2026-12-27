package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.vz */
/* loaded from: classes.dex */
public final class C1372vz extends JA {
    private static final C1372vz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private C1460xz zzd;
    private int zze;
    private int zzf;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.vz] */
    static {
        ?? ja = new JA();
        zza = ja;
        JA.q(C1372vz.class, ja);
    }

    public static C1372vz A() {
        return zza;
    }

    public static C1372vz B(AbstractC1296uA abstractC1296uA, CA ca) {
        return (C1372vz) JA.o(zza, abstractC1296uA, ca);
    }

    public static /* synthetic */ void D(C1372vz c1372vz, C1460xz c1460xz) {
        c1372vz.zzd = c1460xz;
        c1372vz.zzc |= 1;
    }

    public static /* synthetic */ void E(C1372vz c1372vz, int i6) {
        c1372vz.zze = i6;
    }

    public static C1328uz z() {
        return (C1328uz) zza.g();
    }

    public final C1460xz C() {
        C1460xz c1460xz = this.zzd;
        if (c1460xz == null) {
            return C1460xz.A();
        }
        return c1460xz;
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
                return new C0858kB(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzc", "zzd", "zze", "zzf"});
            case 3:
                return new JA();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1372vz.class) {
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
        return this.zze;
    }

    public final int y() {
        return this.zzf;
    }
}
