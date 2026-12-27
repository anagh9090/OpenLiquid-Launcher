package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Io implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8770a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8771b;

    public /* synthetic */ Io(int i6, Object obj) {
        this.f8770a = i6;
        this.f8771b = obj;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        switch (this.f8770a) {
            case 0:
                return 2;
            case 1:
                return 8;
            case 2:
                return 58;
            case 3:
                return 15;
            case 4:
                return 25;
            case 5:
                return 30;
            default:
                return 49;
        }
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        boolean z5;
        String str;
        switch (this.f8770a) {
            case 0:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14430D2)).booleanValue()) {
                    if (android.support.v4.media.session.i.f((Context) this.f8771b, "com.google.android.gms.permission.AD_ID") == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    return At.Q(new Jo(0, z5));
                }
                return Tv.f10353l;
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((Set) this.f8771b).iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
                return At.Q(new Wo(0, arrayList));
            case 2:
                return At.Q(new Jo(1, ((Iq) this.f8771b).f8787p));
            case 3:
                C0835jp c0835jp = null;
                C0618eq c0618eq = (C0618eq) this.f8771b;
                if (c0618eq != null && (str = c0618eq.f12057a) != null && !str.isEmpty()) {
                    c0835jp = new C0835jp(0, this);
                }
                return At.Q(c0835jp);
            case 4:
                return At.Q(new C0835jp(1, (C1495yq) this.f8771b));
            case 5:
                return At.Q(new Xo(3, (Bundle) this.f8771b));
            default:
                return At.X(At.a0(At.Q(new Bundle()), ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14470K3)).longValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) this.f8771b), new C1375w1(16), AbstractC0257Bd.f7309a);
        }
    }
}
