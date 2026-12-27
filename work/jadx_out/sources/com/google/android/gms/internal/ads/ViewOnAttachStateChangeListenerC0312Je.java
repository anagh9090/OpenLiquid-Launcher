package com.google.android.gms.internal.ads;

import android.view.View;

/* renamed from: com.google.android.gms.internal.ads.Je, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0312Je implements View.OnAttachStateChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0376Uc f8905k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0390We f8906l;

    public ViewOnAttachStateChangeListenerC0312Je(C0390We c0390We, InterfaceC0376Uc interfaceC0376Uc) {
        this.f8905k = interfaceC0376Uc;
        this.f8906l = c0390We;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f8906l.K(view, this.f8905k, 10);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
