package com.luutinhit.weather.network;

import android.content.Context;
import android.location.Location;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20911k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ j f20912l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f20913m;

    public /* synthetic */ e(j jVar, Context context, int i6) {
        this.f20911k = i6;
        this.f20912l = jVar;
        this.f20913m = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20911k) {
            case 0:
                this.f20912l.c(this.f20913m);
                return;
            case 1:
                j jVar = this.f20912l;
                jVar.getClass();
                AbstractC2142f.f24195b.b(new e(jVar, this.f20913m, 2));
                return;
            case 2:
                j jVar2 = this.f20912l;
                if (!jVar2.f20931j.get()) {
                    Location d6 = j.d(this.f20913m);
                    if (d6 != null) {
                        jVar2.a(d6, null);
                        return;
                    } else {
                        jVar2.a(null, i.f20921m);
                        return;
                    }
                }
                return;
            default:
                this.f20912l.i(this.f20913m);
                return;
        }
    }
}
