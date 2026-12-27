package a1;

/* renamed from: a1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0154d implements InterfaceC0158h {

    /* renamed from: a, reason: collision with root package name */
    public final C0155e f4579a;

    /* renamed from: b, reason: collision with root package name */
    public int f4580b;

    /* renamed from: c, reason: collision with root package name */
    public Class f4581c;

    public C0154d(C0155e c0155e) {
        this.f4579a = c0155e;
    }

    @Override // a1.InterfaceC0158h
    public final void a() {
        this.f4579a.c(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0154d) {
            C0154d c0154d = (C0154d) obj;
            if (this.f4580b == c0154d.f4580b && this.f4581c == c0154d.f4581c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7 = this.f4580b * 31;
        Class cls = this.f4581c;
        if (cls != null) {
            i6 = cls.hashCode();
        } else {
            i6 = 0;
        }
        return i7 + i6;
    }

    public final String toString() {
        return "Key{size=" + this.f4580b + "array=" + this.f4581c + '}';
    }
}
