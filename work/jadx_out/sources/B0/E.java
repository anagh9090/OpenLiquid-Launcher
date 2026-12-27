package B0;

import android.view.ViewGroup;
import android.view.WindowId;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final WindowId f211a;

    public E(ViewGroup viewGroup) {
        this.f211a = viewGroup.getWindowId();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof E) && ((E) obj).f211a.equals(this.f211a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f211a.hashCode();
    }
}
