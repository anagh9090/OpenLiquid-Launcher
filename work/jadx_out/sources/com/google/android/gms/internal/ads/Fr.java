package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Fr extends JA {
    private static final Fr zza;
    private static volatile InterfaceC0684gB zzb;
    private QA zzc = C0814jB.f12612n;

    static {
        Fr fr = new Fr();
        zza = fr;
        JA.q(Fr.class, fr);
    }

    public static void A(Fr fr, Er er) {
        QA qa = fr.zzc;
        if (!((AbstractC0945mA) qa).f13095k) {
            fr.zzc = JA.h(qa);
        }
        fr.zzc.add(er);
    }

    public static Cr y() {
        return (Cr) zza.g();
    }

    public static void z(Fr fr) {
        fr.zzc = C0814jB.f12612n;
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
                return new C0858kB(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", Er.class});
            case 3:
                return new Fr();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Fr.class) {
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

    public final int x() {
        return this.zzc.size();
    }
}
