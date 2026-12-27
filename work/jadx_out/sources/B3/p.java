package B3;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.luutinhit.launcher6.allapps.AllAppsRecyclerView;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcher6.util.SpeedLinearLayoutManager;
import com.luutinhit.launcher6.util.recyclerviewbouncy.BouncyRecyclerView;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import o3.ViewOnClickListenerC1988d;
import r0.AbstractC2057L;
import r0.AbstractC2062Q;
import r0.C2074i;
import w3.M;

/* loaded from: classes.dex */
public final class p extends AbstractC2062Q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f584b;

    public /* synthetic */ p(int i6, Object obj) {
        this.f583a = i6;
        this.f584b = obj;
    }

    @Override // r0.AbstractC2062Q
    public void a(RecyclerView recyclerView, int i6) {
        com.luutinhit.launcher6.appslibrary.e eVar;
        switch (this.f583a) {
            case 2:
                if (i6 == 0 && M.K()) {
                    ((com.luutinhit.launcher6.appslibrary.h) this.f584b).e(false);
                    return;
                }
                return;
            case 3:
                if (i6 == 0) {
                    com.luutinhit.launcher6.appslibrary.n nVar = (com.luutinhit.launcher6.appslibrary.n) this.f584b;
                    if (recyclerView == nVar.f17735l && nVar.P() && (eVar = nVar.f17728K) != null && eVar.c()) {
                        nVar.b0();
                    } else {
                        nVar.f17742s.j();
                        nVar.d0(true);
                    }
                    if (recyclerView == nVar.f17735l && M.K()) {
                        com.luutinhit.launcher6.appslibrary.n.F(nVar);
                    }
                    if (recyclerView == nVar.f17736m && M.K()) {
                        com.luutinhit.launcher6.appslibrary.n.G(nVar, false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // r0.AbstractC2062Q
    public final void b(RecyclerView recyclerView, int i6, int i7) {
        SpeedLinearLayoutManager speedLinearLayoutManager;
        int I5;
        com.luutinhit.launcher6.appslibrary.e eVar;
        boolean z5;
        boolean z6;
        int i8 = 0;
        boolean z7 = true;
        Object obj = this.f584b;
        switch (this.f583a) {
            case 0:
                WidgetsContainerView widgetsContainerView = (WidgetsContainerView) obj;
                if (widgetsContainerView.f19419n0 != null && (speedLinearLayoutManager = widgetsContainerView.f19411e0) != null) {
                    View Q02 = speedLinearLayoutManager.Q0(0, speedLinearLayoutManager.v(), true, false);
                    if (Q02 == null) {
                        I5 = -1;
                    } else {
                        I5 = AbstractC2057L.I(Q02);
                    }
                    if (I5 == 0) {
                        z7 = false;
                    }
                    if (z7 != widgetsContainerView.f19420o0) {
                        widgetsContainerView.f19420o0 = z7;
                        View view = widgetsContainerView.f19419n0;
                        if (!z7) {
                            i8 = 8;
                        }
                        view.setVisibility(i8);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                AllAppsRecyclerView allAppsRecyclerView = (AllAppsRecyclerView) obj;
                allAppsRecyclerView.U0 = i7;
                allAppsRecyclerView.A0(i7);
                return;
            case 2:
                if (M.K()) {
                    if (i6 != 0 || i7 != 0) {
                        ((com.luutinhit.launcher6.appslibrary.h) obj).e(true);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                com.luutinhit.launcher6.appslibrary.n nVar = (com.luutinhit.launcher6.appslibrary.n) obj;
                if (recyclerView == nVar.f17735l && nVar.P() && (eVar = nVar.f17728K) != null && eVar.c()) {
                    nVar.b0();
                    return;
                }
                nVar.f17742s.j();
                nVar.d0(false);
                if (recyclerView == nVar.f17736m && M.K()) {
                    if (i6 != 0 || i7 != 0) {
                        com.luutinhit.launcher6.appslibrary.n.G(nVar, true);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((RealTimeBlurView) obj).j();
                return;
            case 5:
                ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) obj;
                viewOnClickListenerC1988d.f23330o.j();
                viewOnClickListenerC1988d.J(0.0f);
                return;
            case 6:
                int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                C2074i c2074i = (C2074i) obj;
                int computeVerticalScrollRange = c2074i.f23728C.computeVerticalScrollRange();
                int i9 = c2074i.f23727B;
                int i10 = computeVerticalScrollRange - i9;
                int i11 = c2074i.f23738k;
                if (i10 > 0 && i9 >= i11) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                c2074i.f23729D = z5;
                int computeHorizontalScrollRange = c2074i.f23728C.computeHorizontalScrollRange();
                int i12 = c2074i.f23726A;
                if (computeHorizontalScrollRange - i12 > 0 && i12 >= i11) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                c2074i.f23730E = z6;
                boolean z8 = c2074i.f23729D;
                if (!z8 && !z6) {
                    if (c2074i.f23731F != 0) {
                        c2074i.l(0);
                        return;
                    }
                    return;
                }
                if (z8) {
                    float f6 = i9;
                    c2074i.f23749v = (int) ((((f6 / 2.0f) + computeVerticalScrollOffset) * f6) / computeVerticalScrollRange);
                    c2074i.f23748u = Math.min(i9, (i9 * i9) / computeVerticalScrollRange);
                }
                if (c2074i.f23730E) {
                    float f7 = computeHorizontalScrollOffset;
                    float f8 = i12;
                    c2074i.f23752y = (int) ((((f8 / 2.0f) + f7) * f8) / computeHorizontalScrollRange);
                    c2074i.f23751x = Math.min(i12, (i12 * i12) / computeHorizontalScrollRange);
                }
                int i13 = c2074i.f23731F;
                if (i13 == 0 || i13 == 1) {
                    c2074i.l(1);
                    return;
                }
                return;
            default:
                I4.d.e(recyclerView, "recyclerView");
                int i14 = BouncyRecyclerView.f19311u1;
                ((BouncyRecyclerView) obj).J0();
                return;
        }
    }
}
