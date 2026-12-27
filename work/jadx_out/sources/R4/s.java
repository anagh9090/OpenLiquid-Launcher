package R4;

import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class s extends I4.e implements H4.p {

    /* renamed from: m, reason: collision with root package name */
    public static final s f3003m = new s(2, 0);

    /* renamed from: n, reason: collision with root package name */
    public static final s f3004n = new s(2, 1);

    /* renamed from: o, reason: collision with root package name */
    public static final s f3005o = new s(2, 2);

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f3006l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(int i6, int i7) {
        super(i6);
        this.f3006l = i7;
    }

    @Override // H4.p
    public final Object e(Object obj, Object obj2) {
        switch (this.f3006l) {
            case 0:
                return obj;
            case 1:
                AbstractC1854a.s(obj);
                return null;
            default:
                return (u) obj;
        }
    }
}
