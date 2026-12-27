package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.t4 */
/* loaded from: classes.dex */
public final class C1246t4 extends JA {
    private static final C1246t4 zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private AbstractC1296uA zzd;
    private AbstractC1296uA zze;
    private AbstractC1296uA zzf;
    private AbstractC1296uA zzg;

    static {
        C1246t4 c1246t4 = new C1246t4();
        zza = c1246t4;
        JA.q(C1246t4.class, c1246t4);
    }

    public C1246t4() {
        C1208sA c1208sA = AbstractC1296uA.f14710l;
        this.zzd = c1208sA;
        this.zze = c1208sA;
        this.zzf = c1208sA;
        this.zzg = c1208sA;
    }

    public static /* synthetic */ void D(C1246t4 c1246t4, C1208sA c1208sA) {
        c1246t4.zzc |= 1;
        c1246t4.zzd = c1208sA;
    }

    public static /* synthetic */ void E(C1246t4 c1246t4, C1208sA c1208sA) {
        c1246t4.zzc |= 2;
        c1246t4.zze = c1208sA;
    }

    public static /* synthetic */ void F(C1246t4 c1246t4, C1208sA c1208sA) {
        c1246t4.zzc |= 4;
        c1246t4.zzf = c1208sA;
    }

    public static /* synthetic */ void G(C1246t4 c1246t4, C1208sA c1208sA) {
        c1246t4.zzc |= 8;
        c1246t4.zzg = c1208sA;
    }

    public static C1202s4 x() {
        return (C1202s4) zza.g();
    }

    public static C1246t4 y(byte[] bArr, CA ca) {
        JA w5 = JA.w(zza, bArr, bArr.length, ca);
        JA.v(w5);
        return (C1246t4) w5;
    }

    public final AbstractC1296uA A() {
        return this.zze;
    }

    public final AbstractC1296uA B() {
        return this.zzg;
    }

    public final AbstractC1296uA C() {
        return this.zzf;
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
                return new C0858kB(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 3:
                return new C1246t4();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1246t4.class) {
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

    public final AbstractC1296uA z() {
        return this.zzd;
    }
}
