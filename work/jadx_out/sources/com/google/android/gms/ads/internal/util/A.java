package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1161r7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6949a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f6950b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final Context f6951c;

    public A(Context context) {
        this.f6951c = context;
    }

    public final void a() {
        SharedPreferences sharedPreferences;
        C1161r7 c1161r7 = AbstractC1293u7.w9;
        B1.r rVar = B1.r.f441d;
        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            return;
        }
        J j6 = A1.r.f67A.f70c;
        HashMap H5 = J.H((String) rVar.f444c.a(AbstractC1293u7.B9));
        for (String str : H5.keySet()) {
            synchronized (this) {
                try {
                    if (!this.f6949a.containsKey(str)) {
                        if (Objects.equals(str, "__default__")) {
                            sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f6951c);
                        } else {
                            sharedPreferences = this.f6951c.getSharedPreferences(str, 0);
                        }
                        z zVar = new z(this, str);
                        this.f6949a.put(str, zVar);
                        sharedPreferences.registerOnSharedPreferenceChangeListener(zVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b(new y(H5));
    }

    public final synchronized void b(y yVar) {
        this.f6950b.add(yVar);
    }
}
