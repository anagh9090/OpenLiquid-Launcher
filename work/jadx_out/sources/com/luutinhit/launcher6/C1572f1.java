package com.luutinhit.launcher6;

import java.util.Comparator;

/* renamed from: com.luutinhit.launcher6.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1572f1 implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f18245k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f18246l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1576g1 f18247m;

    public C1572f1(C1576g1 c1576g1, float f6, float f7) {
        this.f18247m = c1576g1;
        this.f18245k = f6;
        this.f18246l = f7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C1576g1 c1576g1 = (C1576g1) obj;
        C1576g1 c1576g12 = (C1576g1) obj2;
        float f6 = c1576g1.f18293s;
        float f7 = c1576g1.f18294t;
        this.f18247m.getClass();
        double d6 = f6 - this.f18245k;
        float f8 = this.f18246l;
        return Float.compare((float) Math.hypot(d6, f7 - f8), (float) Math.hypot(c1576g12.f18293s - r1, c1576g12.f18294t - f8));
    }
}
