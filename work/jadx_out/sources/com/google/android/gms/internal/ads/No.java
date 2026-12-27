package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.Context;
import android.content.Intent;
import java.util.Set;

/* loaded from: classes.dex */
public final class No implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9497a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9498b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9499c;

    public /* synthetic */ No(int i6, Object obj, Object obj2) {
        this.f9497a = i6;
        this.f9498b = obj;
        this.f9499c = obj2;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        switch (this.f9497a) {
            case 0:
                return 4;
            case 1:
                return 10;
            case 2:
                return 54;
            case 3:
                return 60;
            case 4:
                return 23;
            case 5:
                return 27;
            case 6:
                return 31;
            case 7:
                return 41;
            default:
                return 48;
        }
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        switch (this.f9497a) {
            case 0:
                ((C0162a) this.f9498b).getClass();
                return At.Q(new Oo((Iq) this.f9499c, System.currentTimeMillis()));
            case 1:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14683v2)).booleanValue()) {
                    return Tv.f10353l;
                }
                return At.X(((C1394wd) this.f9499c).e(), new C1375w1(10), (Wv) this.f9498b);
            case 2:
                return ((C0250Ad) this.f9498b).c(new CallableC1262td(10, this));
            case 3:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Nb)).booleanValue()) {
                    boolean z5 = false;
                    try {
                        if (((Intent) this.f9499c).resolveActivity(((Context) this.f9498b).getPackageManager()) != null) {
                            z5 = true;
                        }
                    } catch (Exception e) {
                        A1.r.f67A.g.i("HsdpMigrationSignal.isHsdpMigrationSupported", e);
                    }
                    return At.Q(new C1099pp(Boolean.valueOf(z5), 1));
                }
                return At.Q(new C1099pp(null, 1));
            case 4:
                return ((C0250Ad) this.f9498b).c(new CallableC1262td(18, this));
            case 5:
                return ((C0250Ad) this.f9498b).c(new CallableC1262td(20, this));
            case 6:
                return At.Q(new C1450xp(0, (String) this.f9498b, (String) this.f9499c));
            case 7:
                Tv Q5 = At.Q((String) this.f9499c);
                C1375w1 c1375w1 = new C1375w1(14);
                Wv wv = (Wv) this.f9498b;
                return At.L(At.X(Q5, c1375w1, wv), Throwable.class, new D9(17, this), wv);
            default:
                return ((C0250Ad) this.f9498b).c(new CallableC0969mr(1, this));
        }
    }

    public No(E1.a aVar, C0250Ad c0250Ad) {
        this.f9497a = 2;
        this.f9499c = aVar;
        this.f9498b = c0250Ad;
    }

    public No(C0250Ad c0250Ad, Context context, Set set) {
        this.f9497a = 5;
        this.f9498b = c0250Ad;
        this.f9499c = set;
    }
}
