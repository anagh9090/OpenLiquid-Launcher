package com.luutinhit.launcher6;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class E1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ArrayList f16738k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f16739l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f16740m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f16741n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Launcher f16742o;

    public E1(Launcher launcher, ArrayList arrayList, int i6, int i7, boolean z5) {
        this.f16742o = launcher;
        this.f16738k = arrayList;
        this.f16739l = i6;
        this.f16740m = i7;
        this.f16741n = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16742o.bindItems(this.f16738k, this.f16739l, this.f16740m, this.f16741n);
    }
}
