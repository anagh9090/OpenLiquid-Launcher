package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;

/* loaded from: classes.dex */
public final class Zo implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11232a;

    /* renamed from: b, reason: collision with root package name */
    public final C0250Ad f11233b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f11234c;

    public /* synthetic */ Zo(Context context, C0250Ad c0250Ad, int i6) {
        this.f11232a = i6;
        this.f11234c = context;
        this.f11233b = c0250Ad;
    }

    public Intent a() {
        Intent registerReceiver;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Y9)).booleanValue();
        Context context = this.f11234c;
        if (booleanValue && Build.VERSION.SDK_INT >= 33) {
            registerReceiver = context.registerReceiver(null, intentFilter, 4);
            return registerReceiver;
        }
        return context.registerReceiver(null, intentFilter);
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        switch (this.f11232a) {
            case 0:
                return 61;
            case 1:
                return 13;
            case 2:
                return 14;
            case 3:
                return 18;
            case 4:
                return 57;
            case 5:
                return 37;
            case 6:
                return 59;
            case 7:
                return 38;
            default:
                return 39;
        }
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        switch (this.f11232a) {
            case 0:
                if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Qb)).booleanValue()) {
                    return At.Q(new C0443ap(0, null, false));
                }
                ContentResolver contentResolver = this.f11234c.getContentResolver();
                if (contentResolver == null) {
                    return At.Q(new C0443ap(0, null, false));
                }
                return this.f11233b.c(new CallableC1262td(8, contentResolver));
            case 1:
                return this.f11233b.c(new CallableC1262td(11, this));
            case 2:
                return this.f11233b.c(new CallableC1262td(12, this));
            case 3:
                return this.f11233b.c(new CallableC1262td(14, this));
            case 4:
                return this.f11233b.c(new CallableC1262td(15, this));
            case 5:
                return this.f11233b.c(new CallableC1262td(24, this));
            case 6:
                if (((Boolean) N7.f9440b.t()).booleanValue()) {
                    return this.f11233b.c(new CallableC1262td(25, this));
                }
                return Tv.f10353l;
            case 7:
                return this.f11233b.c(new CallableC1262td(26, this));
            default:
                return this.f11233b.c(new CallableC1262td(27, this));
        }
    }

    public /* synthetic */ Zo(C0250Ad c0250Ad, Context context, int i6) {
        this.f11232a = i6;
        this.f11233b = c0250Ad;
        this.f11234c = context;
    }
}
