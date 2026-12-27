package com.bumptech.glide.manager;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class g implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f6858a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f6859b;

    public g(h hVar, View view) {
        this.f6859b = hVar;
        this.f6858a = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        s1.m.f().post(new f(this, this));
    }
}
