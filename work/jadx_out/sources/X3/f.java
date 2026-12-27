package X3;

import androidx.fragment.app.F;
import androidx.fragment.app.o;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f extends F {
    public ArrayList g;

    @Override // E0.a
    public final int c() {
        ArrayList arrayList = this.g;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // E0.a
    public final int d() {
        return -2;
    }

    @Override // androidx.fragment.app.F
    public final o j(int i6) {
        return (o) this.g.get(i6);
    }

    @Override // androidx.fragment.app.F
    public final long k(int i6) {
        return ((o) this.g.get(i6)).hashCode();
    }
}
