package w3;

/* renamed from: w3.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2196s extends AbstractC2197t {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24901b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24902c;

    public /* synthetic */ C2196s(int i6, int i7) {
        this.f24901b = i7;
        this.f24902c = i6;
    }

    @Override // w3.AbstractC2197t
    public final int a(int i6) {
        switch (this.f24901b) {
            case 0:
                return i6 | this.f24902c;
            default:
                return i6 & (~this.f24902c);
        }
    }
}
