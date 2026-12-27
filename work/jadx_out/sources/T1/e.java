package T1;

import D.t;
import W1.w;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.fragment.app.B;
import androidx.fragment.app.C0184a;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.api.GoogleApiActivity;

/* loaded from: classes.dex */
public final class e extends f {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f3186c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final e f3187d = new Object();

    public static AlertDialog e(Activity activity, int i6, W1.q qVar, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        AlertDialog.Builder builder = null;
        if (i6 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        if ("Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(activity, 5);
        }
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(W1.p.b(activity, i6));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    string = resources.getString(R.string.ok);
                } else {
                    string = resources.getString(com.google.android.renderscript.R.string.common_google_play_services_enable_button);
                }
            } else {
                string = resources.getString(com.google.android.renderscript.R.string.common_google_play_services_update_button);
            }
        } else {
            string = resources.getString(com.google.android.renderscript.R.string.common_google_play_services_install_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, qVar);
        }
        String c6 = W1.p.c(activity, i6);
        if (c6 != null) {
            builder.setTitle(c6);
        }
        new IllegalArgumentException();
        return builder.create();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T1.c, android.app.DialogFragment] */
    public static void f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                B B5 = ((FragmentActivity) activity).B();
                k kVar = new k();
                w.f(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                kVar.f3197q0 = alertDialog;
                if (onCancelListener != null) {
                    kVar.f3198r0 = onCancelListener;
                }
                kVar.f6156n0 = false;
                kVar.f6157o0 = true;
                B5.getClass();
                C0184a c0184a = new C0184a(B5);
                c0184a.e(0, kVar, str, 1);
                c0184a.d(false);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        w.f(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragment.f3180k = alertDialog;
        if (onCancelListener != null) {
            dialogFragment.f3181l = onCancelListener;
        }
        dialogFragment.show(fragmentManager, str);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i6, GoogleApiActivity googleApiActivity2) {
        AlertDialog e = e(googleApiActivity, i6, new W1.q(super.b(i6, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (e == null) {
            return;
        }
        f(googleApiActivity, e, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [D.s, java.lang.Object, D.u] */
    public final void g(Context context, int i6, PendingIntent pendingIntent) {
        String c6;
        String d6;
        int i7;
        NotificationChannel notificationChannel;
        CharSequence name;
        new IllegalArgumentException();
        if (i6 == 18) {
            new l(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            return;
        }
        if (i6 == 6) {
            c6 = W1.p.e(context, "common_google_play_services_resolution_required_title");
        } else {
            c6 = W1.p.c(context, i6);
        }
        if (c6 == null) {
            c6 = context.getResources().getString(com.google.android.renderscript.R.string.common_google_play_services_notification_ticker);
        }
        if (i6 != 6 && i6 != 19) {
            d6 = W1.p.b(context, i6);
        } else {
            d6 = W1.p.d(context, "common_google_play_services_resolution_required_text", W1.p.a(context));
        }
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        w.e(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        t tVar = new t(context, null);
        tVar.f805l = true;
        tVar.f809p.flags |= 16;
        tVar.e = t.b(c6);
        ?? obj = new Object();
        obj.f795l = t.b(d6);
        tVar.d(obj);
        PackageManager packageManager = context.getPackageManager();
        if (a2.b.f4606b == null) {
            a2.b.f4606b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (a2.b.f4606b.booleanValue()) {
            tVar.f809p.icon = context.getApplicationInfo().icon;
            tVar.f802i = 2;
            if (a2.b.h(context)) {
                tVar.f797b.add(new D.o(resources.getString(com.google.android.renderscript.R.string.common_open_on_phone), pendingIntent));
            } else {
                tVar.g = pendingIntent;
            }
        } else {
            tVar.f809p.icon = R.drawable.stat_sys_warning;
            tVar.f809p.tickerText = t.b(resources.getString(com.google.android.renderscript.R.string.common_google_play_services_notification_ticker));
            tVar.f809p.when = System.currentTimeMillis();
            tVar.g = pendingIntent;
            tVar.f800f = t.b(d6);
        }
        if (a2.b.e()) {
            if (a2.b.e()) {
                synchronized (f3186c) {
                }
                notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(com.google.android.renderscript.R.string.common_google_play_services_notification_channel_name);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(D.l.c(string));
                } else {
                    name = notificationChannel.getName();
                    if (!string.contentEquals(name)) {
                        notificationChannel.setName(string);
                        notificationManager.createNotificationChannel(notificationChannel);
                    }
                }
                tVar.f807n = "com.google.android.gms.availability";
            } else {
                throw new IllegalStateException();
            }
        }
        Notification a6 = tVar.a();
        if (i6 != 1 && i6 != 2 && i6 != 3) {
            i7 = 39789;
        } else {
            i.f3192a.set(false);
            i7 = 10436;
        }
        notificationManager.notify(i7, a6);
    }

    public final void h(Activity activity, V1.f fVar, int i6, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e = e(activity, i6, new W1.q(super.b(i6, activity, "d"), fVar, 1), onCancelListener);
        if (e == null) {
            return;
        }
        f(activity, e, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
