package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.dl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0570dl implements InterfaceC1232sr {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11892k = 1;

    /* renamed from: l, reason: collision with root package name */
    public final Object f11893l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f11894m;

    public C0570dl(C1073p6 c1073p6, Map map) {
        this.f11893l = map;
        this.f11894m = c1073p6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void H(EnumC1057or enumC1057or, String str, Throwable th) {
        switch (this.f11892k) {
            case 0:
                Map map = (Map) this.f11893l;
                if (map.containsKey(enumC1057or)) {
                    ((C1073p6) this.f11894m).b(((C0526cl) map.get(enumC1057or)).f11646c);
                    return;
                }
                return;
            default:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.B5)).booleanValue() && EnumC1057or.f13459o == enumC1057or) {
                    Km km = (Km) this.f11893l;
                    if (km.c() != 0) {
                        A1.r.f67A.f75j.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime() - km.c();
                        synchronized (km) {
                            synchronized (km.f9104j) {
                                km.e = elapsedRealtime;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void e(String str) {
        int i6 = this.f11892k;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void p(EnumC1057or enumC1057or, String str) {
        switch (this.f11892k) {
            case 0:
                Map map = (Map) this.f11893l;
                if (map.containsKey(enumC1057or)) {
                    ((C1073p6) this.f11894m).b(((C0526cl) map.get(enumC1057or)).f11644a);
                    return;
                }
                return;
            default:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.B5)).booleanValue()) {
                    if (EnumC1057or.f13459o == enumC1057or) {
                        Km km = (Km) this.f11893l;
                        A1.r.f67A.f75j.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        synchronized (km) {
                            synchronized (km.f9103i) {
                                km.f9100d = elapsedRealtime;
                            }
                        }
                        return;
                    }
                    if (EnumC1057or.f13454J == enumC1057or || EnumC1057or.f13458n == enumC1057or) {
                        Km km2 = (Km) this.f11893l;
                        A1.r.f67A.f75j.getClass();
                        km2.e(SystemClock.elapsedRealtime());
                        Lm lm = (Lm) this.f11894m;
                        ((C1049oj) lm.f6136l).i(new A1.e(lm, ((Km) this.f11893l).d(), 5));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void w(EnumC1057or enumC1057or, String str) {
        switch (this.f11892k) {
            case 0:
                Map map = (Map) this.f11893l;
                if (map.containsKey(enumC1057or)) {
                    ((C1073p6) this.f11894m).b(((C0526cl) map.get(enumC1057or)).f11645b);
                    return;
                }
                return;
            default:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.B5)).booleanValue() && EnumC1057or.f13459o == enumC1057or) {
                    Km km = (Km) this.f11893l;
                    if (km.c() != 0) {
                        A1.r.f67A.f75j.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime() - km.c();
                        synchronized (km) {
                            synchronized (km.f9104j) {
                                km.e = elapsedRealtime;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public C0570dl(Km km, Lm lm) {
        this.f11893l = km;
        this.f11894m = lm;
    }

    private final void a(String str) {
    }

    private final void b(String str) {
    }
}
