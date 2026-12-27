package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Oe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0342Oe implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9620k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0366Se f9621l;

    public /* synthetic */ RunnableC0342Oe(ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se, int i6) {
        this.f9620k = i6;
        this.f9621l = viewTreeObserverOnGlobalLayoutListenerC0366Se;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9620k) {
            case 0:
                this.f9621l.destroy();
                return;
            case 1:
                this.f9621l.a0();
                return;
            default:
                ViewTreeObserverOnGlobalLayoutListenerC0366Se.w(this.f9621l);
                return;
        }
    }
}
