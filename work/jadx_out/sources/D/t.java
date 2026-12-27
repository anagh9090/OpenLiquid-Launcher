package D;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import m3.C1956d;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final Context f796a;
    public CharSequence e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f800f;
    public PendingIntent g;

    /* renamed from: h, reason: collision with root package name */
    public IconCompat f801h;

    /* renamed from: i, reason: collision with root package name */
    public int f802i;

    /* renamed from: k, reason: collision with root package name */
    public u f804k;

    /* renamed from: m, reason: collision with root package name */
    public Bundle f806m;

    /* renamed from: n, reason: collision with root package name */
    public String f807n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f808o;

    /* renamed from: p, reason: collision with root package name */
    public final Notification f809p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f810q;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f797b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f798c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f799d = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final boolean f803j = true;

    /* renamed from: l, reason: collision with root package name */
    public boolean f805l = false;

    public t(Context context, String str) {
        Notification notification = new Notification();
        this.f809p = notification;
        this.f796a = context;
        this.f807n = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f802i = 0;
        this.f810q = new ArrayList();
        this.f808o = true;
    }

    public static CharSequence b(String str) {
        if (str == null) {
            return str;
        }
        if (str.length() > 5120) {
            return str.subSequence(0, 5120);
        }
        return str;
    }

    public final Notification a() {
        Notification build;
        Bundle bundle;
        C1956d c1956d = new C1956d(this);
        t tVar = (t) c1956d.f22834n;
        u uVar = tVar.f804k;
        if (uVar != null) {
            uVar.a(c1956d);
        }
        int i6 = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) c1956d.f22833m;
        if (i6 >= 26) {
            build = builder.build();
        } else if (i6 >= 24) {
            build = builder.build();
        } else {
            builder.setExtras((Bundle) c1956d.f22835o);
            build = builder.build();
        }
        if (uVar != null) {
            tVar.f804k.getClass();
        }
        if (uVar != null && (bundle = build.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", uVar.b());
        }
        return build;
    }

    public final void c(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT < 27) {
            Resources resources = this.f796a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
            }
        }
        PorterDuff.Mode mode = IconCompat.f5893k;
        bitmap.getClass();
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f5895b = bitmap;
        this.f801h = iconCompat;
    }

    public final void d(u uVar) {
        if (this.f804k != uVar) {
            this.f804k = uVar;
            if (((t) uVar.f811k) != this) {
                uVar.f811k = this;
                d(uVar);
            }
        }
    }
}
