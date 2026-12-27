package h5;

import java.util.Objects;

/* loaded from: classes.dex */
public final class y extends U {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21816b;

    /* renamed from: c, reason: collision with root package name */
    public final String f21817c;

    /* renamed from: d, reason: collision with root package name */
    public final C1797a f21818d;
    public final boolean e;

    public y(int i6, String str, boolean z5) {
        this.f21816b = i6;
        switch (i6) {
            case 1:
                C1797a c1797a = C1797a.f21770l;
                Objects.requireNonNull(str, "name == null");
                this.f21817c = str;
                this.f21818d = c1797a;
                this.e = z5;
                return;
            default:
                C1797a c1797a2 = C1797a.f21770l;
                Objects.requireNonNull(str, "name == null");
                this.f21817c = str;
                this.f21818d = c1797a2;
                this.e = z5;
                return;
        }
    }

    @Override // h5.U
    public final void a(J j6, Object obj) {
        switch (this.f21816b) {
            case 0:
                if (obj != null) {
                    this.f21818d.getClass();
                    String obj2 = obj.toString();
                    if (obj2 != null) {
                        j6.a(this.f21817c, obj2, this.e);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (obj != null) {
                    this.f21818d.getClass();
                    String obj3 = obj.toString();
                    if (obj3 != null) {
                        j6.d(this.f21817c, obj3, this.e);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
