package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class Lx {

    /* renamed from: b, reason: collision with root package name */
    public static final Lx f9265b = new Lx(Collections.unmodifiableMap(new HashMap()));

    /* renamed from: a, reason: collision with root package name */
    public final Map f9266a;

    public /* synthetic */ Lx(Map map) {
        this.f9266a = map;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Lx)) {
            return false;
        }
        return this.f9266a.equals(((Lx) obj).f9266a);
    }

    public final int hashCode() {
        return this.f9266a.hashCode();
    }

    public final String toString() {
        return this.f9266a.toString();
    }
}
