package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.zz */
/* loaded from: classes.dex */
public final class C1548zz extends JA {
    private static final C1548zz zza;
    private static volatile InterfaceC0684gB zzb;
    private String zzc = "";
    private AbstractC1296uA zzd = AbstractC1296uA.f14710l;
    private int zze;

    static {
        C1548zz c1548zz = new C1548zz();
        zza = c1548zz;
        JA.q(C1548zz.class, c1548zz);
    }

    public static /* synthetic */ void C(C1548zz c1548zz, String str) {
        str.getClass();
        c1548zz.zzc = str;
    }

    public static /* synthetic */ void D(C1548zz c1548zz, AbstractC1296uA abstractC1296uA) {
        abstractC1296uA.getClass();
        c1548zz.zzd = abstractC1296uA;
    }

    public static void E(C1548zz c1548zz, int i6) {
        int i7;
        if (i6 != 6) {
            switch (i6) {
                case 1:
                    i7 = 0;
                    break;
                case 2:
                    i7 = 1;
                    break;
                case 3:
                    i7 = 2;
                    break;
                case 4:
                    i7 = 3;
                    break;
                case 5:
                    i7 = 4;
                    break;
                case 6:
                    i7 = -1;
                    break;
                default:
                    throw null;
            }
            c1548zz.zze = i7;
            return;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static C1504yz x() {
        return (C1504yz) zza.g();
    }

    public static C1548zz z() {
        return zza;
    }

    public final AbstractC1296uA A() {
        return this.zzd;
    }

    public final String B() {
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
                return new C1548zz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C1548zz.class) {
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

    public final int y() {
        int i6 = this.zze;
        int i7 = 1;
        if (i6 != 0) {
            if (i6 != 1) {
                i7 = 3;
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            i7 = 0;
                        } else {
                            i7 = 5;
                        }
                    } else {
                        i7 = 4;
                    }
                }
            } else {
                i7 = 2;
            }
        }
        if (i7 == 0) {
            return 6;
        }
        return i7;
    }
}
