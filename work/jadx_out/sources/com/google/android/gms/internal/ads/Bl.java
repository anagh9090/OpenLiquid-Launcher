package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.SystemClock;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.LauncherModel;

/* loaded from: classes.dex */
public final /* synthetic */ class Bl implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7377k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f7378l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f7379m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f7380n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f7381o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f7382p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f7383q;

    public /* synthetic */ Bl(Object obj, Object obj2, Object obj3, Object obj4, long j6, Object obj5, int i6) {
        this.f7377k = i6;
        this.f7379m = obj;
        this.f7380n = obj2;
        this.f7381o = obj3;
        this.f7382p = obj4;
        this.f7378l = j6;
        this.f7383q = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7377k) {
            case 0:
                El el = (El) this.f7379m;
                Object obj = this.f7380n;
                C0264Cd c0264Cd = (C0264Cd) this.f7381o;
                String str = (String) this.f7382p;
                long j6 = this.f7378l;
                InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f7383q;
                el.getClass();
                synchronized (obj) {
                    try {
                        if (!c0264Cd.f7474k.isDone()) {
                            A1.r.f67A.f75j.getClass();
                            el.d(str, (int) (SystemClock.elapsedRealtime() - j6), "Timeout.", false);
                            el.f7917l.a(str, "timeout");
                            el.f7920o.j(str, "timeout");
                            RunnableC1540zr runnableC1540zr = el.f7921p;
                            interfaceC1320ur.B("Timeout");
                            interfaceC1320ur.g(false);
                            runnableC1540zr.b(interfaceC1320ur.o());
                            c0264Cd.b(Boolean.FALSE);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                ((ContentResolver) this.f7379m).update((Uri) this.f7380n, (ContentValues) this.f7381o, null, null);
                LauncherModel.F(this.f7378l, (AbstractC1584i1) this.f7382p, (StackTraceElement[]) this.f7383q);
                return;
        }
    }
}
