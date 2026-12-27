package d1;

import java.io.File;

/* renamed from: d1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1710d implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21057a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f21058b;

    public /* synthetic */ C1710d(int i6, Object obj) {
        this.f21057a = i6;
        this.f21058b = obj;
    }

    @Override // d1.s
    public final r a(Object obj, int i6, int i7, X0.i iVar) {
        switch (this.f21057a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new r(new r1.d(bArr), new C1720n(1, bArr, (C1702B) this.f21058b));
            case 1:
                return new r(new r1.d(obj), new Y0.b(1, obj.toString(), (C1702B) this.f21058b));
            default:
                File file = (File) obj;
                return new r(new r1.d(file), new Y0.b(2, file, (C1702B) this.f21058b));
        }
    }

    @Override // d1.s
    public final boolean b(Object obj) {
        switch (this.f21057a) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }
}
