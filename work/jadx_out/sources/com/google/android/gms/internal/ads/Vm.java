package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.renderscript.R;
import d2.InterfaceC1722a;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class Vm extends AbstractBinderC1423x5 implements InterfaceC1392wb {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f10707r = 0;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f10708k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f10709l;

    /* renamed from: m, reason: collision with root package name */
    public final C0875kl f10710m;

    /* renamed from: n, reason: collision with root package name */
    public final E1.m f10711n;

    /* renamed from: o, reason: collision with root package name */
    public final Qm f10712o;

    /* renamed from: p, reason: collision with root package name */
    public String f10713p;

    /* renamed from: q, reason: collision with root package name */
    public String f10714q;

    public Vm(Context context, Qm qm, E1.m mVar, C0875kl c0875kl) {
        super("com.google.android.gms.ads.internal.offline.IOfflineUtils");
        this.f10708k = new HashMap();
        this.f10709l = context;
        this.f10710m = c0875kl;
        this.f10711n = mVar;
        this.f10712o = qm;
    }

    public static void G3(Context context, C0875kl c0875kl, Qm qm, String str, String str2, Map map) {
        String str3;
        String str4;
        A1.r rVar = A1.r.f67A;
        if (true != rVar.g.a(context)) {
            str3 = "offline";
        } else {
            str3 = "online";
        }
        if (c0875kl != null) {
            C1049oj a6 = c0875kl.a();
            a6.p("gqi", str);
            a6.p("action", str2);
            a6.p("device_connectivity", str3);
            rVar.f75j.getClass();
            a6.p("event_timestamp", String.valueOf(System.currentTimeMillis()));
            for (Map.Entry entry : map.entrySet()) {
                a6.p((String) entry.getKey(), (String) entry.getValue());
            }
            C1007nl c1007nl = ((C0875kl) a6.f13420m).f12833a;
            str4 = c1007nl.f13293f.a((ConcurrentHashMap) a6.f13419l);
        } else {
            str4 = "";
        }
        String str5 = str4;
        A1.r.f67A.f75j.getClass();
        P3.h hVar = new P3.h(System.currentTimeMillis(), str, str5, 2);
        qm.getClass();
        qm.c(new C0339Ob(24, qm, hVar));
    }

    public static final PendingIntent I3(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str3);
        if (Build.VERSION.SDK_INT >= 29 && str.equals("offline_notification_clicked")) {
            intent.setClassName(context, "com.google.android.gms.ads.NotificationHandlerActivity");
            return PendingIntent.getActivity(context, 0, AbstractC0621et.a(201326592, intent), 201326592);
        }
        intent.setClassName(context, "com.google.android.gms.ads.AdService");
        int i6 = AbstractC0621et.f12063a | 1073741824;
        return PendingIntent.getService(context, 0, AbstractC0621et.a(i6, intent), i6);
    }

    public static String J3(int i6, String str) {
        Resources b2 = A1.r.f67A.g.b();
        if (b2 == null) {
            return str;
        }
        return b2.getString(i6);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 1:
                Intent intent = (Intent) AbstractC1467y5.a(parcel, Intent.CREATOR);
                AbstractC1467y5.b(parcel);
                l0(intent);
                break;
            case 2:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                AbstractC1467y5.b(parcel);
                O2(A22, new C1.a(readString, readString2, ""));
                break;
            case 3:
                g();
                break;
            case 4:
                InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                q0(A23);
                break;
            case 5:
                String[] createStringArray = parcel.createStringArray();
                int[] createIntArray = parcel.createIntArray();
                InterfaceC1722a A24 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                g2(createStringArray, createIntArray, A24);
                break;
            case 6:
                InterfaceC1722a A25 = d2.b.A2(parcel.readStrongBinder());
                C1.a aVar = (C1.a) AbstractC1467y5.a(parcel, C1.a.CREATOR);
                AbstractC1467y5.b(parcel);
                O2(A25, aVar);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    public final void H3(String str, Gj gj) {
        String str2;
        String str3 = "";
        if (!TextUtils.isEmpty(gj.W())) {
            str2 = gj.W();
        } else if (gj.b() == null) {
            str2 = "";
        } else {
            str2 = gj.b();
        }
        InterfaceC1470y8 M5 = gj.M();
        if (M5 != null) {
            try {
                str3 = M5.a().toString();
            } catch (RemoteException unused) {
            }
        }
        InterfaceC1470y8 N5 = gj.N();
        Drawable drawable = null;
        if (N5 != null) {
            try {
                InterfaceC1722a c6 = N5.c();
                if (c6 != null) {
                    drawable = (Drawable) d2.b.U2(c6);
                }
            } catch (RemoteException unused2) {
            }
        }
        this.f10708k.put(str, new Om(str2, str3, drawable));
    }

    public final void K3(String str, String str2, Map map) {
        G3(this.f10709l, this.f10710m, this.f10712o, str, str2, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L3() {
        boolean z5;
        String str;
        Context context = this.f10709l;
        try {
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            com.google.android.gms.ads.internal.util.v J2 = com.google.android.gms.ads.internal.util.J.J(context);
            d2.b bVar = new d2.b(context);
            String str2 = this.f10714q;
            String str3 = this.f10713p;
            Om om = (Om) this.f10708k.get(str3);
            if (om == null) {
                str = "";
            } else {
                str = om.f9640b;
            }
            z5 = J2.zzg(bVar, new C1.a(str2, str3, str));
            if (!z5) {
                try {
                    z5 = J2.zzf(new d2.b(context), this.f10714q, this.f10713p);
                } catch (RemoteException unused) {
                    E1.k.f();
                    if (z5) {
                    }
                }
            }
        } catch (RemoteException unused2) {
            z5 = false;
        }
        if (z5) {
            this.f10712o.a(this.f10713p);
            K3(this.f10713p, "offline_notification_worker_not_scheduled", Nu.f9516q);
        }
    }

    public final void M3(Activity activity, D1.b bVar) {
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        if (!new D.z(activity).a()) {
            int i6 = Build.VERSION.SDK_INT;
            Nu nu = Nu.f9516q;
            if (i6 >= 33) {
                activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 12345);
                K3(this.f10713p, "asnpdi", nu);
                return;
            } else {
                AlertDialog.Builder i7 = com.google.android.gms.ads.internal.util.J.i(activity);
                i7.setTitle(J3(R.string.notifications_permission_title, "Allow app to send you notifications?")).setPositiveButton(J3(R.string.notifications_permission_confirm, "Allow"), new Rm(this, activity, bVar, 0)).setNegativeButton(J3(R.string.notifications_permission_decline, "Don't allow"), new Sm(0, this, bVar)).setOnCancelListener(new Tm(this, bVar, 0));
                i7.create().show();
                K3(this.f10713p, "rtsdi", nu);
                return;
            }
        }
        L3();
        N3(activity, bVar);
    }

    public final void N3(Activity activity, D1.b bVar) {
        XmlResourceParser layout;
        String str;
        AlertDialog create;
        A1.r rVar = A1.r.f67A;
        com.google.android.gms.ads.internal.util.J j6 = rVar.f70c;
        AlertDialog.Builder onCancelListener = com.google.android.gms.ads.internal.util.J.i(activity).setOnCancelListener(new DialogInterfaceOnCancelListenerC0279Ee(2, bVar));
        Resources b2 = rVar.g.b();
        Drawable drawable = null;
        if (b2 == null) {
            layout = null;
        } else {
            layout = b2.getLayout(R.layout.offline_ads_dialog);
        }
        if (layout == null) {
            onCancelListener.setMessage(J3(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            create = onCancelListener.create();
        } else {
            View inflate = activity.getLayoutInflater().inflate(layout, (ViewGroup) null);
            onCancelListener.setView(inflate);
            HashMap hashMap = this.f10708k;
            Om om = (Om) hashMap.get(this.f10713p);
            if (om == null) {
                str = "";
            } else {
                str = om.f9639a;
            }
            if (!str.isEmpty()) {
                TextView textView = (TextView) inflate.findViewById(R.id.offline_dialog_advertiser_name);
                textView.setVisibility(0);
                textView.setText(str);
            }
            Om om2 = (Om) hashMap.get(this.f10713p);
            if (om2 != null) {
                drawable = om2.f9641c;
            }
            if (drawable != null) {
                ((ImageView) inflate.findViewById(R.id.offline_dialog_image)).setImageDrawable(drawable);
            }
            create = onCancelListener.create();
            create.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        create.show();
        Timer timer = new Timer();
        timer.schedule(new Um(create, timer, bVar), 3000L);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:1|(1:3)(1:32)|4|(1:6)(1:31)|7|(2:9|(9:11|12|(2:24|25)|14|15|16|17|18|19))|30|(0)|14|15|16|17|18|19) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00eb, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ec, code lost:
    
        r12.put("notification_not_shown_reason", r11.getMessage());
        r11 = "offline_notification_failed";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v12, types: [D.r, java.lang.Object, D.u] */
    @Override // com.google.android.gms.internal.ads.InterfaceC1392wb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O2(InterfaceC1722a interfaceC1722a, C1.a aVar) {
        String str;
        Bitmap bitmap;
        Context context = (Context) d2.b.U2(interfaceC1722a);
        String str2 = aVar.f734k;
        Om om = (Om) this.f10708k.get(this.f10713p);
        if (om == null) {
            str = "";
        } else {
            str = om.f9639a;
        }
        A1.r.f67A.e.x(context);
        String str3 = aVar.f735l;
        PendingIntent I32 = I3(context, "offline_notification_clicked", str3, str2);
        PendingIntent I33 = I3(context, "offline_notification_dismissed", str3, str2);
        D.t tVar = new D.t(context, "offline_notification_channel");
        Notification notification = tVar.f809p;
        if (!str.isEmpty()) {
            tVar.e = D.t.b(String.format(J3(R.string.offline_notification_title_with_advertiser, "You are back online! Continue learning about %s"), str));
        } else {
            tVar.e = D.t.b(J3(R.string.offline_notification_title, "You are back online! Let's pick up where we left off"));
        }
        notification.flags |= 16;
        notification.deleteIntent = I33;
        tVar.g = I32;
        notification.icon = context.getApplicationInfo().icon;
        C1161r7 c1161r7 = AbstractC1293u7.E7;
        B1.r rVar = B1.r.f441d;
        tVar.f802i = ((Integer) rVar.f444c.a(c1161r7)).intValue();
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.G7)).booleanValue()) {
            String str4 = aVar.f736m;
            if (!str4.isEmpty()) {
                try {
                    bitmap = BitmapFactory.decodeStream(new URL(str4).openConnection().getInputStream());
                } catch (IOException unused) {
                }
                if (bitmap != null) {
                    try {
                        tVar.c(bitmap);
                        ?? obj = new Object();
                        IconCompat iconCompat = new IconCompat(1);
                        iconCompat.f5895b = bitmap;
                        obj.f792l = iconCompat;
                        obj.f793m = null;
                        obj.f794n = true;
                        tVar.d(obj);
                    } catch (Resources.NotFoundException unused2) {
                    }
                }
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                HashMap hashMap = new HashMap();
                notificationManager.notify(str3, 54321, tVar.a());
                String str5 = "offline_notification_impression";
                K3(str3, str5, hashMap);
            }
        }
        bitmap = null;
        if (bitmap != null) {
        }
        NotificationManager notificationManager2 = (NotificationManager) context.getSystemService("notification");
        HashMap hashMap2 = new HashMap();
        notificationManager2.notify(str3, 54321, tVar.a());
        String str52 = "offline_notification_impression";
        K3(str3, str52, hashMap2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1392wb
    public final void g() {
        this.f10712o.c(new Yi(10, this.f10711n));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1392wb
    public final void g2(String[] strArr, int[] iArr, InterfaceC1722a interfaceC1722a) {
        for (int i6 = 0; i6 < strArr.length; i6++) {
            if (strArr[i6].equals("android.permission.POST_NOTIFICATIONS")) {
                Pm pm = (Pm) d2.b.U2(interfaceC1722a);
                Activity activity = pm.f9770a;
                HashMap hashMap = new HashMap();
                int i7 = iArr[i6];
                D1.b bVar = pm.f9771b;
                if (i7 == 0) {
                    hashMap.put("dialog_action", "confirm");
                    L3();
                    N3(activity, bVar);
                } else {
                    hashMap.put("dialog_action", "dismiss");
                    if (bVar != null) {
                        bVar.b();
                    }
                }
                K3(this.f10713p, "asnpdc", hashMap);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1392wb
    public final void l0(Intent intent) {
        Qm qm = this.f10712o;
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
            String stringExtra2 = intent.getStringExtra("gws_query_id");
            String stringExtra3 = intent.getStringExtra("uri");
            C1394wd c1394wd = A1.r.f67A.g;
            Context context = this.f10709l;
            boolean a6 = c1394wd.a(context);
            HashMap hashMap = new HashMap();
            char c6 = 2;
            if (stringExtra.equals("offline_notification_clicked")) {
                hashMap.put("offline_notification_action", "offline_notification_clicked");
                if (true == a6) {
                    c6 = 1;
                }
                hashMap.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                hashMap.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                try {
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                    if (launchIntentForPackage == null) {
                        launchIntentForPackage = new Intent("android.intent.action.VIEW");
                        launchIntentForPackage.setData(Uri.parse(stringExtra3));
                    }
                    launchIntentForPackage.addFlags(268435456);
                    context.startActivity(launchIntentForPackage);
                    hashMap.put("olaa", "olas");
                } catch (ActivityNotFoundException unused) {
                    hashMap.put("olaa", "olaf");
                }
            } else {
                hashMap.put("offline_notification_action", "offline_notification_dismissed");
            }
            K3(stringExtra2, "offline_notification_action", hashMap);
            try {
                SQLiteDatabase writableDatabase = qm.getWritableDatabase();
                if (c6 == 1) {
                    qm.f9884l.execute(new RunnableC1022o(writableDatabase, stringExtra2, this.f10711n, 5));
                } else {
                    writableDatabase.delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{stringExtra2, Integer.toString(0)});
                }
            } catch (SQLiteException e) {
                E1.k.e("Failed to get writable offline buffering database: ".concat(e.toString()));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1392wb
    public final void q0(InterfaceC1722a interfaceC1722a) {
        Pm pm = (Pm) d2.b.U2(interfaceC1722a);
        Activity activity = pm.f9770a;
        this.f10713p = pm.f9772c;
        this.f10714q = pm.f9773d;
        boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.D7)).booleanValue();
        D1.b bVar = pm.f9771b;
        if (!booleanValue) {
            K3(this.f10713p, "dialog_impression", Nu.f9516q);
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            AlertDialog.Builder i6 = com.google.android.gms.ads.internal.util.J.i(activity);
            i6.setTitle(J3(R.string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(J3(R.string.offline_opt_in_message, "We'll send you a notification with a link to the advertiser site.")).setPositiveButton(J3(R.string.offline_opt_in_confirm, "OK"), new Rm(this, activity, bVar, 1)).setNegativeButton(J3(R.string.offline_opt_in_decline, "No thanks"), new Sm(1, this, bVar)).setOnCancelListener(new Tm(this, bVar, 1));
            i6.create().show();
            return;
        }
        M3(activity, bVar);
    }
}
