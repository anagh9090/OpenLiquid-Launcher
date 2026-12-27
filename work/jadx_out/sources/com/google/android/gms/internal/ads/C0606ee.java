package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.google.android.gms.internal.ads.ee, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0606ee implements InterfaceC0447at {

    /* renamed from: k, reason: collision with root package name */
    public final Context f12019k;

    /* renamed from: l, reason: collision with root package name */
    public final Kw f12020l;

    /* renamed from: m, reason: collision with root package name */
    public final String f12021m;

    /* renamed from: n, reason: collision with root package name */
    public final int f12022n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f12023o;

    /* renamed from: p, reason: collision with root package name */
    public InputStream f12024p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f12025q;

    /* renamed from: r, reason: collision with root package name */
    public Uri f12026r;

    /* renamed from: s, reason: collision with root package name */
    public volatile C0809j6 f12027s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12028t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f12029u = false;

    /* renamed from: v, reason: collision with root package name */
    public C1455xu f12030v;

    public C0606ee(Context context, Kw kw, String str, int i6) {
        this.f12019k = context;
        this.f12020l = kw;
        this.f12021m = str;
        this.f12022n = i6;
        new AtomicLong(-1L);
        this.f12023o = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14446G1)).booleanValue();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final /* synthetic */ Map a() {
        return Collections.EMPTY_MAP;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void b(Vz vz) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        Long l2;
        if (!this.f12025q) {
            this.f12025q = true;
            Uri uri = c1455xu.f15463a;
            this.f12026r = uri;
            this.f12030v = c1455xu;
            this.f12027s = C0809j6.b(uri);
            C1161r7 c1161r7 = AbstractC1293u7.f14504Q3;
            B1.r rVar = B1.r.f441d;
            C0723h6 c0723h6 = null;
            String str = "";
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                if (this.f12027s != null) {
                    this.f12027s.f12601r = c1455xu.f15465c;
                    C0809j6 c0809j6 = this.f12027s;
                    String str2 = this.f12021m;
                    if (str2 != null) {
                        str = str2;
                    }
                    c0809j6.f12602s = str;
                    this.f12027s.f12603t = this.f12022n;
                    if (this.f12027s.f12600q) {
                        l2 = (Long) rVar.f444c.a(AbstractC1293u7.f14515S3);
                    } else {
                        l2 = (Long) rVar.f444c.a(AbstractC1293u7.f14509R3);
                    }
                    long longValue = l2.longValue();
                    A1.r.f67A.f75j.getClass();
                    SystemClock.elapsedRealtime();
                    C0897l6 k5 = C1110q.k(this.f12019k, this.f12027s);
                    try {
                        try {
                            try {
                                C0985n6 c0985n6 = (C0985n6) k5.f7474k.get(longValue, TimeUnit.MILLISECONDS);
                                c0985n6.getClass();
                                this.f12028t = c0985n6.f13227c;
                                this.f12029u = c0985n6.e;
                                if (!g()) {
                                    this.f12024p = c0985n6.f13225a;
                                }
                            } catch (InterruptedException unused) {
                                k5.cancel(false);
                                Thread.currentThread().interrupt();
                            }
                        } catch (ExecutionException | TimeoutException unused2) {
                            k5.cancel(false);
                        }
                    } catch (Throwable unused3) {
                    }
                    A1.r.f67A.f75j.getClass();
                    SystemClock.elapsedRealtime();
                    throw null;
                }
            } else {
                if (this.f12027s != null) {
                    this.f12027s.f12601r = c1455xu.f15465c;
                    C0809j6 c0809j62 = this.f12027s;
                    String str3 = this.f12021m;
                    if (str3 != null) {
                        str = str3;
                    }
                    c0809j62.f12602s = str;
                    this.f12027s.f12603t = this.f12022n;
                    c0723h6 = A1.r.f67A.f74i.d(this.f12027s);
                }
                if (c0723h6 != null && c0723h6.e()) {
                    this.f12028t = c0723h6.g();
                    this.f12029u = c0723h6.f();
                    if (!g()) {
                        this.f12024p = c0723h6.c();
                        return -1L;
                    }
                }
            }
            if (this.f12027s != null) {
                Map map = c1455xu.f15464b;
                long j6 = c1455xu.f15465c;
                long j7 = c1455xu.f15466d;
                int i6 = c1455xu.e;
                Uri parse = Uri.parse(this.f12027s.f12594k);
                if (parse != null) {
                    this.f12030v = new C1455xu(parse, map, j6, j7, i6);
                } else {
                    throw new IllegalStateException("The uri must be set.");
                }
            }
            return this.f12020l.d(this.f12030v);
        }
        throw new IOException("Attempt to open an already open CacheDataSource.");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        if (this.f12025q) {
            InputStream inputStream = this.f12024p;
            if (inputStream != null) {
                return inputStream.read(bArr, i6, i7);
            }
            return this.f12020l.e(bArr, i6, i7);
        }
        throw new IOException("Attempt to read closed CacheDataSource.");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        return this.f12026r;
    }

    public final boolean g() {
        if (this.f12023o) {
            C1161r7 c1161r7 = AbstractC1293u7.f14521T3;
            B1.r rVar = B1.r.f441d;
            if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue() || this.f12028t) {
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14526U3)).booleanValue() && !this.f12029u) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        if (this.f12025q) {
            this.f12025q = false;
            this.f12026r = null;
            InputStream inputStream = this.f12024p;
            if (inputStream != null) {
                a2.b.b(inputStream);
                this.f12024p = null;
                return;
            } else {
                this.f12020l.j();
                return;
            }
        }
        throw new IOException("Attempt to close an already closed CacheDataSource.");
    }
}
