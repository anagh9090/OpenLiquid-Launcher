package E0;

import O.C0069b;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.datepicker.l;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class e extends C0069b {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1043n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f1044o;

    public /* synthetic */ e(int i6, Object obj) {
        this.f1043n = i6;
        this.f1044o = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        if (r0.c() > 1) goto L14;
     */
    @Override // O.C0069b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(View view, AccessibilityEvent accessibilityEvent) {
        boolean z5;
        a aVar;
        switch (this.f1043n) {
            case 0:
                super.e(view, accessibilityEvent);
                accessibilityEvent.setClassName(ViewPager.class.getName());
                ViewPager viewPager = (ViewPager) this.f1044o;
                a aVar2 = viewPager.f6547o;
                if (aVar2 != null) {
                    z5 = true;
                    break;
                }
                z5 = false;
                accessibilityEvent.setScrollable(z5);
                if (accessibilityEvent.getEventType() == 4096 && (aVar = viewPager.f6547o) != null) {
                    accessibilityEvent.setItemCount(aVar.c());
                    accessibilityEvent.setFromIndex(viewPager.f6548p);
                    accessibilityEvent.setToIndex(viewPager.f6548p);
                    return;
                }
                return;
            case 1:
                super.e(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f1044o).f16264n);
                return;
            default:
                super.e(view, accessibilityEvent);
                return;
        }
    }

    @Override // O.C0069b
    public final void f(View view, P.g gVar) {
        String q5;
        int i6;
        boolean z5 = false;
        z5 = false;
        Object obj = this.f1044o;
        View.AccessibilityDelegate accessibilityDelegate = this.f2239k;
        switch (this.f1043n) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = gVar.f2382a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                gVar.i(ViewPager.class.getName());
                ViewPager viewPager = (ViewPager) obj;
                a aVar = viewPager.f6547o;
                if (aVar != null && aVar.c() > 1) {
                    z5 = true;
                }
                accessibilityNodeInfo.setScrollable(z5);
                if (viewPager.canScrollHorizontally(1)) {
                    gVar.a(4096);
                }
                if (viewPager.canScrollHorizontally(-1)) {
                    gVar.a(8192);
                    return;
                }
                return;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo2 = gVar.f2382a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo2.setCheckable(checkableImageButton.f16265o);
                accessibilityNodeInfo2.setChecked(checkableImageButton.f16264n);
                return;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo3 = gVar.f2382a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                accessibilityNodeInfo3.setCheckable(((NavigationMenuItemView) obj).f16270H);
                return;
            case 3:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, gVar.f2382a);
                l lVar = (l) obj;
                if (lVar.f16199l0.getVisibility() == 0) {
                    q5 = lVar.q(R.string.mtrl_picker_toggle_to_year_selection);
                } else {
                    q5 = lVar.q(R.string.mtrl_picker_toggle_to_day_selection);
                }
                gVar.l(q5);
                return;
            default:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, gVar.f2382a);
                int i7 = MaterialButtonToggleGroup.f16122u;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                if (view instanceof MaterialButton) {
                    int i8 = 0;
                    for (int i9 = 0; i9 < materialButtonToggleGroup.getChildCount(); i9++) {
                        if (materialButtonToggleGroup.getChildAt(i9) == view) {
                            i6 = i8;
                            gVar.j(R0.f.z(0, 1, i6, 1, false, ((MaterialButton) view).f16119x));
                            return;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i9) instanceof MaterialButton) && materialButtonToggleGroup.c(i9)) {
                                i8++;
                            }
                        }
                    }
                }
                i6 = -1;
                gVar.j(R0.f.z(0, 1, i6, 1, false, ((MaterialButton) view).f16119x));
                return;
        }
    }

    @Override // O.C0069b
    public boolean q(View view, int i6, Bundle bundle) {
        switch (this.f1043n) {
            case 0:
                if (super.q(view, i6, bundle)) {
                    return true;
                }
                ViewPager viewPager = (ViewPager) this.f1044o;
                if (i6 != 4096) {
                    if (i6 == 8192 && viewPager.canScrollHorizontally(-1)) {
                        viewPager.setCurrentItem(viewPager.f6548p - 1);
                        return true;
                    }
                } else if (viewPager.canScrollHorizontally(1)) {
                    viewPager.setCurrentItem(viewPager.f6548p + 1);
                    return true;
                }
                return false;
            default:
                return super.q(view, i6, bundle);
        }
    }
}
