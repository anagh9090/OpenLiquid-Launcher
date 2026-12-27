package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Q6 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final Q6 zzc;
    private static volatile InterfaceC0684gB zzd;
    private int zze;
    private boolean zzf;
    private int zzg;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.Q6] */
    static {
        ?? ja = new JA();
        zzc = ja;
        JA.q(Q6.class, ja);
    }

    public static void A(Q6 q6, int i6) {
        q6.zze |= 2;
        q6.zzg = i6;
    }

    public static P6 x() {
        return (P6) zzc.g();
    }

    public static Q6 y() {
        return zzc;
    }

    public static void z(Q6 q6, boolean z5) {
        q6.zze |= 1;
        q6.zzf = z5;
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
                return new C0858kB(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဋ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 3:
                return new JA();
            case 4:
                return new HA(zzc);
            case 5:
                return zzc;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzd;
                if (interfaceC0684gB2 == null) {
                    synchronized (Q6.class) {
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
}
