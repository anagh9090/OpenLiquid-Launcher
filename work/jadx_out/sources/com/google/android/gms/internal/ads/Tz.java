package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Tz extends JA {
    private static final Tz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private String zzd = "";
    private Bz zze;

    static {
        Tz tz = new Tz();
        zza = tz;
        JA.q(Tz.class, tz);
    }

    public static Tz A(AbstractC1296uA abstractC1296uA, CA ca) {
        return (Tz) JA.o(zza, abstractC1296uA, ca);
    }

    public static /* synthetic */ void C(Tz tz, String str) {
        str.getClass();
        tz.zzd = str;
    }

    public static /* synthetic */ void D(Tz tz, Bz bz) {
        bz.getClass();
        tz.zze = bz;
        tz.zzc |= 1;
    }

    public static Sz y() {
        return (Sz) zza.g();
    }

    public static Tz z() {
        return zza;
    }

    public final String B() {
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
                return new C0858kB(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zzc", "zzd", "zze"});
            case 3:
                return new Tz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Tz.class) {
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

    public final Bz x() {
        Bz bz = this.zze;
        if (bz == null) {
            return Bz.y();
        }
        return bz;
    }
}
