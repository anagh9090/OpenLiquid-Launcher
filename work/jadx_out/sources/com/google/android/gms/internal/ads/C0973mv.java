package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.mv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0973mv {

    /* renamed from: d, reason: collision with root package name */
    public static final C0973mv f13176d = new C0973mv();

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f13177a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f13178b;

    /* renamed from: c, reason: collision with root package name */
    public C0973mv f13179c;

    public C0973mv() {
        this.f13177a = null;
        this.f13178b = null;
    }

    public C0973mv(Runnable runnable, Executor executor) {
        this.f13177a = runnable;
        this.f13178b = executor;
    }
}
