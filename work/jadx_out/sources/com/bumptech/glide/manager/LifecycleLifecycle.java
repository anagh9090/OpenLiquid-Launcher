package com.bumptech.glide.manager;

import androidx.lifecycle.EnumC0209l;
import androidx.lifecycle.EnumC0210m;
import androidx.lifecycle.y;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class LifecycleLifecycle implements j, androidx.lifecycle.q {

    /* renamed from: k, reason: collision with root package name */
    public final HashSet f6846k = new HashSet();

    /* renamed from: l, reason: collision with root package name */
    public final androidx.lifecycle.t f6847l;

    public LifecycleLifecycle(androidx.lifecycle.t tVar) {
        this.f6847l = tVar;
        tVar.a(this);
    }

    @Override // com.bumptech.glide.manager.j
    public final void f(k kVar) {
        this.f6846k.add(kVar);
        EnumC0210m enumC0210m = this.f6847l.f6293c;
        if (enumC0210m == EnumC0210m.f6282k) {
            kVar.onDestroy();
        } else if (enumC0210m.compareTo(EnumC0210m.f6285n) >= 0) {
            kVar.b();
        } else {
            kVar.a();
        }
    }

    @Override // com.bumptech.glide.manager.j
    public final void g(k kVar) {
        this.f6846k.remove(kVar);
    }

    @y(EnumC0209l.ON_DESTROY)
    public void onDestroy(androidx.lifecycle.r rVar) {
        ArrayList e = s1.m.e(this.f6846k);
        int size = e.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = e.get(i6);
            i6++;
            ((k) obj).onDestroy();
        }
        rVar.u().f(this);
    }

    @y(EnumC0209l.ON_START)
    public void onStart(androidx.lifecycle.r rVar) {
        ArrayList e = s1.m.e(this.f6846k);
        int size = e.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = e.get(i6);
            i6++;
            ((k) obj).b();
        }
    }

    @y(EnumC0209l.ON_STOP)
    public void onStop(androidx.lifecycle.r rVar) {
        ArrayList e = s1.m.e(this.f6846k);
        int size = e.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = e.get(i6);
            i6++;
            ((k) obj).a();
        }
    }
}
