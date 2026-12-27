package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Cs extends JA {
    private static final Cs zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private As zzg;

    static {
        Cs cs = new Cs();
        zza = cs;
        JA.q(Cs.class, cs);
    }

    public static /* synthetic */ void A(Cs cs) {
        cs.zzd = 1;
        cs.zzc = 1 | cs.zzc;
    }

    public static Bs x() {
        return (Bs) zza.g();
    }

    public static /* synthetic */ void y(Cs cs, String str) {
        str.getClass();
        cs.zzc |= 2;
        cs.zze = str;
    }

    public static /* synthetic */ void z(Cs cs, As as) {
        cs.zzg = as;
        cs.zzc |= 8;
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
                return new C0858kB(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zzc", "zzd", C0589e4.f11973t, "zze", "zzf", "zzg"});
            case 3:
                return new Cs();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Cs.class) {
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
