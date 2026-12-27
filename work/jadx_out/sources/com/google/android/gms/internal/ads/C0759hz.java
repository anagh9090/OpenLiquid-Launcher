package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.hz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0759hz extends JA {
    private static final C0759hz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private AbstractC1296uA zzd = AbstractC1296uA.f14710l;

    static {
        C0759hz c0759hz = new C0759hz();
        zza = c0759hz;
        JA.q(C0759hz.class, c0759hz);
    }

    public static InterfaceC0684gB B() {
        return zza.i();
    }

    public static C0715gz y() {
        return (C0715gz) zza.g();
    }

    public static C0759hz z(AbstractC1296uA abstractC1296uA, CA ca) {
        return (C0759hz) JA.o(zza, abstractC1296uA, ca);
    }

    public final AbstractC1296uA A() {
        return this.zzd;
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
                return new C0858kB(zza, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzc", "zzd"});
            case 3:
                return new C0759hz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0759hz.class) {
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
        return this.zzc;
    }
}
