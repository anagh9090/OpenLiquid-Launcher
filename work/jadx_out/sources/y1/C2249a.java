package y1;

/* renamed from: y1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2249a {

    /* renamed from: a, reason: collision with root package name */
    public final String f25115a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f25116b;

    public C2249a(String str, boolean z5) {
        this.f25115a = str;
        this.f25116b = z5;
    }

    public final String toString() {
        String str = this.f25115a;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
        sb.append("{");
        sb.append(str);
        sb.append("}");
        sb.append(this.f25116b);
        return sb.toString();
    }
}
