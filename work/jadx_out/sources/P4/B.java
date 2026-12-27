package P4;

/* loaded from: classes.dex */
public final class B implements H {

    /* renamed from: k, reason: collision with root package name */
    public final boolean f2588k;

    public B(boolean z5) {
        this.f2588k = z5;
    }

    @Override // P4.H
    public final boolean a() {
        return this.f2588k;
    }

    @Override // P4.H
    public final W e() {
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Empty{");
        if (this.f2588k) {
            str = "Active";
        } else {
            str = "New";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
