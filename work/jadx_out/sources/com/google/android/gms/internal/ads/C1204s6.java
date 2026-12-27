package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.s6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1204s6 extends JA {
    public static final int zza = 7;
    public static final int zzb = 8;
    public static final int zzc = 9;
    public static final int zzd = 10;
    public static final int zze = 11;
    public static final int zzf = 12;
    public static final int zzg = 13;
    public static final int zzh = 14;
    public static final int zzi = 15;
    public static final int zzj = 16;
    public static final int zzk = 17;
    private static final C1204s6 zzl;
    private static volatile InterfaceC0684gB zzm;
    private C1030o7 zzA;
    private C1074p7 zzB;
    private QA zzC;
    private int zzn;
    private int zzo;
    private int zzp = 1000;
    private C0549d7 zzu;
    private C0636f7 zzv;
    private QA zzw;
    private C0680g7 zzx;
    private B6 zzy;
    private C1336v6 zzz;

    static {
        C1204s6 c1204s6 = new C1204s6();
        zzl = c1204s6;
        JA.q(C1204s6.class, c1204s6);
    }

    public C1204s6() {
        C0814jB c0814jB = C0814jB.f12612n;
        this.zzw = c0814jB;
        this.zzC = c0814jB;
    }

    public static void A(C1204s6 c1204s6, EnumC1117q6 enumC1117q6) {
        c1204s6.getClass();
        c1204s6.zzo = enumC1117q6.f13770k;
        c1204s6.zzn |= 1;
    }

    public static void x(C1204s6 c1204s6, C0636f7 c0636f7) {
        c1204s6.getClass();
        c1204s6.zzv = c0636f7;
        c1204s6.zzn |= 8;
    }

    public static C1204s6 z() {
        return zzl;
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
                return new C0858kB(zzl, "\u0001\u000b\u0000\u0001\u0007\u0011\u000b\u0000\u0002\u0000\u0007᠌\u0000\b᠌\u0001\tဉ\u0002\nဉ\u0003\u000b\u001b\fဉ\u0004\rဉ\u0005\u000eဉ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011\u001b", new Object[]{"zzn", "zzo", C0589e4.f11963j, "zzp", C0589e4.f11971r, "zzu", "zzv", "zzw", C0505c7.class, "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", I6.class});
            case 3:
                return new C1204s6();
            case 4:
                return new HA(zzl);
            case 5:
                return zzl;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzm;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1204s6.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzm;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzm = obj;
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

    public final C0636f7 y() {
        C0636f7 c0636f7 = this.zzv;
        if (c0636f7 == null) {
            return C0636f7.y();
        }
        return c0636f7;
    }
}
