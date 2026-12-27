package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Gz extends JA {
    private static final Gz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private C1548zz zzd;
    private int zze;
    private int zzf;
    private int zzg;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.Gz] */
    static {
        ?? ja = new JA();
        zza = ja;
        JA.q(Gz.class, ja);
    }

    public static /* synthetic */ void B(Gz gz, C1548zz c1548zz) {
        gz.zzd = c1548zz;
        gz.zzc |= 1;
    }

    public static /* synthetic */ void C(Gz gz, Uz uz) {
        gz.zzg = uz.a();
    }

    public static /* synthetic */ void D(Gz gz, int i6) {
        gz.zzf = i6;
    }

    public static void G(Gz gz, int i6) {
        if (i6 != 1) {
            gz.zze = i6 - 2;
            return;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static Fz z() {
        return (Fz) zza.g();
    }

    public final Uz A() {
        Uz b2 = Uz.b(this.zzg);
        return b2 == null ? Uz.UNRECOGNIZED : b2;
    }

    public final boolean E() {
        return (this.zzc & 1) != 0;
    }

    public final int F() {
        int i6 = this.zze;
        int i7 = i6 != 0 ? i6 != 1 ? i6 != 2 ? i6 != 3 ? 0 : 5 : 4 : 3 : 2;
        if (i7 == 0) {
            return 1;
        }
        return i7;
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
                return new C0858kB(zza, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 3:
                return new JA();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Gz.class) {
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
        return this.zzf;
    }

    public final C1548zz y() {
        C1548zz c1548zz = this.zzd;
        if (c1548zz == null) {
            return C1548zz.z();
        }
        return c1548zz;
    }
}
