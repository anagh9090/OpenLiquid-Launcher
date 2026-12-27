package U1;

/* loaded from: classes.dex */
public final class k extends UnsupportedOperationException {

    /* renamed from: k, reason: collision with root package name */
    public final T1.d f3546k;

    public k(T1.d dVar) {
        this.f3546k = dVar;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f3546k));
    }
}
