package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.ads.jl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0831jl implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12702k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1049oj f12703l;

    public /* synthetic */ RunnableC0831jl(C1049oj c1049oj, int i6) {
        this.f12702k = i6;
        this.f12703l = c1049oj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12702k) {
            case 0:
                C1049oj c1049oj = this.f12703l;
                ((C0875kl) c1049oj.f13420m).f12833a.a((ConcurrentHashMap) c1049oj.f13419l, false);
                return;
            default:
                C1049oj c1049oj2 = this.f12703l;
                ((C0875kl) c1049oj2.f13420m).f12833a.a((ConcurrentHashMap) c1049oj2.f13419l, true);
                return;
        }
    }
}
