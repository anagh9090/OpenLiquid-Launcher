package n3;

import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.CustomizeGlassCardView;
import com.luutinhit.launcher6.editscreen.SlidingUpCustomizeColorIconStyle;
import w3.M;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23206k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SlidingUpCustomizeColorIconStyle f23207l;

    public /* synthetic */ k(SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle, int i6) {
        this.f23206k = i6;
        this.f23207l = slidingUpCustomizeColorIconStyle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CustomizeGlassCardView customizeGlassCardView;
        switch (this.f23206k) {
            case 0:
                SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.f23207l;
                slidingUpCustomizeColorIconStyle.f18160D0 = false;
                M.S(2, slidingUpCustomizeColorIconStyle.f18187w0, slidingUpCustomizeColorIconStyle.f18188x0, slidingUpCustomizeColorIconStyle.f18189y0);
                slidingUpCustomizeColorIconStyle.J();
                Launcher launcher = slidingUpCustomizeColorIconStyle.f18164V;
                if (launcher != null) {
                    launcher.applyIconStyleToVisibleScreen();
                }
                if (slidingUpCustomizeColorIconStyle.f18162F0 != null && (customizeGlassCardView = slidingUpCustomizeColorIconStyle.f18167b0) != null && customizeGlassCardView.B()) {
                    slidingUpCustomizeColorIconStyle.f18162F0.d(64L);
                    return;
                }
                return;
            default:
                Launcher launcher2 = this.f23207l.f18164V;
                if (launcher2 != null) {
                    launcher2.closeCustomizeColorAppStyle();
                    return;
                }
                return;
        }
    }
}
