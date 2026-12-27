package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Gg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0295Gg implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8436k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0354Qe f8437l;

    public /* synthetic */ RunnableC0295Gg(C0354Qe c0354Qe, int i6) {
        this.f8436k = i6;
        this.f8437l = c0354Qe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8436k) {
            case 0:
                this.f8437l.onResume();
                return;
            case 1:
                this.f8437l.onPause();
                return;
            default:
                this.f8437l.K();
                return;
        }
    }
}
