package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.bg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0478bg implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11481k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Nr f11482l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f11483m;

    public /* synthetic */ RunnableC0478bg(Nr nr, String str, int i6) {
        this.f11481k = i6;
        this.f11482l = nr;
        this.f11483m = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11481k) {
            case 0:
                this.f11482l.a(this.f11483m, null);
                return;
            default:
                this.f11482l.f9505c.e(this.f11483m);
                return;
        }
    }
}
