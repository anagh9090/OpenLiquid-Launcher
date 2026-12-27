package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class D7 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f7603a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final List f7604b = Arrays.asList(((String) B1.r.f441d.f444c.a(AbstractC1293u7.T8)).split(","));

    /* renamed from: c, reason: collision with root package name */
    public final C0846k f7605c;

    /* renamed from: d, reason: collision with root package name */
    public final D7 f7606d;

    public D7(C0846k c0846k, D7 d7) {
        this.f7606d = d7;
        this.f7605c = c0846k;
    }

    public final void a(String str, Bundle bundle) {
        D7 d7 = this.f7606d;
        if (d7 != null) {
            d7.a(str, bundle);
        }
    }

    public final Bundle b(String str, Bundle bundle) {
        D7 d7 = this.f7606d;
        if (d7 != null) {
            return d7.b(str, bundle);
        }
        return null;
    }

    public final void c(Bundle bundle) {
        this.f7603a.set(false);
        D7 d7 = this.f7606d;
        if (d7 != null) {
            d7.c(bundle);
        }
    }

    public final void d(int i6, Bundle bundle) {
        this.f7603a.set(false);
        D7 d7 = this.f7606d;
        if (d7 != null) {
            d7.d(i6, bundle);
        }
        A1.r rVar = A1.r.f67A;
        rVar.f75j.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C0846k c0846k = this.f7605c;
        c0846k.f12728b = currentTimeMillis;
        List list = this.f7604b;
        if (list != null && list.contains(String.valueOf(i6))) {
            rVar.f75j.getClass();
            c0846k.f12727a = SystemClock.elapsedRealtime() + ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.Q8)).intValue();
            if (((G4) c0846k.e) == null) {
                c0846k.e = new G4(9, c0846k);
            }
            c0846k.k();
        }
    }

    public final void e(String str, Bundle bundle) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("gpa", -1) == 0) {
                this.f7603a.set(true);
                this.f7605c.j(jSONObject.getString("paw_id"));
            }
        } catch (JSONException unused) {
            com.google.android.gms.ads.internal.util.E.l();
        }
        D7 d7 = this.f7606d;
        if (d7 != null) {
            d7.e(str, bundle);
        }
    }

    public final void f(int i6, Uri uri, boolean z5, Bundle bundle) {
        D7 d7 = this.f7606d;
        if (d7 != null) {
            d7.f(i6, uri, z5, bundle);
        }
    }
}
