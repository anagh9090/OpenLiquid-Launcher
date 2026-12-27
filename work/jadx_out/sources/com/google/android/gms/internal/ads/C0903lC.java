package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.lC */
/* loaded from: classes.dex */
public final class C0903lC extends JA {
    private static final C0903lC zza;
    private static volatile InterfaceC0684gB zzb;
    private QA zzA;
    private QA zzB;
    private C0815jC zzC;
    private QA zzD;
    private NB zzE;
    private String zzF;
    private HB zzG;
    private QA zzH;
    private XB zzI;
    private int zzJ;
    private QA zzK;
    private QA zzL;
    private long zzM;
    private C0859kC zzN;
    private C0423aC zzO;
    private int zzc;
    private int zzd;
    private int zze;
    private LB zzi;
    private QA zzj;
    private QA zzk;
    private String zzl;
    private C0597eC zzm;
    private boolean zzn;
    private QA zzo;
    private String zzp;
    private boolean zzu;
    private boolean zzv;
    private AbstractC1296uA zzw;
    private C0773iC zzx;
    private boolean zzy;
    private String zzz;
    private byte zzP = 2;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        C0903lC c0903lC = new C0903lC();
        zza = c0903lC;
        JA.q(C0903lC.class, c0903lC);
    }

    public C0903lC() {
        C0814jB c0814jB = C0814jB.f12612n;
        this.zzj = c0814jB;
        this.zzk = c0814jB;
        this.zzl = "";
        this.zzo = c0814jB;
        this.zzp = "";
        this.zzw = AbstractC1296uA.f14710l;
        this.zzz = "";
        this.zzA = c0814jB;
        this.zzB = c0814jB;
        this.zzD = c0814jB;
        this.zzF = "";
        this.zzH = c0814jB;
        this.zzK = c0814jB;
        this.zzL = c0814jB;
    }

    public static /* synthetic */ void B(C0903lC c0903lC, String str) {
        str.getClass();
        c0903lC.zzc |= 4;
        c0903lC.zzf = str;
    }

    public static /* synthetic */ void C(C0903lC c0903lC, String str) {
        str.getClass();
        c0903lC.zzc |= 8;
        c0903lC.zzg = str;
    }

    public static /* synthetic */ void D(C0903lC c0903lC, LB lb) {
        c0903lC.zzi = lb;
        c0903lC.zzc |= 32;
    }

    public static void E(C0903lC c0903lC, C0685gC c0685gC) {
        QA qa = c0903lC.zzj;
        if (!((AbstractC0945mA) qa).f13095k) {
            c0903lC.zzj = JA.h(qa);
        }
        c0903lC.zzj.add(c0685gC);
    }

    public static /* synthetic */ void F(C0903lC c0903lC, String str) {
        c0903lC.zzc |= 64;
        c0903lC.zzl = str;
    }

    public static /* synthetic */ void G(C0903lC c0903lC) {
        c0903lC.zzc &= -65;
        c0903lC.zzl = zza.zzl;
    }

    public static /* synthetic */ void H(C0903lC c0903lC, C0597eC c0597eC) {
        c0903lC.zzm = c0597eC;
        c0903lC.zzc |= 128;
    }

    public static /* synthetic */ void I(C0903lC c0903lC, C0773iC c0773iC) {
        c0903lC.zzx = c0773iC;
        c0903lC.zzc |= 8192;
    }

    public static void J(C0903lC c0903lC, ArrayList arrayList) {
        QA qa = c0903lC.zzA;
        if (!((AbstractC0945mA) qa).f13095k) {
            c0903lC.zzA = JA.h(qa);
        }
        AbstractC0901lA.c(arrayList, c0903lC.zzA);
    }

    public static void K(C0903lC c0903lC, ArrayList arrayList) {
        QA qa = c0903lC.zzB;
        if (!((AbstractC0945mA) qa).f13095k) {
            c0903lC.zzB = JA.h(qa);
        }
        AbstractC0901lA.c(arrayList, c0903lC.zzB);
    }

    public static /* synthetic */ void L(C0903lC c0903lC, int i6) {
        c0903lC.zzd = i6 - 1;
        c0903lC.zzc |= 1;
    }

    public static IB x() {
        return (IB) zza.g();
    }

    public final QA A() {
        return this.zzj;
    }

    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.gB] */
    @Override // com.google.android.gms.internal.ads.JA
    public final Object u(int i6, JA ja) {
        InterfaceC0684gB interfaceC0684gB;
        byte b2 = 1;
        switch (u.f.a(i6)) {
            case 0:
                return Byte.valueOf(this.zzP);
            case 1:
                if (ja == null) {
                    b2 = 0;
                }
                this.zzP = b2;
                return null;
            case 2:
                return new C0858kB(zza, "\u0001\"\u0000\u0001\u0001\"\"\u0000\t\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\n᠌\u0000\u000b᠌\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0010\u001b\u0011ဉ\r\u0012ဇ\u000e\u0013ဈ\u000f\u0014\u001a\u0015\u001a\u0016ဉ\u0010\u0017\u001b\u0018ဉ\u0011\u0019ဈ\u0012\u001aဉ\u0013\u001b\u001b\u001cဉ\u0014\u001d᠌\u0015\u001e\u001b\u001f\u001b ဂ\u0016!ဉ\u0017\"ဉ\u0018", new Object[]{"zzc", "zzf", "zzg", "zzh", "zzj", C0685gC.class, "zzn", "zzo", "zzp", "zzu", "zzv", "zzd", C0554dC.f11772c, "zze", C0589e4.f11979z, "zzi", "zzl", "zzm", "zzw", "zzk", C0991nC.class, "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", C1079pC.class, "zzE", "zzF", "zzG", "zzH", OB.class, "zzI", "zzJ", C0554dC.f11774f, "zzK", ZB.class, "zzL", C0467bC.class, "zzM", "zzN", "zzO"});
            case 3:
                return new C0903lC();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (C0903lC.class) {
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

    public final String y() {
        return this.zzl;
    }

    public final String z() {
        return this.zzf;
    }
}
