package androidx.appcompat.app;

import android.app.NotificationChannel;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.luutinhit.wallpaper.livewallpaper.LiveWallpaperService;

/* loaded from: classes.dex */
public abstract /* synthetic */ class p {
    public static /* bridge */ /* synthetic */ Drawable C(AdaptiveIconDrawable adaptiveIconDrawable) {
        return adaptiveIconDrawable.getForeground();
    }

    public static /* synthetic */ NotificationChannel d(int i6) {
        return new NotificationChannel("offline_notification_channel", "AdMob Offline Notifications", i6);
    }

    public static /* bridge */ /* synthetic */ AdaptiveIconDrawable h(Drawable drawable) {
        return (AdaptiveIconDrawable) drawable;
    }

    public static /* bridge */ /* synthetic */ Drawable i(AdaptiveIconDrawable adaptiveIconDrawable) {
        return adaptiveIconDrawable.getBackground();
    }

    public static /* bridge */ /* synthetic */ VibrationEffect k() {
        return VibrationEffect.createOneShot(15L, -1);
    }

    public static /* synthetic */ void l() {
    }

    public static /* bridge */ /* synthetic */ void n(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        context.registerReceiver(broadcastReceiver, intentFilter, 4);
    }

    public static /* bridge */ /* synthetic */ void r(Vibrator vibrator, VibrationEffect vibrationEffect) {
        vibrator.vibrate(vibrationEffect);
    }

    public static /* bridge */ /* synthetic */ void u(LiveWallpaperService liveWallpaperService, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        liveWallpaperService.registerReceiver(broadcastReceiver, intentFilter, 2);
    }

    public static /* bridge */ /* synthetic */ boolean v(PackageManager packageManager) {
        return packageManager.isInstantApp();
    }

    public static /* bridge */ /* synthetic */ boolean x(Drawable drawable) {
        return drawable instanceof AdaptiveIconDrawable;
    }
}
