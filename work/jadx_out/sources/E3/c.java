package E3;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import r0.AbstractC2049D;
import r0.AbstractC2055J;

/* loaded from: classes.dex */
public final class c extends AbstractC2055J {

    /* renamed from: l, reason: collision with root package name */
    public final int f1102l;

    /* renamed from: k, reason: collision with root package name */
    public final int f1101k = Math.max(1, 3);

    /* renamed from: m, reason: collision with root package name */
    public final boolean f1103m = true;

    /* renamed from: n, reason: collision with root package name */
    public final int f1104n = Math.max(0, 0);

    public c(int i6) {
        this.f1102l = Math.max(0, i6);
    }

    @Override // r0.AbstractC2055J
    public final void f(Rect rect, View view, RecyclerView recyclerView) {
        int i6;
        recyclerView.getClass();
        int Q5 = RecyclerView.Q(view);
        if (Q5 != -1 && Q5 >= (i6 = this.f1104n)) {
            AbstractC2049D adapter = recyclerView.getAdapter();
            if (adapter != null && adapter.e(Q5) == 2) {
                rect.setEmpty();
                return;
            }
            int i7 = Q5 - i6;
            int i8 = this.f1101k;
            int i9 = i7 % i8;
            boolean z5 = this.f1103m;
            int i10 = this.f1102l;
            int i11 = 0;
            if (z5) {
                rect.left = i10 - ((i9 * i10) / i8);
                rect.right = ((i9 + 1) * i10) / i8;
                if (i7 < i8) {
                    i11 = i10;
                }
                rect.top = i11;
                rect.bottom = i10;
                return;
            }
            rect.left = (i9 * i10) / i8;
            rect.right = i10 - (((i9 + 1) * i10) / i8);
            if (i7 < i8) {
                i10 = 0;
            }
            rect.top = i10;
            rect.bottom = 0;
            return;
        }
        rect.setEmpty();
    }
}
