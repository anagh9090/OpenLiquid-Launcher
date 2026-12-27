package com.google.android.gms.internal.ads;

import B1.C0035p;
import B1.InterfaceC0005a;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m3.C1956d;

/* renamed from: com.google.android.gms.internal.ads.t9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1251t9 implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public final A1.a f14217k;

    /* renamed from: l, reason: collision with root package name */
    public final C0875kl f14218l;

    /* renamed from: n, reason: collision with root package name */
    public final C1129qb f14220n;

    /* renamed from: o, reason: collision with root package name */
    public final Qm f14221o;

    /* renamed from: p, reason: collision with root package name */
    public final C0521cg f14222p;

    /* renamed from: q, reason: collision with root package name */
    public D1.n f14223q = null;

    /* renamed from: r, reason: collision with root package name */
    public final C0250Ad f14224r = AbstractC0257Bd.f7313f;

    /* renamed from: m, reason: collision with root package name */
    public final E1.m f14219m = new E1.m(null);

    public C1251t9(A1.a aVar, C1129qb c1129qb, Qm qm, C0875kl c0875kl, C0521cg c0521cg) {
        this.f14217k = aVar;
        this.f14220n = c1129qb;
        this.f14221o = qm;
        this.f14218l = c0875kl;
        this.f14222p = c0521cg;
    }

    public static int a(Map map) {
        String str = (String) map.get("o");
        if (str != null) {
            if ("p".equalsIgnoreCase(str)) {
                return 7;
            }
            if ("l".equalsIgnoreCase(str)) {
                return 6;
            }
            if ("c".equalsIgnoreCase(str)) {
                return 14;
            }
            return -1;
        }
        return -1;
    }

    public static Uri b(Context context, L4 l42, Uri uri, View view, Activity activity, Jq jq) {
        if (l42 != null) {
            try {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Xa)).booleanValue() && jq != null) {
                    if (l42.b(uri)) {
                        return jq.a(uri, context, view, activity);
                    }
                } else if (l42.b(uri)) {
                    return l42.a(uri, context, view, activity);
                }
            } catch (M4 unused) {
            } catch (Exception e) {
                A1.r.f67A.g.i("OpenGmsgHandler.maybeAddClickSignalsToUri", e);
            }
        }
        return uri;
    }

    public static Uri c(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") != null) {
                return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
            }
        } catch (UnsupportedOperationException unused) {
            "Error adding click uptime parameter to url: ".concat(String.valueOf(uri.toString()));
            E1.k.f();
        }
        return uri;
    }

    public final void d(Context context, String str, String str2) {
        this.f14221o.a(str);
        C0875kl c0875kl = this.f14218l;
        if (c0875kl != null) {
            Ct.D("dialog_not_shown_reason", str2);
            Vm.G3(context, c0875kl, this.f14221o, str, "dialog_not_shown", Nu.c(1, new Object[]{"dialog_not_shown_reason", str2}, null));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x010c, code lost:
    
        if (com.google.android.gms.internal.ads.K.H(r12, new java.util.ArrayList(), r5) == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x014f, code lost:
    
        r5 = r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(InterfaceC0005a interfaceC0005a, Map map, boolean z5, String str, boolean z6, boolean z7) {
        Uri uri;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo H5;
        boolean z8 = true;
        g(true);
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) interfaceC0005a;
        Context context = interfaceC0306Ie.getContext();
        L4 g02 = interfaceC0306Ie.g0();
        View L5 = interfaceC0306Ie.L();
        Jq S5 = interfaceC0306Ie.S();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str2 = (String) map.get("u");
        Intent intent = null;
        if (!TextUtils.isEmpty(str2)) {
            Uri c6 = c(b(context, g02, Uri.parse(str2), L5, null, S5));
            boolean parseBoolean = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean parseBoolean2 = Boolean.parseBoolean((String) map.get("use_running_process"));
            if (!Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14555Z3)).booleanValue()) {
                    z8 = false;
                }
            }
            if ("http".equalsIgnoreCase(c6.getScheme())) {
                uri = c6.buildUpon().scheme("https").build();
            } else if ("https".equalsIgnoreCase(c6.getScheme())) {
                uri = c6.buildUpon().scheme("http").build();
            } else {
                uri = null;
            }
            ArrayList arrayList = new ArrayList();
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.addFlags(268435456);
            intent2.setData(c6);
            intent2.setAction("android.intent.action.VIEW");
            if (uri != null) {
                intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(268435456);
                intent.setData(uri);
                intent.setAction("android.intent.action.VIEW");
            }
            if (z8) {
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                com.google.android.gms.ads.internal.util.J.D(context, intent2);
                com.google.android.gms.ads.internal.util.J.D(context, intent);
            }
            ResolveInfo H6 = K.H(intent2, arrayList, context);
            if (H6 != null) {
                intent = K.t(intent2, H6);
            } else {
                if (intent != null && (H5 = K.H(intent, new ArrayList(), context)) != null) {
                    intent = K.t(intent2, H5);
                }
                if (!arrayList.isEmpty()) {
                    if (parseBoolean2 && activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                        int size = arrayList.size();
                        int i6 = 0;
                        loop0: while (i6 < size) {
                            ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i6);
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            do {
                                int i7 = i6 + 1;
                                if (it.hasNext()) {
                                }
                            } while (!it.next().processName.equals(resolveInfo.activityInfo.packageName));
                            intent = K.t(intent2, resolveInfo);
                            break loop0;
                        }
                    }
                    if (parseBoolean) {
                        intent = K.t(intent2, (ResolveInfo) arrayList.get(0));
                    }
                }
                intent = intent2;
            }
        }
        if (z5 && this.f14221o != null && intent != null && h(interfaceC0005a, interfaceC0306Ie.getContext(), intent.getData().toString(), str)) {
            return;
        }
        try {
            ((InterfaceC0306Ie) interfaceC0005a).C(new D1.c(intent, this.f14223q), z6, z7);
        } catch (ActivityNotFoundException e) {
            E1.k.h(e.getMessage());
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        W2.a Q5;
        C0521cg c0521cg;
        InterfaceC0005a interfaceC0005a = (InterfaceC0005a) obj;
        String str = (String) map.get("u");
        HashMap hashMap = new HashMap();
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) interfaceC0005a;
        if (interfaceC0306Ie.q() != null) {
            hashMap = interfaceC0306Ie.q().f15985w0;
        }
        String B5 = K.B(str, interfaceC0306Ie.getContext(), true, hashMap);
        String str2 = (String) map.get("a");
        if (str2 == null) {
            E1.k.h("Action missing from an open GMSG.");
            return;
        }
        A1.a aVar = this.f14217k;
        if (aVar != null && !aVar.b()) {
            aVar.a(B5);
            return;
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.d9)).booleanValue() && (c0521cg = this.f14222p) != null && C0521cg.b(B5)) {
            Q5 = c0521cg.a(B5, C0035p.f435f.e);
        } else {
            Q5 = At.Q(B5);
        }
        Q5.a(new Rv(0, Q5, new C1956d(this, map, interfaceC0005a, str2, 4)), this.f14224r);
    }

    public final void g(boolean z5) {
        C1129qb c1129qb = this.f14220n;
        if (c1129qb != null) {
            c1129qb.t(z5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cb, code lost:
    
        if (r2 != false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(InterfaceC0005a interfaceC0005a, Context context, String str, String str2) {
        Context context2;
        String str3;
        boolean z5;
        boolean z6;
        InterfaceC1392wb interfaceC1392wb;
        boolean booleanValue;
        C0290Gb c0290Gb;
        Qm qm = this.f14221o;
        C0875kl c0875kl = this.f14218l;
        if (c0875kl != null) {
            int i6 = Vm.f10707r;
            context2 = context;
            str3 = str2;
            Vm.G3(context2, c0875kl, qm, str3, "offline_open", new HashMap());
        } else {
            context2 = context;
            str3 = str2;
        }
        A1.r rVar = A1.r.f67A;
        if (rVar.g.a(context2)) {
            qm.getClass();
            qm.c(new Qq(qm, this.f14219m, str3, 21, false));
            return false;
        }
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) interfaceC0005a;
        C1539zq q5 = interfaceC0306Ie.q();
        if (q5 != null && (c0290Gb = q5.f15950d0) != null && c0290Gb.f8328a && c0290Gb.f8329b != null && c0290Gb.f8330c) {
            z5 = true;
        } else {
            z5 = false;
        }
        C1161r7 c1161r7 = AbstractC1293u7.H7;
        B1.r rVar2 = B1.r.f441d;
        if (((Boolean) rVar2.f444c.a(c1161r7)).booleanValue() && z5) {
            if (c0875kl != null) {
                int i7 = Vm.f10707r;
                Vm.G3(context2, c0875kl, qm, str3, "onfs", new HashMap());
            }
            return false;
        }
        com.google.android.gms.ads.internal.util.v J2 = com.google.android.gms.ads.internal.util.J.J(context2);
        boolean a6 = new D.z(context2).a();
        boolean y5 = rVar.e.y(context2);
        if (interfaceC0306Ie.P().b() && interfaceC0306Ie.d() == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar2.f444c;
        if (!a6) {
            if (!new D.z(context2).a()) {
                if (Build.VERSION.SDK_INT < 33) {
                    booleanValue = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.C7)).booleanValue();
                } else {
                    booleanValue = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.B7)).booleanValue();
                }
            }
            d(context2, str3, "notifications_disabled");
            return false;
        }
        if (y5) {
            d(context2, str3, "notification_channel_disabled");
            return false;
        }
        if (J2 == null) {
            d(context2, str3, "work_manager_unavailable");
            return false;
        }
        if (z6) {
            d(context2, str3, "ad_no_activity");
            return false;
        }
        if (!((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.z7)).booleanValue()) {
            d(context2, str3, "notification_flow_disabled");
            return false;
        }
        if (interfaceC0306Ie.Z() != null && interfaceC0306Ie.d() != null) {
            Activity d6 = interfaceC0306Ie.d();
            if (d6 != null) {
                Pm pm = new Pm(d6, null, str3, str);
                try {
                    AdOverlayInfoParcel adOverlayInfoParcel = interfaceC0306Ie.Z().f833m;
                    if (adOverlayInfoParcel != null && (interfaceC1392wb = adOverlayInfoParcel.f6931F) != null) {
                        interfaceC1392wb.q0(new d2.b(pm));
                    } else {
                        throw new Exception("noioou");
                    }
                } catch (Exception e) {
                    d(context2, str3, e.getMessage());
                    return false;
                }
            } else {
                throw new NullPointerException("Null activity");
            }
        } else {
            interfaceC0306Ie.L0(str3, str);
        }
        interfaceC0005a.y();
        return true;
    }

    public final void i(int i6) {
        String str;
        C0875kl c0875kl = this.f14218l;
        if (c0875kl == null) {
            return;
        }
        C1049oj a6 = c0875kl.a();
        a6.p("action", "cct_action");
        switch (i6) {
            case 2:
                str = "CONTEXT_NOT_AN_ACTIVITY";
                break;
            case 3:
                str = "CONTEXT_NULL";
                break;
            case 4:
                str = "CCT_NOT_SUPPORTED";
                break;
            case 5:
                str = "CCT_READY_TO_OPEN";
                break;
            case 6:
                str = "ACTIVITY_NOT_FOUND";
                break;
            case 7:
                str = "EMPTY_URL";
                break;
            case 8:
                str = "UNKNOWN";
                break;
            default:
                str = "WRONG_EXP_SETUP";
                break;
        }
        a6.p("cct_open_status", str);
        a6.q();
    }
}
