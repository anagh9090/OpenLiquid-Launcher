package R4;

/* loaded from: classes.dex */
public final class e extends RuntimeException {

    /* renamed from: k, reason: collision with root package name */
    public final transient y4.h f2972k;

    public e(y4.h hVar) {
        this.f2972k = hVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f2972k.toString();
    }
}
