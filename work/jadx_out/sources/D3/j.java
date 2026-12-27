package D3;

import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import m3.AbstractC1960h;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f919k;

    public /* synthetic */ j(int i6) {
        this.f919k = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f919k) {
            case 0:
                try {
                    s.getCachedOrBuildWorldTimezones();
                    return;
                } finally {
                    s.f960v0 = false;
                }
            case 1:
                int i6 = CellLayout.f16624e0;
                return;
            case 2:
                AppSuggestionsWidget.Q0();
                return;
            case 3:
                Launcher.refreshIconStyleOnActiveInstance();
                return;
            case 4:
                AppSuggestionsWidget.N0();
                return;
            case 5:
                AppSuggestionsWidget.O0();
                return;
            default:
                AbstractC1960h.a();
                return;
        }
    }
}
