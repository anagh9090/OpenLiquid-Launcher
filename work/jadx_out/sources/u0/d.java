package u0;

import O4.g;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f24252a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f24253b;

    /* renamed from: c, reason: collision with root package name */
    public final List f24254c;

    /* renamed from: d, reason: collision with root package name */
    public final List f24255d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    public d(String str, boolean z5, List list, List list2) {
        I4.d.e(list, "columns");
        this.f24252a = str;
        this.f24253b = z5;
        this.f24254c = list;
        this.f24255d = list2;
        List list3 = list2;
        if (list3.isEmpty()) {
            int size = list.size();
            list3 = new ArrayList(size);
            for (int i6 = 0; i6 < size; i6++) {
                list3.add("ASC");
            }
        }
        this.f24255d = (List) list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f24253b != dVar.f24253b || !I4.d.a(this.f24254c, dVar.f24254c) || !I4.d.a(this.f24255d, dVar.f24255d)) {
                return false;
            }
            String str = this.f24252a;
            boolean s02 = g.s0(str, "index_");
            String str2 = dVar.f24252a;
            if (s02) {
                return g.s0(str2, "index_");
            }
            return str.equals(str2);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f24252a;
        if (g.s0(str, "index_")) {
            hashCode = -1184239155;
        } else {
            hashCode = str.hashCode();
        }
        return this.f24255d.hashCode() + ((this.f24254c.hashCode() + (((hashCode * 31) + (this.f24253b ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "Index{name='" + this.f24252a + "', unique=" + this.f24253b + ", columns=" + this.f24254c + ", orders=" + this.f24255d + "'}";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d(String str, List list) {
        this(str, false, list, r1);
        I4.d.e(list, "columns");
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add("ASC");
        }
    }
}
