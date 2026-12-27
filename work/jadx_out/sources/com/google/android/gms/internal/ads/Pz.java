package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Pz extends JA {
    private static final Pz zza;
    private static volatile InterfaceC0684gB zzb;
    private String zzc = "";

    static {
        Pz pz = new Pz();
        zza = pz;
        JA.q(Pz.class, pz);
    }

    public static /* synthetic */ void B(Pz pz, String str) {
        str.getClass();
        pz.zzc = str;
    }

    public static Oz x() {
        return (Oz) zza.g();
    }

    public static Pz y() {
        return zza;
    }

    public static Pz z(AbstractC1296uA abstractC1296uA, CA ca) {
        return (Pz) JA.o(zza, abstractC1296uA, ca);
    }

    public final String A() {
        return this.zzc;
    }

    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object, com.google.android.gms.internal.ads.gB] */
    @Override // com.google.android.gms.internal.ads.JA
    public final Object u(int i6, JA ja) {
        InterfaceC0684gB interfaceC0684gB;
        switch (u.f.a(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0858kB(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzc"});
            case 3:
                return new Pz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Pz.class) {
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
