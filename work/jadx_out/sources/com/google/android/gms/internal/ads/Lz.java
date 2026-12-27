package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Lz extends JA {
    private static final Lz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private QA zzd = C0814jB.f12612n;

    static {
        Lz lz = new Lz();
        zza = lz;
        JA.q(Lz.class, lz);
    }

    public static Iz x() {
        return (Iz) zza.g();
    }

    public static /* synthetic */ void y(Lz lz, int i6) {
        lz.zzc = i6;
    }

    public static void z(Lz lz, Kz kz) {
        QA qa = lz.zzd;
        if (!((AbstractC0945mA) qa).f13095k) {
            lz.zzd = JA.h(qa);
        }
        lz.zzd.add(kz);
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
                return new C0858kB(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzc", "zzd", Kz.class});
            case 3:
                return new Lz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Lz.class) {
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
