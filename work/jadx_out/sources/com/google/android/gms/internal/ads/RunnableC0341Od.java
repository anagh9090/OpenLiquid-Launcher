package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Od, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0341Od implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9617k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f9618l;

    /* renamed from: m, reason: collision with root package name */
    public final C0347Pd f9619m;

    public RunnableC0341Od(C0347Pd c0347Pd) {
        this.f9617k = 2;
        this.f9618l = false;
        this.f9619m = c0347Pd;
    }

    public void a() {
        this.f9618l = true;
        this.f9619m.j();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9617k) {
            case 0:
                C0347Pd c0347Pd = this.f9619m;
                c0347Pd.getClass();
                c0347Pd.c("windowFocusChanged", "hasWindowFocus", String.valueOf(this.f9618l));
                return;
            case 1:
                this.f9619m.c("windowVisibilityChanged", "isVisible", String.valueOf(this.f9618l));
                return;
            default:
                if (!this.f9618l) {
                    this.f9619m.j();
                    com.google.android.gms.ads.internal.util.F f6 = com.google.android.gms.ads.internal.util.J.f6997l;
                    f6.removeCallbacks(this);
                    f6.postDelayed(this, 250L);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ RunnableC0341Od(C0347Pd c0347Pd, boolean z5, int i6) {
        this.f9617k = i6;
        this.f9619m = c0347Pd;
        this.f9618l = z5;
    }
}
