package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.ol, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1051ol {
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final C1007nl f13427f;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f13424b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public boolean f13425c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13426d = false;

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f13423a = A1.r.f67A.g.d();

    public C1051ol(String str, C1007nl c1007nl) {
        this.e = str;
        this.f13427f = c1007nl;
    }

    public final synchronized void a(String str, String str2) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14496P1)).booleanValue()) {
            return;
        }
        HashMap e = e();
        e.put("action", "adapter_init_finished");
        e.put("ancn", str);
        e.put("rqe", str2);
        this.f13424b.add(e);
    }

    public final synchronized void b(String str) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14496P1)).booleanValue()) {
            return;
        }
        HashMap e = e();
        e.put("action", "adapter_init_started");
        e.put("ancn", str);
        this.f13424b.add(e);
    }

    public final synchronized void c(String str) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14496P1)).booleanValue()) {
            return;
        }
        HashMap e = e();
        e.put("action", "adapter_init_finished");
        e.put("ancn", str);
        this.f13424b.add(e);
    }

    public final synchronized void d() {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14496P1)).booleanValue() && !this.f13425c) {
            HashMap e = e();
            e.put("action", "init_started");
            this.f13424b.add(e);
            this.f13425c = true;
        }
    }

    public final HashMap e() {
        String str;
        C1007nl c1007nl = this.f13427f;
        c1007nl.getClass();
        HashMap hashMap = new HashMap(c1007nl.f13289a);
        A1.r.f67A.f75j.getClass();
        hashMap.put("tms", Long.toString(SystemClock.elapsedRealtime(), 10));
        if (this.f13423a.r()) {
            str = "";
        } else {
            str = this.e;
        }
        hashMap.put("tid", str);
        return hashMap;
    }
}
