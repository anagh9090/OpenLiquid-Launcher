package B3;

import android.appwidget.AppWidgetHostView;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.luutinhit.launcher6.InterfaceC1559c0;
import com.luutinhit.launcher6.InterfaceC1624m0;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.ViewOnKeyListenerC1570f;
import com.luutinhit.launcher6.f3;

/* loaded from: classes.dex */
public final class i implements InterfaceC1559c0 {

    /* renamed from: m, reason: collision with root package name */
    public final Launcher f565m;

    /* renamed from: o, reason: collision with root package name */
    public final View f567o;

    /* renamed from: p, reason: collision with root package name */
    public final c f568p;

    /* renamed from: k, reason: collision with root package name */
    public h f563k = null;

    /* renamed from: l, reason: collision with root package name */
    public g f564l = null;

    /* renamed from: q, reason: collision with root package name */
    public int f569q = -1;

    /* renamed from: n, reason: collision with root package name */
    public final Handler f566n = new Handler();

    public i(Launcher launcher, View view) {
        this.f565m = launcher;
        this.f567o = view;
        this.f568p = (c) view.getTag();
    }

    public static Bundle a(Launcher launcher, c cVar) {
        Rect rect = new Rect();
        if (!f3.f18260m) {
            return null;
        }
        ViewOnKeyListenerC1570f.a(launcher, cVar.f18363q, cVar.f18364r, rect);
        Rect defaultPaddingForWidget = AppWidgetHostView.getDefaultPaddingForWidget(launcher, cVar.f17314B, null);
        float f6 = launcher.getResources().getDisplayMetrics().density;
        int i6 = (int) ((defaultPaddingForWidget.left + defaultPaddingForWidget.right) / f6);
        int i7 = (int) ((defaultPaddingForWidget.top + defaultPaddingForWidget.bottom) / f6);
        Bundle bundle = new Bundle();
        bundle.putInt("appWidgetMinWidth", rect.left - i6);
        bundle.putInt("appWidgetMinHeight", rect.top - i7);
        bundle.putInt("appWidgetMaxWidth", rect.right - i6);
        bundle.putInt("appWidgetMaxHeight", rect.bottom - i7);
        return bundle;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    public final void C() {
        Launcher launcher = this.f565m;
        launcher.getDragController().f17979m.remove(this);
        Handler handler = this.f566n;
        handler.removeCallbacks(this.f564l);
        handler.removeCallbacks(this.f563k);
        if (this.f569q != -1) {
            launcher.getAppWidgetHost().deleteAppWidgetId(this.f569q);
            this.f569q = -1;
        }
        c cVar = this.f568p;
        if (cVar.f539E != null) {
            launcher.getDragLayer().removeView(cVar.f539E);
            launcher.getAppWidgetHost().deleteAppWidgetId(cVar.f539E.getAppWidgetId());
            cVar.f539E = null;
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    public final void E(InterfaceC1624m0 interfaceC1624m0, Object obj) {
    }
}
