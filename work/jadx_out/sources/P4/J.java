package P4;

/* loaded from: classes.dex */
public final class J implements Y, H4.l {

    /* renamed from: k, reason: collision with root package name */
    public final I4.e f2597k;

    /* JADX WARN: Multi-variable type inference failed */
    public J(H4.l lVar) {
        this.f2597k = (I4.e) lVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [I4.e, H4.l] */
    public final void a(Throwable th) {
        this.f2597k.c(th);
    }

    @Override // H4.l
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        a((Throwable) obj);
        return v4.f.f24398b;
    }

    public final String toString() {
        return "InvokeOnCancel[" + this.f2597k.getClass().getSimpleName() + '@' + AbstractC0111t.c(this) + ']';
    }
}
