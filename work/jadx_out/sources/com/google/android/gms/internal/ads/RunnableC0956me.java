package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.me, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0956me implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f13126k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f13127l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f13128m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f13129n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f13130o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f13131p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f13132q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f13133r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f13134s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C1263te f13135t;

    public RunnableC0956me(C1263te c1263te, String str, String str2, int i6, int i7, long j6, long j7, boolean z5, int i8, int i9) {
        this.f13126k = str;
        this.f13127l = str2;
        this.f13128m = i6;
        this.f13129n = i7;
        this.f13130o = j6;
        this.f13131p = j7;
        this.f13132q = z5;
        this.f13133r = i8;
        this.f13134s = i9;
        this.f13135t = c1263te;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("event", "precacheProgress");
        hashMap.put("src", this.f13126k);
        hashMap.put("cachedSrc", this.f13127l);
        hashMap.put("bytesLoaded", Integer.toString(this.f13128m));
        hashMap.put("totalBytes", Integer.toString(this.f13129n));
        hashMap.put("bufferedDuration", Long.toString(this.f13130o));
        hashMap.put("totalDuration", Long.toString(this.f13131p));
        if (true != this.f13132q) {
            str = "0";
        } else {
            str = "1";
        }
        hashMap.put("cacheReady", str);
        hashMap.put("playerCount", Integer.toString(this.f13133r));
        hashMap.put("playerPreparedCount", Integer.toString(this.f13134s));
        AbstractC1088pe.h(this.f13135t, hashMap);
    }
}
