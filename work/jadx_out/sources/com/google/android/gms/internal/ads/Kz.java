package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Kz extends JA {
    private static final Kz zza;
    private static volatile InterfaceC0684gB zzb;
    private String zzc = "";
    private int zzd;
    private int zze;
    private int zzf;

    static {
        Kz kz = new Kz();
        zza = kz;
        JA.q(Kz.class, kz);
    }

    public static /* synthetic */ void A(Kz kz, int i6) {
        kz.zze = i6;
    }

    public static void B(Kz kz, int i6) {
        if (i6 != 1) {
            kz.zzd = i6 - 2;
            return;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static Jz x() {
        return (Jz) zza.g();
    }

    public static /* synthetic */ void y(Kz kz, String str) {
        str.getClass();
        kz.zzc = str;
    }

    public static /* synthetic */ void z(Kz kz, Uz uz) {
        kz.zzf = uz.a();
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
                return new C0858kB(zza, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzc", "zzd", "zze", "zzf"});
            case 3:
                return new Kz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Kz.class) {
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
