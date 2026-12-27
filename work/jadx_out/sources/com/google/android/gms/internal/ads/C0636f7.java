package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.f7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0636f7 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final C0636f7 zzf;
    private static volatile InterfaceC0684gB zzg;
    private int zzh;
    private String zzi = "";
    private QA zzj = C0814jB.f12612n;
    private int zzk = 1000;
    private int zzl = 1000;
    private int zzm = 1000;

    static {
        C0636f7 c0636f7 = new C0636f7();
        zzf = c0636f7;
        JA.q(C0636f7.class, c0636f7);
    }

    public static void x(C0636f7 c0636f7, String str) {
        c0636f7.getClass();
        str.getClass();
        c0636f7.zzh |= 1;
        c0636f7.zzi = str;
    }

    public static C0636f7 y() {
        return zzf;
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
                C0589e4 c0589e4 = C0589e4.f11971r;
                return new C0858kB(zzf, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001\u0004᠌\u0002\u0005᠌\u0003", new Object[]{"zzh", "zzi", "zzj", C0505c7.class, "zzk", c0589e4, "zzl", c0589e4, "zzm", c0589e4});
            case 3:
                return new C0636f7();
            case 4:
                return new HA(zzf);
            case 5:
                return zzf;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzg;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0636f7.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzg;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzg = obj;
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
