package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Qy extends JA {
    private static final Qy zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private int zzd;
    private Vy zze;
    private C1284tz zzf;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.Qy] */
    static {
        ?? ja = new JA();
        zza = ja;
        JA.q(Qy.class, ja);
    }

    public static InterfaceC0684gB C() {
        return zza.i();
    }

    public static /* synthetic */ void D(Qy qy, Vy vy) {
        qy.zze = vy;
        qy.zzc |= 1;
    }

    public static /* synthetic */ void E(Qy qy, C1284tz c1284tz) {
        qy.zzf = c1284tz;
        qy.zzc |= 2;
    }

    public static Py y() {
        return (Py) zza.g();
    }

    public static Qy z(AbstractC1296uA abstractC1296uA, CA ca) {
        return (Qy) JA.o(zza, abstractC1296uA, ca);
    }

    public final Vy A() {
        Vy vy = this.zze;
        if (vy == null) {
            return Vy.z();
        }
        return vy;
    }

    public final C1284tz B() {
        C1284tz c1284tz = this.zzf;
        if (c1284tz == null) {
            return C1284tz.z();
        }
        return c1284tz;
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
                return new C0858kB(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzc", "zzd", "zze", "zzf"});
            case 3:
                return new JA();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Qy.class) {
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
