package S3;

import java.util.Comparator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class d implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f3094k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f3095l;

    public d(String str, String str2) {
        this.f3094k = str;
        this.f3095l = str2;
    }

    public final int a(f fVar) {
        int i6;
        if (fVar.f3101c > 0) {
            i6 = 20;
        } else {
            i6 = 0;
        }
        String str = this.f3094k;
        LinkedHashSet linkedHashSet = fVar.f3102d;
        if (linkedHashSet.contains(str)) {
            i6 += 10;
        }
        if (linkedHashSet.contains(this.f3095l)) {
            return i6 + 5;
        }
        return i6;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        f fVar = (f) obj;
        f fVar2 = (f) obj2;
        int a6 = a(fVar);
        int a7 = a(fVar2);
        if (a6 != a7) {
            return Integer.compare(a7, a6);
        }
        long j6 = fVar.f3101c;
        long j7 = fVar2.f3101c;
        if (j6 != j7) {
            return Long.compare(j7, j6);
        }
        return fVar.f3100b.compareToIgnoreCase(fVar2.f3100b);
    }
}
