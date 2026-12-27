package com.google.android.material.timepicker;

import O.C0069b;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class c extends C0069b {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f16457n;

    public c(ClockFaceView clockFaceView) {
        this.f16457n = clockFaceView;
    }

    @Override // O.C0069b
    public final void f(View view, P.g gVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f2239k;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f2382a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int intValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (intValue > 0) {
            View view2 = (View) this.f16457n.f16433q.get(intValue - 1);
            if (Build.VERSION.SDK_INT >= 22) {
                accessibilityNodeInfo.setTraversalAfter(view2);
            }
        }
        gVar.j(R0.f.z(0, 1, intValue, 1, false, view.isSelected()));
        accessibilityNodeInfo.setClickable(true);
        gVar.b(P.e.g);
    }

    @Override // O.C0069b
    public final boolean q(View view, int i6, Bundle bundle) {
        if (i6 == 16) {
            long uptimeMillis = SystemClock.uptimeMillis();
            float width = (view.getWidth() / 2.0f) + view.getX();
            float height = (view.getHeight() / 2.0f) + view.getY();
            ClockFaceView clockFaceView = this.f16457n;
            clockFaceView.f16430n.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, width, height, 0));
            clockFaceView.f16430n.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, width, height, 0));
            return true;
        }
        return super.q(view, i6, bundle);
    }
}
