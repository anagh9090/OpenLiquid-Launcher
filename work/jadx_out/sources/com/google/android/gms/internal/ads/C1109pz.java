package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.pz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1109pz extends JA {
    private static final C1109pz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private AbstractC1296uA zzd = AbstractC1296uA.f14710l;

    static {
        C1109pz c1109pz = new C1109pz();
        zza = c1109pz;
        JA.q(C1109pz.class, c1109pz);
    }

    public static InterfaceC0684gB B() {
        return zza.i();
    }

    public static C1065oz y() {
        return (C1065oz) zza.g();
    }

    public static C1109pz z(AbstractC1296uA abstractC1296uA, CA ca) {
        return (C1109pz) JA.o(zza, abstractC1296uA, ca);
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
                return new C0858kB(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzc", "zzd"});
            case 3:
                return new C1109pz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1109pz.class) {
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
