package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.qz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1153qz extends JA {
    private static final C1153qz zza;
    private static volatile InterfaceC0684gB zzb;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.qz] */
    static {
        ?? ja = new JA();
        zza = ja;
        JA.q(C1153qz.class, ja);
    }

    public static C1153qz x() {
        return zza;
    }

    public static void y(AbstractC1296uA abstractC1296uA, CA ca) {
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
                return new C0858kB(zza, "\u0000\u0000", null);
            case 3:
                return new JA();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1153qz.class) {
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
