package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.xz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1460xz extends JA {
    private static final C1460xz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private int zzd;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.xz] */
    static {
        ?? ja = new JA();
        zza = ja;
        JA.q(C1460xz.class, ja);
    }

    public static C1460xz A() {
        return zza;
    }

    public static C1416wz z() {
        return (C1416wz) zza.g();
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
                return new C0858kB(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzc", "zzd"});
            case 3:
                return new JA();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1460xz.class) {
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
        return this.zzd;
    }

    public final EnumC1196rz y() {
        int i6 = this.zzc;
        EnumC1196rz enumC1196rz = i6 != 0 ? i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? i6 != 5 ? null : EnumC1196rz.SHA224 : EnumC1196rz.SHA512 : EnumC1196rz.SHA256 : EnumC1196rz.SHA384 : EnumC1196rz.SHA1 : EnumC1196rz.UNKNOWN_HASH;
        return enumC1196rz == null ? EnumC1196rz.UNRECOGNIZED : enumC1196rz;
    }
}
