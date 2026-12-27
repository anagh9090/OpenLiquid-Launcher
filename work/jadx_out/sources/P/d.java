package P;

import android.graphics.RuntimeShader;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.luutinhit.launcherios.activity.WallpaperActivity;

/* loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ RuntimeShader b(Object obj) {
        return (RuntimeShader) obj;
    }

    public static /* synthetic */ RuntimeShader c(String str) {
        return new RuntimeShader(str);
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher f(WallpaperActivity wallpaperActivity) {
        return wallpaperActivity.getOnBackInvokedDispatcher();
    }

    public static /* synthetic */ void h() {
        new RuntimeShader("half4 main(float2 fragCoord) { half4 color = half4(1.0, 1.0, 1.0, 1.0); return color; }");
    }

    public static /* bridge */ /* synthetic */ void r(OnBackInvokedDispatcher onBackInvokedDispatcher, OnBackInvokedCallback onBackInvokedCallback) {
        onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
    }

    public static /* synthetic */ void u() {
    }

    public static /* bridge */ /* synthetic */ void x(OnBackInvokedDispatcher onBackInvokedDispatcher, OnBackInvokedCallback onBackInvokedCallback) {
        onBackInvokedDispatcher.registerOnBackInvokedCallback(0, onBackInvokedCallback);
    }
}
