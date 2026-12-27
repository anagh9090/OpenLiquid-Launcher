package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.iC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0773iC extends JA {
    private static final C0773iC zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private long zze;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private String zzd = "";
    private String zzh = "";
    private String zzi = "";

    static {
        C0773iC c0773iC = new C0773iC();
        zza = c0773iC;
        JA.q(C0773iC.class, c0773iC);
    }

    public static /* synthetic */ void A(C0773iC c0773iC, boolean z5) {
        c0773iC.zzc |= 4;
        c0773iC.zzf = z5;
    }

    public static C0729hC x() {
        return (C0729hC) zza.g();
    }

    public static /* synthetic */ void y(C0773iC c0773iC, String str) {
        c0773iC.zzc |= 1;
        c0773iC.zzd = str;
    }

    public static /* synthetic */ void z(C0773iC c0773iC, long j6) {
        c0773iC.zzc |= 2;
        c0773iC.zze = j6;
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
                return new C0858kB(zza, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဇ\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", C0554dC.e, "zzh", "zzi", "zzj"});
            case 3:
                return new C0773iC();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0773iC.class) {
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
