package com.luutinhit.launcher6;

import android.os.MessageQueue;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.luutinhit.launcher6.l1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1596l1 implements MessageQueue.IdleHandler {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18436k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f18437l;

    public /* synthetic */ C1596l1(int i6, Object obj) {
        this.f18436k = i6;
        this.f18437l = obj;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        switch (this.f18436k) {
            case 0:
                Launcher.e((Launcher) this.f18437l);
                return false;
            default:
                ((CountDownLatch) this.f18437l).countDown();
                return false;
        }
    }
}
