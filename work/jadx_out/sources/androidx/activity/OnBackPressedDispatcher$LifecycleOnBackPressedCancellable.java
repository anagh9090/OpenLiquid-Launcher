package androidx.activity;

import androidx.fragment.app.u;
import androidx.lifecycle.EnumC0209l;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import java.util.ArrayDeque;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements p, a {

    /* renamed from: k, reason: collision with root package name */
    public final t f4799k;

    /* renamed from: l, reason: collision with root package name */
    public final u f4800l;

    /* renamed from: m, reason: collision with root package name */
    public f f4801m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ g f4802n;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(g gVar, t tVar, u uVar) {
        this.f4802n = gVar;
        this.f4799k = tVar;
        this.f4800l = uVar;
        tVar.a(this);
    }

    @Override // androidx.lifecycle.p
    public final void a(r rVar, EnumC0209l enumC0209l) {
        if (enumC0209l == EnumC0209l.ON_START) {
            g gVar = this.f4802n;
            ArrayDeque arrayDeque = gVar.f4810b;
            u uVar = this.f4800l;
            arrayDeque.add(uVar);
            f fVar = new f(gVar, uVar);
            uVar.f6227b.add(fVar);
            this.f4801m = fVar;
            return;
        }
        if (enumC0209l == EnumC0209l.ON_STOP) {
            f fVar2 = this.f4801m;
            if (fVar2 != null) {
                fVar2.cancel();
                return;
            }
            return;
        }
        if (enumC0209l == EnumC0209l.ON_DESTROY) {
            cancel();
        }
    }

    @Override // androidx.activity.a
    public final void cancel() {
        this.f4799k.f(this);
        this.f4800l.f6227b.remove(this);
        f fVar = this.f4801m;
        if (fVar != null) {
            fVar.cancel();
            this.f4801m = null;
        }
    }
}
