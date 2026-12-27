package B3;

import android.view.View;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.RunnableC1668x1;
import com.luutinhit.launcher6.l3;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import com.luutinhit.launcher6.widget.view.SlidingUpWidgetsCellAppStyle;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f579k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WidgetsContainerView f580l;

    public /* synthetic */ n(WidgetsContainerView widgetsContainerView, int i6) {
        this.f579k = i6;
        this.f580l = widgetsContainerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SlidingUpWidgetsCellAppStyle slidingUpWidgetsCellAppStyle;
        SlidingUpWidgetsCellAppStyle slidingUpWidgetsCellAppStyle2;
        switch (this.f579k) {
            case 0:
                WidgetsContainerView widgetsContainerView = this.f580l;
                Launcher launcher = widgetsContainerView.f19405V;
                if (launcher != null && (slidingUpWidgetsCellAppStyle = launcher.mWidgetsAppStyle) != null) {
                    slidingUpWidgetsCellAppStyle.clearFocus();
                    launcher.mWidgetsAppStyle.setVisibility(8);
                    launcher.mWidgetsAppStyle.v();
                    launcher.mWidgetsAppStyle.setPanelStateInternal(A3.e.f100l);
                    launcher.mWidgetsAppStyle.q();
                    l3 l3Var = widgetsContainerView.f19415j0;
                    if (l3Var != null) {
                        l3Var.f18445j.post(new RunnableC1668x1(8, l3Var));
                    }
                    try {
                        com.bumptech.glide.c.b(widgetsContainerView.getContext().getApplicationContext()).e(20);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            default:
                WidgetsContainerView widgetsContainerView2 = this.f580l;
                Launcher launcher2 = widgetsContainerView2.f19405V;
                if (launcher2 != null && (slidingUpWidgetsCellAppStyle2 = launcher2.mWidgetsAppStyle) != null && slidingUpWidgetsCellAppStyle2.isShown()) {
                    widgetsContainerView2.w();
                }
                if (launcher2 != null) {
                    launcher2.closeWidgetView(true);
                }
                View dragView = widgetsContainerView2.getDragView();
                if (dragView != null) {
                    dragView.setScaleX(1.0f);
                    dragView.setScaleY(1.0f);
                    return;
                }
                return;
        }
    }
}
