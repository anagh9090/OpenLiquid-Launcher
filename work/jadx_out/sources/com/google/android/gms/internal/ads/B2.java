package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class B2 implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7287k;

    public /* synthetic */ B2(int i6) {
        this.f7287k = i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r8.f12624r != false) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        C0754hu c0754hu;
        switch (this.f7287k) {
            case 0:
                return Integer.compare(((C2) obj).f7436a.f7589b, ((C2) obj2).f7436a.f7589b);
            case 1:
                return Long.compare(((A2) obj).f7149b, ((A2) obj2).f7149b);
            case 2:
                return ((byte[]) obj).length - ((byte[]) obj2).length;
            case 3:
                R5 r5 = (R5) obj;
                R5 r52 = (R5) obj2;
                int i6 = r5.f9952c - r52.f9952c;
                if (i6 == 0) {
                    return Long.compare(r5.f9950a, r52.f9950a);
                }
                return i6;
            case 4:
                O5 o5 = (O5) obj;
                O5 o52 = (O5) obj2;
                float f6 = o5.f9561b;
                float f7 = o52.f9561b;
                if (f6 < f7) {
                    return -1;
                }
                if (f6 <= f7) {
                    float f8 = o5.f9560a;
                    float f9 = o52.f9560a;
                    if (f8 < f9) {
                        return -1;
                    }
                    if (f8 <= f9) {
                        float f10 = (o5.f9563d - f6) * (o5.f9562c - f8);
                        float f11 = (o52.f9563d - f7) * (o52.f9562c - f9);
                        if (f10 > f11) {
                            return -1;
                        }
                        if (f10 >= f11) {
                            return 0;
                        }
                    }
                }
                return 1;
            case 5:
                return ((A0) obj2).f7126i - ((A0) obj).f7126i;
            case 6:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    if (num2.intValue() != -1) {
                        return -1;
                    }
                    return 0;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 7:
                return Integer.compare(((C0471bG) ((List) obj).get(0)).f11467p, ((C0471bG) ((List) obj2).get(0)).f11467p);
            case 8:
                return ((C0427aG) Collections.max((List) obj)).compareTo((C0427aG) Collections.max((List) obj2));
            case 9:
                List list = (List) obj;
                List list2 = (List) obj2;
                return C0796iu.f(new B2(11).compare((C0819jG) Collections.max(list, new B2(11)), (C0819jG) Collections.max(list2, new B2(11)))).b(list.size(), list2.size()).c((C0819jG) Collections.max(list, new B2(12)), (C0819jG) Collections.max(list2, new B2(12)), new B2(12)).a();
            case 10:
                return ((C0689gG) ((List) obj).get(0)).compareTo((C0689gG) ((List) obj2).get(0));
            case 11:
                C0819jG c0819jG = (C0819jG) obj;
                C0819jG c0819jG2 = (C0819jG) obj2;
                AbstractC0884ku c6 = AbstractC0884ku.f12852a.d(c0819jG.f12624r, c0819jG2.f12624r).b(c0819jG.f12629w, c0819jG2.f12629w).d(c0819jG.f12630x, c0819jG2.f12630x).d(c0819jG.f12625s, c0819jG2.f12625s).d(c0819jG.f12621o, c0819jG2.f12621o).d(c0819jG.f12623q, c0819jG2.f12623q).c(Integer.valueOf(c0819jG.f12628v), Integer.valueOf(c0819jG2.f12628v), Gu.f8476m);
                boolean z5 = c0819jG2.f12632z;
                boolean z6 = c0819jG.f12632z;
                AbstractC0884ku d6 = c6.d(z6, z5);
                boolean z7 = c0819jG2.f12619A;
                boolean z8 = c0819jG.f12619A;
                AbstractC0884ku d7 = d6.d(z8, z7);
                if (z6 && z8) {
                    d7 = d7.b(c0819jG.f12620B, c0819jG2.f12620B);
                }
                return d7.a();
            case 12:
                C0819jG c0819jG3 = (C0819jG) obj;
                C0819jG c0819jG4 = (C0819jG) obj2;
                boolean z9 = c0819jG3.f12621o;
                C0754hu c0754hu2 = C0863kG.f12781j;
                if (z9) {
                    c0754hu = c0754hu2;
                    break;
                }
                c0754hu = new Object();
                c0819jG3.f12622p.getClass();
                return C0796iu.f(c0754hu.compare(Integer.valueOf(c0819jG3.f12627u), Integer.valueOf(c0819jG4.f12627u))).c(Integer.valueOf(c0819jG3.f12626t), Integer.valueOf(c0819jG4.f12626t), c0754hu).a();
            case 13:
                return ((C1390wG) obj).f15148a - ((C1390wG) obj2).f15148a;
            default:
                return Float.compare(((C1390wG) obj).f15150c, ((C1390wG) obj2).f15150c);
        }
    }
}
