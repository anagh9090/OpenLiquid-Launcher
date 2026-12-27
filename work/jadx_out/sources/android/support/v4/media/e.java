package android.support.v4.media;

import A1.p;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.util.Log;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f4732b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final b f4733a;

    static {
        Log.isLoggable("MediaBrowserCompat", 3);
    }

    public e(Context context, ComponentName componentName, p pVar) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            this.f4733a = new b(context, componentName, pVar);
        } else if (i6 >= 23) {
            this.f4733a = new b(context, componentName, pVar);
        } else {
            this.f4733a = new b(context, componentName, pVar);
        }
    }
}
