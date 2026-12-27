package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.v5 */
/* loaded from: classes.dex */
public final class C1335v5 extends JA {
    private static final C1335v5 zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        C1335v5 c1335v5 = new C1335v5();
        zza = c1335v5;
        JA.q(C1335v5.class, c1335v5);
    }

    public static C1291u5 A() {
        return (C1291u5) zza.g();
    }

    public static C1335v5 B() {
        return zza;
    }

    public static C1335v5 C(C1208sA c1208sA) {
        C1335v5 c1335v5 = zza;
        CA ca = CA.f7448a;
        C0772iB c0772iB = C0772iB.f12463c;
        JA o5 = JA.o(c1335v5, c1208sA, CA.f7449b);
        JA.v(o5);
        return (C1335v5) o5;
    }

    public static C1335v5 D(C1208sA c1208sA, CA ca) {
        return (C1335v5) JA.o(zza, c1208sA, ca);
    }

    public static /* synthetic */ void G(C1335v5 c1335v5, String str) {
        str.getClass();
        c1335v5.zzc |= 1;
        c1335v5.zzd = str;
    }

    public static /* synthetic */ void H(C1335v5 c1335v5, long j6) {
        c1335v5.zzc |= 16;
        c1335v5.zzh = j6;
    }

    public static /* synthetic */ void I(C1335v5 c1335v5, String str) {
        str.getClass();
        c1335v5.zzc |= 2;
        c1335v5.zze = str;
    }

    public static /* synthetic */ void J(C1335v5 c1335v5, long j6) {
        c1335v5.zzc |= 4;
        c1335v5.zzf = j6;
    }

    public static /* synthetic */ void K(C1335v5 c1335v5, long j6) {
        c1335v5.zzc |= 8;
        c1335v5.zzg = j6;
    }

    public final String E() {
        return this.zze;
    }

    public final String F() {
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
                return new C0858kB(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 3:
                return new C1335v5();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1335v5.class) {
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

    public final long x() {
        return this.zzg;
    }

    public final long y() {
        return this.zzf;
    }

    public final long z() {
        return this.zzh;
    }
}
