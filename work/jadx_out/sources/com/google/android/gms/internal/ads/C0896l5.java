package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.l5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0896l5 extends AbstractCallableC1159r5 {

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f12884r;

    /* renamed from: s, reason: collision with root package name */
    public final View f12885s;

    /* renamed from: t, reason: collision with root package name */
    public final Context f12886t;

    public C0896l5(X4 x42, C0677g4 c0677g4, int i6, HashMap hashMap, View view, Context context) {
        super(x42, "SKSJAjN3UKeguXyEasCGg04d/yJuUN8XZYgactMp4rfMtHcIJcD0mydl5RKvI49M", "lnMUlT0qopStslq/RfZHkyvg0xAUTVuMPsMot4SEaYA=", c0677g4, i6, 85);
        this.f12884r = hashMap;
        this.f12885s = view;
        this.f12886t = context;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5
    public final void a() {
        long j6;
        HashMap hashMap = this.f12884r;
        long j7 = Long.MIN_VALUE;
        if (hashMap.containsKey(1)) {
            j6 = ((Long) hashMap.get(1)).longValue();
        } else {
            j6 = Long.MIN_VALUE;
        }
        HashMap hashMap2 = this.f12884r;
        if (hashMap2.containsKey(2)) {
            j7 = ((Long) hashMap2.get(2)).longValue();
        }
        long[] jArr = {j6, j7};
        Context context = this.f12886t;
        if (context == null) {
            context = this.f13923k.f10899a;
        }
        long[] jArr2 = (long[]) this.f13927o.invoke(null, jArr, context, this.f12885s);
        long j8 = jArr2[0];
        this.f12884r.put(1, Long.valueOf(jArr2[1]));
        long j9 = jArr2[2];
        this.f12884r.put(2, Long.valueOf(jArr2[3]));
        synchronized (this.f13926n) {
            C0677g4 c0677g4 = this.f13926n;
            c0677g4.e();
            C1115q4.a0((C1115q4) c0677g4.f8546l, j8);
            C0677g4 c0677g42 = this.f13926n;
            c0677g42.e();
            C1115q4.b0((C1115q4) c0677g42.f8546l, j9);
        }
    }
}
