package com.google.android.gms.internal.ads;

import android.content.Context;
import u1.C2148d;

/* loaded from: classes.dex */
public final class V5 {

    /* renamed from: a, reason: collision with root package name */
    public final Y5 f10513a;

    /* renamed from: b, reason: collision with root package name */
    public final W5 f10514b = new AbstractBinderC1423x5("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.x5, com.google.android.gms.internal.ads.W5] */
    public V5(Y5 y5) {
        this.f10513a = y5;
    }

    public static void a(Context context, String str, C2148d c2148d, Rl rl) {
        W1.w.f(context, "Context cannot be null.");
        W1.w.f(str, "adUnitId cannot be null.");
        W1.w.b("#008 Must be called on the main UI thread.");
        AbstractC1293u7.a(context);
        if (((Boolean) T7.f10282d.t()).booleanValue()) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                E1.c.f1058b.execute(new F1.c(context, str, c2148d, rl, 20));
                return;
            }
        }
        new T4.q(context, str, c2148d.f24264a, rl).c();
    }
}
