package G;

import android.content.res.Resources;
import java.util.Objects;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f1234a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources.Theme f1235b;

    public k(Resources resources, Resources.Theme theme) {
        this.f1234a = resources;
        this.f1235b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (this.f1234a.equals(kVar.f1234a) && Objects.equals(this.f1235b, kVar.f1235b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1234a, this.f1235b);
    }
}
