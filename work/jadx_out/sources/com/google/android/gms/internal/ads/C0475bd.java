package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.bd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0475bd implements E5 {

    /* renamed from: k, reason: collision with root package name */
    public final Context f11471k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f11472l;

    /* renamed from: m, reason: collision with root package name */
    public final String f11473m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f11474n;

    public C0475bd(Context context, String str) {
        this.f11471k = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f11473m = str;
        this.f11474n = false;
        this.f11472l = new Object();
    }

    @Override // com.google.android.gms.internal.ads.E5
    public final void C0(D5 d52) {
        a(d52.f7601j);
    }

    public final void a(boolean z5) {
        A1.r rVar = A1.r.f67A;
        if (!rVar.f88w.g(this.f11471k)) {
            return;
        }
        synchronized (this.f11472l) {
            try {
                if (this.f11474n == z5) {
                    return;
                }
                this.f11474n = z5;
                if (TextUtils.isEmpty(this.f11473m)) {
                    return;
                }
                if (this.f11474n) {
                    C0562dd c0562dd = rVar.f88w;
                    Context context = this.f11471k;
                    String str = this.f11473m;
                    if (c0562dd.g(context)) {
                        c0562dd.k(context, str, "beginAdUnitExposure");
                    }
                } else {
                    C0562dd c0562dd2 = rVar.f88w;
                    Context context2 = this.f11471k;
                    String str2 = this.f11473m;
                    if (c0562dd2.g(context2)) {
                        c0562dd2.k(context2, str2, "endAdUnitExposure");
                    }
                }
            } finally {
            }
        }
    }
}
