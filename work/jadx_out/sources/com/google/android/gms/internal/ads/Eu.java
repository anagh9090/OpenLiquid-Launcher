package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class Eu extends AbstractC0535cu implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final transient Map f7934n;

    /* renamed from: o, reason: collision with root package name */
    public transient int f7935o;

    /* renamed from: p, reason: collision with root package name */
    public final transient Du f7936p;

    public Eu(Map map, Du du) {
        if (map.isEmpty()) {
            this.f7934n = map;
            this.f7936p = du;
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Collection, java.lang.Object] */
    public final /* bridge */ Collection b() {
        return this.f7936p.mo5b();
    }

    public final void c() {
        Map map = this.f7934n;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f7935o = 0;
    }
}
