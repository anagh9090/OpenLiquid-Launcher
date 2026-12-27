package O;

import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: O.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0077j {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f2270a;

    public C0077j(DisplayCutout displayCutout) {
        this.f2270a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0077j.class == obj.getClass()) {
            return Objects.equals(this.f2270a, ((C0077j) obj).f2270a);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        hashCode = this.f2270a.hashCode();
        return hashCode;
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f2270a + "}";
    }
}
