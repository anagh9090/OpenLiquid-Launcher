package K1;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC0419a8;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.C1007nl;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.Jq;
import com.google.android.gms.internal.ads.L4;
import com.google.android.gms.internal.ads.Nr;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import u1.C2148d;

/* renamed from: K1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0064a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1882a;

    /* renamed from: b, reason: collision with root package name */
    public final WebView f1883b;

    /* renamed from: c, reason: collision with root package name */
    public final L4 f1884c;

    /* renamed from: d, reason: collision with root package name */
    public final Jq f1885d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final C1007nl f1886f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final C0250Ad f1887h = AbstractC0257Bd.e;

    /* renamed from: i, reason: collision with root package name */
    public final Nr f1888i;

    /* renamed from: j, reason: collision with root package name */
    public final s f1889j;

    public C0064a(WebView webView, L4 l42, C1007nl c1007nl, Nr nr, Jq jq, s sVar) {
        this.f1883b = webView;
        Context context = webView.getContext();
        this.f1882a = context;
        this.f1884c = l42;
        this.f1886f = c1007nl;
        AbstractC1293u7.a(context);
        C1161r7 c1161r7 = AbstractC1293u7.G8;
        B1.r rVar = B1.r.f441d;
        this.e = ((Integer) rVar.f444c.a(c1161r7)).intValue();
        this.g = ((Boolean) rVar.f444c.a(AbstractC1293u7.H8)).booleanValue();
        this.f1888i = nr;
        this.f1885d = jq;
        this.f1889j = sVar;
    }

    @JavascriptInterface
    @TargetApi(C0898l7.zzm)
    public String getClickSignals(String str) {
        try {
            A1.r rVar = A1.r.f67A;
            rVar.f75j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            String g = this.f1884c.f9146b.g(this.f1882a, str, this.f1883b);
            if (this.g) {
                rVar.f75j.getClass();
                com.bumptech.glide.d.o0(this.f1886f, "csg", new Pair("clat", String.valueOf(System.currentTimeMillis() - currentTimeMillis)));
                return g;
            }
            return g;
        } catch (RuntimeException e) {
            E1.k.f();
            A1.r.f67A.g.i("TaggingLibraryJsInterface.getClickSignals", e);
            return "";
        }
    }

    @JavascriptInterface
    @TargetApi(C0898l7.zzm)
    public String getClickSignalsWithTimeout(String str, int i6) {
        if (i6 <= 0) {
            E1.k.e("Invalid timeout for getting click signals. Timeout=" + i6);
            return "";
        }
        try {
            return (String) AbstractC0257Bd.f7309a.c(new p(0, this, str)).get(Math.min(i6, this.e), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            E1.k.f();
            A1.r.f67A.g.i("TaggingLibraryJsInterface.getClickSignalsWithTimeout", e);
            if (!(e instanceof TimeoutException)) {
                return "";
            }
            return "17";
        }
    }

    @JavascriptInterface
    @TargetApi(C0898l7.zzm)
    public String getQueryInfo() {
        J j6 = A1.r.f67A.f70c;
        String uuid = UUID.randomUUID().toString();
        Bundle bundle = new Bundle();
        bundle.putString("query_info_type", "requester_type_6");
        r rVar = new r(0, this, uuid);
        if (((Boolean) AbstractC0419a8.f11300a.t()).booleanValue()) {
            this.f1889j.b(this.f1883b, rVar);
            return uuid;
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.J8)).booleanValue()) {
            this.f1887h.execute(new B3.g(this, bundle, rVar, 5, false));
            return uuid;
        }
        androidx.media.j jVar = new androidx.media.j(22);
        jVar.n(bundle);
        I0.j.h(this.f1882a, new C2148d(jVar), rVar);
        return uuid;
    }

    @JavascriptInterface
    @TargetApi(C0898l7.zzm)
    public String getViewSignals() {
        try {
            A1.r rVar = A1.r.f67A;
            rVar.f75j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            String d6 = this.f1884c.f9146b.d(this.f1882a, this.f1883b, null);
            if (this.g) {
                rVar.f75j.getClass();
                com.bumptech.glide.d.o0(this.f1886f, "vsg", new Pair("vlat", String.valueOf(System.currentTimeMillis() - currentTimeMillis)));
                return d6;
            }
            return d6;
        } catch (RuntimeException e) {
            E1.k.f();
            A1.r.f67A.g.i("TaggingLibraryJsInterface.getViewSignals", e);
            return "";
        }
    }

    @JavascriptInterface
    @TargetApi(C0898l7.zzm)
    public String getViewSignalsWithTimeout(int i6) {
        if (i6 <= 0) {
            E1.k.e("Invalid timeout for getting view signals. Timeout=" + i6);
            return "";
        }
        try {
            return (String) AbstractC0257Bd.f7309a.c(new A1.n(2, this)).get(Math.min(i6, this.e), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            E1.k.f();
            A1.r.f67A.g.i("TaggingLibraryJsInterface.getViewSignalsWithTimeout", e);
            if (!(e instanceof TimeoutException)) {
                return "";
            }
            return "17";
        }
    }

    @JavascriptInterface
    @TargetApi(C0898l7.zzm)
    public void recordClick(String str) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.L8)).booleanValue() && !TextUtils.isEmpty(str)) {
            AbstractC0257Bd.f7309a.execute(new A1.d(7, this, str));
        }
    }

    @JavascriptInterface
    @TargetApi(C0898l7.zzm)
    public void reportTouchEvent(String str) {
        int i6;
        int i7;
        int i8;
        float f6;
        int i9;
        try {
            JSONObject jSONObject = new JSONObject(str);
            i6 = jSONObject.getInt("x");
            i7 = jSONObject.getInt("y");
            i8 = jSONObject.getInt("duration_ms");
            f6 = (float) jSONObject.getDouble("force");
            int i10 = jSONObject.getInt("type");
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            i9 = -1;
                        } else {
                            i9 = 3;
                        }
                    } else {
                        i9 = 2;
                    }
                } else {
                    i9 = 1;
                }
            } else {
                i9 = 0;
            }
        } catch (RuntimeException | JSONException e) {
            e = e;
        }
        try {
            this.f1884c.f9146b.a(MotionEvent.obtain(0L, i8, i9, i6, i7, f6, 1.0f, 0, 1.0f, 1.0f, 0, 0));
        } catch (RuntimeException e4) {
            e = e4;
            E1.k.f();
            A1.r.f67A.g.i("TaggingLibraryJsInterface.reportTouchEvent", e);
        } catch (JSONException e6) {
            e = e6;
            E1.k.f();
            A1.r.f67A.g.i("TaggingLibraryJsInterface.reportTouchEvent", e);
        }
    }
}
