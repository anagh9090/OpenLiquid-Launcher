package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import com.google.android.gms.internal.ads.AbstractC1293u7;

/* loaded from: classes.dex */
public class L extends K {
    @Override // com.bumptech.glide.manager.e
    public final Intent u(Activity activity) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
        return intent;
    }

    @Override // com.bumptech.glide.manager.e
    public final int v(Context context, TelephonyManager telephonyManager) {
        boolean isDataEnabled;
        J j6 = A1.r.f67A.f70c;
        if (J.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            isDataEnabled = telephonyManager.isDataEnabled();
            if (isDataEnabled) {
                return 2;
            }
            return 1;
        }
        return 1;
    }

    @Override // com.bumptech.glide.manager.e
    public final void x(Context context) {
        Object systemService;
        androidx.appcompat.app.p.l();
        NotificationChannel d6 = androidx.appcompat.app.p.d(((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.F7)).intValue());
        d6.setShowBadge(false);
        systemService = context.getSystemService((Class<Object>) NotificationManager.class);
        ((NotificationManager) systemService).createNotificationChannel(d6);
    }

    @Override // com.bumptech.glide.manager.e
    public final boolean y(Context context) {
        Object systemService;
        NotificationChannel notificationChannel;
        int importance;
        systemService = context.getSystemService((Class<Object>) NotificationManager.class);
        notificationChannel = ((NotificationManager) systemService).getNotificationChannel("offline_notification_channel");
        if (notificationChannel != null) {
            importance = notificationChannel.getImportance();
            if (importance == 0) {
                return true;
            }
            return false;
        }
        return false;
    }
}
