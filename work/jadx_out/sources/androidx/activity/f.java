package androidx.activity;

import androidx.fragment.app.u;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class f implements a {

    /* renamed from: k, reason: collision with root package name */
    public final u f4807k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f4808l;

    public f(g gVar, u uVar) {
        this.f4808l = gVar;
        this.f4807k = uVar;
    }

    @Override // androidx.activity.a
    public final void cancel() {
        ArrayDeque arrayDeque = this.f4808l.f4810b;
        u uVar = this.f4807k;
        arrayDeque.remove(uVar);
        uVar.f6227b.remove(this);
    }
}
