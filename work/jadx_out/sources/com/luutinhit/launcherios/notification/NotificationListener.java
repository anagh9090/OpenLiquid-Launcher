package com.luutinhit.launcherios.notification;

import K3.a;
import K3.b;
import K3.c;
import android.app.Notification;
import android.app.NotificationChannel;
import android.os.Handler;
import android.os.Looper;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.f3;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes.dex */
public class NotificationListener extends NotificationListenerService {

    /* renamed from: n, reason: collision with root package name */
    public static NotificationListener f20328n;

    /* renamed from: o, reason: collision with root package name */
    public static a f20329o;

    /* renamed from: p, reason: collision with root package name */
    public static boolean f20330p;

    /* renamed from: k, reason: collision with root package name */
    public final NotificationListenerService.Ranking f20331k;

    /* renamed from: l, reason: collision with root package name */
    public final Handler f20332l;

    /* renamed from: m, reason: collision with root package name */
    public final Handler f20333m;

    public NotificationListener() {
        b bVar = new b(0, this);
        c cVar = new c(0);
        if (f3.f18258k) {
            this.f20331k = new NotificationListenerService.Ranking();
        }
        this.f20332l = new Handler(LauncherModel.f17119A.getLooper(), bVar);
        this.f20333m = new Handler(Looper.getMainLooper(), cVar);
        f20328n = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r6 == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if ((r3.flags & 2) != 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0051, code lost:
    
        if ((r3.flags & 2) != 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList a(NotificationListener notificationListener, StatusBarNotification[] statusBarNotificationArr) {
        boolean z5;
        NotificationChannel channel;
        String id;
        boolean canShowBadge;
        if (statusBarNotificationArr == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (int i6 = 0; i6 < statusBarNotificationArr.length; i6++) {
            StatusBarNotification statusBarNotification = statusBarNotificationArr[i6];
            boolean z6 = f3.f18258k;
            NotificationListenerService.Ranking ranking = notificationListener.f20331k;
            if (z6) {
                notificationListener.getCurrentRanking().getRanking(statusBarNotification.getKey(), ranking);
                if (f3.f18253d) {
                    canShowBadge = ranking.canShowBadge();
                }
            }
            Notification notification = statusBarNotification.getNotification();
            boolean z7 = f3.f18253d;
            if (z7) {
                channel = ranking.getChannel();
                id = channel.getId();
                if (id.equals("miscellaneous")) {
                }
            }
            if (!z7) {
            }
            if (z6) {
                boolean z8 = true;
                if ((notification.flags & 512) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                CharSequence charSequence = notification.extras.getCharSequence("android.title");
                CharSequence charSequence2 = notification.extras.getCharSequence("android.text");
                if (!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(charSequence2)) {
                    z8 = false;
                }
                if (!z5 && !z8) {
                }
                hashSet.add(Integer.valueOf(i6));
            }
        }
        ArrayList arrayList = new ArrayList(statusBarNotificationArr.length - hashSet.size());
        for (int i7 = 0; i7 < statusBarNotificationArr.length; i7++) {
            if (!hashSet.contains(Integer.valueOf(i7))) {
                arrayList.add(statusBarNotificationArr[i7]);
            }
        }
        return arrayList;
    }

    public final void b() {
        Handler handler = this.f20332l;
        handler.removeCallbacksAndMessages(null);
        handler.sendEmptyMessageDelayed(3, 500L);
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerConnected() {
        f20330p = true;
        b();
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerDisconnected() {
        f20330p = false;
        this.f20333m.obtainMessage(3).sendToTarget();
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(StatusBarNotification statusBarNotification) {
        if (statusBarNotification != null) {
            b();
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        if (statusBarNotification != null) {
            b();
        }
    }
}
