package androidx.fragment.app;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class A implements z {

    /* renamed from: a, reason: collision with root package name */
    public final int f5999a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f6000b;

    public A(B b2, int i6) {
        this.f6000b = b2;
        this.f5999a = i6;
    }

    @Override // androidx.fragment.app.z
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        B b2 = this.f6000b;
        o oVar = b2.f6022q;
        int i6 = this.f5999a;
        if (oVar != null && i6 < 0 && oVar.l().G()) {
            return false;
        }
        return b2.H(arrayList, arrayList2, i6, 1);
    }
}
