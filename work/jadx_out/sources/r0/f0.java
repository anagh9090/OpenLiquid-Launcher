package r0;

import O.C0069b;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class f0 extends C0069b {

    /* renamed from: n, reason: collision with root package name */
    public final g0 f23702n;

    /* renamed from: o, reason: collision with root package name */
    public final WeakHashMap f23703o = new WeakHashMap();

    public f0(g0 g0Var) {
        this.f23702n = g0Var;
    }

    @Override // O.C0069b
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        C0069b c0069b = (C0069b) this.f23703o.get(view);
        if (c0069b != null) {
            return c0069b.a(view, accessibilityEvent);
        }
        return this.f2239k.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // O.C0069b
    public final f5.h b(View view) {
        C0069b c0069b = (C0069b) this.f23703o.get(view);
        if (c0069b != null) {
            return c0069b.b(view);
        }
        return super.b(view);
    }

    @Override // O.C0069b
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        C0069b c0069b = (C0069b) this.f23703o.get(view);
        if (c0069b != null) {
            c0069b.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // O.C0069b
    public final void f(View view, P.g gVar) {
        g0 g0Var = this.f23702n;
        boolean W3 = g0Var.f23708n.W();
        View.AccessibilityDelegate accessibilityDelegate = this.f2239k;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f2382a;
        if (!W3) {
            RecyclerView recyclerView = g0Var.f23708n;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().W(view, gVar);
                C0069b c0069b = (C0069b) this.f23703o.get(view);
                if (c0069b != null) {
                    c0069b.f(view, gVar);
                    return;
                } else {
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    return;
                }
            }
        }
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
    }

    @Override // O.C0069b
    public final void h(View view, AccessibilityEvent accessibilityEvent) {
        C0069b c0069b = (C0069b) this.f23703o.get(view);
        if (c0069b != null) {
            c0069b.h(view, accessibilityEvent);
        } else {
            super.h(view, accessibilityEvent);
        }
    }

    @Override // O.C0069b
    public final boolean j(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C0069b c0069b = (C0069b) this.f23703o.get(viewGroup);
        if (c0069b != null) {
            return c0069b.j(viewGroup, view, accessibilityEvent);
        }
        return this.f2239k.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // O.C0069b
    public final boolean q(View view, int i6, Bundle bundle) {
        g0 g0Var = this.f23702n;
        if (!g0Var.f23708n.W()) {
            RecyclerView recyclerView = g0Var.f23708n;
            if (recyclerView.getLayoutManager() != null) {
                C0069b c0069b = (C0069b) this.f23703o.get(view);
                if (c0069b != null) {
                    if (c0069b.q(view, i6, bundle)) {
                        return true;
                    }
                } else if (super.q(view, i6, bundle)) {
                    return true;
                }
                C2065U c2065u = recyclerView.getLayoutManager().f23599b.f6447m;
                return false;
            }
        }
        return super.q(view, i6, bundle);
    }

    @Override // O.C0069b
    public final void r(View view, int i6) {
        C0069b c0069b = (C0069b) this.f23703o.get(view);
        if (c0069b != null) {
            c0069b.r(view, i6);
        } else {
            super.r(view, i6);
        }
    }

    @Override // O.C0069b
    public final void s(View view, AccessibilityEvent accessibilityEvent) {
        C0069b c0069b = (C0069b) this.f23703o.get(view);
        if (c0069b != null) {
            c0069b.s(view, accessibilityEvent);
        } else {
            super.s(view, accessibilityEvent);
        }
    }
}
