package L;

import java.util.ArrayList;
import r.C2044j;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2027a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2028b;

    public /* synthetic */ f(int i6, Object obj) {
        this.f2027a = i6;
        this.f2028b = obj;
    }

    public final void a(Object obj) {
        switch (this.f2027a) {
            case 0:
                g gVar = (g) obj;
                if (gVar == null) {
                    gVar = new g(-3);
                }
                ((g2.g) this.f2028b).P(gVar);
                return;
            default:
                g gVar2 = (g) obj;
                synchronized (h.f2033c) {
                    try {
                        C2044j c2044j = h.f2034d;
                        ArrayList arrayList = (ArrayList) c2044j.get((String) this.f2028b);
                        if (arrayList != null) {
                            c2044j.remove((String) this.f2028b);
                            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                ((f) arrayList.get(i6)).a(gVar2);
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
