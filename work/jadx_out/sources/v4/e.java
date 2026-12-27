package v4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class e implements Serializable {

    /* renamed from: k, reason: collision with root package name */
    public I4.e f24395k;

    /* renamed from: l, reason: collision with root package name */
    public volatile Object f24396l = f.f24399c;

    /* renamed from: m, reason: collision with root package name */
    public final Object f24397m = this;

    /* JADX WARN: Multi-variable type inference failed */
    public e(H4.a aVar) {
        this.f24395k = (I4.e) aVar;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [I4.e, java.lang.Object, H4.a] */
    public final Object a() {
        Object obj;
        Object obj2 = this.f24396l;
        f fVar = f.f24399c;
        if (obj2 != fVar) {
            return obj2;
        }
        synchronized (this.f24397m) {
            obj = this.f24396l;
            if (obj == fVar) {
                ?? r12 = this.f24395k;
                I4.d.b(r12);
                obj = r12.a();
                this.f24396l = obj;
                this.f24395k = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.f24396l != f.f24399c) {
            return String.valueOf(a());
        }
        return "Lazy value not initialized yet.";
    }
}
