package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.ag, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0434ag implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11340k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0521cg f11341l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Throwable f11342m;

    public /* synthetic */ RunnableC0434ag(C0521cg c0521cg, Throwable th, int i6) {
        this.f11340k = i6;
        this.f11341l = c0521cg;
        this.f11342m = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11340k) {
            case 0:
                C0521cg c0521cg = this.f11341l;
                c0521cg.getClass();
                boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.r9)).booleanValue();
                Context context = c0521cg.f11623a;
                Throwable th = this.f11342m;
                if (booleanValue) {
                    InterfaceC0369Tb f6 = C0363Sb.f(context);
                    c0521cg.f11629i = f6;
                    f6.c("AttributionReporting", th);
                    return;
                } else {
                    InterfaceC0369Tb b2 = C0363Sb.b(context);
                    c0521cg.f11628h = b2;
                    b2.c("AttributionReportingSampled", th);
                    return;
                }
            default:
                C0521cg c0521cg2 = this.f11341l;
                c0521cg2.getClass();
                boolean booleanValue2 = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.r9)).booleanValue();
                Context context2 = c0521cg2.f11623a;
                Throwable th2 = this.f11342m;
                if (booleanValue2) {
                    InterfaceC0369Tb f7 = C0363Sb.f(context2);
                    c0521cg2.f11629i = f7;
                    f7.c("AttributionReporting.getUpdatedUrlAndRegisterSource", th2);
                    return;
                } else {
                    InterfaceC0369Tb b6 = C0363Sb.b(context2);
                    c0521cg2.f11628h = b6;
                    b6.c("AttributionReportingSampled.getUpdatedUrlAndRegisterSource", th2);
                    return;
                }
        }
    }
}
