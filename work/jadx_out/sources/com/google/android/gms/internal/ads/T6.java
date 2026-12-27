package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class T6 extends JA {
    public static final int zza = 1;
    private static final T6 zzb;
    private static volatile InterfaceC0684gB zzc;
    private QA zzd = C0814jB.f12612n;

    static {
        T6 t6 = new T6();
        zzb = t6;
        JA.q(T6.class, t6);
    }

    public static O6 x() {
        return (O6) zzb.g();
    }

    public static void y(T6 t6, N6 n6) {
        t6.getClass();
        QA qa = t6.zzd;
        if (!((AbstractC0945mA) qa).f13095k) {
            t6.zzd = JA.h(qa);
        }
        t6.zzd.add(n6);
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
                return new C0858kB(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", N6.class});
            case 3:
                return new T6();
            case 4:
                return new HA(zzb);
            case 5:
                return zzb;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzc;
                if (interfaceC0684gB2 == null) {
                    synchronized (T6.class) {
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
