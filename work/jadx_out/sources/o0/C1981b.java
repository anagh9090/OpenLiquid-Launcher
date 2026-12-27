package o0;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* renamed from: o0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1981b {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractCollection f23248a;

    /* JADX WARN: Multi-variable type inference failed */
    public C1981b(List list) {
        I4.d.e(list, "topics");
        this.f23248a = (AbstractCollection) list;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.AbstractCollection, java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.AbstractCollection, java.util.List] */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1981b) {
            ?? r02 = this.f23248a;
            C1981b c1981b = (C1981b) obj;
            if (r02.size() != c1981b.f23248a.size()) {
                return false;
            }
            return new HashSet((Collection) r02).equals(new HashSet(c1981b.f23248a));
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f23248a);
    }

    public final String toString() {
        return "Topics=" + this.f23248a;
    }
}
