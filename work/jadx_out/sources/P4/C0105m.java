package P4;

import y4.InterfaceC2260f;

/* renamed from: P4.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0105m extends I4.e implements H4.p {

    /* renamed from: m, reason: collision with root package name */
    public static final C0105m f2639m = new C0105m(2, 0);

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f2640l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0105m(int i6, int i7) {
        super(i6);
        this.f2640l = i7;
    }

    @Override // H4.p
    public final Object e(Object obj, Object obj2) {
        switch (this.f2640l) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                return bool;
            default:
                return ((y4.h) obj).g((InterfaceC2260f) obj2);
        }
    }
}
