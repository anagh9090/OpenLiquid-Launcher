package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.a7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0418a7 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final C0418a7 zzc;
    private static volatile InterfaceC0684gB zzd;
    private int zze;
    private boolean zzf;
    private int zzg;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.a7] */
    static {
        ?? ja = new JA();
        zzc = ja;
        JA.q(C0418a7.class, ja);
    }

    public static void A(C0418a7 c0418a7, int i6) {
        c0418a7.zze |= 2;
        c0418a7.zzg = i6;
    }

    public static Z6 x() {
        return (Z6) zzc.g();
    }

    public static void z(C0418a7 c0418a7, boolean z5) {
        c0418a7.zze |= 1;
        c0418a7.zzf = z5;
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
                return new C0858kB(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 3:
                return new JA();
            case 4:
                return new HA(zzc);
            case 5:
                return zzc;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzd;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0418a7.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzd;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzd = obj;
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

    public final boolean y() {
        return this.zzf;
    }
}
