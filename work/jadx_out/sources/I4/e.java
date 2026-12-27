package I4;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class e implements c, Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final int f1739k;

    public e(int i6) {
        this.f1739k = i6;
    }

    @Override // I4.c
    public final int b() {
        return this.f1739k;
    }

    public final String toString() {
        h.f1742a.getClass();
        String a6 = i.a(this);
        d.d(a6, "renderLambdaToString(...)");
        return a6;
    }
}
