package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class VB extends JA {
    private static final VB zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private UB zzd;
    private AbstractC1296uA zzf;
    private AbstractC1296uA zzg;
    private int zzh;
    private AbstractC1296uA zzi;
    private byte zzj = 2;
    private QA zze = C0814jB.f12612n;

    static {
        VB vb = new VB();
        zza = vb;
        JA.q(VB.class, vb);
    }

    public VB() {
        C1208sA c1208sA = AbstractC1296uA.f14710l;
        this.zzf = c1208sA;
        this.zzg = c1208sA;
        this.zzi = c1208sA;
    }

    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.gB] */
    @Override // com.google.android.gms.internal.ads.JA
    public final Object u(int i6, JA ja) {
        InterfaceC0684gB interfaceC0684gB;
        byte b2 = 1;
        switch (u.f.a(i6)) {
            case 0:
                return Byte.valueOf(this.zzj);
            case 1:
                if (ja == null) {
                    b2 = 0;
                }
                this.zzj = b2;
                return null;
            case 2:
                return new C0858kB(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"zzc", "zzd", "zze", QB.class, "zzf", "zzg", "zzh", "zzi"});
            case 3:
                return new VB();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (VB.class) {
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
