package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class HB extends JA {
    private static final HB zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private int zzd;
    private boolean zze;
    private String zzf = "";
    private QA zzg;
    private int zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private String zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private QA zzu;
    private boolean zzv;
    private long zzw;
    private NA zzx;
    private boolean zzy;
    private NA zzz;

    static {
        HB hb = new HB();
        zza = hb;
        JA.q(HB.class, hb);
    }

    public HB() {
        C0814jB c0814jB = C0814jB.f12612n;
        this.zzg = c0814jB;
        this.zzl = "";
        this.zzu = c0814jB;
        KA ka = KA.f9044n;
        this.zzx = ka;
        this.zzz = ka;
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
                return new C0858kB(zza, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0004\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004\u001a\u0005᠌\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006\tဈ\u0007\nင\b\u000bင\t\fင\n\rဇ\u000b\u000e\u001b\u000fဇ\f\u0010ဂ\r\u0011ࠬ\u0012ဇ\u000e\u0013ࠬ", new Object[]{"zzc", "zzd", C0589e4.f11978y, "zze", "zzf", "zzg", "zzh", C0589e4.f11976w, "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", GB.class, "zzv", "zzw", "zzx", C0589e4.f11974u, "zzy", "zzz", C0589e4.f11977x});
            case 3:
                return new HB();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (HB.class) {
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
