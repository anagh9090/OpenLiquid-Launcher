package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Xy extends JA {
    private static final Xy zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private Zy zzd;
    private int zze;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.JA, com.google.android.gms.internal.ads.Xy] */
    static {
        ?? ja = new JA();
        zza = ja;
        JA.q(Xy.class, ja);
    }

    public static /* synthetic */ void B(Xy xy, Zy zy) {
        xy.zzd = zy;
        xy.zzc |= 1;
    }

    public static /* synthetic */ void C(Xy xy, int i6) {
        xy.zze = i6;
    }

    public static Wy y() {
        return (Wy) zza.g();
    }

    public static Xy z() {
        return zza;
    }

    public final Zy A() {
        Zy zy = this.zzd;
        if (zy == null) {
            return Zy.z();
        }
        return zy;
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
                return new C0858kB(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzc", "zzd", "zze"});
            case 3:
                return new JA();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Xy.class) {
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
        return this.zze;
    }
}
