package androidx.multidex;

import android.app.Application;
import android.content.Context;
import g0.AbstractC1744a;

/* loaded from: classes.dex */
public class MultiDexApplication extends Application {
    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        AbstractC1744a.d(this);
    }
}
