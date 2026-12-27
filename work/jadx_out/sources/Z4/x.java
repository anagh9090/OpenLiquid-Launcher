package Z4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final int f4509a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4510b;

    /* renamed from: c, reason: collision with root package name */
    public final Serializable f4511c;

    public /* synthetic */ x(Serializable serializable, int i6, int i7) {
        this.f4511c = serializable;
        this.f4509a = i6;
        this.f4510b = i7;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Z4.x[], java.io.Serializable] */
    public x() {
        this.f4511c = new x[256];
        this.f4509a = 0;
        this.f4510b = 0;
    }

    public x(int i6, int i7) {
        this.f4511c = null;
        this.f4509a = i6;
        int i8 = i7 & 7;
        this.f4510b = i8 == 0 ? 8 : i8;
    }
}
