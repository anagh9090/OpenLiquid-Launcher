package androidx.lifecycle;

/* loaded from: classes.dex */
public final class SavedStateHandleController implements p {

    /* renamed from: k, reason: collision with root package name */
    public boolean f6272k;

    @Override // androidx.lifecycle.p
    public final void a(r rVar, EnumC0209l enumC0209l) {
        if (enumC0209l == EnumC0209l.ON_DESTROY) {
            this.f6272k = false;
            rVar.u().f(this);
        }
    }
}
