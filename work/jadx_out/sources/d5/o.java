package d5;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class o extends AbstractList implements RandomAccess {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f21237m = 0;

    /* renamed from: k, reason: collision with root package name */
    public final i[] f21238k;

    /* renamed from: l, reason: collision with root package name */
    public final int[] f21239l;

    public o(i[] iVarArr, int[] iArr) {
        this.f21238k = iVarArr;
        this.f21239l = iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [d5.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10, types: [d5.f, java.lang.Object] */
    public static void c(long j6, f fVar, int i6, ArrayList arrayList, int i7, int i8, ArrayList arrayList2) {
        int i9;
        int i10;
        int i11;
        ArrayList arrayList3;
        long j7;
        int i12;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i7 < i8) {
            for (int i13 = i7; i13 < i8; i13++) {
                if (((i) arrayList4.get(i13)).i() < i6) {
                    throw new AssertionError();
                }
            }
            i iVar = (i) arrayList.get(i7);
            i iVar2 = (i) arrayList4.get(i8 - 1);
            if (i6 == iVar.i()) {
                int intValue = ((Integer) arrayList5.get(i7)).intValue();
                int i14 = i7 + 1;
                i iVar3 = (i) arrayList4.get(i14);
                i9 = i14;
                i10 = intValue;
                iVar = iVar3;
            } else {
                i9 = i7;
                i10 = -1;
            }
            if (iVar.d(i6) != iVar2.d(i6)) {
                int i15 = 1;
                for (int i16 = i9 + 1; i16 < i8; i16++) {
                    if (((i) arrayList4.get(i16 - 1)).d(i6) != ((i) arrayList4.get(i16)).d(i6)) {
                        i15++;
                    }
                }
                long j8 = j6 + ((int) (fVar.f21220l / 4)) + 2 + (i15 * 2);
                fVar.R(i15);
                fVar.R(i10);
                for (int i17 = i9; i17 < i8; i17++) {
                    byte d6 = ((i) arrayList4.get(i17)).d(i6);
                    if (i17 == i9 || d6 != ((i) arrayList4.get(i17 - 1)).d(i6)) {
                        fVar.R(d6 & 255);
                    }
                }
                ?? obj = new Object();
                int i18 = i9;
                while (i18 < i8) {
                    byte d7 = ((i) arrayList4.get(i18)).d(i6);
                    int i19 = i18 + 1;
                    int i20 = i19;
                    while (true) {
                        if (i20 < i8) {
                            if (d7 != ((i) arrayList4.get(i20)).d(i6)) {
                                break;
                            } else {
                                i20++;
                            }
                        } else {
                            i20 = i8;
                            break;
                        }
                    }
                    if (i19 == i20 && i6 + 1 == ((i) arrayList4.get(i18)).i()) {
                        fVar.R(((Integer) arrayList5.get(i18)).intValue());
                        arrayList3 = arrayList5;
                        j7 = j8;
                        i12 = i20;
                    } else {
                        fVar.R((int) ((((int) (obj.f21220l / 4)) + j8) * (-1)));
                        arrayList3 = arrayList5;
                        j7 = j8;
                        i12 = i20;
                        c(j7, obj, i6 + 1, arrayList, i18, i12, arrayList3);
                        arrayList4 = arrayList;
                    }
                    j8 = j7;
                    i18 = i12;
                    arrayList5 = arrayList3;
                }
                fVar.t(obj, obj.f21220l);
                return;
            }
            int min = Math.min(iVar.i(), iVar2.i());
            int i21 = 0;
            for (int i22 = i6; i22 < min && iVar.d(i22) == iVar2.d(i22); i22++) {
                i21++;
            }
            long j9 = j6 + ((int) (fVar.f21220l / 4)) + 2 + i21 + 1;
            fVar.R(-i21);
            fVar.R(i10);
            int i23 = i6;
            while (true) {
                i11 = i6 + i21;
                if (i23 >= i11) {
                    break;
                }
                fVar.R(iVar.d(i23) & 255);
                i23++;
            }
            if (i9 + 1 == i8) {
                if (i11 == ((i) arrayList4.get(i9)).i()) {
                    fVar.R(((Integer) arrayList5.get(i9)).intValue());
                    return;
                }
                throw new AssertionError();
            }
            ?? obj2 = new Object();
            fVar.R((int) ((((int) (obj2.f21220l / 4)) + j9) * (-1)));
            c(j9, obj2, i11, arrayList4, i9, i8, arrayList5);
            fVar.t(obj2, obj2.f21220l);
            return;
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        return this.f21238k[i6];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21238k.length;
    }
}
