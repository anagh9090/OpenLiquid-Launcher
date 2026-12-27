package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.x4 */
/* loaded from: classes.dex */
public final class C1422x4 extends JA {
    private static final C1422x4 zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private QA zzd = C0814jB.f12612n;
    private AbstractC1296uA zze = AbstractC1296uA.f14710l;
    private int zzf = 1;
    private int zzg = 1;

    static {
        C1422x4 c1422x4 = new C1422x4();
        zza = c1422x4;
        JA.q(C1422x4.class, c1422x4);
    }

    public static /* synthetic */ void A(C1422x4 c1422x4) {
        c1422x4.zzg = 4;
        c1422x4.zzc = 4 | c1422x4.zzc;
    }

    public static C1378w4 x() {
        return (C1378w4) zza.g();
    }

    public static void y(C1422x4 c1422x4, C1208sA c1208sA) {
        QA qa = c1422x4.zzd;
        if (!((AbstractC0945mA) qa).f13095k) {
            c1422x4.zzd = JA.h(qa);
        }
        c1422x4.zzd.add(c1208sA);
    }

    public static /* synthetic */ void z(C1422x4 c1422x4, C1208sA c1208sA) {
        c1422x4.zzc |= 1;
        c1422x4.zze = c1208sA;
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
                return new C0858kB(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zzc", "zzd", "zze", "zzf", C0589e4.f11962i, "zzg", C0589e4.g});
            case 3:
                return new C1422x4();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1422x4.class) {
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
