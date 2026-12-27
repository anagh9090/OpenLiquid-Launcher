package h3;

/* renamed from: h3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1786a implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21623k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1787b f21624l;

    public /* synthetic */ RunnableC1786a(C1787b c1787b, int i6) {
        this.f21623k = i6;
        this.f21624l = c1787b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21623k) {
            case 0:
                C1787b c1787b = this.f21624l;
                int i6 = c1787b.f21631i;
                int[] iArr = c1787b.f21632j;
                if (i6 < iArr.length) {
                    c1787b.f21625a.scrollBy(0, iArr[i6]);
                    c1787b.f21631i++;
                    c1787b.f21625a.postOnAnimation(c1787b.f21633k);
                    return;
                }
                return;
            default:
                C1787b c1787b2 = this.f21624l;
                c1787b2.f21628d = c1787b2.e;
                c1787b2.f21629f = true;
                c1787b2.g = true;
                c1787b2.a();
                return;
        }
    }
}
