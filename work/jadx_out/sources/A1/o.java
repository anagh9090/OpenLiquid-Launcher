package A1;

import android.net.Uri;
import android.os.AsyncTask;
import android.webkit.WebView;
import androidx.core.app.JobIntentService;
import com.google.android.gms.internal.ads.I7;
import com.google.android.gms.internal.ads.L4;
import com.google.android.gms.internal.ads.M4;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.LauncherIOSApplication;
import com.luutinhit.launcherios.activity.EditWidgetActivity;
import com.luutinhit.launcherios.activity.RunnableC1686i;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import o2.AbstractC1984a;
import r0.C2084s;

/* loaded from: classes.dex */
public final class o extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f51b;

    public /* synthetic */ o(int i6, Object obj) {
        this.f50a = i6;
        this.f51b = obj;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        D.k kVar;
        int i6 = 2;
        int i7 = 1;
        switch (this.f50a) {
            case 0:
                q qVar = (q) this.f51b;
                try {
                    qVar.f65r = (L4) qVar.f60m.get(1000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException | ExecutionException unused) {
                    E1.k.j(5);
                } catch (TimeoutException unused2) {
                    E1.k.j(5);
                }
                qVar.getClass();
                Uri.Builder builder = new Uri.Builder();
                builder.scheme("https://").appendEncodedPath((String) I7.f8712d.t());
                p pVar = qVar.f62o;
                builder.appendQueryParameter("query", (String) pVar.f53l);
                builder.appendQueryParameter("pubId", (String) pVar.f52k);
                builder.appendQueryParameter("mappver", (String) pVar.f56o);
                TreeMap treeMap = (TreeMap) pVar.f57p;
                for (String str : treeMap.keySet()) {
                    builder.appendQueryParameter(str, (String) treeMap.get(str));
                }
                Uri build = builder.build();
                L4 l42 = qVar.f65r;
                if (l42 != null) {
                    try {
                        build = L4.d(build, l42.f9146b.e(qVar.f61n));
                    } catch (M4 unused3) {
                        E1.k.j(5);
                    }
                }
                return Up.o(qVar.u(), "#", build.getEncodedQuery());
            case 1:
                while (true) {
                    JobIntentService jobIntentService = (JobIntentService) this.f51b;
                    D.n nVar = jobIntentService.f5876k;
                    if (nVar != null) {
                        kVar = nVar.a();
                    } else {
                        synchronized (jobIntentService.f5880o) {
                            try {
                                if (jobIntentService.f5880o.size() > 0) {
                                    kVar = (D.k) jobIntentService.f5880o.remove(0);
                                } else {
                                    kVar = null;
                                }
                            } finally {
                            }
                        }
                    }
                    if (kVar == null) {
                        return null;
                    }
                    JobIntentService jobIntentService2 = (JobIntentService) this.f51b;
                    kVar.getIntent();
                    jobIntentService2.b();
                    kVar.a();
                }
            case 2:
                int i8 = EditWidgetActivity.f19730c0;
                EditWidgetActivity editWidgetActivity = (EditWidgetActivity) this.f51b;
                try {
                    if (editWidgetActivity.f19741U == null) {
                        editWidgetActivity.f19741U = new ArrayList();
                    }
                    editWidgetActivity.f19741U.clear();
                    int dimensionPixelSize = editWidgetActivity.getResources().getDimensionPixelSize(R.dimen.item_hidden_app_size);
                    float f6 = dimensionPixelSize / 4.0f;
                    editWidgetActivity.f19741U.add(new E3.h(0, editWidgetActivity.getString(R.string.weather), "widget_weather", f3.l(editWidgetActivity, R.mipmap.ic_weather, dimensionPixelSize, dimensionPixelSize, f6)));
                    editWidgetActivity.f19741U.add(new E3.h(1, editWidgetActivity.getString(R.string.favorites), "widget_favorite", f3.l(editWidgetActivity, R.drawable.favorite_icon, dimensionPixelSize, dimensionPixelSize, f6)));
                    editWidgetActivity.f19741U.add(new E3.h(2, editWidgetActivity.getString(R.string.suggestions), "widget_suggestion", f3.l(editWidgetActivity, R.drawable.siri_icon, dimensionPixelSize, dimensionPixelSize, f6)));
                    editWidgetActivity.f19741U.add(new E3.h(3, editWidgetActivity.getString(R.string.calendar), "widget_calendar", f3.l(editWidgetActivity, R.drawable.calendar_icon, dimensionPixelSize, dimensionPixelSize, f6)));
                    editWidgetActivity.f19741U.add(new E3.h(4, editWidgetActivity.getString(R.string.clock), "widget_clock", f3.l(editWidgetActivity, R.drawable.clock_icon, dimensionPixelSize, dimensionPixelSize, f6)));
                    editWidgetActivity.f19741U.add(new E3.h(4, editWidgetActivity.getString(R.string.battery), "widget_battery", f3.l(editWidgetActivity, R.drawable.battery_icon, dimensionPixelSize, dimensionPixelSize, f6)));
                    ArrayList arrayList = editWidgetActivity.f19741U;
                    if (arrayList == null || arrayList.isEmpty()) {
                        editWidgetActivity.runOnUiThread(new RunnableC1686i(editWidgetActivity, i7));
                    }
                    try {
                        editWidgetActivity.M();
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                    return editWidgetActivity.f19741U;
                } catch (Throwable unused4) {
                    editWidgetActivity.runOnUiThread(new RunnableC1686i(editWidgetActivity, i6));
                    return null;
                }
            default:
                try {
                    AbstractC1984a.a((LauncherIOSApplication) this.f51b);
                    return 0;
                } catch (T1.g e) {
                    return Integer.valueOf(e.f3190k);
                } catch (T1.h e4) {
                    return Integer.valueOf(e4.f3191k);
                }
        }
    }

    @Override // android.os.AsyncTask
    public void onCancelled(Object obj) {
        switch (this.f50a) {
            case 1:
                ((JobIntentService) this.f51b).c();
                return;
            default:
                super.onCancelled(obj);
                return;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        switch (this.f50a) {
            case 0:
                String str = (String) obj;
                WebView webView = ((q) this.f51b).f63p;
                if (webView != null && str != null) {
                    webView.loadUrl(str);
                    return;
                }
                return;
            case 1:
                ((JobIntentService) this.f51b).c();
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                EditWidgetActivity editWidgetActivity = (EditWidgetActivity) this.f51b;
                try {
                    boolean F4 = com.bumptech.glide.d.F(editWidgetActivity);
                    E3.n nVar = new E3.n(editWidgetActivity, editWidgetActivity.f19742V, true);
                    editWidgetActivity.f19744X = nVar;
                    nVar.u(F4);
                    editWidgetActivity.f19737Q.setAdapter(editWidgetActivity.f19744X);
                    editWidgetActivity.f19744X.f1154s = editWidgetActivity;
                    E3.k kVar = new E3.k(arrayList);
                    editWidgetActivity.f19743W = kVar;
                    kVar.v(F4);
                    editWidgetActivity.f19736P.setAdapter(editWidgetActivity.f19743W);
                    editWidgetActivity.f19743W.f1136q = editWidgetActivity;
                    C2084s c2084s = new C2084s(new F3.a(editWidgetActivity.f19744X, editWidgetActivity, 1));
                    editWidgetActivity.f19734N = c2084s;
                    c2084s.i(editWidgetActivity.f19737Q);
                    new C2084s(new F3.a(editWidgetActivity.f19743W, editWidgetActivity, 0)).i(editWidgetActivity.f19736P);
                    editWidgetActivity.f19738R.setVisibility(8);
                    editWidgetActivity.f19739S.clearAnimation();
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            default:
                Integer num = (Integer) obj;
                if (num.intValue() != 0) {
                    AbstractC1984a.f23309a.b(num.intValue(), (LauncherIOSApplication) this.f51b, "pi");
                    return;
                }
                return;
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        switch (this.f50a) {
            case 2:
                super.onPreExecute();
                EditWidgetActivity editWidgetActivity = (EditWidgetActivity) this.f51b;
                editWidgetActivity.f19738R.setVisibility(0);
                editWidgetActivity.f19739S.startAnimation(editWidgetActivity.f19740T);
                editWidgetActivity.f19731K.postDelayed(new RunnableC1686i(editWidgetActivity, 3), 6000L);
                return;
            default:
                super.onPreExecute();
                return;
        }
    }

    public o(LauncherIOSApplication launcherIOSApplication, com.bumptech.glide.manager.d dVar) {
        this.f50a = 3;
        this.f51b = launcherIOSApplication;
    }
}
