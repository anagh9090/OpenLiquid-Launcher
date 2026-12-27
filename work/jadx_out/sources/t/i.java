package t;

/* loaded from: classes.dex */
public final class i extends g {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ j f24097r;

    public i(j jVar) {
        this.f24097r = jVar;
    }

    @Override // t.g
    public final String g() {
        h hVar = (h) this.f24097r.f24098k.get();
        if (hVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + hVar.f24093a + "]";
    }
}
