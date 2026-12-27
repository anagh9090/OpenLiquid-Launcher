package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.Sd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0365Sd {

    /* renamed from: b, reason: collision with root package name */
    public long f10149b;

    /* renamed from: a, reason: collision with root package name */
    public final long f10148a = TimeUnit.MILLISECONDS.toNanos(((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14691x)).longValue());

    /* renamed from: c, reason: collision with root package name */
    public boolean f10150c = true;

    public final void a(SurfaceTexture surfaceTexture, C0347Pd c0347Pd) {
        if (c0347Pd != null) {
            long timestamp = surfaceTexture.getTimestamp();
            if (!this.f10150c) {
                long j6 = timestamp - this.f10149b;
                if (Math.abs(j6) < this.f10148a) {
                    return;
                }
            }
            this.f10150c = false;
            this.f10149b = timestamp;
            com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0335Nd(c0347Pd, 3));
        }
    }
}
