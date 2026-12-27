package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import k0.AbstractC1854a;

/* renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0186c extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f6124k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f6125l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f6126m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ M f6127n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0188e f6128o;

    public C0186c(ViewGroup viewGroup, View view, boolean z5, M m5, C0188e c0188e) {
        this.f6124k = viewGroup;
        this.f6125l = view;
        this.f6126m = z5;
        this.f6127n = m5;
        this.f6128o = c0188e;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f6124k;
        View view = this.f6125l;
        viewGroup.endViewTransition(view);
        if (this.f6126m) {
            AbstractC1854a.a(this.f6127n.f6088a, view);
        }
        this.f6128o.c();
    }
}
