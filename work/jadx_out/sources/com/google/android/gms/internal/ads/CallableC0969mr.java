package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.ads.mr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC0969mr implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13169k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f13170l;

    public /* synthetic */ CallableC0969mr(int i6, Object obj) {
        this.f13169k = i6;
        this.f13170l = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f13169k) {
            case 0:
                ((InterfaceC0881kr) this.f13170l).mo3b();
                return null;
            default:
                return new Wo(2, (ArrayList) ((No) this.f13170l).f9499c);
        }
    }
}
