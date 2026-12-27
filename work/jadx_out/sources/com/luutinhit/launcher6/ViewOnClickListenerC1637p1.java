package com.luutinhit.launcher6;

import android.view.KeyEvent;
import android.view.View;

/* renamed from: com.luutinhit.launcher6.p1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC1637p1 implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19065k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f19066l;

    public /* synthetic */ ViewOnClickListenerC1637p1(KeyEvent.Callback callback, int i6) {
        this.f19065k = i6;
        this.f19066l = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        KeyEvent.Callback callback = this.f19066l;
        switch (this.f19065k) {
            case 0:
                Launcher launcher = (Launcher) callback;
                launcher.mWorkspace.getClass();
                launcher.startWallpaperPicker(view);
                return;
            case 1:
                Launcher launcher2 = (Launcher) callback;
                launcher2.mWorkspace.getClass();
                launcher2.onClickAddWidgetButton(view);
                return;
            case 2:
                Launcher launcher3 = (Launcher) callback;
                launcher3.mWorkspace.getClass();
                launcher3.onClickSettingsButton(view);
                return;
            case 3:
                Launcher launcher4 = (Launcher) callback;
                launcher4.mWorkspace.getClass();
                launcher4.onClickAddWidgetButton(view);
                return;
            case 4:
                String str = Launcher.USER_HAS_MIGRATED;
                ((Launcher) callback).cancelShakingAnimation();
                return;
            default:
                C1553a2 c1553a2 = (C1553a2) callback;
                c1553a2.getClass();
                try {
                    Object tag = c1553a2.getTag();
                    if (tag instanceof C1557b2) {
                        C1557b2 c1557b2 = (C1557b2) tag;
                        if (Launcher.getAppInfoFlags(tag) == null) {
                            int i6 = c1557b2.f18358l;
                            if (i6 == 1 || i6 == 4 || i6 == 5) {
                                DeleteDropTarget.A(c1553a2.f17565n, c1557b2, c1553a2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
        }
    }
}
