package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.te, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1263te extends AbstractC1088pe implements Vz {

    /* renamed from: n, reason: collision with root package name */
    public String f14298n;

    /* renamed from: o, reason: collision with root package name */
    public final C0383Vd f14299o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f14300p;

    /* renamed from: q, reason: collision with root package name */
    public final A1.e f14301q;

    /* renamed from: r, reason: collision with root package name */
    public final J f14302r;

    /* renamed from: s, reason: collision with root package name */
    public ByteBuffer f14303s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14304t;

    /* renamed from: u, reason: collision with root package name */
    public final Object f14305u;

    /* renamed from: v, reason: collision with root package name */
    public final String f14306v;

    /* renamed from: w, reason: collision with root package name */
    public final int f14307w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f14308x;

    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.android.gms.internal.ads.J, java.lang.Object] */
    public C1263te(InterfaceC0306Ie interfaceC0306Ie, C0383Vd c0383Vd) {
        super(interfaceC0306Ie);
        Dt gt;
        this.f14299o = c0383Vd;
        this.f14301q = new A1.e(4);
        this.f14302r = new Object();
        this.f14305u = new Object();
        String s4 = interfaceC0306Ie.s();
        if (s4 == null) {
            gt = C1410wt.f15240k;
        } else {
            gt = new Gt(s4);
        }
        this.f14306v = (String) gt.b();
        this.f14307w = interfaceC0306Ie.c();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final void j() {
        this.f14300p = true;
    }

    @Override // com.google.android.gms.internal.ads.Vz
    public final void k(Jr jr, C1455xu c1455xu, boolean z5) {
        if (jr instanceof Kw) {
            ((ArrayList) this.f14301q.f15m).add((Kw) jr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v47, types: [com.google.android.gms.internal.ads.ee] */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.google.android.gms.internal.ads.pe, com.google.android.gms.internal.ads.Vz, com.google.android.gms.internal.ads.te] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final boolean q(String str) {
        String str2;
        String str3;
        ?? r6;
        ?? r22;
        Kw kw;
        long currentTimeMillis;
        long longValue;
        long longValue2;
        int i6;
        byte[] bArr;
        long j6;
        long j7;
        String str4 = str;
        this.f14298n = str4;
        String str5 = "error";
        String concat = "cache:".concat(String.valueOf(E1.f.a(str4, "MD5")));
        try {
            C1064oy c1064oy = new C1064oy();
            String str6 = this.f13555l;
            C0383Vd c0383Vd = this.f14299o;
            kw = new Kw(str6, c0383Vd.f10680d, c0383Vd.e, true, c1064oy);
            kw.b(this);
            if (this.f14299o.f10683i) {
                kw = new C0606ee(this.f13554k, kw, this.f14306v, this.f14307w);
            }
            kw.d(new C1455xu(Uri.parse(str4), 0L, -1L));
            InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f13556m.get();
            if (interfaceC0306Ie != null) {
                interfaceC0306Ie.y0(concat, this);
            }
            A1.r.f67A.f75j.getClass();
            currentTimeMillis = System.currentTimeMillis();
            C1161r7 c1161r7 = AbstractC1293u7.f14664s;
            B1.r rVar = B1.r.f441d;
            longValue = ((Long) rVar.f444c.a(c1161r7)).longValue();
            longValue2 = ((Long) rVar.f444c.a(AbstractC1293u7.f14658r)).longValue();
            this.f14303s = ByteBuffer.allocate(this.f14299o.f10679c);
            i6 = 8192;
            bArr = new byte[8192];
            j6 = currentTimeMillis;
            str4 = str4;
        } catch (Exception e) {
            e = e;
            str2 = str4;
        }
        while (true) {
            try {
                int e4 = kw.e(bArr, 0, Math.min(this.f14303s.remaining(), i6));
                r22 = -1;
                str3 = str5;
                if (e4 == -1) {
                    try {
                        this.f14308x = true;
                        E1.f.f1061b.post(new RunnableC1044oe((AbstractC1088pe) this, str, concat, (int) this.f14302r.b(this.f14303s)));
                        return true;
                    } catch (Exception e6) {
                        e = e6;
                        r22 = str;
                    }
                } else {
                    try {
                        r22 = str;
                        r6 = this.f14305u;
                        synchronized (r6) {
                            try {
                                if (!this.f14300p) {
                                    j7 = currentTimeMillis;
                                    this.f14303s.put(bArr, 0, e4);
                                } else {
                                    j7 = currentTimeMillis;
                                }
                            } finally {
                            }
                        }
                        if (this.f14303s.remaining() <= 0) {
                            u();
                            return true;
                        }
                        try {
                            if (!this.f14300p) {
                                long currentTimeMillis2 = System.currentTimeMillis();
                                if (currentTimeMillis2 - j6 >= longValue) {
                                    u();
                                    j6 = currentTimeMillis2;
                                }
                                if (currentTimeMillis2 - j7 <= 1000 * longValue2) {
                                    str5 = str3;
                                    currentTimeMillis = j7;
                                    i6 = 8192;
                                    str4 = r22;
                                } else {
                                    throw new IOException("Timeout exceeded. Limit: " + longValue2 + " sec");
                                }
                            } else {
                                throw new IOException("Precache abort at " + this.f14303s.limit() + " bytes");
                            }
                        } catch (Exception e7) {
                            e = e7;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        r22 = r22;
                    }
                }
            } catch (Exception e9) {
                e = e9;
                str2 = str;
                str3 = str5;
                r22 = str2;
                r6 = str3;
                String o5 = Up.o(e.getClass().getCanonicalName(), ":", e.getMessage());
                E1.k.h("Failed to preload url " + r22 + " Exception: " + o5);
                l(r22, concat, r6, o5);
                return false;
            }
            r6 = str3;
            String o52 = Up.o(e.getClass().getCanonicalName(), ":", e.getMessage());
            E1.k.h("Failed to preload url " + r22 + " Exception: " + o52);
            l(r22, concat, r6, o52);
            return false;
        }
    }

    public final ByteBuffer t() {
        synchronized (this.f14305u) {
            try {
                ByteBuffer byteBuffer = this.f14303s;
                if (byteBuffer != null && !this.f14304t) {
                    byteBuffer.flip();
                    this.f14304t = true;
                }
                this.f14300p = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f14303s;
    }

    public final void u() {
        boolean z5;
        A1.e eVar = this.f14301q;
        Iterator it = ((ArrayList) eVar.f15m).iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((Kw) it.next()).a().entrySet()) {
                try {
                    if ("content-length".equalsIgnoreCase((String) entry.getKey())) {
                        eVar.f14l = Math.max(eVar.f14l, Long.parseLong((String) ((List) entry.getValue()).get(0)));
                    }
                } catch (RuntimeException unused) {
                }
            }
            it.remove();
        }
        int i6 = (int) eVar.f14l;
        int b2 = (int) this.f14302r.b(this.f14303s);
        int position = this.f14303s.position();
        int round = Math.round((position / i6) * b2);
        int i7 = C0258Be.f7314E.get();
        int i8 = C0258Be.f7315F.get();
        String str = this.f14298n;
        String concat = "cache:".concat(String.valueOf(E1.f.a(str, "MD5")));
        long j6 = round;
        if (round > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        E1.f.f1061b.post(new RunnableC0956me(this, str, concat, position, i6, j6, b2, z5, i7, i8));
    }

    @Override // com.google.android.gms.internal.ads.Vz
    public final void i(C1455xu c1455xu, boolean z5) {
    }

    @Override // com.google.android.gms.internal.ads.Vz
    public final void a(C1455xu c1455xu, boolean z5, int i6) {
    }
}
