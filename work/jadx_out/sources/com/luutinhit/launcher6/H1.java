package com.luutinhit.launcher6;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class H1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17027k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ArrayList f17028l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Launcher f17029m;

    public /* synthetic */ H1(Launcher launcher, ArrayList arrayList, int i6) {
        this.f17027k = i6;
        this.f17029m = launcher;
        this.f17028l = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17027k) {
            case 0:
                this.f17029m.bindAppsUpdated(this.f17028l);
                return;
            case 1:
                this.f17029m.bindWidgetsRestored(this.f17028l);
                return;
            default:
                this.f17029m.bindAppInfosRemoved(this.f17028l);
                return;
        }
    }
}
