package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class Yu implements InterfaceC0447at {

    /* renamed from: k, reason: collision with root package name */
    public final Context f11087k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f11088l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final Kw f11089m;

    /* renamed from: n, reason: collision with root package name */
    public C0843jx f11090n;

    /* renamed from: o, reason: collision with root package name */
    public C1452xr f11091o;

    /* renamed from: p, reason: collision with root package name */
    public C1497ys f11092p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC0447at f11093q;

    /* renamed from: r, reason: collision with root package name */
    public C1033oA f11094r;

    /* renamed from: s, reason: collision with root package name */
    public Ls f11095s;

    /* renamed from: t, reason: collision with root package name */
    public C1497ys f11096t;

    /* renamed from: u, reason: collision with root package name */
    public InterfaceC0447at f11097u;

    public Yu(Context context, Kw kw) {
        this.f11087k = context.getApplicationContext();
        this.f11089m = kw;
    }

    public static final void h(InterfaceC0447at interfaceC0447at, Vz vz) {
        if (interfaceC0447at != null) {
            interfaceC0447at.b(vz);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Map a() {
        InterfaceC0447at interfaceC0447at = this.f11097u;
        if (interfaceC0447at == null) {
            return Collections.EMPTY_MAP;
        }
        return interfaceC0447at.a();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void b(Vz vz) {
        vz.getClass();
        this.f11089m.b(vz);
        this.f11088l.add(vz);
        h(this.f11090n, vz);
        h(this.f11091o, vz);
        h(this.f11092p, vz);
        h(this.f11093q, vz);
        h(this.f11094r, vz);
        h(this.f11095s, vz);
        h(this.f11096t, vz);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.google.android.gms.internal.ads.Ls, com.google.android.gms.internal.ads.Jr, com.google.android.gms.internal.ads.at] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.gms.internal.ads.Jr, com.google.android.gms.internal.ads.at, com.google.android.gms.internal.ads.jx] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        boolean z5;
        if (this.f11097u == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        String scheme = c1455xu.f15463a.getScheme();
        int i6 = AbstractC1230sp.f14158a;
        Uri uri = c1455xu.f15463a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f11087k;
        if (!isEmpty && !"file".equals(scheme2)) {
            if ("asset".equals(scheme)) {
                if (this.f11091o == null) {
                    C1452xr c1452xr = new C1452xr(context);
                    this.f11091o = c1452xr;
                    g(c1452xr);
                }
                this.f11097u = this.f11091o;
            } else if ("content".equals(scheme)) {
                if (this.f11092p == null) {
                    C1497ys c1497ys = new C1497ys(context, 0);
                    this.f11092p = c1497ys;
                    g(c1497ys);
                }
                this.f11097u = this.f11092p;
            } else {
                boolean equals = "rtmp".equals(scheme);
                Kw kw = this.f11089m;
                if (equals) {
                    if (this.f11093q == null) {
                        try {
                            InterfaceC0447at interfaceC0447at = (InterfaceC0447at) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                            this.f11093q = interfaceC0447at;
                            g(interfaceC0447at);
                        } catch (ClassNotFoundException unused) {
                            AbstractC0821jb.x("Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            throw new RuntimeException("Error instantiating RTMP extension", e);
                        }
                        if (this.f11093q == null) {
                            this.f11093q = kw;
                        }
                    }
                    this.f11097u = this.f11093q;
                } else if ("udp".equals(scheme)) {
                    if (this.f11094r == null) {
                        C1033oA c1033oA = new C1033oA();
                        this.f11094r = c1033oA;
                        g(c1033oA);
                    }
                    this.f11097u = this.f11094r;
                } else if ("data".equals(scheme)) {
                    if (this.f11095s == null) {
                        ?? jr = new Jr(false);
                        this.f11095s = jr;
                        g(jr);
                    }
                    this.f11097u = this.f11095s;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.f11097u = kw;
                } else {
                    if (this.f11096t == null) {
                        C1497ys c1497ys2 = new C1497ys(context, 1);
                        this.f11096t = c1497ys2;
                        g(c1497ys2);
                    }
                    this.f11097u = this.f11096t;
                }
            }
        } else {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                if (this.f11091o == null) {
                    C1452xr c1452xr2 = new C1452xr(context);
                    this.f11091o = c1452xr2;
                    g(c1452xr2);
                }
                this.f11097u = this.f11091o;
            } else {
                if (this.f11090n == null) {
                    ?? jr2 = new Jr(false);
                    this.f11090n = jr2;
                    g(jr2);
                }
                this.f11097u = this.f11090n;
            }
        }
        return this.f11097u.d(c1455xu);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        InterfaceC0447at interfaceC0447at = this.f11097u;
        interfaceC0447at.getClass();
        return interfaceC0447at.e(bArr, i6, i7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        InterfaceC0447at interfaceC0447at = this.f11097u;
        if (interfaceC0447at == null) {
            return null;
        }
        return interfaceC0447at.f();
    }

    public final void g(InterfaceC0447at interfaceC0447at) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f11088l;
            if (i6 < arrayList.size()) {
                interfaceC0447at.b((Vz) arrayList.get(i6));
                i6++;
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        InterfaceC0447at interfaceC0447at = this.f11097u;
        if (interfaceC0447at != null) {
            try {
                interfaceC0447at.j();
            } finally {
                this.f11097u = null;
            }
        }
    }
}
