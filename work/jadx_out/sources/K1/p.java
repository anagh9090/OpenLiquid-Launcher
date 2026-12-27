package K1;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.ads.internal.util.F;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class p implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1966k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1967l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1968m;

    public /* synthetic */ p(int i6, Object obj, Object obj2) {
        this.f1966k = i6;
        this.f1967l = obj;
        this.f1968m = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        SharedPreferences sharedPreferences;
        boolean z5 = false;
        Object obj = this.f1967l;
        Object obj2 = this.f1968m;
        switch (this.f1966k) {
            case 0:
                return ((C0064a) obj).getClickSignals((String) obj2);
            case 1:
                Context context = (Context) obj;
                Context context2 = (Context) obj2;
                if (context != null) {
                    E.k("Attempting to read user agent from Google Play Services.");
                    sharedPreferences = context.getSharedPreferences("admob_user_agent", 0);
                } else {
                    E.k("Attempting to read user agent from local cache.");
                    sharedPreferences = context2.getSharedPreferences("admob_user_agent", 0);
                    z5 = true;
                }
                String string = sharedPreferences.getString("user_agent", "");
                if (TextUtils.isEmpty(string)) {
                    E.k("Reading user agent from WebSettings");
                    string = WebSettings.getDefaultUserAgent(context2);
                    if (z5) {
                        sharedPreferences.edit().putString("user_agent", string).apply();
                        E.k("Persisting user agent.");
                    }
                }
                return string;
            default:
                F f6 = J.f6997l;
                WebSettings webSettings = (WebSettings) obj;
                webSettings.setDatabasePath(((Context) obj2).getDatabasePath("com.google.android.gms.ads.db").getAbsolutePath());
                webSettings.setDatabaseEnabled(true);
                webSettings.setDomStorageEnabled(true);
                webSettings.setDisplayZoomControls(false);
                webSettings.setBuiltInZoomControls(true);
                webSettings.setSupportZoom(true);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14423C0)).booleanValue()) {
                    webSettings.setTextZoom(100);
                }
                webSettings.setAllowContentAccess(false);
                return Boolean.TRUE;
        }
    }
}
