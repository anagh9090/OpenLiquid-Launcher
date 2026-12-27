package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.dz */
/* loaded from: classes.dex */
public final class C0583dz extends JA {
    private static final C0583dz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private C0671fz zzd;
    private int zze;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.dz] */
    static {
        ?? ja = new JA();
        zza = ja;
        JA.q(C0583dz.class, ja);
    }

    public static /* synthetic */ void B(C0583dz c0583dz, C0671fz c0671fz) {
        c0583dz.zzd = c0671fz;
        c0583dz.zzc |= 1;
    }

    public static /* synthetic */ void C(C0583dz c0583dz, int i6) {
        c0583dz.zze = i6;
    }

    public static C0540cz y() {
        return (C0540cz) zza.g();
    }

    public static C0583dz z(AbstractC1296uA abstractC1296uA, CA ca) {
        return (C0583dz) JA.o(zza, abstractC1296uA, ca);
    }

    public final C0671fz A() {
        C0671fz c0671fz = this.zzd;
        if (c0671fz == null) {
            return C0671fz.z();
        }
        return c0671fz;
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
                return new C0858kB(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzc", "zzd", "zze"});
            case 3:
                return new JA();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0583dz.class) {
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
}
