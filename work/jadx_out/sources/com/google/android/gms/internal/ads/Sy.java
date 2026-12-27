package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Sy extends JA {
    private static final Sy zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private Xy zzd;
    private C1372vz zze;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.Sy] */
    static {
        ?? ja = new JA();
        zza = ja;
        JA.q(Sy.class, ja);
    }

    public static /* synthetic */ void B(Sy sy, Xy xy) {
        sy.zzd = xy;
        sy.zzc |= 1;
    }

    public static /* synthetic */ void C(Sy sy, C1372vz c1372vz) {
        sy.zze = c1372vz;
        sy.zzc |= 2;
    }

    public static Ry x() {
        return (Ry) zza.g();
    }

    public static Sy y(AbstractC1296uA abstractC1296uA, CA ca) {
        return (Sy) JA.o(zza, abstractC1296uA, ca);
    }

    public final C1372vz A() {
        C1372vz c1372vz = this.zze;
        if (c1372vz == null) {
            return C1372vz.A();
        }
        return c1372vz;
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
                return new C0858kB(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 3:
                return new JA();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Sy.class) {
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

    public final Xy z() {
        Xy xy = this.zzd;
        if (xy == null) {
            return Xy.z();
        }
        return xy;
    }
}
