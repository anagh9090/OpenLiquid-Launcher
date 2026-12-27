package y4;

import H4.p;
import O.C0075h;
import java.io.Serializable;

/* renamed from: y4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2256b implements h, Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final h f25136k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC2260f f25137l;

    public C2256b(InterfaceC2260f interfaceC2260f, h hVar) {
        I4.d.e(hVar, "left");
        this.f25136k = hVar;
        this.f25137l = interfaceC2260f;
    }

    public final boolean equals(Object obj) {
        boolean z5;
        if (this != obj) {
            if (obj instanceof C2256b) {
                C2256b c2256b = (C2256b) obj;
                c2256b.getClass();
                int i6 = 2;
                C2256b c2256b2 = c2256b;
                int i7 = 2;
                while (true) {
                    h hVar = c2256b2.f25136k;
                    if (hVar instanceof C2256b) {
                        c2256b2 = (C2256b) hVar;
                    } else {
                        c2256b2 = null;
                    }
                    if (c2256b2 == null) {
                        break;
                    }
                    i7++;
                }
                C2256b c2256b3 = this;
                while (true) {
                    h hVar2 = c2256b3.f25136k;
                    if (hVar2 instanceof C2256b) {
                        c2256b3 = (C2256b) hVar2;
                    } else {
                        c2256b3 = null;
                    }
                    if (c2256b3 == null) {
                        break;
                    }
                    i6++;
                }
                if (i7 == i6) {
                    C2256b c2256b4 = this;
                    while (true) {
                        InterfaceC2260f interfaceC2260f = c2256b4.f25137l;
                        if (!I4.d.a(c2256b.j(interfaceC2260f.getKey()), interfaceC2260f)) {
                            z5 = false;
                            break;
                        }
                        h hVar3 = c2256b4.f25136k;
                        if (hVar3 instanceof C2256b) {
                            c2256b4 = (C2256b) hVar3;
                        } else {
                            I4.d.c(hVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                            InterfaceC2260f interfaceC2260f2 = (InterfaceC2260f) hVar3;
                            z5 = I4.d.a(c2256b.j(interfaceC2260f2.getKey()), interfaceC2260f2);
                            break;
                        }
                    }
                    if (z5) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // y4.h
    public final /* bridge */ h g(h hVar) {
        return android.support.v4.media.session.i.A(this, hVar);
    }

    public final int hashCode() {
        return this.f25137l.hashCode() + this.f25136k.hashCode();
    }

    @Override // y4.h
    public final InterfaceC2260f j(InterfaceC2261g interfaceC2261g) {
        I4.d.e(interfaceC2261g, "key");
        C2256b c2256b = this;
        while (true) {
            InterfaceC2260f j6 = c2256b.f25137l.j(interfaceC2261g);
            if (j6 != null) {
                return j6;
            }
            h hVar = c2256b.f25136k;
            if (hVar instanceof C2256b) {
                c2256b = (C2256b) hVar;
            } else {
                return hVar.j(interfaceC2261g);
            }
        }
    }

    @Override // y4.h
    public final Object l(Object obj, p pVar) {
        return pVar.e(this.f25136k.l(obj, pVar), this.f25137l);
    }

    @Override // y4.h
    public final h p(InterfaceC2261g interfaceC2261g) {
        I4.d.e(interfaceC2261g, "key");
        InterfaceC2260f interfaceC2260f = this.f25137l;
        InterfaceC2260f j6 = interfaceC2260f.j(interfaceC2261g);
        h hVar = this.f25136k;
        if (j6 != null) {
            return hVar;
        }
        h p5 = hVar.p(interfaceC2261g);
        if (p5 == hVar) {
            return this;
        }
        if (p5 == i.f25139k) {
            return interfaceC2260f;
        }
        return new C2256b(interfaceC2260f, p5);
    }

    public final String toString() {
        return "[" + ((String) l("", new C0075h(14))) + ']';
    }
}
