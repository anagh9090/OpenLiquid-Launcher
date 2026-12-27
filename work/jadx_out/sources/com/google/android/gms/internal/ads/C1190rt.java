package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;

/* renamed from: com.google.android.gms.internal.ads.rt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1190rt {

    /* renamed from: c, reason: collision with root package name */
    public static final Gw f14027c = new Gw("OverlayDisplayService");

    /* renamed from: d, reason: collision with root package name */
    public static final Intent f14028d = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage("com.android.vending");

    /* renamed from: a, reason: collision with root package name */
    public final C0363Sb f14029a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14030b;

    public C1190rt(Context context) {
        if (AbstractC1366vt.a(context)) {
            this.f14029a = new C0363Sb(context.getApplicationContext(), f14027c, f14028d);
        } else {
            this.f14029a = null;
        }
        this.f14030b = context.getPackageName();
    }
}
