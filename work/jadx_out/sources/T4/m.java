package T4;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class m extends E {

    /* renamed from: c, reason: collision with root package name */
    public static final t f3436c = t.a("application/x-www-form-urlencoded");

    /* renamed from: a, reason: collision with root package name */
    public final List f3437a;

    /* renamed from: b, reason: collision with root package name */
    public final List f3438b;

    public m(ArrayList arrayList, ArrayList arrayList2) {
        this.f3437a = U4.b.j(arrayList);
        this.f3438b = U4.b.j(arrayList2);
    }

    @Override // T4.E
    public final long a() {
        return d(null, true);
    }

    @Override // T4.E
    public final t b() {
        return f3436c;
    }

    @Override // T4.E
    public final void c(d5.g gVar) {
        d(gVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d(d5.g gVar, boolean z5) {
        d5.f fVar;
        if (z5) {
            fVar = new Object();
        } else {
            fVar = gVar.d();
        }
        List list = this.f3437a;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (i6 > 0) {
                fVar.O(38);
            }
            String str = (String) list.get(i6);
            fVar.getClass();
            fVar.S(str, 0, str.length());
            fVar.O(61);
            String str2 = (String) this.f3438b.get(i6);
            fVar.S(str2, 0, str2.length());
        }
        if (z5) {
            long j6 = fVar.f21220l;
            fVar.a();
            return j6;
        }
        return 0L;
    }
}
