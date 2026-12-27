package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Bz extends JA {
    private static final Bz zza;
    private static volatile InterfaceC0684gB zzb;
    private String zzc = "";
    private AbstractC1296uA zzd = AbstractC1296uA.f14710l;
    private int zze;

    static {
        Bz bz = new Bz();
        zza = bz;
        JA.q(Bz.class, bz);
    }

    public static /* synthetic */ void D(Bz bz, String str) {
        str.getClass();
        bz.zzc = str;
    }

    public static /* synthetic */ void E(Bz bz, AbstractC1296uA abstractC1296uA) {
        abstractC1296uA.getClass();
        bz.zzd = abstractC1296uA;
    }

    public static Az x() {
        return (Az) zza.g();
    }

    public static Bz y() {
        return zza;
    }

    public static Bz z(byte[] bArr, CA ca) {
        JA w5 = JA.w(zza, bArr, bArr.length, ca);
        JA.v(w5);
        return (Bz) w5;
    }

    public final Uz A() {
        Uz b2 = Uz.b(this.zze);
        return b2 == null ? Uz.UNRECOGNIZED : b2;
    }

    public final AbstractC1296uA B() {
        return this.zzd;
    }

    public final String C() {
        return this.zzc;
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
                return new C0858kB(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzc", "zzd", "zze"});
            case 3:
                return new Bz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Bz.class) {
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
