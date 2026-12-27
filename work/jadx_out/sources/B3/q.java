package B3;

import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import com.luutinhit.launcher6.editscreen.CustomizeGlassCardView;
import com.luutinhit.launcher6.editscreen.SlidingUpCustomizeColorIconStyle;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import java.util.Objects;
import o3.ViewOnClickListenerC1988d;

/* loaded from: classes.dex */
public final class q implements A3.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f585a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f586b;

    public /* synthetic */ q(ViewGroup viewGroup, int i6) {
        this.f585a = i6;
        this.f586b = viewGroup;
    }

    @Override // A3.d
    public final void a(A3.e eVar) {
        A3.e eVar2 = A3.e.f103o;
        A3.e eVar3 = A3.e.f99k;
        ViewGroup viewGroup = this.f586b;
        A3.e eVar4 = A3.e.f100l;
        switch (this.f585a) {
            case 0:
                WidgetsContainerView widgetsContainerView = (WidgetsContainerView) viewGroup;
                if (eVar == eVar4) {
                    int i6 = WidgetsContainerView.f19404u0;
                    widgetsContainerView.postOnAnimation(new n(widgetsContainerView, 1));
                    return;
                } else if (eVar == eVar3) {
                    widgetsContainerView.f19405V.cancelShakingAnimation();
                    return;
                } else {
                    if (eVar == eVar2) {
                        widgetsContainerView.f19405V.onShakingAllApps();
                        return;
                    }
                    return;
                }
            case 1:
                SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = (SlidingUpCustomizeColorIconStyle) viewGroup;
                if (eVar == eVar4) {
                    PathInterpolator pathInterpolator = SlidingUpCustomizeColorIconStyle.f18156H0;
                    slidingUpCustomizeColorIconStyle.z();
                    return;
                } else {
                    if (eVar == eVar3) {
                        PathInterpolator pathInterpolator2 = SlidingUpCustomizeColorIconStyle.f18156H0;
                        slidingUpCustomizeColorIconStyle.H(1.0f);
                        CustomizeGlassCardView customizeGlassCardView = slidingUpCustomizeColorIconStyle.f18167b0;
                        if (customizeGlassCardView != null && customizeGlassCardView.B()) {
                            slidingUpCustomizeColorIconStyle.f18167b0.b0();
                            return;
                        }
                        return;
                    }
                    return;
                }
            default:
                Objects.toString(eVar);
                ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) viewGroup;
                if (eVar == eVar4) {
                    viewOnClickListenerC1988d.y();
                    return;
                }
                if (eVar == eVar3) {
                    viewOnClickListenerC1988d.w();
                    viewOnClickListenerC1988d.A();
                    return;
                } else {
                    if (eVar == eVar2) {
                        viewOnClickListenerC1988d.G();
                        viewOnClickListenerC1988d.f23332q.setVisibility(0);
                        viewOnClickListenerC1988d.f23331p.setVisibility(0);
                        return;
                    }
                    return;
                }
        }
    }

    @Override // A3.d
    public void b(float f6) {
        switch (this.f585a) {
            case 1:
                PathInterpolator pathInterpolator = SlidingUpCustomizeColorIconStyle.f18156H0;
                SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = (SlidingUpCustomizeColorIconStyle) this.f586b;
                slidingUpCustomizeColorIconStyle.H(f6);
                CustomizeGlassCardView customizeGlassCardView = slidingUpCustomizeColorIconStyle.f18167b0;
                if (customizeGlassCardView != null && customizeGlassCardView.B()) {
                    slidingUpCustomizeColorIconStyle.f18167b0.b0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void c(float f6) {
    }
}
