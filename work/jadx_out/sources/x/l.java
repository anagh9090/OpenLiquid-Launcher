package x;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public o f24977a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f24978b;

    public static long a(C2220f c2220f, long j6) {
        o oVar = c2220f.f24967d;
        if (oVar instanceof j) {
            return j6;
        }
        ArrayList arrayList = c2220f.f24972k;
        int size = arrayList.size();
        long j7 = j6;
        for (int i6 = 0; i6 < size; i6++) {
            InterfaceC2218d interfaceC2218d = (InterfaceC2218d) arrayList.get(i6);
            if (interfaceC2218d instanceof C2220f) {
                C2220f c2220f2 = (C2220f) interfaceC2218d;
                if (c2220f2.f24967d != oVar) {
                    j7 = Math.min(j7, a(c2220f2, c2220f2.f24968f + j6));
                }
            }
        }
        if (c2220f == oVar.f24992i) {
            long j8 = oVar.j();
            long j9 = j6 - j8;
            return Math.min(Math.min(j7, a(oVar.f24991h, j9)), j9 - r9.f24968f);
        }
        return j7;
    }

    public static long b(C2220f c2220f, long j6) {
        o oVar = c2220f.f24967d;
        if (oVar instanceof j) {
            return j6;
        }
        ArrayList arrayList = c2220f.f24972k;
        int size = arrayList.size();
        long j7 = j6;
        for (int i6 = 0; i6 < size; i6++) {
            InterfaceC2218d interfaceC2218d = (InterfaceC2218d) arrayList.get(i6);
            if (interfaceC2218d instanceof C2220f) {
                C2220f c2220f2 = (C2220f) interfaceC2218d;
                if (c2220f2.f24967d != oVar) {
                    j7 = Math.max(j7, b(c2220f2, c2220f2.f24968f + j6));
                }
            }
        }
        if (c2220f == oVar.f24991h) {
            long j8 = oVar.j();
            long j9 = j6 + j8;
            return Math.max(Math.max(j7, b(oVar.f24992i, j9)), j9 - r9.f24968f);
        }
        return j7;
    }
}
