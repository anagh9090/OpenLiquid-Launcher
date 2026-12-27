package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.p4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1071p4 extends JA {
    private static final C1071p4 zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private long zzj = -1;
    private long zzk = -1;

    static {
        C1071p4 c1071p4 = new C1071p4();
        zza = c1071p4;
        JA.q(C1071p4.class, c1071p4);
    }

    public static /* synthetic */ void A(C1071p4 c1071p4, long j6) {
        c1071p4.zzc |= 8;
        c1071p4.zzg = j6;
    }

    public static /* synthetic */ void B(C1071p4 c1071p4, long j6) {
        c1071p4.zzc |= 16;
        c1071p4.zzh = j6;
    }

    public static /* synthetic */ void C(C1071p4 c1071p4, long j6) {
        c1071p4.zzc |= 32;
        c1071p4.zzi = j6;
    }

    public static C1027o4 x() {
        return (C1027o4) zza.g();
    }

    public static /* synthetic */ void y(C1071p4 c1071p4, long j6) {
        c1071p4.zzc |= 1;
        c1071p4.zzd = j6;
    }

    public static /* synthetic */ void z(C1071p4 c1071p4, long j6) {
        c1071p4.zzc |= 4;
        c1071p4.zzf = j6;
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
                return new C0858kB(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 3:
                return new C1071p4();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1071p4.class) {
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
