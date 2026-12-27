package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class FB extends JA {
    private static final FB zza;
    private static volatile InterfaceC0684gB zzb;
    private QA zzc = C0814jB.f12612n;

    static {
        FB fb = new FB();
        zza = fb;
        JA.q(FB.class, fb);
    }

    public static EB x() {
        return (EB) zza.g();
    }

    public static void y(FB fb, DB db) {
        QA qa = fb.zzc;
        if (!((AbstractC0945mA) qa).f13095k) {
            fb.zzc = JA.h(qa);
        }
        fb.zzc.add(db);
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
                return new C0858kB(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", DB.class});
            case 3:
                return new FB();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (FB.class) {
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
