package r0;

import O.C0069b;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class g0 extends C0069b {

    /* renamed from: n, reason: collision with root package name */
    public final RecyclerView f23708n;

    /* renamed from: o, reason: collision with root package name */
    public final f0 f23709o;

    public g0(RecyclerView recyclerView) {
        this.f23708n = recyclerView;
        f0 f0Var = this.f23709o;
        if (f0Var != null) {
            this.f23709o = f0Var;
        } else {
            this.f23709o = new f0(this);
        }
    }

    @Override // O.C0069b
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        super.e(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !this.f23708n.W()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().U(accessibilityEvent);
            }
        }
    }

    @Override // O.C0069b
    public void f(View view, P.g gVar) {
        this.f2239k.onInitializeAccessibilityNodeInfo(view, gVar.f2382a);
        RecyclerView recyclerView = this.f23708n;
        if (!recyclerView.W() && recyclerView.getLayoutManager() != null) {
            AbstractC2057L layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f23599b;
            layoutManager.V(recyclerView2.f6447m, recyclerView2.f6458r0, gVar);
        }
    }

    @Override // O.C0069b
    public final boolean q(View view, int i6, Bundle bundle) {
        if (super.q(view, i6, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f23708n;
        if (!recyclerView.W() && recyclerView.getLayoutManager() != null) {
            AbstractC2057L layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f23599b;
            return layoutManager.i0(recyclerView2.f6447m, recyclerView2.f6458r0, i6, bundle);
        }
        return false;
    }
}
