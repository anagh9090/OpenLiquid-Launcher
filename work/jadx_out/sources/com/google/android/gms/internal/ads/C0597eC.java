package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.eC */
/* loaded from: classes.dex */
public final class C0597eC extends JA {
    private static final C0597eC zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private AbstractC1296uA zzf;
    private AbstractC1296uA zzg;

    static {
        C0597eC c0597eC = new C0597eC();
        zza = c0597eC;
        JA.q(C0597eC.class, c0597eC);
    }

    public C0597eC() {
        C1208sA c1208sA = AbstractC1296uA.f14710l;
        this.zzf = c1208sA;
        this.zzg = c1208sA;
    }

    public static /* synthetic */ void A(C0597eC c0597eC) {
        c0597eC.zzd = 1;
        c0597eC.zzc = 1 | c0597eC.zzc;
    }

    public static C0510cC x() {
        return (C0510cC) zza.g();
    }

    public static /* synthetic */ void y(C0597eC c0597eC) {
        c0597eC.zzc |= 2;
        c0597eC.zze = "image/png";
    }

    public static /* synthetic */ void z(C0597eC c0597eC, AbstractC1296uA abstractC1296uA) {
        abstractC1296uA.getClass();
        c0597eC.zzc |= 4;
        c0597eC.zzf = abstractC1296uA;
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
                return new C0858kB(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzc", "zzd", C0554dC.f11771b, "zze", "zzf", "zzg"});
            case 3:
                return new C0597eC();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0597eC.class) {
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
