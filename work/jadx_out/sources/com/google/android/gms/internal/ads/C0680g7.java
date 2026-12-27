package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.g7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0680g7 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    private static final C0680g7 zzg;
    private static volatile InterfaceC0684gB zzh;
    private int zzi;
    private int zzj;
    private F6 zzk;
    private F6 zzl;
    private F6 zzm;
    private QA zzn = C0814jB.f12612n;
    private int zzo;

    static {
        C0680g7 c0680g7 = new C0680g7();
        zzg = c0680g7;
        JA.q(C0680g7.class, c0680g7);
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
                return new C0858kB(zzg, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\u001b\u0006င\u0004", new Object[]{"zzi", "zzj", "zzk", "zzl", "zzm", "zzn", F6.class, "zzo"});
            case 3:
                return new C0680g7();
            case 4:
                return new HA(zzg);
            case 5:
                return zzg;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzh;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0680g7.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzh;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzh = obj;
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
