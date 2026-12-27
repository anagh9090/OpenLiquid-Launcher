package u0;

/* loaded from: classes.dex */
public final class c implements Comparable {

    /* renamed from: k, reason: collision with root package name */
    public final int f24248k;

    /* renamed from: l, reason: collision with root package name */
    public final int f24249l;

    /* renamed from: m, reason: collision with root package name */
    public final String f24250m;

    /* renamed from: n, reason: collision with root package name */
    public final String f24251n;

    public c(int i6, int i7, String str, String str2) {
        this.f24248k = i6;
        this.f24249l = i7;
        this.f24250m = str;
        this.f24251n = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c cVar = (c) obj;
        I4.d.e(cVar, "other");
        int i6 = this.f24248k - cVar.f24248k;
        if (i6 == 0) {
            return this.f24249l - cVar.f24249l;
        }
        return i6;
    }
}
