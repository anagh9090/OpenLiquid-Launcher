package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.bz */
/* loaded from: classes.dex */
public final class C0496bz extends JA {
    private static final C0496bz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private int zzd;
    private C0671fz zze;
    private AbstractC1296uA zzf = AbstractC1296uA.f14710l;

    static {
        C0496bz c0496bz = new C0496bz();
        zza = c0496bz;
        JA.q(C0496bz.class, c0496bz);
    }

    public static InterfaceC0684gB C() {
        return zza.i();
    }

    public static /* synthetic */ void D(C0496bz c0496bz, C0671fz c0671fz) {
        c0496bz.zze = c0671fz;
        c0496bz.zzc |= 1;
    }

    public static /* synthetic */ void E(C0496bz c0496bz, C1208sA c1208sA) {
        c0496bz.zzf = c1208sA;
    }

    public static C0453az y() {
        return (C0453az) zza.g();
    }

    public static C0496bz z(AbstractC1296uA abstractC1296uA, CA ca) {
        return (C0496bz) JA.o(zza, abstractC1296uA, ca);
    }

    public final C0671fz A() {
        C0671fz c0671fz = this.zze;
        if (c0671fz == null) {
            return C0671fz.z();
        }
        return c0671fz;
    }

    public final AbstractC1296uA B() {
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
                return new C0496bz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0496bz.class) {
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
