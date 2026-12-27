package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Vy extends JA {
    private static final Vy zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private int zzd;
    private Zy zze;
    private AbstractC1296uA zzf = AbstractC1296uA.f14710l;

    static {
        Vy vy = new Vy();
        zza = vy;
        JA.q(Vy.class, vy);
    }

    public static /* synthetic */ void C(Vy vy, Zy zy) {
        vy.zze = zy;
        vy.zzc |= 1;
    }

    public static /* synthetic */ void D(Vy vy, C1208sA c1208sA) {
        vy.zzf = c1208sA;
    }

    public static Ty y() {
        return (Ty) zza.g();
    }

    public static Vy z() {
        return zza;
    }

    public final Zy A() {
        Zy zy = this.zze;
        if (zy == null) {
            return Zy.z();
        }
        return zy;
    }

    public final AbstractC1296uA B() {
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
                return new C0858kB(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzc", "zzd", "zze", "zzf"});
            case 3:
                return new Vy();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Vy.class) {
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
