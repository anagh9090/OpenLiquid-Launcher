package D3;

import java.util.Comparator;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f910k;

    public /* synthetic */ f(int i6) {
        this.f910k = i6;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z5;
        switch (this.f910k) {
            case 0:
                q qVar = (q) obj;
                q qVar2 = (q) obj2;
                int i6 = qVar.f948d;
                int i7 = qVar2.f948d;
                if (i6 != i7) {
                    return Integer.compare(i6, i7);
                }
                return qVar.f946b.compareToIgnoreCase(qVar2.f946b);
            case 1:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i8 = 0; i8 < bArr.length; i8++) {
                    byte b2 = bArr[i8];
                    byte b6 = bArr2[i8];
                    if (b2 != b6) {
                        return b2 - b6;
                    }
                }
                return 0;
            case 2:
                P3.a aVar = (P3.a) obj;
                P3.a aVar2 = (P3.a) obj2;
                int compare = Integer.compare(aVar.f2497c, aVar2.f2497c);
                if (compare == 0) {
                    int compare2 = Integer.compare(aVar.e, aVar2.e);
                    if (compare2 == 0) {
                        return Integer.compare(aVar.f2498d, aVar2.f2498d);
                    }
                    return compare2;
                }
                return compare;
            case 3:
                P3.a aVar3 = (P3.a) obj;
                P3.a aVar4 = (P3.a) obj2;
                int i9 = aVar3.f2499f;
                if (i9 < 0) {
                    i9 = aVar3.f2498d;
                }
                int i10 = aVar4.f2499f;
                if (i10 < 0) {
                    i10 = aVar4.f2498d;
                }
                return Integer.compare(i9, i10);
            case 4:
                P3.a aVar5 = (P3.a) obj;
                P3.a aVar6 = (P3.a) obj2;
                int i11 = aVar5.f2499f;
                if (i11 < 0) {
                    i11 = aVar5.f2498d;
                }
                int i12 = aVar6.f2499f;
                if (i12 < 0) {
                    i12 = aVar6.f2498d;
                }
                return Integer.compare(i11, i12);
            case 5:
                P3.l lVar = (P3.l) obj;
                P3.l lVar2 = (P3.l) obj2;
                long j6 = lVar.f2559z;
                long j7 = lVar2.f2559z;
                if (j6 != j7) {
                    return Long.compare(j7, j6);
                }
                return lVar2.a().compareToIgnoreCase(lVar.a());
            case 6:
                return ((String) obj).compareTo((String) obj2);
            case 7:
                J3.a aVar7 = (J3.a) obj;
                J3.a aVar8 = (J3.a) obj2;
                String str = aVar7.f1795c;
                String str2 = aVar8.f1795c;
                Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                int compare3 = comparator.compare(str, str2);
                if (compare3 == 0) {
                    return comparator.compare(aVar7.f1796d, aVar8.f1796d);
                }
                return compare3;
            default:
                com.luutinhit.launcherios.utils.a aVar9 = (com.luutinhit.launcherios.utils.a) obj;
                com.luutinhit.launcherios.utils.a aVar10 = (com.luutinhit.launcherios.utils.a) obj2;
                double d6 = aVar9.f20671d;
                boolean z6 = false;
                if (d6 >= 0.0d) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                double d7 = aVar10.f20671d;
                if (d7 >= 0.0d) {
                    z6 = true;
                }
                if (z5 != z6) {
                    if (!z5) {
                        return 1;
                    }
                    return -1;
                }
                if (z5) {
                    int compare4 = Double.compare(d7, d6);
                    if (compare4 == 0) {
                        int compare5 = Long.compare(aVar10.e, aVar9.e);
                        if (compare5 != 0) {
                            return compare5;
                        }
                    } else {
                        return compare4;
                    }
                } else {
                    int compare6 = Long.compare(aVar10.f20672f, aVar9.f20672f);
                    if (compare6 == 0) {
                        int compare7 = Integer.compare(aVar10.g, aVar9.g);
                        if (compare7 != 0) {
                            return compare7;
                        }
                    } else {
                        return compare6;
                    }
                }
                int compare8 = String.CASE_INSENSITIVE_ORDER.compare(aVar9.f20670c, aVar10.f20670c);
                if (compare8 == 0) {
                    return aVar9.f20669b.compareTo(aVar10.f20669b);
                }
                return compare8;
        }
    }
}
