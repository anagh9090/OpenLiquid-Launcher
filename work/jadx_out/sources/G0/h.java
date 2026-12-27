package G0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import r0.AbstractC2057L;
import r0.C2065U;
import r0.a0;

/* loaded from: classes.dex */
public final class h extends LinearLayoutManager {

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f1271E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ViewPager2 viewPager2) {
        super(1);
        this.f1271E = viewPager2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void D0(a0 a0Var, int[] iArr) {
        ViewPager2 viewPager2 = this.f1271E;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.D0(a0Var, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    @Override // r0.AbstractC2057L
    public final void V(C2065U c2065u, a0 a0Var, P.g gVar) {
        super.V(c2065u, a0Var, gVar);
        this.f1271E.f6561C.getClass();
    }

    @Override // r0.AbstractC2057L
    public final void X(C2065U c2065u, a0 a0Var, View view, P.g gVar) {
        int i6;
        int i7;
        ViewPager2 viewPager2 = (ViewPager2) this.f1271E.f6561C.f6661n;
        if (viewPager2.getOrientation() == 1) {
            viewPager2.f6567p.getClass();
            i6 = AbstractC2057L.I(view);
        } else {
            i6 = 0;
        }
        if (viewPager2.getOrientation() == 0) {
            viewPager2.f6567p.getClass();
            i7 = AbstractC2057L.I(view);
        } else {
            i7 = 0;
        }
        gVar.j(R0.f.z(i6, 1, i7, 1, false, false));
    }

    @Override // r0.AbstractC2057L
    public final boolean i0(C2065U c2065u, a0 a0Var, int i6, Bundle bundle) {
        this.f1271E.f6561C.getClass();
        return super.i0(c2065u, a0Var, i6, bundle);
    }

    @Override // r0.AbstractC2057L
    public final boolean n0(RecyclerView recyclerView, View view, Rect rect, boolean z5, boolean z6) {
        return false;
    }
}
