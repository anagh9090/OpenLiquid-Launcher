package com.bumptech.glide.manager;

import android.content.Context;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: k, reason: collision with root package name */
    public final Context f6849k;

    /* renamed from: l, reason: collision with root package name */
    public final com.bumptech.glide.n f6850l;

    public c(Context context, com.bumptech.glide.n nVar) {
        this.f6849k = context.getApplicationContext();
        this.f6850l = nVar;
    }

    @Override // com.bumptech.glide.manager.k
    public final void a() {
        w b2 = w.b(this.f6849k);
        com.bumptech.glide.n nVar = this.f6850l;
        synchronized (b2) {
            ((HashSet) b2.f6886l).remove(nVar);
            if (b2.f6887m && ((HashSet) b2.f6886l).isEmpty()) {
                ((t) b2.f6888n).a();
                b2.f6887m = false;
            }
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void b() {
        w b2 = w.b(this.f6849k);
        com.bumptech.glide.n nVar = this.f6850l;
        synchronized (b2) {
            ((HashSet) b2.f6886l).add(nVar);
            if (!b2.f6887m && !((HashSet) b2.f6886l).isEmpty()) {
                b2.f6887m = ((t) b2.f6888n).b();
            }
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
    }
}
