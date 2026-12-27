package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.u6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1292u6 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final C1292u6 zzc;
    private static volatile InterfaceC0684gB zzd;
    private int zze;
    private int zzf;
    private int zzg;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.u6] */
    static {
        ?? ja = new JA();
        zzc = ja;
        JA.q(C1292u6.class, ja);
    }

    public static C1248t6 x() {
        return (C1248t6) zzc.g();
    }

    public static void y(C1292u6 c1292u6, int i6) {
        c1292u6.getClass();
        c1292u6.zzf = u.f.a(i6);
        c1292u6.zze |= 1;
    }

    public static void z(C1292u6 c1292u6, int i6) {
        c1292u6.getClass();
        int i7 = 1;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    i7 = 4;
                    if (i6 != 4) {
                        throw null;
                    }
                } else {
                    i7 = 2;
                }
            }
        } else {
            i7 = 0;
        }
        c1292u6.zzg = i7;
        c1292u6.zze |= 2;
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
                return new C0858kB(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", C0589e4.f11965l, "zzg", C0589e4.f11964k});
            case 3:
                return new JA();
            case 4:
                return new HA(zzc);
            case 5:
                return zzc;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzd;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1292u6.class) {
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
