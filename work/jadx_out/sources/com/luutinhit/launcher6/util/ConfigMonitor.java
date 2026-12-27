package com.luutinhit.launcher6.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.f3;

/* loaded from: classes.dex */
public class ConfigMonitor extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final Context f19212a;

    /* renamed from: b, reason: collision with root package name */
    public float f19213b;

    /* renamed from: c, reason: collision with root package name */
    public int f19214c;

    public ConfigMonitor(Context context) {
        int i6;
        Context applicationContext = context.getApplicationContext();
        this.f19212a = applicationContext;
        Configuration configuration = applicationContext.getResources().getConfiguration();
        this.f19213b = configuration.fontScale;
        if (f3.f18260m) {
            i6 = configuration.densityDpi;
        } else {
            i6 = 0;
        }
        this.f19214c = i6;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i6;
        Configuration configuration = this.f19212a.getResources().getConfiguration();
        if (f3.f18260m) {
            i6 = configuration.densityDpi;
        } else {
            i6 = 0;
        }
        float f6 = configuration.fontScale;
        if (this.f19214c != i6) {
            this.f19214c = i6;
            C1555b0.f17769n0 = -1.0f;
        }
        if (this.f19213b != f6) {
            this.f19213b = f6;
        }
    }
}
