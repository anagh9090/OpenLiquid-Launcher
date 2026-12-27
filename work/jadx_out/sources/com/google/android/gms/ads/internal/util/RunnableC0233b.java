package com.google.android.gms.ads.internal.util;

import B1.E0;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1161r7;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.ads.internal.util.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0233b implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7010k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0240i f7011l;

    public /* synthetic */ RunnableC0233b(C0240i c0240i, int i6) {
        this.f7010k = i6;
        this.f7011l = c0240i;
    }

    private final void a() {
        boolean z5;
        String str;
        C0240i c0240i = this.f7011l;
        c0240i.getClass();
        A1.r rVar = A1.r.f67A;
        E0 e02 = rVar.f78m;
        Context context = c0240i.f7030a;
        String str2 = c0240i.f7033d;
        String str3 = c0240i.e;
        e02.getClass();
        C1161r7 c1161r7 = AbstractC1293u7.f14611i4;
        B1.r rVar2 = B1.r.f441d;
        String m5 = E0.m(context, e02.n(context, (String) rVar2.f444c.a(c1161r7), str2, str3).toString(), str3);
        if (TextUtils.isEmpty(m5)) {
            E1.k.d("Not linked for in app preview.");
        } else {
            try {
                JSONObject jSONObject = new JSONObject(m5.trim());
                String optString = jSONObject.optString("gct");
                e02.f313f = jSONObject.optString("status");
                if (((Boolean) rVar2.f444c.a(AbstractC1293u7.n8)).booleanValue()) {
                    if ("0".equals((String) e02.f313f) || "2".equals((String) e02.f313f)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    e02.g(z5);
                    H d6 = rVar.g.d();
                    if (!z5) {
                        str = "";
                    } else {
                        str = str2;
                    }
                    d6.a(str);
                }
                synchronized (e02.f309a) {
                    e02.e = optString;
                }
                if ("2".equals((String) e02.f313f)) {
                    E1.k.d("Creative is not pushed for this device.");
                    E0.h(context, "There was no creative pushed from DFP to the device.", false, false);
                    return;
                } else if ("1".equals((String) e02.f313f)) {
                    E1.k.d("The app is not linked for creative preview.");
                    e02.c(context, str2, str3);
                    return;
                } else {
                    if ("0".equals((String) e02.f313f)) {
                        E1.k.d("Device is linked for in app preview.");
                        E0.h(context, "The device is successfully linked for creative preview.", false, true);
                        return;
                    }
                    return;
                }
            } catch (JSONException unused) {
                E1.k.j(5);
            }
        }
        E0.h(context, "In-app preview failed to load because of a system error. Please try again later.", true, true);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7010k) {
            case 0:
                C0240i c0240i = this.f7011l;
                c0240i.c(c0240i.f7030a);
                return;
            case 1:
                C0240i c0240i2 = this.f7011l;
                c0240i2.getClass();
                E0 e02 = A1.r.f67A.f78m;
                String str = c0240i2.f7033d;
                String str2 = c0240i2.e;
                String str3 = c0240i2.f7034f;
                boolean k5 = e02.k();
                Context context = c0240i2.f7030a;
                boolean i6 = e02.i(context, str, str2);
                synchronized (e02.f309a) {
                    e02.f310b = i6;
                }
                if (e02.k()) {
                    if (!k5 && !TextUtils.isEmpty(str3)) {
                        e02.e(context, str2, str3, str);
                    }
                    E1.k.d("Device is linked for debug signals.");
                    E0.h(context, "The device is successfully linked for troubleshooting.", false, true);
                    return;
                }
                e02.c(context, str, str2);
                return;
            case 2:
                C0240i c0240i3 = this.f7011l;
                c0240i3.g = 4;
                c0240i3.b();
                return;
            case 3:
                a();
                return;
            case 4:
                C0240i c0240i4 = this.f7011l;
                c0240i4.getClass();
                A1.r.f67A.f78m.b(c0240i4.f7030a);
                return;
            case 5:
                C0240i c0240i5 = this.f7011l;
                c0240i5.c(c0240i5.f7030a);
                return;
            default:
                C0240i c0240i6 = this.f7011l;
                c0240i6.getClass();
                A1.r.f67A.f78m.b(c0240i6.f7030a);
                return;
        }
    }
}
