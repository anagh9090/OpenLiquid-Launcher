package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.gC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0685gC extends JA {
    private static final C0685gC zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private int zzd;
    private TB zzf;
    private VB zzg;
    private int zzh;
    private int zzk;
    private byte zzm = 2;
    private String zze = "";
    private NA zzi = KA.f9044n;
    private String zzj = "";
    private QA zzl = C0814jB.f12612n;

    static {
        C0685gC c0685gC = new C0685gC();
        zza = c0685gC;
        JA.q(C0685gC.class, c0685gC);
    }

    public static /* synthetic */ void A(C0685gC c0685gC, int i6) {
        c0685gC.zzc |= 1;
        c0685gC.zzd = i6;
    }

    public static /* synthetic */ void B(C0685gC c0685gC, String str) {
        str.getClass();
        c0685gC.zzc |= 2;
        c0685gC.zze = str;
    }

    public static /* synthetic */ void C(C0685gC c0685gC, TB tb) {
        c0685gC.zzf = tb;
        c0685gC.zzc |= 4;
    }

    public static void D(C0685gC c0685gC, String str) {
        str.getClass();
        QA qa = c0685gC.zzl;
        if (!((AbstractC0945mA) qa).f13095k) {
            c0685gC.zzl = JA.h(qa);
        }
        c0685gC.zzl.add(str);
    }

    public static /* synthetic */ void E(C0685gC c0685gC, int i6) {
        c0685gC.zzk = i6 - 1;
        c0685gC.zzc |= 64;
    }

    public static C0641fC y() {
        return (C0641fC) zza.g();
    }

    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.gB] */
    @Override // com.google.android.gms.internal.ads.JA
    public final Object u(int i6, JA ja) {
        InterfaceC0684gB interfaceC0684gB;
        byte b2 = 1;
        switch (u.f.a(i6)) {
            case 0:
                return Byte.valueOf(this.zzm);
            case 1:
                if (ja == null) {
                    b2 = 0;
                }
                this.zzm = b2;
                return null;
            case 2:
                return new C0858kB(zza, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\b᠌\u0006\t\u001a", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", C0554dC.f11773d, "zzl"});
            case 3:
                return new C0685gC();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0685gC.class) {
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
        return this.zzl.size();
    }

    public final String z() {
        return this.zze;
    }
}
