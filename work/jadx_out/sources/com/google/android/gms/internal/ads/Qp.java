package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Qp implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f9895a;

    public Qp(Context context) {
        this.f9895a = C0031n.B(context, E1.a.b());
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        return 46;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ua)).booleanValue()) {
            return At.Q(new So(6));
        }
        return At.Q(new C0835jp(3, this));
    }
}
