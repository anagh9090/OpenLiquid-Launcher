package d1;

import java.io.File;

/* renamed from: d1.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1703C implements s {

    /* renamed from: b, reason: collision with root package name */
    public static final C1703C f21046b = new C1703C(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21047a;

    public /* synthetic */ C1703C(int i6) {
        this.f21047a = i6;
    }

    @Override // d1.s
    public final r a(Object obj, int i6, int i7, X0.i iVar) {
        switch (this.f21047a) {
            case 0:
                return new r(new r1.d(obj), new C1711e(1, obj));
            case 1:
                File file = (File) obj;
                return new r(new r1.d(file), new C1711e(0, file));
            default:
                return null;
        }
    }

    @Override // d1.s
    public final boolean b(Object obj) {
        switch (this.f21047a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }
}
