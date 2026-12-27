package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Ky extends JA {
    private static final Ky zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private int zzd;
    private AbstractC1296uA zze = AbstractC1296uA.f14710l;
    private Oy zzf;

    static {
        Ky ky = new Ky();
        zza = ky;
        JA.q(Ky.class, ky);
    }

    public static InterfaceC0684gB C() {
        return zza.i();
    }

    public static /* synthetic */ void E(Ky ky, Oy oy) {
        ky.zzf = oy;
        ky.zzc |= 1;
    }

    public static Jy y() {
        return (Jy) zza.g();
    }

    public static Ky z(AbstractC1296uA abstractC1296uA, CA ca) {
        return (Ky) JA.o(zza, abstractC1296uA, ca);
    }

    public final Oy A() {
        Oy oy = this.zzf;
        if (oy == null) {
            return Oy.z();
        }
        return oy;
    }

    public final AbstractC1296uA B() {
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
                return new C0858kB(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zzc", "zzd", "zze", "zzf"});
            case 3:
                return new Ky();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Ky.class) {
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
