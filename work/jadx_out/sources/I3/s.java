package I3;

import android.app.AppOpsManager;
import android.app.ApplicationExitInfo;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.gms.internal.ads.C0503c5;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract /* synthetic */ class s {
    public static /* bridge */ /* synthetic */ int a() {
        return WindowInsets.Type.ime();
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo c(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ WindowInsetsController g(Window window) {
        return window.getInsetsController();
    }

    public static /* synthetic */ AccessibilityNodeInfo.RangeInfo i(float f6, float f7) {
        return new AccessibilityNodeInfo.RangeInfo(0, 0.0f, f6, f7);
    }

    public static /* bridge */ /* synthetic */ void k(AppOpsManager appOpsManager, String[] strArr, Executor executor, C0503c5 c0503c5) {
        appOpsManager.startWatchingActive(strArr, executor, c0503c5);
    }

    public static /* bridge */ /* synthetic */ int v() {
        return WindowInsets.Type.navigationBars();
    }
}
