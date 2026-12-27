package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.jk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0830jk implements InterfaceC0402Ye, InterfaceC0433af {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0897l6 f12701k;

    @Override // com.google.android.gms.internal.ads.InterfaceC0433af
    /* renamed from: b */
    public void mo4b() {
        this.f12701k.d();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0402Ye
    public void y(String str, int i6, String str2, boolean z5) {
        C0897l6 c0897l6 = this.f12701k;
        if (z5) {
            c0897l6.d();
            return;
        }
        c0897l6.c(new Xl(1, "Image Web View failed to load. Error code: " + i6 + ", Description: " + str + ", Failing URL: " + str2));
    }
}
