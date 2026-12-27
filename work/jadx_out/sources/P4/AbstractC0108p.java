package P4;

import y4.AbstractC2255a;
import y4.C2258d;
import y4.InterfaceC2259e;
import y4.InterfaceC2260f;
import y4.InterfaceC2261g;

/* renamed from: P4.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0108p extends AbstractC2255a implements InterfaceC2259e {

    /* renamed from: l, reason: collision with root package name */
    public static final C0107o f2644l = new C0107o(C2258d.f25138k, C0106n.f2641l);

    public AbstractC0108p() {
        super(C2258d.f25138k);
    }

    public abstract void c(y4.h hVar, Runnable runnable);

    /* JADX WARN: Type inference failed for: r3v3, types: [I4.e, H4.l] */
    @Override // y4.AbstractC2255a, y4.h
    public final InterfaceC2260f j(InterfaceC2261g interfaceC2261g) {
        InterfaceC2260f interfaceC2260f;
        I4.d.e(interfaceC2261g, "key");
        if (interfaceC2261g instanceof C0107o) {
            C0107o c0107o = (C0107o) interfaceC2261g;
            InterfaceC2261g interfaceC2261g2 = this.f25135k;
            if ((interfaceC2261g2 == c0107o || c0107o.f2643l == interfaceC2261g2) && (interfaceC2260f = (InterfaceC2260f) c0107o.f2642k.c(this)) != null) {
                return interfaceC2260f;
            }
            return null;
        }
        if (C2258d.f25138k == interfaceC2261g) {
            return this;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026 A[RETURN] */
    /* JADX WARN: Type inference failed for: r4v2, types: [I4.e, H4.l] */
    @Override // y4.AbstractC2255a, y4.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y4.h p(InterfaceC2261g interfaceC2261g) {
        I4.d.e(interfaceC2261g, "key");
        boolean z5 = interfaceC2261g instanceof C0107o;
        y4.i iVar = y4.i.f25139k;
        if (z5) {
            C0107o c0107o = (C0107o) interfaceC2261g;
            InterfaceC2261g interfaceC2261g2 = this.f25135k;
            if (interfaceC2261g2 != c0107o && c0107o.f2643l != interfaceC2261g2) {
                return this;
            }
            if (((InterfaceC2260f) c0107o.f2642k.c(this)) != null) {
                return iVar;
            }
            return this;
        }
        if (C2258d.f25138k == interfaceC2261g) {
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0111t.c(this);
    }

    public boolean y() {
        return !(this instanceof c0);
    }
}
