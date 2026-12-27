package com.luutinhit.launcher6;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class I1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17056k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ArrayList f17057l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f17058m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.luutinhit.launcher6.compat.q f17059n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Launcher f17060o;

    public /* synthetic */ I1(Launcher launcher, ArrayList arrayList, ArrayList arrayList2, com.luutinhit.launcher6.compat.q qVar, int i6) {
        this.f17056k = i6;
        this.f17060o = launcher;
        this.f17057l = arrayList;
        this.f17058m = arrayList2;
        this.f17059n = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17056k) {
            case 0:
                this.f17060o.bindShortcutsChanged(this.f17057l, this.f17058m, this.f17059n);
                return;
            default:
                this.f17060o.bindShortcutsHidden(this.f17057l, this.f17058m, this.f17059n);
                return;
        }
    }
}
