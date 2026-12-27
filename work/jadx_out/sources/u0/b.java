package u0;

import java.util.List;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f24244a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24245b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24246c;

    /* renamed from: d, reason: collision with root package name */
    public final List f24247d;
    public final List e;

    public b(String str, String str2, String str3, List list, List list2) {
        I4.d.e(list, "columnNames");
        I4.d.e(list2, "referenceColumnNames");
        this.f24244a = str;
        this.f24245b = str2;
        this.f24246c = str3;
        this.f24247d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!I4.d.a(this.f24244a, bVar.f24244a) || !I4.d.a(this.f24245b, bVar.f24245b) || !I4.d.a(this.f24246c, bVar.f24246c) || !I4.d.a(this.f24247d, bVar.f24247d)) {
            return false;
        }
        return I4.d.a(this.e, bVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.f24247d.hashCode() + ((this.f24246c.hashCode() + ((this.f24245b.hashCode() + (this.f24244a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.f24244a + "', onDelete='" + this.f24245b + " +', onUpdate='" + this.f24246c + "', columnNames=" + this.f24247d + ", referenceColumnNames=" + this.e + '}';
    }
}
