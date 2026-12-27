package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final /* synthetic */ class T9 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10288k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ V9 f10289l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f10290m;

    public /* synthetic */ T9(V9 v9, String str, int i6) {
        this.f10288k = i6;
        this.f10289l = v9;
        this.f10290m = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10288k) {
            case 0:
                this.f10289l.f10526k.f9850k.loadUrl(this.f10290m);
                return;
            case 1:
                C0354Qe c0354Qe = this.f10289l.f10526k;
                c0354Qe.f9850k.K(this.f10290m);
                return;
            case 2:
                this.f10289l.f10526k.f9850k.loadData(this.f10290m, "text/html", "UTF-8");
                return;
            default:
                this.f10289l.f10526k.f9850k.loadData(this.f10290m, "text/html", "UTF-8");
                return;
        }
    }
}
