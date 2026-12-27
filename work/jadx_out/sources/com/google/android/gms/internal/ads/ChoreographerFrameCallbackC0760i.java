package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;

/* renamed from: com.google.android.gms.internal.ads.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0760i implements Choreographer.FrameCallback, Handler.Callback {

    /* renamed from: o, reason: collision with root package name */
    public static final ChoreographerFrameCallbackC0760i f12418o = new ChoreographerFrameCallbackC0760i();

    /* renamed from: k, reason: collision with root package name */
    public volatile long f12419k = -9223372036854775807L;

    /* renamed from: l, reason: collision with root package name */
    public final Handler f12420l;

    /* renamed from: m, reason: collision with root package name */
    public Choreographer f12421m;

    /* renamed from: n, reason: collision with root package name */
    public int f12422n;

    public ChoreographerFrameCallbackC0760i() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.f12420l = handler;
        handler.sendEmptyMessage(0);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j6) {
        this.f12419k = j6;
        Choreographer choreographer = this.f12421m;
        choreographer.getClass();
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i6 = message.what;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    return false;
                }
                Choreographer choreographer = this.f12421m;
                if (choreographer != null) {
                    int i7 = this.f12422n - 1;
                    this.f12422n = i7;
                    if (i7 == 0) {
                        choreographer.removeFrameCallback(this);
                        this.f12419k = -9223372036854775807L;
                        return true;
                    }
                }
            } else {
                Choreographer choreographer2 = this.f12421m;
                if (choreographer2 != null) {
                    int i8 = this.f12422n + 1;
                    this.f12422n = i8;
                    if (i8 == 1) {
                        choreographer2.postFrameCallback(this);
                        return true;
                    }
                }
            }
        } else {
            try {
                this.f12421m = Choreographer.getInstance();
                return true;
            } catch (RuntimeException e) {
                AbstractC0821jb.A("Vsync sampling disabled due to platform error", e);
            }
        }
        return true;
    }
}
