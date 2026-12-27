package com.luutinhit.launcher6.allapps;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.P;

/* loaded from: classes.dex */
public class AllAppsRecyclerViewContainerView extends FrameLayout {
    public AllAppsRecyclerViewContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        C1555b0 deviceProfile = ((Launcher) context).getDeviceProfile();
        P p5 = new P(context);
        int extraSize = p5.getExtraSize() + deviceProfile.f17797a0;
        addView(p5, extraSize, extraSize);
    }
}
