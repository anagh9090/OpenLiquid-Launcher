package com.google.android.gms.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1161r7;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: d, reason: collision with root package name */
    public boolean f6955d;
    public Context e;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6954c = false;

    /* renamed from: b, reason: collision with root package name */
    public final WeakHashMap f6953b = new WeakHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final BroadcastReceiver f6952a = new zzch(this);

    public final synchronized void a(Context context) {
        try {
            if (this.f6954c) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            this.e = applicationContext;
            if (applicationContext == null) {
                this.e = context;
            }
            AbstractC1293u7.a(this.e);
            C1161r7 c1161r7 = AbstractC1293u7.f14684v3;
            B1.r rVar = B1.r.f441d;
            this.f6955d = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            if (((Boolean) rVar.f444c.a(AbstractC1293u7.Y9)).booleanValue() && Build.VERSION.SDK_INT >= 33) {
                this.e.registerReceiver(this.f6952a, intentFilter, 4);
            } else {
                this.e.registerReceiver(this.f6952a, intentFilter);
            }
            this.f6954c = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context, BroadcastReceiver broadcastReceiver) {
        if (this.f6955d) {
            this.f6953b.remove(broadcastReceiver);
        } else {
            context.unregisterReceiver(broadcastReceiver);
        }
    }
}
