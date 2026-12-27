package B3;

import android.view.View;
import android.view.ViewGroup;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsList;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import o3.ViewOnClickListenerC1988d;

/* loaded from: classes.dex */
public final class r implements A3.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f587a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f588b;

    public /* synthetic */ r(ViewGroup viewGroup, int i6) {
        this.f587a = i6;
        this.f588b = viewGroup;
    }

    @Override // A3.d
    public final void a(A3.e eVar) {
        switch (this.f587a) {
            case 0:
                if (eVar == A3.e.f100l) {
                    ((WidgetsContainerView) this.f588b).w();
                    return;
                }
                return;
            default:
                if (eVar == A3.e.f100l) {
                    ((ViewOnClickListenerC1988d) this.f588b).x();
                    return;
                }
                return;
        }
    }

    @Override // A3.d
    public final void b(float f6) {
        View dragView;
        switch (this.f587a) {
            case 0:
                View dragView2 = ((WidgetsContainerView) this.f588b).getDragView();
                if (dragView2 != null) {
                    float f7 = 1.0f - (f6 * 0.05f);
                    dragView2.setScaleX(f7);
                    dragView2.setScaleY(f7);
                    return;
                }
                return;
            default:
                SlidingUpWidgetsList slidingUpWidgetsList = ((ViewOnClickListenerC1988d) this.f588b).f23333r;
                if (slidingUpWidgetsList != null && (dragView = slidingUpWidgetsList.getDragView()) != null) {
                    float f8 = 1.0f - (f6 * 0.05f);
                    dragView.setScaleX(f8);
                    dragView.setScaleY(f8);
                    return;
                }
                return;
        }
    }
}
