package r0;

import O.C0083p;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: r0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2048C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f23585a;

    public /* synthetic */ C2048C(RecyclerView recyclerView) {
        this.f23585a = recyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(e0 e0Var, C0083p c0083p, C0083p c0083p2) {
        boolean z5;
        RecyclerView recyclerView = this.f23585a;
        recyclerView.getClass();
        e0Var.C(false);
        C2073h c2073h = (C2073h) recyclerView.f6433W;
        if (c0083p != null) {
            c2073h.getClass();
            int i6 = c0083p.f2280a;
            int i7 = c0083p2.f2280a;
            if (i6 != i7 || c0083p.f2281b != c0083p2.f2281b) {
                z5 = c2073h.g(e0Var, i6, c0083p.f2281b, i7, c0083p2.f2281b);
                if (!z5) {
                    recyclerView.e0();
                    return;
                }
                return;
            }
        }
        c2073h.l(e0Var);
        e0Var.f23681k.setAlpha(0.0f);
        c2073h.f23712i.add(e0Var);
        z5 = true;
        if (!z5) {
        }
    }

    public void b(e0 e0Var, C0083p c0083p, C0083p c0083p2) {
        int i6;
        int i7;
        boolean z5;
        RecyclerView recyclerView = this.f23585a;
        recyclerView.f6447m.l(e0Var);
        recyclerView.k(e0Var);
        e0Var.C(false);
        C2073h c2073h = (C2073h) recyclerView.f6433W;
        c2073h.getClass();
        int i8 = c0083p.f2280a;
        int i9 = c0083p.f2281b;
        View view = e0Var.f23681k;
        if (c0083p2 == null) {
            i6 = view.getLeft();
        } else {
            i6 = c0083p2.f2280a;
        }
        int i10 = i6;
        if (c0083p2 == null) {
            i7 = view.getTop();
        } else {
            i7 = c0083p2.f2281b;
        }
        int i11 = i7;
        if (!e0Var.w() && (i8 != i10 || i9 != i11)) {
            view.layout(i10, i11, view.getWidth() + i10, view.getHeight() + i11);
            z5 = c2073h.g(e0Var, i8, i9, i10, i11);
        } else {
            c2073h.l(e0Var);
            c2073h.f23711h.add(e0Var);
            z5 = true;
        }
        if (z5) {
            recyclerView.e0();
        }
    }
}
