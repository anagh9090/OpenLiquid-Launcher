package com.bumptech.glide.manager;

import android.content.Context;
import androidx.fragment.app.B;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6864a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final o f6865b;

    public m(o oVar) {
        this.f6865b = oVar;
    }

    public final com.bumptech.glide.o a(Context context, com.bumptech.glide.c cVar, androidx.lifecycle.t tVar, B b2, boolean z5) {
        s1.m.a();
        s1.m.a();
        HashMap hashMap = this.f6864a;
        com.bumptech.glide.o oVar = (com.bumptech.glide.o) hashMap.get(tVar);
        if (oVar == null) {
            LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(tVar);
            com.bumptech.glide.o build = this.f6865b.build(cVar, lifecycleLifecycle, new e(this, b2), context);
            hashMap.put(tVar, build);
            lifecycleLifecycle.f(new l(this, tVar));
            if (z5) {
                build.b();
            }
            return build;
        }
        return oVar;
    }
}
