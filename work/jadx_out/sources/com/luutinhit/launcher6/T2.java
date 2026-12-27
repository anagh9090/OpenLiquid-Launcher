package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class T2 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17370k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ V2 f17371l;

    public /* synthetic */ T2(V2 v22, int i6) {
        this.f17370k = i6;
        this.f17371l = v22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap hashMap;
        switch (this.f17370k) {
            case 0:
                Launcher launcher = this.f17371l.f17410t;
                if (launcher.autoRearrange) {
                    launcher.rearrangeApps(false);
                    return;
                }
                return;
            case 1:
                V2 v22 = this.f17371l;
                HashMap hashMap2 = v22.f17414x;
                if (hashMap2 != null) {
                    for (View view : hashMap2.keySet()) {
                        if (view instanceof BubbleTextView) {
                            ((BubbleTextView) view).s0();
                        } else if (view instanceof C1553a2) {
                            ((C1553a2) view).f();
                        }
                        ((ValueAnimator) v22.f17414x.get(view)).start();
                    }
                    return;
                }
                return;
            default:
                V2 v23 = this.f17371l;
                if (v23.f17414x != null && (hashMap = v23.f17415y) != null) {
                    for (View view2 : hashMap.keySet()) {
                        view2.post(new RunnableC1648s1(7, this, view2));
                    }
                    return;
                }
                return;
        }
    }
}
