package k2;

import a2.C0162a;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: i, reason: collision with root package name */
    public static volatile r f22047i;

    /* renamed from: a, reason: collision with root package name */
    public final String f22048a;

    /* renamed from: b, reason: collision with root package name */
    public final C0162a f22049b;

    /* renamed from: c, reason: collision with root package name */
    public final ExecutorService f22050c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media.j f22051d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f22052f;
    public final String g;

    /* renamed from: h, reason: collision with root package name */
    public volatile e f22053h;

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r(Context context, String str, Bundle bundle) {
        String packageName;
        Application application;
        Resources resources;
        String packageName2;
        int identifier;
        String string;
        if (str != null) {
            try {
                Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
            } catch (ClassNotFoundException unused) {
                this.f22048a = "FA-Ads";
            }
        }
        this.f22048a = "FA";
        this.f22049b = C0162a.f4604a;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new n(0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f22050c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f22051d = new androidx.media.j(15, this);
        new ArrayList();
        try {
            try {
                packageName = context.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
            } catch (Resources.NotFoundException unused2) {
                packageName = context.getPackageName();
            }
            resources = context.getResources();
            if (TextUtils.isEmpty(packageName)) {
                try {
                    packageName2 = context.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                } catch (Resources.NotFoundException unused3) {
                    packageName2 = context.getPackageName();
                }
                packageName = packageName2;
            }
            identifier = resources.getIdentifier("google_app_id", "string", packageName);
        } catch (IllegalStateException unused4) {
        }
        if (identifier != 0) {
            try {
                string = resources.getString(identifier);
            } catch (Resources.NotFoundException unused5) {
            }
            if (string != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
                } catch (ClassNotFoundException unused6) {
                    this.g = null;
                    this.f22052f = true;
                    return;
                }
            }
            if (str != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
                } catch (ClassNotFoundException unused7) {
                    this.g = "am";
                }
            }
            this.g = "fa";
            b(new i(this, str, context, bundle, 2));
            application = (Application) context.getApplicationContext();
            if (application != null) {
                return;
            }
            application.registerActivityLifecycleCallbacks(new q(this));
            return;
        }
        string = null;
        if (string != null) {
        }
        if (str != null) {
        }
        this.g = "fa";
        b(new i(this, str, context, bundle, 2));
        application = (Application) context.getApplicationContext();
        if (application != null) {
        }
    }

    public final void a(Exception exc, boolean z5, boolean z6) {
        this.f22052f |= z5;
        if (!z5 && z6) {
            b(new g(this, exc));
        }
    }

    public final void b(o oVar) {
        this.f22050c.execute(oVar);
    }
}
