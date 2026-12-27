package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class As extends JA {
    private static final As zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private NA zzd = KA.f9044n;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        As as = new As();
        zza = as;
        JA.q(As.class, as);
    }

    public static C1541zs x() {
        return (C1541zs) zza.g();
    }

    public static /* synthetic */ void y(As as, String str) {
        str.getClass();
        as.zzc |= 1;
        as.zze = str;
    }

    public static void z(As as) {
        int i6;
        List list = as.zzd;
        if (!((AbstractC0945mA) list).f13095k) {
            int size = list.size();
            if (size == 0) {
                i6 = 10;
            } else {
                i6 = size + size;
            }
            KA ka = (KA) list;
            if (i6 >= ka.f9046m) {
                as.zzd = new KA(ka.f9046m, true, Arrays.copyOf(ka.f9045l, i6));
            } else {
                throw new IllegalArgumentException();
            }
        }
        ((KA) as.zzd).e(2);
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
                return new C0858kB(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ࠞ\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zzc", "zzd", C0589e4.f11972s, "zze", "zzf", "zzg"});
            case 3:
                return new As();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (As.class) {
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
