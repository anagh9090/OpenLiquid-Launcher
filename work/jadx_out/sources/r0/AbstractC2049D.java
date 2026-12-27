package r0;

import android.database.Observable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* renamed from: r0.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2049D {

    /* renamed from: k, reason: collision with root package name */
    public final C2050E f23586k = new Observable();

    /* renamed from: l, reason: collision with root package name */
    public boolean f23587l = false;

    /* renamed from: m, reason: collision with root package name */
    public final int f23588m = 1;

    public abstract int c();

    public long d(int i6) {
        return -1L;
    }

    public int e(int i6) {
        return 0;
    }

    public final void f() {
        this.f23586k.b();
    }

    public final void g(int i6) {
        this.f23586k.d(i6, 1, null);
    }

    public final void h(int i6) {
        this.f23586k.f(i6);
    }

    public abstract void j(e0 e0Var, int i6);

    public void k(e0 e0Var, int i6, List list) {
        j(e0Var, i6);
    }

    public abstract e0 l(ViewGroup viewGroup, int i6);

    public boolean n(e0 e0Var) {
        return this instanceof B3.x;
    }

    public final void r() {
        if (!this.f23586k.a()) {
            this.f23587l = true;
            return;
        }
        throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
    }

    public void m() {
    }

    public void i(RecyclerView recyclerView) {
    }

    public void o(e0 e0Var) {
    }

    public void p(e0 e0Var) {
    }

    public void q(e0 e0Var) {
    }
}
