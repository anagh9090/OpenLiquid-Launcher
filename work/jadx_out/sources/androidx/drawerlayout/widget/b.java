package androidx.drawerlayout.widget;

import O.C0069b;
import O.S;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class b extends C0069b {

    /* renamed from: n, reason: collision with root package name */
    public final Rect f5936n = new Rect();

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f5937o;

    public b(DrawerLayout drawerLayout) {
        this.f5937o = drawerLayout;
    }

    @Override // O.C0069b
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        CharSequence drawerTitle;
        if (accessibilityEvent.getEventType() == 32) {
            List<CharSequence> text = accessibilityEvent.getText();
            DrawerLayout drawerLayout = this.f5937o;
            View findVisibleDrawer = drawerLayout.findVisibleDrawer();
            if (findVisibleDrawer != null && (drawerTitle = drawerLayout.getDrawerTitle(drawerLayout.getDrawerViewAbsoluteGravity(findVisibleDrawer))) != null) {
                text.add(drawerTitle);
                return true;
            }
            return true;
        }
        return this.f2239k.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // O.C0069b
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        super.e(view, accessibilityEvent);
        accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
    }

    @Override // O.C0069b
    public final void f(View view, P.g gVar) {
        boolean z5 = DrawerLayout.CAN_HIDE_DESCENDANTS;
        View.AccessibilityDelegate accessibilityDelegate = this.f2239k;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f2382a;
        if (z5) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        } else {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, obtain);
            gVar.f2383b = -1;
            accessibilityNodeInfo.setSource(view);
            WeakHashMap weakHashMap = S.f2213a;
            Object parentForAccessibility = view.getParentForAccessibility();
            if (parentForAccessibility instanceof View) {
                accessibilityNodeInfo.setParent((View) parentForAccessibility);
            }
            Rect rect = this.f5936n;
            obtain.getBoundsInScreen(rect);
            accessibilityNodeInfo.setBoundsInScreen(rect);
            accessibilityNodeInfo.setVisibleToUser(obtain.isVisibleToUser());
            accessibilityNodeInfo.setPackageName(obtain.getPackageName());
            gVar.i(obtain.getClassName());
            gVar.k(obtain.getContentDescription());
            accessibilityNodeInfo.setEnabled(obtain.isEnabled());
            accessibilityNodeInfo.setFocused(obtain.isFocused());
            accessibilityNodeInfo.setAccessibilityFocused(obtain.isAccessibilityFocused());
            accessibilityNodeInfo.setSelected(obtain.isSelected());
            gVar.a(obtain.getActions());
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (DrawerLayout.includeChildForAccessibility(childAt)) {
                    accessibilityNodeInfo.addChild(childAt);
                }
            }
        }
        gVar.i("androidx.drawerlayout.widget.DrawerLayout");
        accessibilityNodeInfo.setFocusable(false);
        accessibilityNodeInfo.setFocused(false);
        accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) P.e.e.f2377a);
        accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) P.e.f2369f.f2377a);
    }

    @Override // O.C0069b
    public final boolean j(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        if (!DrawerLayout.CAN_HIDE_DESCENDANTS && !DrawerLayout.includeChildForAccessibility(view)) {
            return false;
        }
        return this.f2239k.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }
}
