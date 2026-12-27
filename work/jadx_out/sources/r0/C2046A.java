package r0;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* renamed from: r0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2046A extends AbstractC2060O {

    /* renamed from: a, reason: collision with root package name */
    public RecyclerView f23579a;

    /* renamed from: b, reason: collision with root package name */
    public final h0 f23580b = new h0(this);

    /* renamed from: c, reason: collision with root package name */
    public C2090y f23581c;

    /* renamed from: d, reason: collision with root package name */
    public C2090y f23582d;

    public static int c(View view, androidx.emoji2.text.e eVar) {
        return ((eVar.c(view) / 2) + eVar.e(view)) - ((eVar.l() / 2) + eVar.k());
    }

    public static View d(AbstractC2057L abstractC2057L, androidx.emoji2.text.e eVar) {
        int v5 = abstractC2057L.v();
        View view = null;
        if (v5 == 0) {
            return null;
        }
        int l2 = (eVar.l() / 2) + eVar.k();
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < v5; i7++) {
            View u4 = abstractC2057L.u(i7);
            int abs = Math.abs(((eVar.c(u4) / 2) + eVar.e(u4)) - l2);
            if (abs < i6) {
                view = u4;
                i6 = abs;
            }
        }
        return view;
    }

    public final void a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f23579a;
        if (recyclerView2 != recyclerView) {
            h0 h0Var = this.f23580b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.f6462t0;
                if (arrayList != null) {
                    arrayList.remove(h0Var);
                }
                this.f23579a.setOnFlingListener(null);
            }
            this.f23579a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() == null) {
                    this.f23579a.m(h0Var);
                    this.f23579a.setOnFlingListener(this);
                    new Scroller(this.f23579a.getContext(), new DecelerateInterpolator());
                    h();
                    return;
                }
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
        }
    }

    public final int[] b(AbstractC2057L abstractC2057L, View view) {
        int[] iArr = new int[2];
        if (abstractC2057L.d()) {
            iArr[0] = c(view, f(abstractC2057L));
        } else {
            iArr[0] = 0;
        }
        if (abstractC2057L.e()) {
            iArr[1] = c(view, g(abstractC2057L));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public View e(AbstractC2057L abstractC2057L) {
        if (abstractC2057L.e()) {
            return d(abstractC2057L, g(abstractC2057L));
        }
        if (abstractC2057L.d()) {
            return d(abstractC2057L, f(abstractC2057L));
        }
        return null;
    }

    public final androidx.emoji2.text.e f(AbstractC2057L abstractC2057L) {
        C2090y c2090y = this.f23582d;
        if (c2090y == null || ((AbstractC2057L) c2090y.f5956b) != abstractC2057L) {
            this.f23582d = new C2090y(abstractC2057L, 0);
        }
        return this.f23582d;
    }

    public final androidx.emoji2.text.e g(AbstractC2057L abstractC2057L) {
        C2090y c2090y = this.f23581c;
        if (c2090y == null || ((AbstractC2057L) c2090y.f5956b) != abstractC2057L) {
            this.f23581c = new C2090y(abstractC2057L, 1);
        }
        return this.f23581c;
    }

    public final void h() {
        AbstractC2057L layoutManager;
        View e;
        RecyclerView recyclerView = this.f23579a;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (e = e(layoutManager)) != null) {
            int[] b2 = b(layoutManager, e);
            int i6 = b2[0];
            if (i6 == 0 && b2[1] == 0) {
                return;
            }
            this.f23579a.r0(i6, b2[1], false);
        }
    }
}
