package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* renamed from: com.google.android.gms.internal.ads.cu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0535cu {

    /* renamed from: k, reason: collision with root package name */
    public transient St f11669k;

    /* renamed from: l, reason: collision with root package name */
    public transient C0492bu f11670l;

    /* renamed from: m, reason: collision with root package name */
    public transient Rt f11671m;

    public final Map a() {
        Rt rt;
        Rt rt2 = this.f11671m;
        if (rt2 == null) {
            Eu eu = (Eu) this;
            Map map = eu.f7934n;
            if (map instanceof NavigableMap) {
                rt = new Tt(eu, (NavigableMap) map);
            } else if (map instanceof SortedMap) {
                rt = new Wt(eu, (SortedMap) map);
            } else {
                rt = new Rt(eu, map);
            }
            this.f11671m = rt;
            return rt;
        }
        return rt2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0535cu)) {
            return false;
        }
        return a().equals(((AbstractC0535cu) obj).a());
    }

    public final int hashCode() {
        return ((Rt) a()).f10028m.hashCode();
    }

    public final String toString() {
        return ((Rt) a()).f10028m.toString();
    }
}
