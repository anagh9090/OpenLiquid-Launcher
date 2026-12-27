package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Wz extends JA {
    public static final /* synthetic */ int zza = 0;
    private static final Wz zzb;
    private static volatile InterfaceC0684gB zzc;
    private String zzd = "";
    private QA zze = C0814jB.f12612n;

    static {
        Wz wz = new Wz();
        zzb = wz;
        JA.q(Wz.class, wz);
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
                return new C0858kB(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzd", "zze", Dz.class});
            case 3:
                return new Wz();
            case 4:
                return new HA(zzb);
            case 5:
                return zzb;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzc;
                if (interfaceC0684gB2 == null) {
                    synchronized (Wz.class) {
                        try {
                            InterfaceC0684gB interfaceC0684gB3 = zzc;
                            interfaceC0684gB = interfaceC0684gB3;
                            if (interfaceC0684gB3 == null) {
                                ?? obj = new Object();
                                zzc = obj;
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
