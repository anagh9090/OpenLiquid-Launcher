package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class QB extends JA {
    private static final QB zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private AbstractC1296uA zzd;
    private AbstractC1296uA zze;
    private byte zzf = 2;

    static {
        QB qb = new QB();
        zza = qb;
        JA.q(QB.class, qb);
    }

    public QB() {
        C1208sA c1208sA = AbstractC1296uA.f14710l;
        this.zzd = c1208sA;
        this.zze = c1208sA;
    }

    public static PB x() {
        return (PB) zza.g();
    }

    public static /* synthetic */ void y(QB qb, C1208sA c1208sA) {
        qb.zzc |= 1;
        qb.zzd = c1208sA;
    }

    public static /* synthetic */ void z(QB qb, C1208sA c1208sA) {
        qb.zzc |= 2;
        qb.zze = c1208sA;
    }

    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.gB] */
    @Override // com.google.android.gms.internal.ads.JA
    public final Object u(int i6, JA ja) {
        InterfaceC0684gB interfaceC0684gB;
        byte b2 = 1;
        switch (u.f.a(i6)) {
            case 0:
                return Byte.valueOf(this.zzf);
            case 1:
                if (ja == null) {
                    b2 = 0;
                }
                this.zzf = b2;
                return null;
            case 2:
                return new C0858kB(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 3:
                return new QB();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (QB.class) {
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
}
