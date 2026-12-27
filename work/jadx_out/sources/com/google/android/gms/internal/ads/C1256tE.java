package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.tE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1256tE {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f14256a = new Handler(Looper.myLooper());

    /* renamed from: b, reason: collision with root package name */
    public final C1212sE f14257b = new C1212sE(this);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1300uE f14258c;

    public C1256tE(C1300uE c1300uE) {
        this.f14258c = c1300uE;
    }

    public void a(AudioTrack audioTrack) {
        Handler handler = this.f14256a;
        Objects.requireNonNull(handler);
        audioTrack.registerStreamEventCallback(new A3(handler, 1), this.f14257b);
    }

    public void b(AudioTrack audioTrack) {
        audioTrack.unregisterStreamEventCallback(this.f14257b);
        this.f14256a.removeCallbacksAndMessages(null);
    }
}
