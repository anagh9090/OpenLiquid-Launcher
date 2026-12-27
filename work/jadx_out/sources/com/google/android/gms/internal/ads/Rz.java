package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Rz extends JA {
    private static final Rz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private int zzd;
    private Tz zze;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.Rz] */
    static {
        ?? ja = new JA();
        zza = ja;
        JA.q(Rz.class, ja);
    }

    public static InterfaceC0684gB B() {
        return zza.i();
    }

    public static /* synthetic */ void C(Rz rz, Tz tz) {
        rz.zze = tz;
        rz.zzc |= 1;
    }

    public static Qz y() {
        return (Qz) zza.g();
    }

    public static Rz z(AbstractC1296uA abstractC1296uA, CA ca) {
        return (Rz) JA.o(zza, abstractC1296uA, ca);
    }

    public final Tz A() {
        Tz tz = this.zze;
        if (tz == null) {
            return Tz.z();
        }
        return tz;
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
                return new C0858kB(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzc", "zzd", "zze"});
            case 3:
                return new JA();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Rz.class) {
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
