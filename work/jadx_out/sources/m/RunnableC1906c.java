package m;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: m.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1906c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22490k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f22491l;

    public /* synthetic */ RunnableC1906c(ActionBarOverlayLayout actionBarOverlayLayout, int i6) {
        this.f22490k = i6;
        this.f22491l = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22490k) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f22491l;
                actionBarOverlayLayout.b();
                actionBarOverlayLayout.f5082G = actionBarOverlayLayout.f5090n.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f5083H);
                return;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f22491l;
                actionBarOverlayLayout2.b();
                actionBarOverlayLayout2.f5082G = actionBarOverlayLayout2.f5090n.animate().translationY(-actionBarOverlayLayout2.f5090n.getHeight()).setListener(actionBarOverlayLayout2.f5083H);
                return;
        }
    }
}
