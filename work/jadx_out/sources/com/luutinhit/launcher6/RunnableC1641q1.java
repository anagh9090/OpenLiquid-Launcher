package com.luutinhit.launcher6;

import com.luutinhit.launcher6.editscreen.SlidingUpCustomizeColorIconStyle;

/* renamed from: com.luutinhit.launcher6.q1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1641q1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19077k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Launcher f19078l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ SlidingUpCustomizeColorIconStyle f19079m;

    public /* synthetic */ RunnableC1641q1(Launcher launcher, SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle, int i6) {
        this.f19077k = i6;
        this.f19078l = launcher;
        this.f19079m = slidingUpCustomizeColorIconStyle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.f19079m;
        Launcher launcher = this.f19078l;
        switch (this.f19077k) {
            case 0:
                String str = Launcher.USER_HAS_MIGRATED;
                if (!launcher.isFinishing() && !launcher.isDestroyed()) {
                    slidingUpCustomizeColorIconStyle.A();
                    slidingUpCustomizeColorIconStyle.requestFocus();
                    slidingUpCustomizeColorIconStyle.setVisibility(0);
                    slidingUpCustomizeColorIconStyle.setPanelState(A3.e.f99k);
                    return;
                }
                return;
            default:
                String str2 = Launcher.USER_HAS_MIGRATED;
                if (!launcher.isFinishing() && !launcher.isDestroyed()) {
                    slidingUpCustomizeColorIconStyle.clearFocus();
                    slidingUpCustomizeColorIconStyle.setVisibility(8);
                    slidingUpCustomizeColorIconStyle.setPanelStateInternal(A3.e.f100l);
                    slidingUpCustomizeColorIconStyle.q();
                    return;
                }
                return;
        }
    }
}
