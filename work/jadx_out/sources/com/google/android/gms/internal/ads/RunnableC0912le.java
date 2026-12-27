package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.le, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0912le implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f12943k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f12944l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f12945m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f12946n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f12947o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f12948p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f12949q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f12950r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f12951s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f12952t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ AbstractC1088pe f12953u;

    public RunnableC0912le(AbstractC1088pe abstractC1088pe, String str, String str2, long j6, long j7, long j8, long j9, long j10, boolean z5, int i6, int i7) {
        this.f12943k = str;
        this.f12944l = str2;
        this.f12945m = j6;
        this.f12946n = j7;
        this.f12947o = j8;
        this.f12948p = j9;
        this.f12949q = j10;
        this.f12950r = z5;
        this.f12951s = i6;
        this.f12952t = i7;
        this.f12953u = abstractC1088pe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("event", "precacheProgress");
        hashMap.put("src", this.f12943k);
        hashMap.put("cachedSrc", this.f12944l);
        hashMap.put("bufferedDuration", Long.toString(this.f12945m));
        hashMap.put("totalDuration", Long.toString(this.f12946n));
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14446G1)).booleanValue()) {
            hashMap.put("qoeLoadedBytes", Long.toString(this.f12947o));
            hashMap.put("qoeCachedBytes", Long.toString(this.f12948p));
            hashMap.put("totalBytes", Long.toString(this.f12949q));
            A1.r.f67A.f75j.getClass();
            hashMap.put("reportTime", Long.toString(System.currentTimeMillis()));
        }
        if (true != this.f12950r) {
            str = "0";
        } else {
            str = "1";
        }
        hashMap.put("cacheReady", str);
        hashMap.put("playerCount", Integer.toString(this.f12951s));
        hashMap.put("playerPreparedCount", Integer.toString(this.f12952t));
        AbstractC1088pe.h(this.f12953u, hashMap);
    }
}
