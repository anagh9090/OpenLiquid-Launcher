package A1;

import B1.B0;
import K1.C0064a;
import P4.AbstractC0111t;
import T2.x;
import V1.B;
import V1.C;
import V1.C0133b;
import V1.C0135d;
import V1.y;
import W1.AbstractBinderC0136a;
import W1.s;
import W1.w;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.StrictMode;
import android.os.SystemClock;
import android.security.NetworkSecurityPolicy;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.ads.internal.util.H;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.zabx;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.C0875kl;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.C1218sd;
import com.google.android.gms.internal.ads.Dk;
import com.google.android.gms.internal.ads.Jq;
import com.google.android.gms.internal.ads.M4;
import com.google.android.gms.internal.ads.N7;
import com.google.android.gms.internal.ads.Sq;
import com.google.android.gms.internal.ads.Tv;
import com.google.android.gms.internal.ads.Xs;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import d2.InterfaceC1722a;
import g3.C1771d;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;
import u1.AbstractC2152h;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10k;

    /* renamed from: l, reason: collision with root package name */
    public Object f11l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f12m;

    public /* synthetic */ d(int i6, Object obj, Object obj2) {
        this.f10k = i6;
        this.f11l = obj;
        this.f12m = obj2;
    }

    private final void a() {
        synchronized (((ConstraintTrackingWorker) this.f12m).f6668q) {
            if (((ConstraintTrackingWorker) this.f12m).f6669r) {
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.f12m;
                constraintTrackingWorker.f6670s.j(new Object());
            } else {
                ((ConstraintTrackingWorker) this.f12m).f6670s.l((W2.a) this.f11l);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [V1.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [V1.f, java.lang.Object] */
    private final void b() {
        boolean z5;
        if (((V1.m) this.f12m).f3713l) {
            T1.b bVar = ((B) this.f11l).f3670b;
            if (bVar.f3177l != 0 && bVar.f3178m != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                V1.m mVar = (V1.m) this.f12m;
                ?? r42 = mVar.f7104k;
                Activity a6 = mVar.a();
                PendingIntent pendingIntent = bVar.f3178m;
                w.e(pendingIntent);
                int i6 = ((B) this.f11l).f3669a;
                int i7 = GoogleApiActivity.f7096l;
                Intent intent = new Intent(a6, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i6);
                intent.putExtra("notify_manager", false);
                r42.b(intent, 1);
                return;
            }
            V1.m mVar2 = (V1.m) this.f12m;
            if (mVar2.f3716o.b(bVar.f3177l, mVar2.a(), null) != null) {
                V1.m mVar3 = (V1.m) this.f12m;
                T1.e eVar = mVar3.f3716o;
                Activity a7 = mVar3.a();
                V1.m mVar4 = (V1.m) this.f12m;
                eVar.h(a7, mVar4.f7104k, bVar.f3177l, mVar4);
                return;
            }
            if (bVar.f3177l == 18) {
                V1.m mVar5 = (V1.m) this.f12m;
                T1.e eVar2 = mVar5.f3716o;
                Activity a8 = mVar5.a();
                V1.m mVar6 = (V1.m) this.f12m;
                eVar2.getClass();
                ProgressBar progressBar = new ProgressBar(a8, null, R.attr.progressBarStyleLarge);
                progressBar.setIndeterminate(true);
                progressBar.setVisibility(0);
                AlertDialog.Builder builder = new AlertDialog.Builder(a8);
                builder.setView(progressBar);
                builder.setMessage(W1.p.b(a8, 18));
                builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
                AlertDialog create = builder.create();
                T1.e.f(a8, create, "GooglePlayServicesUpdatingDialog", mVar6);
                V1.m mVar7 = (V1.m) this.f12m;
                T1.e eVar3 = mVar7.f3716o;
                Context applicationContext = mVar7.a().getApplicationContext();
                C c6 = new C(this, create);
                eVar3.getClass();
                IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                intentFilter.addDataScheme("package");
                zabx zabxVar = new zabx(c6);
                applicationContext.registerReceiver(zabxVar, intentFilter);
                zabxVar.f7105a = applicationContext;
                if (!T1.i.b(applicationContext)) {
                    V1.m mVar8 = (V1.m) this.f12m;
                    mVar8.f3714m.set(null);
                    Xs xs = mVar8.f3718q.f3702x;
                    xs.sendMessage(xs.obtainMessage(3));
                    if (create.isShowing()) {
                        create.dismiss();
                    }
                    synchronized (zabxVar) {
                        try {
                            Context context = zabxVar.f7105a;
                            if (context != null) {
                                context.unregisterReceiver(zabxVar);
                            }
                            zabxVar.f7105a = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            }
            V1.m mVar9 = (V1.m) this.f12m;
            int i8 = ((B) this.f11l).f3669a;
            mVar9.f3714m.set(null);
            mVar9.f3718q.h(bVar, i8);
        }
    }

    private final void c() {
        NetworkSecurityPolicy networkSecurityPolicy;
        H h6 = (H) this.f11l;
        Context context = (Context) this.f12m;
        h6.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        try {
            synchronized (h6.f6970a) {
                try {
                    h6.f6974f = sharedPreferences;
                    h6.g = edit;
                    if (Build.VERSION.SDK_INT >= 23) {
                        networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
                        networkSecurityPolicy.isCleartextTrafficPermitted();
                    }
                    h6.f6975h = h6.f6974f.getBoolean("use_https", h6.f6975h);
                    h6.f6988u = h6.f6974f.getBoolean("content_url_opted_out", h6.f6988u);
                    h6.f6976i = h6.f6974f.getString("content_url_hashes", h6.f6976i);
                    h6.f6978k = h6.f6974f.getBoolean("gad_idless", h6.f6978k);
                    h6.f6989v = h6.f6974f.getBoolean("content_vertical_opted_out", h6.f6989v);
                    h6.f6977j = h6.f6974f.getString("content_vertical_hashes", h6.f6977j);
                    h6.f6985r = h6.f6974f.getInt("version_code", h6.f6985r);
                    if (((Boolean) N7.g.t()).booleanValue() && B1.r.f441d.f444c.f14216t) {
                        h6.f6981n = new C1218sd("", 0L);
                    } else {
                        h6.f6981n = new C1218sd(h6.f6974f.getString("app_settings_json", h6.f6981n.e), h6.f6974f.getLong("app_settings_last_update_ms", h6.f6981n.f14100f));
                    }
                    h6.f6982o = h6.f6974f.getLong("app_last_background_time_ms", h6.f6982o);
                    h6.f6984q = h6.f6974f.getInt("request_in_session_count", h6.f6984q);
                    h6.f6983p = h6.f6974f.getLong("first_ad_req_time_ms", h6.f6983p);
                    h6.f6986s = h6.f6974f.getStringSet("never_pool_slots", h6.f6986s);
                    h6.f6990w = h6.f6974f.getString("display_cutout", h6.f6990w);
                    h6.f6967B = h6.f6974f.getInt("app_measurement_npa", h6.f6967B);
                    h6.f6968C = h6.f6974f.getInt("sd_app_measure_npa", h6.f6968C);
                    h6.f6969D = h6.f6974f.getLong("sd_app_measure_npa_ts", h6.f6969D);
                    h6.f6991x = h6.f6974f.getString("inspector_info", h6.f6991x);
                    h6.f6992y = h6.f6974f.getBoolean("linked_device", h6.f6992y);
                    h6.f6993z = h6.f6974f.getString("linked_ad_unit", h6.f6993z);
                    h6.f6966A = h6.f6974f.getString("inspector_ui_storage", h6.f6966A);
                    h6.f6979l = h6.f6974f.getString("IABTCF_TCString", h6.f6979l);
                    h6.f6980m = h6.f6974f.getInt("gad_has_consent_for_cookies", h6.f6980m);
                    try {
                        h6.f6987t = new JSONObject(h6.f6974f.getString("native_advanced_settings", "{}"));
                    } catch (JSONException unused) {
                        E1.k.j(5);
                    }
                    h6.t();
                } finally {
                }
            }
        } catch (Throwable th) {
            r.f67A.g.i("AdSharedPreferenceManagerImpl.initializeOnBackgroundThread", th);
            E.l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v18, types: [com.google.android.gms.internal.ads.w5] */
    @Override // java.lang.Runnable
    public final void run() {
        R4.g gVar;
        Jq jq;
        L3.a aVar;
        W1.j jVar;
        Set set;
        W1.j jVar2 = null;
        boolean z5 = true;
        int i6 = 0;
        switch (this.f10k) {
            case 0:
                r.f67A.f75j.getClass();
                e.w((C0875kl) this.f11l, "cld_r", SystemClock.elapsedRealtime() - ((Long) this.f12m).longValue());
                return;
            case 1:
                B0 b02 = (B0) this.f11l;
                b02.getClass();
                ((AbstractC2152h) b02.f302k).addView((View) d2.b.U2((InterfaceC1722a) this.f12m));
                return;
            case 2:
                ((D.f) this.f11l).f765k = this.f12m;
                return;
            case 3:
                ((Application) this.f11l).unregisterActivityLifecycleCallbacks((D.f) this.f12m);
                return;
            case 4:
                try {
                    Method method = D.g.f774d;
                    Object obj = this.f12m;
                    Object obj2 = this.f11l;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        D.g.e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e) {
                    if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 5:
                ((D1.b) ((D1.h) this.f11l).f865m).f832l.getWindow().setBackgroundDrawable((BitmapDrawable) this.f12m);
                return;
            case 6:
                K0.n nVar = (K0.n) this.f12m;
                try {
                    try {
                        J0.m mVar = (J0.m) ((S0.k) this.f11l).get();
                        if (mVar == null) {
                            J0.n c6 = J0.n.c();
                            int i7 = K0.n.f1853D;
                            String str = nVar.f1861o.f2678c;
                            c6.b(new Throwable[0]);
                        } else {
                            J0.n c7 = J0.n.c();
                            int i8 = K0.n.f1853D;
                            String.format("%s returned a %s result.", nVar.f1861o.f2678c, mVar);
                            c7.a(new Throwable[0]);
                            nVar.f1864r = mVar;
                        }
                    } catch (Throwable th) {
                        nVar.b();
                        throw th;
                    }
                } catch (InterruptedException e4) {
                    e = e4;
                    J0.n c8 = J0.n.c();
                    int i9 = K0.n.f1853D;
                    c8.b(e);
                } catch (CancellationException e6) {
                    J0.n c9 = J0.n.c();
                    int i10 = K0.n.f1853D;
                    c9.d(e6);
                } catch (ExecutionException e7) {
                    e = e7;
                    J0.n c82 = J0.n.c();
                    int i92 = K0.n.f1853D;
                    c82.b(e);
                }
                nVar.b();
                return;
            case 7:
                C0064a c0064a = (C0064a) this.f11l;
                Uri parse = Uri.parse((String) this.f12m);
                try {
                    boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Xa)).booleanValue();
                    WebView webView = c0064a.f1883b;
                    Context context = c0064a.f1882a;
                    if (booleanValue && (jq = c0064a.f1885d) != null) {
                        parse = jq.a(parse, context, webView, null);
                    } else {
                        parse = c0064a.f1884c.a(parse, context, webView, null);
                    }
                } catch (M4 e8) {
                    E1.k.j(3);
                    r.f67A.g.i("TaggingLibraryJsInterface.recordClick", e8);
                }
                c0064a.f1888i.a(parse.toString(), null);
                return;
            case 8:
                K1.g gVar2 = (K1.g) this.f11l;
                gVar2.getClass();
                Dk dk = ((Dk[]) this.f12m)[0];
                if (dk != null) {
                    Tv Q5 = At.Q(dk);
                    Sq sq = gVar2.f1925p;
                    synchronized (sq) {
                        sq.f10243a.addFirst(Q5);
                    }
                    return;
                }
                return;
            case 9:
                G.b bVar = (G.b) ((R0.f) this.f11l).f2873l;
                if (bVar != null) {
                    bVar.j((Typeface) this.f12m);
                    return;
                }
                return;
            case 10:
                ((L.f) this.f11l).a(this.f12m);
                return;
            case 11:
                J0.n c10 = J0.n.c();
                int i11 = L0.a.f2043d;
                Q0.i iVar = (Q0.i) this.f11l;
                c10.a(new Throwable[0]);
                ((L0.a) this.f12m).f2044a.c(iVar);
                return;
            case 12:
                M3.b bVar2 = (M3.b) this.f12m;
                A3.h hVar = bVar2.f2125l;
                M3.c cVar = (M3.c) hVar.f144l;
                cVar.f2131h = false;
                if (!cVar.g) {
                    long j6 = cVar.f2133j;
                    long j7 = bVar2.f2124k;
                    if (j7 == j6 && (aVar = cVar.e) != null) {
                        SearchViewLayout searchViewLayout = aVar.f2058k;
                        M3.h hVar2 = new M3.h(searchViewLayout.f20357m.getApplicationContext(), (ArrayList) this.f11l, searchViewLayout.f20356l);
                        searchViewLayout.f20367w = hVar2;
                        searchViewLayout.f20365u.setAdapter(hVar2);
                        M3.h hVar3 = searchViewLayout.f20367w;
                        hVar3.f2152u = new L3.a(searchViewLayout);
                        hVar3.f2151t = new L3.a(searchViewLayout);
                        hVar3.f2150s = new L3.a(searchViewLayout);
                        hVar3.f2149r = new L3.a(searchViewLayout);
                    }
                    M3.c cVar2 = (M3.c) hVar.f144l;
                    if (j7 != cVar2.f2133j || cVar2.f2132i) {
                        cVar2.f2132i = false;
                        Handler handler = cVar2.f2128c;
                        A3.h hVar4 = cVar2.f2134k;
                        handler.removeCallbacks(hVar4);
                        handler.postDelayed(hVar4, 0L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                R0.j jVar3 = (R0.j) this.f11l;
                try {
                    ((Runnable) this.f12m).run();
                    return;
                } finally {
                    jVar3.b();
                }
            case 14:
                break;
            case 15:
                T2.c cVar3 = (T2.c) this.f12m;
                ((EditText) this.f11l).removeTextChangedListener(((T2.g) cVar3.f3222b).e);
                ((T2.g) cVar3.f3222b).e(true);
                return;
            case 16:
                boolean isPopupShowing = ((AutoCompleteTextView) this.f11l).isPopupShowing();
                T2.k kVar = (T2.k) this.f12m;
                ((T2.p) kVar.f3235l).i(isPopupShowing);
                ((T2.p) kVar.f3235l).f3247l = isPopupShowing;
                return;
            case 17:
                ((AutoCompleteTextView) this.f11l).removeTextChangedListener(((T2.p) ((T2.c) this.f12m).f3222b).e);
                return;
            case 18:
                ((EditText) this.f11l).removeTextChangedListener(((x) ((T2.c) this.f12m).f3222b).e);
                return;
            case 19:
                a();
                return;
            case 20:
                D1.m mVar2 = (D1.m) this.f12m;
                V1.o oVar = (V1.o) ((C0135d) mVar2.f878q).f3698t.get((C0133b) mVar2.f875n);
                if (oVar != null) {
                    T1.b bVar3 = (T1.b) this.f11l;
                    if (bVar3.f3177l == 0) {
                        i6 = 1;
                    }
                    if (i6 != 0) {
                        mVar2.f873l = true;
                        U1.c cVar4 = (U1.c) mVar2.f874m;
                        if (cVar4.l()) {
                            if (mVar2.f873l && (jVar = (W1.j) mVar2.f876o) != null) {
                                cVar4.d(jVar, (Set) mVar2.f877p);
                                return;
                            }
                            return;
                        }
                        try {
                            cVar4.d(null, cVar4.b());
                            return;
                        } catch (SecurityException unused2) {
                            cVar4.c("Failed to get service from broker.");
                            oVar.l(new T1.b(10), null);
                            return;
                        }
                    }
                    oVar.l(bVar3, null);
                    return;
                }
                return;
            case C0898l7.zzm /* 21 */:
                V1.i iVar2 = (V1.i) this.f11l;
                V1.h hVar5 = (V1.h) this.f12m;
                m2.h hVar6 = (m2.h) iVar2.f3707b;
                if (hVar6 != null) {
                    hVar5.n(hVar6);
                    return;
                }
                return;
            case 22:
                q2.e eVar = (q2.e) this.f11l;
                T1.b bVar4 = eVar.f23483l;
                if (bVar4.f3177l != 0) {
                    z5 = false;
                }
                y yVar = (y) this.f12m;
                if (z5) {
                    s sVar = eVar.f23484m;
                    w.e(sVar);
                    T1.b bVar5 = sVar.f3918m;
                    if (bVar5.f3177l == 0) {
                        D1.m mVar3 = yVar.f3758r;
                        IBinder iBinder = sVar.f3917l;
                        if (iBinder != null) {
                            int i12 = AbstractBinderC0136a.f3839l;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof W1.j) {
                                jVar2 = (W1.j) queryLocalInterface;
                            } else {
                                jVar2 = new AbstractC1379w5(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                            }
                        }
                        mVar3.getClass();
                        if (jVar2 != null && (set = yVar.f3755o) != null) {
                            mVar3.f876o = jVar2;
                            mVar3.f877p = set;
                            if (mVar3.f873l) {
                                ((U1.c) mVar3.f874m).d(jVar2, set);
                            }
                        } else {
                            new Exception();
                            mVar3.j(new T1.b(4));
                        }
                    } else {
                        String valueOf = String.valueOf(bVar5);
                        new Exception();
                        "Sign-in succeeded with resolve account failure: ".concat(valueOf);
                        yVar.f3758r.j(bVar5);
                        yVar.f3757q.k();
                        return;
                    }
                } else {
                    yVar.f3758r.j(bVar4);
                }
                yVar.f3757q.k();
                return;
            case 23:
                b();
                return;
            case 24:
                ArrayList arrayList = (ArrayList) this.f11l;
                int size = arrayList.size();
                while (i6 < size) {
                    Object obj3 = arrayList.get(i6);
                    i6++;
                    O0.b bVar6 = (O0.b) obj3;
                    Object obj4 = ((androidx.work.impl.constraints.trackers.d) this.f12m).e;
                    bVar6.f2297b = obj4;
                    bVar6.d(bVar6.f2299d, obj4);
                }
                return;
            case 25:
                c1.c cVar5 = (c1.c) this.f12m;
                if (cVar5.f6711n) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.f11l).run();
                    return;
                } catch (Throwable unused3) {
                    cVar5.f6710m.getClass();
                    Log.isLoggable("GlideExecutor", 6);
                    return;
                }
            case 26:
                c();
                return;
            case 27:
                f5.i Q6 = ((g2.g) this.f11l).Q();
                if (Q6 != null) {
                    ((f5.d) this.f12m).c(Q6);
                    return;
                }
                throw new IllegalStateException("No pending post available");
            case 28:
                g2.e eVar2 = (g2.e) this.f11l;
                Context context2 = (Context) eVar2.f21497l;
                String string = g2.e.L(context2).getString("app_set_id", null);
                long j8 = -1;
                long j9 = g2.e.L((Context) eVar2.f21497l).getLong("app_set_id_last_used_time", -1L);
                if (j9 != -1) {
                    j8 = 33696000000L + j9;
                }
                r2.g gVar3 = (r2.g) this.f12m;
                if (string != null && System.currentTimeMillis() <= j8) {
                    try {
                        g2.e.M(context2);
                    } catch (g2.d e9) {
                        gVar3.a(e9);
                        return;
                    }
                } else {
                    string = UUID.randomUUID().toString();
                    try {
                        if (!context2.getSharedPreferences("app_set_id_storage", 0).edit().putString("app_set_id", string).commit()) {
                            String valueOf2 = String.valueOf(context2.getPackageName());
                            if (valueOf2.length() != 0) {
                                "Failed to store app set ID generated for App ".concat(valueOf2);
                            }
                            throw new Exception("Failed to store the app set ID.");
                        }
                        g2.e.M(context2);
                        if (!context2.getSharedPreferences("app_set_id_storage", 0).edit().putLong("app_set_id_creation_time", System.currentTimeMillis()).commit()) {
                            String valueOf3 = String.valueOf(context2.getPackageName());
                            if (valueOf3.length() != 0) {
                                "Failed to store app set ID creation time for App ".concat(valueOf3);
                            }
                            throw new Exception("Failed to store the app set ID creation time.");
                        }
                    } catch (g2.d e10) {
                        gVar3.a(e10);
                        return;
                    }
                }
                gVar3.b(new Q1.b(string, 1));
                return;
            default:
                ArrayList<AbstractC1584i1> arrayList2 = new ArrayList<>();
                arrayList2.add((AbstractC1584i1) this.f11l);
                C1771d c1771d = (C1771d) this.f12m;
                int size2 = arrayList2.size();
                Launcher launcher = c1771d.f21514l;
                launcher.bindItems(arrayList2, 0, size2, true);
                launcher.getDragLayer().announceForAccessibility(launcher.getResources().getString(com.google.android.renderscript.R.string.item_moved));
                return;
        }
        do {
            try {
                ((Runnable) this.f11l).run();
            } catch (Throwable th2) {
                AbstractC0111t.d(y4.i.f25139k, th2);
            }
            gVar = (R4.g) this.f12m;
            Runnable z6 = gVar.z();
            if (z6 != null) {
                this.f11l = z6;
                i6++;
            } else {
                return;
            }
        } while (i6 < 16);
        S4.k kVar2 = gVar.f2979m;
        kVar2.getClass();
        kVar2.c(gVar, this);
    }

    public /* synthetic */ d(Object obj, Object obj2, int i6, boolean z5) {
        this.f10k = i6;
        this.f12m = obj;
        this.f11l = obj2;
    }

    public d(f5.d dVar) {
        this.f10k = 27;
        this.f12m = dVar;
        this.f11l = new g2.g(20);
    }

    public d(K0.n nVar, S0.k kVar, String str) {
        this.f10k = 6;
        this.f12m = nVar;
        this.f11l = kVar;
    }
}
