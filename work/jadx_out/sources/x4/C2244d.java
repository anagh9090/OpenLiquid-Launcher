package x4;

import O.F;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: x4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2244d extends F implements Iterator {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f25054o;

    public C2244d(f fVar, int i6) {
        this.f25054o = i6;
        I4.d.e(fVar, "map");
        this.f2205n = fVar;
        this.f2203l = -1;
        this.f2204m = fVar.f25066r;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f25054o) {
            case 0:
                b();
                int i6 = this.f2202k;
                f fVar = (f) this.f2205n;
                if (i6 < fVar.f25064p) {
                    this.f2202k = i6 + 1;
                    this.f2203l = i6;
                    C2245e c2245e = new C2245e(fVar, i6);
                    e();
                    return c2245e;
                }
                throw new NoSuchElementException();
            case 1:
                b();
                int i7 = this.f2202k;
                f fVar2 = (f) this.f2205n;
                if (i7 < fVar2.f25064p) {
                    this.f2202k = i7 + 1;
                    this.f2203l = i7;
                    Object obj = fVar2.f25059k[i7];
                    e();
                    return obj;
                }
                throw new NoSuchElementException();
            default:
                b();
                int i8 = this.f2202k;
                f fVar3 = (f) this.f2205n;
                if (i8 < fVar3.f25064p) {
                    this.f2202k = i8 + 1;
                    this.f2203l = i8;
                    Object[] objArr = fVar3.f25060l;
                    I4.d.b(objArr);
                    Object obj2 = objArr[this.f2203l];
                    e();
                    return obj2;
                }
                throw new NoSuchElementException();
        }
    }
}
