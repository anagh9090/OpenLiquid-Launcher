package I;

import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.ext.SdkExtensions;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public abstract class a {
    public static Icon a(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    public static void b(int i6) {
        SdkExtensions.getExtensionVersion(i6);
    }

    public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static void d(Window window, boolean z5) {
        int i6;
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z5) {
            i6 = systemUiVisibility & (-257);
        } else {
            i6 = systemUiVisibility | 256;
        }
        decorView.setSystemUiVisibility(i6);
        window.setDecorFitsSystemWindows(z5);
    }

    public static void e(Window window, boolean z5) {
        window.setDecorFitsSystemWindows(z5);
    }

    public static void f(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
