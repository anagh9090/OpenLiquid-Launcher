package com.bumptech.glide.manager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class x implements k {

    /* renamed from: k, reason: collision with root package name */
    public final Set f6889k = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.bumptech.glide.manager.k
    public final void a() {
        ArrayList e = s1.m.e(this.f6889k);
        int size = e.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = e.get(i6);
            i6++;
            ((p1.f) obj).a();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void b() {
        ArrayList e = s1.m.e(this.f6889k);
        int size = e.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = e.get(i6);
            i6++;
            ((p1.f) obj).b();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
        ArrayList e = s1.m.e(this.f6889k);
        int size = e.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = e.get(i6);
            i6++;
            ((p1.f) obj).onDestroy();
        }
    }
}
