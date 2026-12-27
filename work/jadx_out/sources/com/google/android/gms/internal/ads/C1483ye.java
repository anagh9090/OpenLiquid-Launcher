package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.google.android.gms.internal.ads.ye, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1483ye extends Jr {

    /* renamed from: A, reason: collision with root package name */
    public boolean f15545A;

    /* renamed from: B, reason: collision with root package name */
    public long f15546B;

    /* renamed from: C, reason: collision with root package name */
    public W2.a f15547C;

    /* renamed from: D, reason: collision with root package name */
    public final AtomicLong f15548D;

    /* renamed from: E, reason: collision with root package name */
    public final C0922lo f15549E;

    /* renamed from: o, reason: collision with root package name */
    public final Context f15550o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC0447at f15551p;

    /* renamed from: q, reason: collision with root package name */
    public final String f15552q;

    /* renamed from: r, reason: collision with root package name */
    public final int f15553r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f15554s;

    /* renamed from: t, reason: collision with root package name */
    public InputStream f15555t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f15556u;

    /* renamed from: v, reason: collision with root package name */
    public Uri f15557v;

    /* renamed from: w, reason: collision with root package name */
    public volatile C0809j6 f15558w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f15559x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f15560y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f15561z;

    public C1483ye(Context context, InterfaceC0447at interfaceC0447at, String str, int i6, Vz vz, C0922lo c0922lo) {
        super(false);
        this.f15550o = context;
        this.f15551p = interfaceC0447at;
        this.f15549E = c0922lo;
        this.f15552q = str;
        this.f15553r = i6;
        this.f15559x = false;
        this.f15560y = false;
        this.f15561z = false;
        this.f15545A = false;
        this.f15546B = 0L;
        this.f15548D = new AtomicLong(-1L);
        this.f15547C = null;
        this.f15554s = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14446G1)).booleanValue();
        b(vz);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f9  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(C1455xu c1455xu) {
        C0723h6 c0723h6;
        Long l2;
        Throwable th;
        boolean z5;
        boolean z6;
        long elapsedRealtime;
        StringBuilder sb;
        C0985n6 c0985n6;
        if (!this.f15556u) {
            boolean z7 = true;
            this.f15556u = true;
            this.f15557v = c1455xu.f15463a;
            if (!this.f15554s) {
                k(c1455xu);
            }
            this.f15558w = C0809j6.b(c1455xu.f15463a);
            C1161r7 c1161r7 = AbstractC1293u7.f14504Q3;
            B1.r rVar = B1.r.f441d;
            ?? r5 = -1;
            String str = "";
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                if (this.f15558w != null) {
                    this.f15558w.f12601r = c1455xu.f15465c;
                    C0809j6 c0809j6 = this.f15558w;
                    String str2 = this.f15552q;
                    if (str2 != null) {
                        str = str2;
                    }
                    c0809j6.f12602s = str;
                    this.f15558w.f12603t = this.f15553r;
                    if (this.f15558w.f12600q) {
                        l2 = (Long) rVar.f444c.a(AbstractC1293u7.f14515S3);
                    } else {
                        l2 = (Long) rVar.f444c.a(AbstractC1293u7.f14509R3);
                    }
                    long longValue = l2.longValue();
                    A1.r rVar2 = A1.r.f67A;
                    rVar2.f75j.getClass();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    C0897l6 k5 = C1110q.k(this.f15550o, this.f15558w);
                    try {
                        try {
                            c0985n6 = (C0985n6) k5.f7474k.get(longValue, TimeUnit.MILLISECONDS);
                        } catch (Throwable th2) {
                            th = th2;
                            z7 = r5;
                        }
                        try {
                            this.f15559x = c0985n6.f13226b;
                            this.f15561z = c0985n6.f13227c;
                            this.f15545A = c0985n6.e;
                            this.f15546B = c0985n6.f13228d;
                        } catch (InterruptedException unused) {
                            z6 = true;
                            k5.cancel(true);
                            Thread.currentThread().interrupt();
                            A1.r.f67A.f75j.getClass();
                            elapsedRealtime = SystemClock.elapsedRealtime() - elapsedRealtime2;
                            InterfaceC0359Rd interfaceC0359Rd = ((C0258Be) this.f15549E.f13024l).f7329t;
                            if (interfaceC0359Rd != null) {
                                interfaceC0359Rd.d(elapsedRealtime, z6);
                            }
                            this.f15560y = z6;
                            sb = new StringBuilder("Cache connection took ");
                            r5 = z6;
                            sb.append(elapsedRealtime);
                            sb.append("ms");
                            com.google.android.gms.ads.internal.util.E.k(sb.toString());
                            this.f15560y = false;
                            if (this.f15558w != null) {
                            }
                            return this.f15551p.d(c1455xu);
                        } catch (ExecutionException | TimeoutException unused2) {
                            z5 = true;
                            k5.cancel(true);
                            A1.r.f67A.f75j.getClass();
                            elapsedRealtime = SystemClock.elapsedRealtime() - elapsedRealtime2;
                            InterfaceC0359Rd interfaceC0359Rd2 = ((C0258Be) this.f15549E.f13024l).f7329t;
                            if (interfaceC0359Rd2 != null) {
                                interfaceC0359Rd2.d(elapsedRealtime, z5);
                            }
                            this.f15560y = z5;
                            sb = new StringBuilder("Cache connection took ");
                            r5 = z5;
                            sb.append(elapsedRealtime);
                            sb.append("ms");
                            com.google.android.gms.ads.internal.util.E.k(sb.toString());
                            this.f15560y = false;
                            if (this.f15558w != null) {
                            }
                            return this.f15551p.d(c1455xu);
                        } catch (Throwable th3) {
                            th = th3;
                            A1.r.f67A.f75j.getClass();
                            long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime2;
                            InterfaceC0359Rd interfaceC0359Rd3 = ((C0258Be) this.f15549E.f13024l).f7329t;
                            if (interfaceC0359Rd3 != null) {
                                interfaceC0359Rd3.d(elapsedRealtime3, z7);
                            }
                            this.f15560y = z7;
                            com.google.android.gms.ads.internal.util.E.k("Cache connection took " + elapsedRealtime3 + "ms");
                            throw th;
                        }
                    } catch (InterruptedException unused3) {
                        z6 = false;
                    } catch (ExecutionException | TimeoutException unused4) {
                        z5 = false;
                    } catch (Throwable th4) {
                        th = th4;
                        z7 = false;
                    }
                    if (!m()) {
                        this.f15555t = c0985n6.f13225a;
                        if (this.f15554s) {
                            k(c1455xu);
                        }
                        rVar2.f75j.getClass();
                        long elapsedRealtime4 = SystemClock.elapsedRealtime() - elapsedRealtime2;
                        InterfaceC0359Rd interfaceC0359Rd4 = ((C0258Be) this.f15549E.f13024l).f7329t;
                        if (interfaceC0359Rd4 != null) {
                            interfaceC0359Rd4.d(elapsedRealtime4, true);
                        }
                        this.f15560y = true;
                        com.google.android.gms.ads.internal.util.E.k("Cache connection took " + elapsedRealtime4 + "ms");
                        return -1L;
                    }
                    rVar2.f75j.getClass();
                    long elapsedRealtime5 = SystemClock.elapsedRealtime() - elapsedRealtime2;
                    InterfaceC0359Rd interfaceC0359Rd5 = ((C0258Be) this.f15549E.f13024l).f7329t;
                    if (interfaceC0359Rd5 != null) {
                        interfaceC0359Rd5.d(elapsedRealtime5, true);
                    }
                    this.f15560y = true;
                    sb = new StringBuilder("Cache connection took ");
                    sb.append(elapsedRealtime5);
                    sb.append("ms");
                    com.google.android.gms.ads.internal.util.E.k(sb.toString());
                }
            } else {
                if (this.f15558w != null) {
                    this.f15558w.f12601r = c1455xu.f15465c;
                    C0809j6 c0809j62 = this.f15558w;
                    String str3 = this.f15552q;
                    if (str3 != null) {
                        str = str3;
                    }
                    c0809j62.f12602s = str;
                    this.f15558w.f12603t = this.f15553r;
                    c0723h6 = A1.r.f67A.f74i.d(this.f15558w);
                } else {
                    c0723h6 = null;
                }
                if (c0723h6 != null && c0723h6.e()) {
                    this.f15559x = c0723h6.d();
                    this.f15561z = c0723h6.g();
                    this.f15545A = c0723h6.f();
                    this.f15546B = c0723h6.b();
                    this.f15560y = true;
                    if (!m()) {
                        this.f15555t = c0723h6.c();
                        if (this.f15554s) {
                            k(c1455xu);
                        }
                        return -1L;
                    }
                }
            }
            this.f15560y = false;
            if (this.f15558w != null) {
                Map map = c1455xu.f15464b;
                long j6 = c1455xu.f15465c;
                long j7 = c1455xu.f15466d;
                int i6 = c1455xu.e;
                Uri parse = Uri.parse(this.f15558w.f12594k);
                if (parse != null) {
                    c1455xu = new C1455xu(parse, map, j6, j7, i6);
                } else {
                    throw new IllegalStateException("The uri must be set.");
                }
            }
            return this.f15551p.d(c1455xu);
        }
        throw new IOException("Attempt to open an already open GcacheDataSource.");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        int e;
        if (this.f15556u) {
            InputStream inputStream = this.f15555t;
            if (inputStream != null) {
                e = inputStream.read(bArr, i6, i7);
            } else {
                e = this.f15551p.e(bArr, i6, i7);
            }
            if (this.f15554s && this.f15555t == null) {
                return e;
            }
            y(e);
            return e;
        }
        throw new IOException("Attempt to read closed GcacheDataSource.");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        return this.f15557v;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        if (this.f15556u) {
            boolean z5 = false;
            this.f15556u = false;
            this.f15557v = null;
            if (!this.f15554s || this.f15555t != null) {
                z5 = true;
            }
            InputStream inputStream = this.f15555t;
            if (inputStream != null) {
                a2.b.b(inputStream);
                this.f15555t = null;
            } else {
                this.f15551p.j();
            }
            if (z5) {
                g();
                return;
            }
            return;
        }
        throw new IOException("Attempt to close an already closed GcacheDataSource.");
    }

    public final long l() {
        if (this.f15558w != null) {
            if (this.f15548D.get() != -1) {
                return this.f15548D.get();
            }
            synchronized (this) {
                try {
                    if (this.f15547C == null) {
                        this.f15547C = AbstractC0257Bd.f7309a.c(new CallableC1262td(2, this));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f15547C.isDone()) {
                try {
                    this.f15548D.compareAndSet(-1L, ((Long) this.f15547C.get()).longValue());
                    return this.f15548D.get();
                } catch (InterruptedException | ExecutionException unused) {
                }
            }
        }
        return -1L;
    }

    public final boolean m() {
        if (this.f15554s) {
            C1161r7 c1161r7 = AbstractC1293u7.f14521T3;
            B1.r rVar = B1.r.f441d;
            if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue() || this.f15561z) {
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14526U3)).booleanValue() && !this.f15545A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
