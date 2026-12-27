package com.luutinhit.weather.network;

import android.os.Looper;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20914k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ j f20915l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f20916m;

    public /* synthetic */ f(j jVar, boolean z5, int i6) {
        this.f20914k = i6;
        this.f20915l = jVar;
        this.f20916m = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20914k) {
            case 0:
                j jVar = this.f20915l;
                jVar.getClass();
                AbstractC2142f.f24195b.b(new f(jVar, this.f20916m, 1));
                return;
            default:
                j jVar2 = this.f20915l;
                boolean z5 = this.f20916m;
                synchronized (jVar2.f20932k) {
                    try {
                        if (!jVar2.f20931j.get() && jVar2.f20924a != null) {
                            if (z5 && jVar2.e) {
                                try {
                                    jVar2.f20924a.requestLocationUpdates("network", 0L, 0.0f, jVar2.f20934m, Looper.getMainLooper());
                                } catch (Throwable th) {
                                    th.getMessage();
                                }
                            }
                            if (jVar2.f20927d) {
                                try {
                                    jVar2.f20924a.requestLocationUpdates("gps", 0L, 0.0f, jVar2.f20933l, Looper.getMainLooper());
                                } catch (Throwable th2) {
                                    th2.getMessage();
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
        }
    }
}
