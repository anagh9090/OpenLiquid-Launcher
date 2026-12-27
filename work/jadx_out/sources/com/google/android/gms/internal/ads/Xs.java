package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public class Xs extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10975a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Xs(Looper looper, int i6, boolean z5) {
        super(looper);
        this.f10975a = i6;
    }

    public void a(Message message) {
        super.dispatchMessage(message);
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        switch (this.f10975a) {
            case 0:
                a(message);
                return;
            default:
                super.dispatchMessage(message);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Xs(Looper looper, Handler.Callback callback, int i6) {
        super(looper, callback);
        this.f10975a = i6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Xs(Looper looper, int i6) {
        super(looper);
        this.f10975a = i6;
        switch (i6) {
            case 2:
                super(looper);
                Looper.getMainLooper();
                return;
            default:
                Looper.getMainLooper();
                return;
        }
    }
}
