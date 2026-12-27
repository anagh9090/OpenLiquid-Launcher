package I2;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.internal.NavigationMenuView;
import r0.g0;

/* loaded from: classes.dex */
public final class q extends g0 {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ t f1634p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, NavigationMenuView navigationMenuView) {
        super(navigationMenuView);
        this.f1634p = tVar;
    }

    @Override // r0.g0, O.C0069b
    public final void f(View view, P.g gVar) {
        int i6;
        super.f(view, gVar);
        t tVar = this.f1634p.f1650o.f1629q;
        if (tVar.f1647l.getChildCount() == 0) {
            i6 = 0;
        } else {
            i6 = 1;
        }
        for (int i7 = 0; i7 < tVar.f1650o.f1626n.size(); i7++) {
            if (tVar.f1650o.e(i7) == 0) {
                i6++;
            }
        }
        gVar.f2382a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i6, 0, false));
    }
}
