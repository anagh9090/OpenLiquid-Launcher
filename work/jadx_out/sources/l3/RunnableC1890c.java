package l3;

import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.core.LiquidGlassView;
import w3.P;

/* renamed from: l3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1890c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22303k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1893f f22304l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Launcher f22305m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f22306n;

    public /* synthetic */ RunnableC1890c(C1893f c1893f, Launcher launcher, int i6, int i7) {
        this.f22303k = i7;
        this.f22304l = c1893f;
        this.f22305m = launcher;
        this.f22306n = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22303k) {
            case 0:
                C1893f c1893f = this.f22304l;
                Launcher launcher = this.f22305m;
                int i6 = this.f22306n;
                if (!c1893f.f22323o && P.f24692b.f24679d) {
                    launcher.updateIconTextColor(i6);
                    return;
                }
                return;
            default:
                C1893f c1893f2 = this.f22304l;
                Launcher launcher2 = this.f22305m;
                int i7 = this.f22306n;
                if (!c1893f2.f22323o && !launcher2.isDestroyed() && !P.f24692b.f24686m) {
                    float f6 = i7;
                    LiquidGlassView.e0(launcher2.getDragLayer(), f6);
                    if (launcher2.getSearchView() != null && launcher2.getSearchView().getVisibility() == 0) {
                        LiquidGlassView.e0(launcher2.getSearchView(), f6);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
