package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Yz extends JA {
    private static final Yz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private AbstractC1296uA zzd = AbstractC1296uA.f14710l;

    static {
        Yz yz = new Yz();
        zza = yz;
        JA.q(Yz.class, yz);
    }

    public static InterfaceC0684gB B() {
        return zza.i();
    }

    public static Xz y() {
        return (Xz) zza.g();
    }

    public static Yz z(AbstractC1296uA abstractC1296uA, CA ca) {
        return (Yz) JA.o(zza, abstractC1296uA, ca);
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
                return new Yz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Yz.class) {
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
