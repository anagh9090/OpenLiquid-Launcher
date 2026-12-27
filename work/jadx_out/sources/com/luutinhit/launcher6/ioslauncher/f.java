package com.luutinhit.launcher6.ioslauncher;

import android.animation.ValueAnimator;
import com.luutinhit.launcher6.Hotseat;
import com.luutinhit.launcher6.V2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ IOSLauncher f18391k;

    public f(IOSLauncher iOSLauncher) {
        this.f18391k = iOSLauncher;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean isScreenOffOrLocked;
        IOSLauncher iOSLauncher = this.f18391k;
        try {
            isScreenOffOrLocked = iOSLauncher.isScreenOffOrLocked();
            if (!isScreenOffOrLocked) {
                iOSLauncher.mHasPrepareOpenAnimation = false;
                if (iOSLauncher.getHotseat() != null && iOSLauncher.getHotseat().f17039X0) {
                    Hotseat hotseat = iOSLauncher.getHotseat();
                    ValueAnimator valueAnimator = hotseat.f17048g1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        hotseat.f17048g1 = null;
                    }
                    hotseat.k0();
                }
                ArrayList<V2> allShortcutAndWidgetContainers = iOSLauncher.getWorkspace().getAllShortcutAndWidgetContainers();
                int size = allShortcutAndWidgetContainers.size();
                int i6 = 0;
                while (i6 < size) {
                    V2 v22 = allShortcutAndWidgetContainers.get(i6);
                    i6++;
                    V2 v23 = v22;
                    if (v23 != null && v23.f17413w) {
                        ValueAnimator valueAnimator2 = v23.f17389A;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                            v23.f17389A = null;
                        }
                        v23.d();
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
