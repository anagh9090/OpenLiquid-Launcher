package com.luutinhit.launcher6;

import android.os.Handler;
import android.os.Message;
import android.os.MessageQueue;
import java.util.LinkedList;

/* renamed from: com.luutinhit.launcher6.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC1551a0 extends Handler implements MessageQueue.IdleHandler {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P2 f17548k;

    public HandlerC1551a0(P2 p22) {
        this.f17548k = p22;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        synchronized (((LinkedList) this.f17548k.f17276l)) {
            try {
                if (((LinkedList) this.f17548k.f17276l).size() == 0) {
                    return;
                }
                ((Runnable) ((LinkedList) this.f17548k.f17276l).removeFirst()).run();
                synchronized (((LinkedList) this.f17548k.f17276l)) {
                    P2 p22 = this.f17548k;
                    LinkedList linkedList = (LinkedList) p22.f17276l;
                    if (linkedList.size() > 0) {
                        ((HandlerC1551a0) p22.f17277m).sendEmptyMessage(1);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        handleMessage(null);
        return false;
    }
}
