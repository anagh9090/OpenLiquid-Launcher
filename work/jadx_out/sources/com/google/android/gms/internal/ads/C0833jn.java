package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* renamed from: com.google.android.gms.internal.ads.jn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0833jn {

    /* renamed from: c, reason: collision with root package name */
    public final String f12708c;

    /* renamed from: d, reason: collision with root package name */
    public Bq f12709d = null;
    public C1539zq e = null;

    /* renamed from: f, reason: collision with root package name */
    public B1.a1 f12710f = null;

    /* renamed from: b, reason: collision with root package name */
    public final Map f12707b = Collections.synchronizedMap(new HashMap());

    /* renamed from: a, reason: collision with root package name */
    public final List f12706a = Collections.synchronizedList(new ArrayList());

    public C0833jn(String str) {
        this.f12708c = str;
    }

    public static String b(C1539zq c1539zq) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14610i3)).booleanValue()) {
            return c1539zq.f15971p0;
        }
        return c1539zq.f15984w;
    }

    public final void a(C1539zq c1539zq) {
        String b2 = b(c1539zq);
        Map map = this.f12707b;
        Object obj = map.get(b2);
        List list = this.f12706a;
        int indexOf = list.indexOf(obj);
        if (indexOf < 0 || indexOf >= map.size()) {
            indexOf = list.indexOf(this.f12710f);
        }
        if (indexOf >= 0 && indexOf < map.size()) {
            this.f12710f = (B1.a1) list.get(indexOf);
            while (true) {
                indexOf++;
                if (indexOf < list.size()) {
                    B1.a1 a1Var = (B1.a1) list.get(indexOf);
                    a1Var.f383l = 0L;
                    a1Var.f384m = null;
                } else {
                    return;
                }
            }
        }
    }

    public final synchronized void c(C1539zq c1539zq, int i6) {
        String str;
        String str2;
        String str3;
        String str4;
        Map map = this.f12707b;
        String b2 = b(c1539zq);
        if (map.containsKey(b2)) {
            return;
        }
        Bundle bundle = new Bundle();
        Iterator<String> keys = c1539zq.f15982v.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                bundle.putString(next, c1539zq.f15982v.getString(next));
            } catch (JSONException unused) {
            }
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.d6)).booleanValue()) {
            str = c1539zq.f15922F;
            str2 = c1539zq.f15923G;
            str3 = c1539zq.f15924H;
            str4 = c1539zq.f15925I;
        } else {
            str = "";
            str2 = "";
            str3 = "";
            str4 = "";
        }
        B1.a1 a1Var = new B1.a1(c1539zq.f15921E, 0L, null, bundle, str, str2, str3, str4);
        try {
            this.f12706a.add(i6, a1Var);
        } catch (IndexOutOfBoundsException e) {
            A1.r.f67A.g.i("AdapterResponseInfoCollector.addAdapterResponseInfoEntryAtLocation", e);
        }
        this.f12707b.put(b2, a1Var);
    }

    public final void d(C1539zq c1539zq, long j6, B1.A0 a02, boolean z5) {
        String b2 = b(c1539zq);
        Map map = this.f12707b;
        if (map.containsKey(b2)) {
            if (this.e == null) {
                this.e = c1539zq;
            }
            B1.a1 a1Var = (B1.a1) map.get(b2);
            a1Var.f383l = j6;
            a1Var.f384m = a02;
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.e6)).booleanValue() && z5) {
                this.f12710f = a1Var;
            }
        }
    }
}
