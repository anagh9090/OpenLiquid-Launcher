package o;

import java.util.HashMap;

/* renamed from: o.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1974a extends C1979f {

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f23232o = new HashMap();

    @Override // o.C1979f
    public final C1976c c(Object obj) {
        return (C1976c) this.f23232o.get(obj);
    }

    @Override // o.C1979f
    public final Object d(Object obj) {
        Object d6 = super.d(obj);
        this.f23232o.remove(obj);
        return d6;
    }
}
