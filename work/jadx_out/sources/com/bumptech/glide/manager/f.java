package com.bumptech.glide.manager;

import android.view.View;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f6856k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f6857l;

    public f(g gVar, g gVar2) {
        this.f6857l = gVar;
        this.f6856k = gVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g1.v a6 = g1.v.a();
        a6.getClass();
        s1.m.a();
        a6.f21481d.set(true);
        this.f6857l.f6859b.f6861l = true;
        View view = this.f6857l.f6858a;
        view.getViewTreeObserver().removeOnDrawListener(this.f6856k);
        this.f6857l.f6859b.f6860k.clear();
    }
}
