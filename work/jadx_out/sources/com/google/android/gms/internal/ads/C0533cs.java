package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.ads.internal.util.C0244m;
import java.util.HashMap;
import m0.C1948b;
import o0.C1980a;

/* renamed from: com.google.android.gms.internal.ads.cs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0533cs implements InterfaceC1531zi, Qv, Lt {

    /* renamed from: m, reason: collision with root package name */
    public static final C0533cs f11665m = new C0533cs();

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11666k;

    /* renamed from: l, reason: collision with root package name */
    public Context f11667l;

    public /* synthetic */ C0533cs() {
        this.f11666k = 0;
    }

    public W2.a a(boolean z5) {
        try {
            C1980a c1980a = new C1980a(z5);
            C1948b a6 = C1948b.a(this.f11667l);
            if (a6 != null) {
                return a6.b(c1980a);
            }
            return At.N(new IllegalStateException());
        } catch (Exception e) {
            return At.N(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public Object mo5b() {
        switch (this.f11666k) {
            case 7:
                new D();
                new C0620es(this.f11667l, 2);
                Object obj = new Object();
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                hashMap.clear();
                hashMap2.clear();
                return obj;
            default:
                return C1258tG.b(this.f11667l);
        }
    }

    public boolean c(Intent intent) {
        W1.w.f(intent, "Intent can not be null");
        if (this.f11667l.getPackageManager().queryIntentActivities(intent, 0).isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        Ph ph = (Ph) obj;
        switch (this.f11666k) {
            case 3:
                ph.l(this.f11667l);
                return;
            default:
                ph.B(this.f11667l);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo6l(Object obj) {
        if (((Boolean) N7.f9446j.t()).booleanValue()) {
            K.Q(this.f11667l);
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        if (((Boolean) N7.f9444h.t()).booleanValue() && (th instanceof C0244m)) {
            K.Q(this.f11667l);
        }
    }

    public /* synthetic */ C0533cs(Context context, int i6) {
        this.f11666k = i6;
        this.f11667l = context;
    }

    public C0533cs(Context context) {
        this.f11666k = 1;
        W1.w.f(context, "Context can not be null");
        this.f11667l = context;
    }
}
