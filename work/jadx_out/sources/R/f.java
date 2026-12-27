package R;

import O.C0069b;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;

/* loaded from: classes.dex */
public final class f extends C0069b {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2853n;

    public /* synthetic */ f(int i6) {
        this.f2853n = i6;
    }

    @Override // O.C0069b
    public void e(View view, AccessibilityEvent accessibilityEvent) {
        boolean z5;
        switch (this.f2853n) {
            case 0:
                super.e(view, accessibilityEvent);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                accessibilityEvent.setClassName(ScrollView.class.getName());
                if (nestedScrollView.getScrollRange() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                accessibilityEvent.setScrollable(z5);
                accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
                accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
                return;
            default:
                super.e(view, accessibilityEvent);
                return;
        }
    }

    @Override // O.C0069b
    public final void f(View view, P.g gVar) {
        int scrollRange;
        switch (this.f2853n) {
            case 0:
                View.AccessibilityDelegate accessibilityDelegate = this.f2239k;
                AccessibilityNodeInfo accessibilityNodeInfo = gVar.f2382a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                gVar.i(ScrollView.class.getName());
                if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                    accessibilityNodeInfo.setScrollable(true);
                    if (nestedScrollView.getScrollY() > 0) {
                        gVar.b(P.e.f2371i);
                        gVar.b(P.e.f2375m);
                    }
                    if (nestedScrollView.getScrollY() < scrollRange) {
                        gVar.b(P.e.f2370h);
                        gVar.b(P.e.f2376n);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                View.AccessibilityDelegate accessibilityDelegate2 = this.f2239k;
                AccessibilityNodeInfo accessibilityNodeInfo2 = gVar.f2382a;
                accessibilityDelegate2.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                accessibilityNodeInfo2.setCollectionInfo(null);
                return;
            default:
                View.AccessibilityDelegate accessibilityDelegate3 = this.f2239k;
                AccessibilityNodeInfo accessibilityNodeInfo3 = gVar.f2382a;
                accessibilityDelegate3.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                accessibilityNodeInfo3.setCollectionInfo(null);
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        if (r6 != 16908346) goto L32;
     */
    @Override // O.C0069b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean q(View view, int i6, Bundle bundle) {
        switch (this.f2853n) {
            case 0:
                if (super.q(view, i6, bundle)) {
                    return true;
                }
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                if (nestedScrollView.isEnabled()) {
                    int height = nestedScrollView.getHeight();
                    Rect rect = new Rect();
                    if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                        height = rect.height();
                    }
                    if (i6 != 4096) {
                        if (i6 != 8192 && i6 != 16908344) {
                            break;
                        } else {
                            int max = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                            if (max != nestedScrollView.getScrollY()) {
                                nestedScrollView.y(0 - nestedScrollView.getScrollX(), max - nestedScrollView.getScrollY(), true);
                                return true;
                            }
                        }
                    }
                    int min = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                    if (min != nestedScrollView.getScrollY()) {
                        nestedScrollView.y(0 - nestedScrollView.getScrollX(), min - nestedScrollView.getScrollY(), true);
                        return true;
                    }
                }
                return false;
            default:
                return super.q(view, i6, bundle);
        }
    }
}
