package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class Br extends JA {
    private static final Br zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzA;
    private int zzE;
    private int zzF;
    private int zzG;
    private long zzH;
    private int zzI;
    private int zzP;
    private int zzQ;
    private int zzS;
    private long zzab;
    private int zzac;
    private int zzad;
    private int zzae;
    private Lr zzaf;
    private Gr zzag;
    private Hr zzah;
    private int zzc;
    private int zzd;
    private int zze;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzp;
    private String zzf = "";
    private NA zzj = KA.f9044n;
    private String zzu = "";
    private String zzv = "";
    private String zzw = "";
    private String zzx = "";
    private String zzy = "";
    private String zzz = "";
    private String zzB = "";
    private String zzC = "";
    private PA zzD = YA.f11027n;
    private String zzJ = "";
    private String zzK = "";
    private String zzL = "";
    private String zzM = "";
    private String zzN = "";
    private String zzO = "";
    private String zzR = "";
    private String zzT = "";
    private String zzU = "";
    private String zzV = "";
    private String zzW = "";
    private String zzX = "";
    private String zzY = "";
    private String zzZ = "";
    private String zzaa = "";

    static {
        Br br = new Br();
        zza = br;
        JA.q(Br.class, br);
    }

    public static /* synthetic */ void A(Br br, String str) {
        str.getClass();
        br.zzX = str;
    }

    public static /* synthetic */ void B(Br br, String str) {
        str.getClass();
        br.zzY = str;
    }

    public static /* synthetic */ void C(Br br, String str) {
        br.zzZ = str;
    }

    public static /* synthetic */ void D(Br br, String str) {
        str.getClass();
        br.zzaa = str;
    }

    public static void E(Br br, int i6) {
        if (i6 != 11) {
            int i7 = -1;
            switch (i6) {
                case 1:
                    i7 = 0;
                    break;
                case 2:
                case 11:
                    break;
                case 3:
                    i7 = 1;
                    break;
                case 4:
                    i7 = 2;
                    break;
                case 5:
                    i7 = 3;
                    break;
                case 6:
                    i7 = 4;
                    break;
                case 7:
                    i7 = 5;
                    break;
                case 8:
                    i7 = 6;
                    break;
                case 9:
                    i7 = 7;
                    break;
                case 10:
                    i7 = 8;
                    break;
                default:
                    throw null;
            }
            br.zzae = i7;
            return;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static /* synthetic */ void F(Br br, boolean z5) {
        br.zzk = z5;
    }

    public static /* synthetic */ void G(Br br, long j6) {
        br.zzl = j6;
    }

    public static /* synthetic */ void H(Br br, long j6) {
        br.zzm = j6;
    }

    public static /* synthetic */ void I(Br br, String str) {
        str.getClass();
        br.zzu = str;
    }

    public static /* synthetic */ void J(Br br, String str) {
        str.getClass();
        br.zzx = str;
    }

    public static /* synthetic */ void K(Br br) {
        String str = Build.VERSION.RELEASE;
        str.getClass();
        br.zzz = str;
    }

    public static /* synthetic */ void L(Br br, int i6) {
        br.zzA = i6;
    }

    public static void M(Br br, AbstractCollection abstractCollection) {
        int i6;
        List list = br.zzD;
        if (!((AbstractC0945mA) list).f13095k) {
            int size = list.size();
            if (size == 0) {
                i6 = 10;
            } else {
                i6 = size + size;
            }
            YA ya = (YA) list;
            if (i6 >= ya.f11029m) {
                br.zzD = new YA(Arrays.copyOf(ya.f11028l, i6), ya.f11029m, true);
            } else {
                throw new IllegalArgumentException();
            }
        }
        AbstractC0901lA.c(abstractCollection, br.zzD);
    }

    public static /* synthetic */ void N(Br br, int i6) {
        br.zzG = i6;
    }

    public static /* synthetic */ void O(Br br, long j6) {
        br.zzH = j6;
    }

    public static /* synthetic */ void P(Br br, String str) {
        str.getClass();
        br.zzJ = str;
    }

    public static /* synthetic */ void Q(Br br, String str) {
        str.getClass();
        br.zzK = str;
    }

    public static /* synthetic */ void R(Br br, int i6) {
        br.zzd = i6 - 2;
    }

    public static /* synthetic */ void S(Br br) {
        br.zzp = 1;
    }

    public static /* synthetic */ void T(Br br, int i6) {
        if (i6 != 1) {
            br.zzE = i6 - 2;
            return;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static /* synthetic */ void U(Br br, int i6) {
        if (i6 != 1) {
            br.zzI = i6 - 2;
            return;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static Ar x() {
        return (Ar) zza.g();
    }

    public static /* synthetic */ void y(Br br, String str) {
        str.getClass();
        br.zzV = str;
    }

    public static /* synthetic */ void z(Br br, String str) {
        br.zzW = str;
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
                return new C0858kB(zza, "\u00005\u0000\u0001\u000155\u0000\u0002\u0000\u0001\f\u0002\u0007\u0003\u0002\u0004\f\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0004\t\f\n\u0004\u000b\u0002\f\f\rȈ\u000eȈ\u000fȈ\u0010Ȉ\u0011Ȉ\u0012Ȉ\u0013Ȉ\u0014Ȉ\u0015Ȉ\u0016Ȉ\u0017Ȉ\u0018Ȉ\u0019%\u001aȈ\u001bȈ\u001cȈ\u001d\u0002\u001eȈ\u001f\u0002 \u0002!\u0002\"\u0002#\u0002$\u0002%,&\f'\f(\f)ဉ\u0000*ဉ\u0001+\u0004,Ȉ-Ȉ.Ȉ/\f0\u00041\u00042Ȉ3Ȉ4ဉ\u00025\f", new Object[]{"zzc", "zzd", "zzk", "zzl", "zzp", "zzu", "zzx", "zzz", "zzA", "zzE", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzV", "zzW", "zzX", "zzY", "zzZ", "zzaa", "zzv", "zzw", "zzB", "zzC", "zzD", "zzL", "zzM", "zzU", "zzab", "zzf", "zzg", "zzh", "zzi", "zzm", "zzn", "zzo", "zzj", "zzac", "zzad", "zze", "zzaf", "zzag", "zzP", "zzR", "zzO", "zzN", "zzae", "zzQ", "zzS", "zzT", "zzy", "zzah", "zzF"});
            case 3:
                return new Br();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Br.class) {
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
