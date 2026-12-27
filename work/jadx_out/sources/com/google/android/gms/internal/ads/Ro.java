package com.google.android.gms.internal.ads;

import android.os.Message;

/* loaded from: classes.dex */
public final class Ro {

    /* renamed from: a, reason: collision with root package name */
    public Message f10020a;

    public final void a() {
        Message message = this.f10020a;
        message.getClass();
        message.sendToTarget();
        this.f10020a = null;
        C0530cp.d(this);
    }
}
