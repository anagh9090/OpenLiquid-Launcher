package androidx.lifecycle;

/* loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements p {

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC0201d f6246k;

    /* renamed from: l, reason: collision with root package name */
    public final p f6247l;

    public DefaultLifecycleObserverAdapter(InterfaceC0201d interfaceC0201d, p pVar) {
        this.f6246k = interfaceC0201d;
        this.f6247l = pVar;
    }

    @Override // androidx.lifecycle.p
    public final void a(r rVar, EnumC0209l enumC0209l) {
        int i6 = AbstractC0202e.f6280a[enumC0209l.ordinal()];
        InterfaceC0201d interfaceC0201d = this.f6246k;
        if (i6 != 3) {
            if (i6 == 7) {
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            }
        } else {
            interfaceC0201d.onResume();
        }
        p pVar = this.f6247l;
        if (pVar != null) {
            pVar.a(rVar, enumC0209l);
        }
    }
}
