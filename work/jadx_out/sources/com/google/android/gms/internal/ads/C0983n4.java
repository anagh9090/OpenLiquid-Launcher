package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.n4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0983n4 extends JA {
    private static final C0983n4 zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private long zzw;
    private long zzx;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private int zzj = 1000;
    private long zzk = -1;
    private long zzl = -1;
    private long zzm = -1;
    private int zzn = 1000;
    private long zzo = -1;
    private long zzp = -1;
    private long zzu = -1;
    private long zzv = -1;
    private long zzy = -1;
    private long zzz = -1;
    private long zzA = -1;
    private long zzB = -1;

    static {
        C0983n4 c0983n4 = new C0983n4();
        zza = c0983n4;
        JA.q(C0983n4.class, c0983n4);
    }

    public static /* synthetic */ void A(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 4;
        c0983n4.zzf = j6;
    }

    public static /* synthetic */ void B(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 8;
        c0983n4.zzg = j6;
    }

    public static /* synthetic */ void C(C0983n4 c0983n4) {
        c0983n4.zzc &= -9;
        c0983n4.zzg = -1L;
    }

    public static /* synthetic */ void D(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 16;
        c0983n4.zzh = j6;
    }

    public static /* synthetic */ void E(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 32;
        c0983n4.zzi = j6;
    }

    public static /* synthetic */ void F(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 128;
        c0983n4.zzk = j6;
    }

    public static /* synthetic */ void G(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 256;
        c0983n4.zzl = j6;
    }

    public static /* synthetic */ void H(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 512;
        c0983n4.zzm = j6;
    }

    public static /* synthetic */ void I(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 2048;
        c0983n4.zzo = j6;
    }

    public static /* synthetic */ void J(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 4096;
        c0983n4.zzp = j6;
    }

    public static /* synthetic */ void K(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 8192;
        c0983n4.zzu = j6;
    }

    public static /* synthetic */ void L(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 16384;
        c0983n4.zzv = j6;
    }

    public static /* synthetic */ void M(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 32768;
        c0983n4.zzw = j6;
    }

    public static /* synthetic */ void N(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 65536;
        c0983n4.zzx = j6;
    }

    public static /* synthetic */ void O(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 131072;
        c0983n4.zzy = j6;
    }

    public static /* synthetic */ void P(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 262144;
        c0983n4.zzz = j6;
    }

    public static /* synthetic */ void Q(C0983n4 c0983n4, int i6) {
        c0983n4.zzj = i6 - 1;
        c0983n4.zzc |= 64;
    }

    public static /* synthetic */ void R(C0983n4 c0983n4, int i6) {
        c0983n4.zzn = i6 - 1;
        c0983n4.zzc |= 1024;
    }

    public static C0939m4 x() {
        return (C0939m4) zza.g();
    }

    public static /* synthetic */ void y(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 1;
        c0983n4.zzd = j6;
    }

    public static /* synthetic */ void z(C0983n4 c0983n4, long j6) {
        c0983n4.zzc |= 2;
        c0983n4.zze = j6;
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
                C0589e4 c0589e4 = C0589e4.f11961h;
                return new C0858kB(zza, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007᠌\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000b᠌\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", c0589e4, "zzk", "zzl", "zzm", "zzn", c0589e4, "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB"});
            case 3:
                return new C0983n4();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0983n4.class) {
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
