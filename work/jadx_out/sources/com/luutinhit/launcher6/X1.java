package com.luutinhit.launcher6;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.luutinhit.launcher6.util.DeleteCircleView;

/* loaded from: classes.dex */
public final /* synthetic */ class X1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17533k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1553a2 f17534l;

    public /* synthetic */ X1(C1553a2 c1553a2, int i6) {
        this.f17533k = i6;
        this.f17534l = c1553a2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f6;
        switch (this.f17533k) {
            case 0:
                C1553a2 c1553a2 = this.f17534l;
                Launcher launcher = c1553a2.f17565n;
                int i6 = -launcher.mDeviceProfile.f17772C;
                int i7 = launcher.mDeviceProfile.f17771B;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i7, i7, 8388659);
                if (launcher.isRTL) {
                    f6 = -i6;
                } else {
                    f6 = i6;
                }
                DeleteCircleView deleteCircleView = c1553a2.f17569r;
                deleteCircleView.setTranslationX(f6);
                deleteCircleView.setTranslationY(i6);
                if (deleteCircleView.getParent() != c1553a2) {
                    ViewParent parent = deleteCircleView.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(deleteCircleView);
                    }
                    c1553a2.addView(deleteCircleView, c1553a2.getChildCount(), layoutParams);
                } else {
                    deleteCircleView.setLayoutParams(layoutParams);
                }
                deleteCircleView.measure(0, 0);
                deleteCircleView.setOnClickListener(new ViewOnClickListenerC1637p1(c1553a2, 5));
                return;
            default:
                C1553a2 c1553a22 = this.f17534l;
                DeleteCircleView deleteCircleView2 = c1553a22.f17569r;
                deleteCircleView2.b(0, true);
                c1553a22.bringChildToFront(deleteCircleView2);
                return;
        }
    }
}
