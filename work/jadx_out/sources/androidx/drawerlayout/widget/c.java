package androidx.drawerlayout.widget;

import O.C0069b;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public final class c extends C0069b {
    @Override // O.C0069b
    public final void f(View view, P.g gVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f2239k;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f2382a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        if (!DrawerLayout.includeChildForAccessibility(view)) {
            accessibilityNodeInfo.setParent(null);
        }
    }
}
