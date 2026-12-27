package r0;

import O.C0083p;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: r0.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2054I {

    /* renamed from: a, reason: collision with root package name */
    public C2048C f23589a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f23590b;

    /* renamed from: c, reason: collision with root package name */
    public long f23591c;

    /* renamed from: d, reason: collision with root package name */
    public long f23592d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public long f23593f;

    public static void b(e0 e0Var) {
        int i6 = e0Var.f23690t;
        if (!e0Var.u() && (i6 & 4) == 0) {
            e0Var.f();
        }
    }

    public abstract boolean a(e0 e0Var, e0 e0Var2, C0083p c0083p, C0083p c0083p2);

    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(e0 e0Var) {
        C2048C c2048c = this.f23589a;
        if (c2048c != null) {
            boolean z5 = true;
            e0Var.C(true);
            if (e0Var.f23688r != null && e0Var.f23689s == null) {
                e0Var.f23688r = null;
            }
            e0Var.f23689s = null;
            if ((e0Var.f23690t & 16) == 0) {
                RecyclerView recyclerView = c2048c.f23585a;
                recyclerView.t0();
                com.google.android.gms.ads.internal.util.p pVar = recyclerView.f6453p;
                A1.e eVar = (A1.e) pVar.f7058d;
                androidx.media.j jVar = (androidx.media.j) pVar.f7057c;
                int i6 = pVar.f7056b;
                View view = e0Var.f23681k;
                if (i6 == 1) {
                    if (((View) pVar.f7059f) != view) {
                        throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
                    }
                } else {
                    if (i6 != 2) {
                        try {
                            pVar.f7056b = 2;
                            int indexOfChild = ((RecyclerView) jVar.f6352l).indexOfChild(view);
                            if (indexOfChild == -1) {
                                pVar.r(view);
                            } else if (eVar.m(indexOfChild)) {
                                eVar.o(indexOfChild);
                                pVar.r(view);
                                jVar.r(indexOfChild);
                            }
                            if (z5) {
                                e0 S5 = RecyclerView.S(view);
                                C2065U c2065u = recyclerView.f6447m;
                                c2065u.l(S5);
                                c2065u.i(S5);
                                if (RecyclerView.f6392L0) {
                                    Objects.toString(view);
                                    recyclerView.toString();
                                }
                            }
                            recyclerView.u0(!z5);
                            if (z5 && e0Var.y()) {
                                recyclerView.removeDetachedView(view, false);
                                return;
                            }
                        } finally {
                            pVar.f7056b = 0;
                        }
                    }
                    throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
                }
                z5 = false;
                if (z5) {
                }
                recyclerView.u0(!z5);
                if (z5) {
                }
            }
        }
    }

    public abstract void d(e0 e0Var);

    public abstract void e();

    public abstract boolean f();
}
