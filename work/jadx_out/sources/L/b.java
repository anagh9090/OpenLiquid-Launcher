package L;

import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f2013a;

    /* renamed from: b, reason: collision with root package name */
    public String f2014b;

    /* renamed from: c, reason: collision with root package name */
    public List f2015c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Objects.equals(this.f2013a, bVar.f2013a) && Objects.equals(this.f2014b, bVar.f2014b) && Objects.equals(this.f2015c, bVar.f2015c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2013a, this.f2014b, this.f2015c);
    }
}
