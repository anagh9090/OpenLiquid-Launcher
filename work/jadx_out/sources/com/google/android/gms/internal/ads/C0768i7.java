package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.i7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0768i7 extends JA {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final C0768i7 zzi;
    private static volatile InterfaceC0684gB zzj;
    private int zzk;
    private F6 zzm;
    private int zzn;
    private H6 zzo;
    private int zzp;
    private String zzl = "";
    private int zzu = 1000;
    private int zzv = 1000;
    private int zzw = 1000;

    static {
        C0768i7 c0768i7 = new C0768i7();
        zzi = c0768i7;
        JA.q(C0768i7.class, c0768i7);
    }

    public static void x(C0768i7 c0768i7, H6 h6) {
        c0768i7.getClass();
        c0768i7.zzo = h6;
        c0768i7.zzk |= 8;
    }

    public static C0768i7 y() {
        return zzi;
    }

    public static void z(C0768i7 c0768i7, String str) {
        c0768i7.getClass();
        c0768i7.zzk |= 1;
        c0768i7.zzl = str;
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
                return new C0858kB(zzi, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005င\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007", new Object[]{"zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", c0589e4, "zzv", c0589e4, "zzw", c0589e4});
            case 3:
                return new C0768i7();
            case 4:
                return new HA(zzi);
            case 5:
                return zzi;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzj;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0768i7.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzj;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzj = obj;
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
