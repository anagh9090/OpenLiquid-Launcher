package V;

import O.S;
import P.g;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import f5.h;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class a extends h {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b f3595m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(14);
        this.f3595m = bVar;
    }

    @Override // f5.h
    public final boolean B(int i6, int i7, Bundle bundle) {
        int i8;
        b bVar = this.f3595m;
        View view = bVar.f3604s;
        if (i6 != -1) {
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 64) {
                        if (i7 != 128) {
                            return bVar.A(i6, i7);
                        }
                        if (bVar.f3606u != i6) {
                            return false;
                        }
                        bVar.f3606u = Integer.MIN_VALUE;
                        view.invalidate();
                        bVar.G(i6, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = bVar.f3603r;
                    if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i8 = bVar.f3606u) == i6) {
                        return false;
                    }
                    if (i8 != Integer.MIN_VALUE) {
                        bVar.f3606u = Integer.MIN_VALUE;
                        bVar.f3604s.invalidate();
                        bVar.G(i8, 65536);
                    }
                    bVar.f3606u = i6;
                    view.invalidate();
                    bVar.G(i6, 32768);
                    return true;
                }
                return bVar.t(i6);
            }
            return bVar.F(i6);
        }
        WeakHashMap weakHashMap = S.f2213a;
        return view.performAccessibilityAction(i7, bundle);
    }

    @Override // f5.h
    public final g t(int i6) {
        return new g(AccessibilityNodeInfo.obtain(this.f3595m.z(i6).f2382a));
    }

    @Override // f5.h
    public final g u(int i6) {
        int i7;
        b bVar = this.f3595m;
        if (i6 == 2) {
            i7 = bVar.f3606u;
        } else {
            i7 = bVar.f3607v;
        }
        if (i7 == Integer.MIN_VALUE) {
            return null;
        }
        return t(i7);
    }
}
