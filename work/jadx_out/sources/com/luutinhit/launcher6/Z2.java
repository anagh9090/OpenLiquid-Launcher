package com.luutinhit.launcher6;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class Z2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f17541a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f17542b;

    public Z2(ViewGroup viewGroup) {
        this.f17542b = viewGroup;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r6 != 3) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(MotionEvent motionEvent) {
        boolean z5;
        ViewGroup viewGroup = this.f17542b;
        float scaledTouchSlop = ViewConfiguration.get(viewGroup.getContext()).getScaledTouchSlop();
        if (viewGroup.isLongClickable()) {
            if (motionEvent.getToolType(0) == 2 && (motionEvent.getButtonState() & 2) == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (f3.C(viewGroup, motionEvent.getX(), motionEvent.getY(), scaledTouchSlop)) {
                            if (!this.f17541a && z5 && viewGroup.performLongClick()) {
                                this.f17541a = true;
                                return true;
                            }
                            if (this.f17541a && !z5) {
                                this.f17541a = false;
                                return false;
                            }
                        }
                    }
                }
                this.f17541a = false;
                return false;
            }
            this.f17541a = false;
            if (z5 && viewGroup.performLongClick()) {
                this.f17541a = true;
                return true;
            }
        }
        return false;
    }
}
