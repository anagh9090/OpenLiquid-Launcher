package com.luutinhit.launcher6;

import java.util.ArrayList;

/* renamed from: com.luutinhit.launcher6.r1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1644r1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19095k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Launcher f19096l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f19097m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19098n;

    public /* synthetic */ RunnableC1644r1(Launcher launcher, int i6, ArrayList arrayList, int i7) {
        this.f19095k = i7;
        this.f19096l = launcher;
        this.f19097m = i6;
        this.f19098n = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f19098n;
        int i6 = this.f19097m;
        Launcher launcher = this.f19096l;
        switch (this.f19095k) {
            case 0:
                String str = Launcher.USER_HAS_MIGRATED;
                launcher.S(i6, arrayList);
                return;
            default:
                String str2 = Launcher.USER_HAS_MIGRATED;
                launcher.S(i6, arrayList);
                return;
        }
    }
}
