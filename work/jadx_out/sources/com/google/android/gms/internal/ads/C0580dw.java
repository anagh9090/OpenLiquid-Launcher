package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.dw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0580dw extends Mv {

    /* renamed from: r, reason: collision with root package name */
    public W2.a f11921r;

    /* renamed from: s, reason: collision with root package name */
    public ScheduledFuture f11922s;

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final String d() {
        W2.a aVar = this.f11921r;
        ScheduledFuture scheduledFuture = this.f11922s;
        if (aVar != null) {
            String o5 = AbstractC1854a.o("inputFuture=[", aVar.toString(), "]");
            if (scheduledFuture != null) {
                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    return o5 + ", remaining delay=[" + delay + " ms]";
                }
                return o5;
            }
            return o5;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final void e() {
        k(this.f11921r);
        ScheduledFuture scheduledFuture = this.f11922s;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f11921r = null;
        this.f11922s = null;
    }
}
