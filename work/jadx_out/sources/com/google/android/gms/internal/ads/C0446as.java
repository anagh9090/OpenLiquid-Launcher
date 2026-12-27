package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.as, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0446as {

    /* renamed from: a, reason: collision with root package name */
    public final C1146qs f11366a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11367b;

    /* renamed from: c, reason: collision with root package name */
    public final Rr f11368c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11369d = "Ad overlay";

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.qs, java.lang.ref.WeakReference] */
    public C0446as(View view, Rr rr) {
        this.f11366a = new WeakReference(view);
        this.f11367b = view.getClass().getCanonicalName();
        this.f11368c = rr;
    }
}
