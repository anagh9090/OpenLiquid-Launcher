package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0890l implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12863k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1066p f12864l;

    public /* synthetic */ RunnableC0890l(int i6, long j6, C1066p c1066p) {
        this.f12863k = 1;
        this.f12864l = c1066p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1066p c1066p = this.f12864l;
        int i6 = this.f12863k;
        c1066p.getClass();
        switch (i6) {
            case 0:
                int i7 = AbstractC1230sp.f14158a;
                HD hd = c1066p.f13486b.f10780k.f11141A;
                hd.i(hd.l(), 1016, new FD(24));
                return;
            case 1:
                int i8 = AbstractC1230sp.f14158a;
                HD hd2 = c1066p.f13486b.f10780k.f11141A;
                hd2.i(hd2.j((C1389wF) hd2.f8550n.f12242o), 1021, new FD(16));
                return;
            case 2:
                int i9 = AbstractC1230sp.f14158a;
                HD hd3 = c1066p.f13486b.f10780k.f11141A;
                hd3.i(hd3.l(), 1030, new FD(4));
                return;
            case 3:
                int i10 = AbstractC1230sp.f14158a;
                HD hd4 = c1066p.f13486b.f10780k.f11141A;
                hd4.i(hd4.l(), 1015, new FD(22));
                return;
            default:
                int i11 = AbstractC1230sp.f14158a;
                HD hd5 = c1066p.f13486b.f10780k.f11141A;
                hd5.i(hd5.l(), 1019, new FD(12));
                return;
        }
    }

    public /* synthetic */ RunnableC0890l(C1066p c1066p, Object obj, int i6) {
        this.f12863k = i6;
        this.f12864l = c1066p;
    }

    public /* synthetic */ RunnableC0890l(C1066p c1066p, String str, long j6, long j7) {
        this.f12863k = 0;
        this.f12864l = c1066p;
    }
}
