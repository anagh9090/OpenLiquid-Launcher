package O;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: classes.dex */
public class h0 extends g0 {
    public h0(p0 p0Var, WindowInsets windowInsets) {
        super(p0Var, windowInsets);
    }

    @Override // O.l0
    public p0 a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.f2254c.consumeDisplayCutout();
        return p0.h(consumeDisplayCutout, null);
    }

    @Override // O.l0
    public C0077j e() {
        DisplayCutout displayCutout;
        displayCutout = this.f2254c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0077j(displayCutout);
    }

    @Override // O.f0, O.l0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (Objects.equals(this.f2254c, h0Var.f2254c) && Objects.equals(this.g, h0Var.g) && f0.y(this.f2257h, h0Var.f2257h)) {
            return true;
        }
        return false;
    }

    @Override // O.l0
    public int hashCode() {
        return this.f2254c.hashCode();
    }
}
