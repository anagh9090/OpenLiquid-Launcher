package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;

/* loaded from: classes.dex */
public final class Hz extends JA {
    private static final Hz zza;
    private static volatile InterfaceC0684gB zzb;
    private int zzc;
    private QA zzd = C0814jB.f12612n;

    static {
        Hz hz = new Hz();
        zza = hz;
        JA.q(Hz.class, hz);
    }

    public static Hz B(ByteArrayInputStream byteArrayInputStream, CA ca) {
        JA p5 = JA.p(zza, new C1428xA(byteArrayInputStream), ca);
        JA.v(p5);
        return (Hz) p5;
    }

    public static /* synthetic */ void D(Hz hz, int i6) {
        hz.zzc = i6;
    }

    public static void E(Hz hz, Gz gz) {
        QA qa = hz.zzd;
        if (!((AbstractC0945mA) qa).f13095k) {
            hz.zzd = JA.h(qa);
        }
        hz.zzd.add(gz);
    }

    public static Ez z() {
        return (Ez) zza.g();
    }

    public final Gz A(int i6) {
        return (Gz) this.zzd.get(i6);
    }

    public final QA C() {
        return this.zzd;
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
                return new C0858kB(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzc", "zzd", Gz.class});
            case 3:
                return new Hz();
            case 4:
                return new HA(zza);
            case 5:
                return zza;
            case 6:
                InterfaceC0684gB interfaceC0684gB2 = zzb;
                if (interfaceC0684gB2 == null) {
                    synchronized (Hz.class) {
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
        return this.zzd.size();
    }

    public final int y() {
        return this.zzc;
    }
}
