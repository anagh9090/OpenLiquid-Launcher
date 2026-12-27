package V1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final C0133b f3733a;

    /* renamed from: b, reason: collision with root package name */
    public final T1.d f3734b;

    public /* synthetic */ p(C0133b c0133b, T1.d dVar) {
        this.f3733a = c0133b;
        this.f3734b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof p)) {
            p pVar = (p) obj;
            if (W1.w.g(this.f3733a, pVar.f3733a) && W1.w.g(this.f3734b, pVar.f3734b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3733a, this.f3734b});
    }

    public final String toString() {
        m2.h hVar = new m2.h(this);
        hVar.b(this.f3733a, "key");
        hVar.b(this.f3734b, "feature");
        return hVar.toString();
    }
}
