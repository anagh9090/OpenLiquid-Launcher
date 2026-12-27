package O;

import android.graphics.Insets;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class i0 extends h0 {

    /* renamed from: o, reason: collision with root package name */
    public H.b f2267o;

    /* renamed from: p, reason: collision with root package name */
    public H.b f2268p;

    /* renamed from: q, reason: collision with root package name */
    public H.b f2269q;

    public i0(p0 p0Var, WindowInsets windowInsets) {
        super(p0Var, windowInsets);
        this.f2267o = null;
        this.f2268p = null;
        this.f2269q = null;
    }

    @Override // O.l0
    public H.b g() {
        Insets mandatorySystemGestureInsets;
        if (this.f2268p == null) {
            mandatorySystemGestureInsets = this.f2254c.getMandatorySystemGestureInsets();
            this.f2268p = H.b.b(mandatorySystemGestureInsets);
        }
        return this.f2268p;
    }

    @Override // O.l0
    public H.b i() {
        Insets systemGestureInsets;
        if (this.f2267o == null) {
            systemGestureInsets = this.f2254c.getSystemGestureInsets();
            this.f2267o = H.b.b(systemGestureInsets);
        }
        return this.f2267o;
    }

    @Override // O.l0
    public H.b k() {
        Insets tappableElementInsets;
        if (this.f2269q == null) {
            tappableElementInsets = this.f2254c.getTappableElementInsets();
            this.f2269q = H.b.b(tappableElementInsets);
        }
        return this.f2269q;
    }

    @Override // O.f0, O.l0
    public p0 l(int i6, int i7, int i8, int i9) {
        WindowInsets inset;
        inset = this.f2254c.inset(i6, i7, i8, i9);
        return p0.h(inset, null);
    }

    @Override // O.g0, O.l0
    public void q(H.b bVar) {
    }
}
