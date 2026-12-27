package t;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public Object f24093a;

    /* renamed from: b, reason: collision with root package name */
    public j f24094b;

    /* renamed from: c, reason: collision with root package name */
    public k f24095c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f24096d;

    public final void finalize() {
        k kVar;
        j jVar = this.f24094b;
        if (jVar != null) {
            i iVar = jVar.f24099l;
            if (!iVar.isDone()) {
                iVar.i(new S0.b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f24093a, 3));
            }
        }
        if (!this.f24096d && (kVar = this.f24095c) != null) {
            kVar.j(null);
        }
    }
}
