package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.f4 */
/* loaded from: classes.dex */
public final class C0633f4 extends JA {
    private static final C0633f4 zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private long zze;
    private long zzi;
    private long zzj;
    private long zzl;
    private int zzp;
    private String zzd = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzk = "";
    private String zzm = "";
    private String zzn = "";
    private QA zzo = C0814jB.f12612n;

    static {
        C0633f4 c0633f4 = new C0633f4();
        zza = c0633f4;
        JA.q(C0633f4.class, c0633f4);
    }

    public static /* synthetic */ void A(C0633f4 c0633f4, String str) {
        c0633f4.zzc |= 8;
        c0633f4.zzg = str;
    }

    public static /* synthetic */ void B(C0633f4 c0633f4, String str) {
        c0633f4.zzc |= 16;
        c0633f4.zzh = str;
    }

    public static /* synthetic */ void C(C0633f4 c0633f4, String str) {
        c0633f4.zzc |= 1024;
        c0633f4.zzn = str;
    }

    public static /* synthetic */ void D(C0633f4 c0633f4, String str) {
        str.getClass();
        c0633f4.zzc |= 1;
        c0633f4.zzd = str;
    }

    public static /* synthetic */ void E(C0633f4 c0633f4, int i6) {
        c0633f4.zzp = i6 - 1;
        c0633f4.zzc |= 2048;
    }

    public static C0459b4 x() {
        return (C0459b4) zza.g();
    }

    public static /* synthetic */ void y(C0633f4 c0633f4, long j6) {
        c0633f4.zzc |= 2;
        c0633f4.zze = j6;
    }

    public static /* synthetic */ void z(C0633f4 c0633f4, String str) {
        str.getClass();
        c0633f4.zzc |= 4;
        c0633f4.zzf = str;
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
                return new C0858kB(zza, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\r᠌\u000b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", C0546d4.class, "zzp", C0589e4.f11957b});
            case 3:
                return new C0633f4();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0633f4.class) {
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
