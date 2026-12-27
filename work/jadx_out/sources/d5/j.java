package d5;

/* loaded from: classes.dex */
public abstract class j implements v, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final v f21226k;

    public j(v vVar) {
        if (vVar != null) {
            this.f21226k = vVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // d5.v
    public final x b() {
        return this.f21226k.b();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f21226k.close();
    }

    public final String toString() {
        return getClass().getSimpleName() + "(" + this.f21226k.toString() + ")";
    }
}
