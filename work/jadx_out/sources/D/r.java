package D;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;
import m3.C1956d;

/* loaded from: classes.dex */
public final class r extends u {

    /* renamed from: l, reason: collision with root package name */
    public IconCompat f792l;

    /* renamed from: m, reason: collision with root package name */
    public IconCompat f793m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f794n;

    @Override // D.u
    public final void a(C1956d c1956d) {
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle((Notification.Builder) c1956d.f22833m).setBigContentTitle(null);
        IconCompat iconCompat = this.f792l;
        Context context = (Context) c1956d.f22832l;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                q.a(bigContentTitle, iconCompat.g(context));
            } else if (iconCompat.e() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.f792l.c());
            }
        }
        if (this.f794n) {
            IconCompat iconCompat2 = this.f793m;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else if (Build.VERSION.SDK_INT >= 23) {
                p.a(bigContentTitle, iconCompat2.g(context));
            } else if (iconCompat2.e() == 1) {
                bigContentTitle.bigLargeIcon(this.f793m.c());
            } else {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            q.c(bigContentTitle, false);
            q.b(bigContentTitle, null);
        }
    }

    @Override // D.u
    public final String b() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
