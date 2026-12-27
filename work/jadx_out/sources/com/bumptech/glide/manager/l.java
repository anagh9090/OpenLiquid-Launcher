package com.bumptech.glide.manager;

/* loaded from: classes.dex */
public final class l implements k {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.t f6862k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ m f6863l;

    public l(m mVar, androidx.lifecycle.t tVar) {
        this.f6863l = mVar;
        this.f6862k = tVar;
    }

    @Override // com.bumptech.glide.manager.k
    public final void a() {
    }

    @Override // com.bumptech.glide.manager.k
    public final void b() {
    }

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
        this.f6863l.f6864a.remove(this.f6862k);
    }
}
