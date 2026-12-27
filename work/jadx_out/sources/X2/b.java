package X2;

import e3.C1732a;
import e3.C1733b;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes.dex */
public final class b extends j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4047a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f4048b;

    public /* synthetic */ b(j jVar, int i6) {
        this.f4047a = i6;
        this.f4048b = jVar;
    }

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        switch (this.f4047a) {
            case 0:
                return new AtomicLong(((Number) this.f4048b.a(c1732a)).longValue());
            case 1:
                ArrayList arrayList = new ArrayList();
                c1732a.a();
                while (c1732a.A()) {
                    arrayList.add(Long.valueOf(((Number) this.f4048b.a(c1732a)).longValue()));
                }
                c1732a.l();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i6 = 0; i6 < size; i6++) {
                    atomicLongArray.set(i6, ((Long) arrayList.get(i6)).longValue());
                }
                return atomicLongArray;
            default:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                return this.f4048b.a(c1732a);
        }
    }

    @Override // X2.j
    public final void b(C1733b c1733b, Object obj) {
        switch (this.f4047a) {
            case 0:
                this.f4048b.b(c1733b, Long.valueOf(((AtomicLong) obj).get()));
                return;
            case 1:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                c1733b.c();
                int length = atomicLongArray.length();
                for (int i6 = 0; i6 < length; i6++) {
                    this.f4048b.b(c1733b, Long.valueOf(atomicLongArray.get(i6)));
                }
                c1733b.l();
                return;
            default:
                if (obj == null) {
                    c1733b.A();
                    return;
                } else {
                    this.f4048b.b(c1733b, obj);
                    return;
                }
        }
    }
}
