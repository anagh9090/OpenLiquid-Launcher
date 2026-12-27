package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.de, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC0563de extends AbstractC0329Md implements TextureView.SurfaceTextureListener, InterfaceC0359Rd {

    /* renamed from: A, reason: collision with root package name */
    public int f11846A;

    /* renamed from: B, reason: collision with root package name */
    public int f11847B;

    /* renamed from: C, reason: collision with root package name */
    public float f11848C;

    /* renamed from: m, reason: collision with root package name */
    public final C0354Qe f11849m;

    /* renamed from: n, reason: collision with root package name */
    public final C0389Wd f11850n;

    /* renamed from: o, reason: collision with root package name */
    public final C0383Vd f11851o;

    /* renamed from: p, reason: collision with root package name */
    public C0347Pd f11852p;

    /* renamed from: q, reason: collision with root package name */
    public Surface f11853q;

    /* renamed from: r, reason: collision with root package name */
    public C0258Be f11854r;

    /* renamed from: s, reason: collision with root package name */
    public String f11855s;

    /* renamed from: t, reason: collision with root package name */
    public String[] f11856t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f11857u;

    /* renamed from: v, reason: collision with root package name */
    public int f11858v;

    /* renamed from: w, reason: collision with root package name */
    public C0377Ud f11859w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f11860x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f11861y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f11862z;

    public TextureViewSurfaceTextureListenerC0563de(Context context, C0389Wd c0389Wd, C0354Qe c0354Qe, boolean z5, C0383Vd c0383Vd) {
        super(context);
        this.f11858v = 1;
        this.f11849m = c0354Qe;
        this.f11850n = c0389Wd;
        this.f11860x = z5;
        this.f11851o = c0383Vd;
        setSurfaceTextureListener(this);
        C1425x7 c1425x7 = c0389Wd.f10792d;
        C1513z7 c1513z7 = c0389Wd.e;
        L.s(c1513z7, c1425x7, "vpc2");
        c0389Wd.f10795i = true;
        c1513z7.b("vpn", r());
        c0389Wd.f10800n = this;
    }

    public static String E(String str, Exception exc) {
        return str + "/" + exc.getClass().getCanonicalName() + ":" + exc.getMessage();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void A() {
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0407Zd(this, 0));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void B(int i6) {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            C1439xe c1439xe = c0258Be.f7321l;
            synchronized (c1439xe) {
                c1439xe.f15316d = i6 * 1000;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void C(int i6) {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            C1439xe c1439xe = c0258Be.f7321l;
            synchronized (c1439xe) {
                c1439xe.e = i6 * 1000;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void D(int i6) {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            C1439xe c1439xe = c0258Be.f7321l;
            synchronized (c1439xe) {
                c1439xe.f15315c = i6 * 1000;
            }
        }
    }

    public final void F() {
        if (!this.f11861y) {
            this.f11861y = true;
            com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0407Zd(this, 7));
            m();
            C0389Wd c0389Wd = this.f11850n;
            if (c0389Wd.f10795i && !c0389Wd.f10796j) {
                L.s(c0389Wd.e, c0389Wd.f10792d, "vfr2");
                c0389Wd.f10796j = true;
            }
            if (this.f11862z) {
                t();
            }
        }
    }

    public final void G(boolean z5, Integer num) {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null && !z5) {
            c0258Be.f7316A = num;
            return;
        }
        if (this.f11855s != null && this.f11853q != null) {
            if (z5) {
                if (K()) {
                    BD bd = c0258Be.f7326q;
                    bd.f7297n.a();
                    bd.f7296m.w();
                    H();
                } else {
                    E1.k.h("No valid ExoPlayerAdapter exists when switch source.");
                    return;
                }
            }
            if (this.f11855s.startsWith("cache:")) {
                AbstractC1088pe V02 = this.f11849m.f9850k.V0(this.f11855s);
                if (V02 instanceof C1307ue) {
                    C1307ue c1307ue = (C1307ue) V02;
                    synchronized (c1307ue) {
                        c1307ue.f14794q = true;
                        c1307ue.notify();
                    }
                    C0258Be c0258Be2 = c1307ue.f14791n;
                    c0258Be2.f7329t = null;
                    c1307ue.f14791n = null;
                    this.f11854r = c0258Be2;
                    c0258Be2.f7316A = num;
                    if (c0258Be2.f7326q == null) {
                        E1.k.h("Precached video player has been released.");
                        return;
                    }
                } else if (V02 instanceof C1263te) {
                    C1263te c1263te = (C1263te) V02;
                    com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                    C0354Qe c0354Qe = this.f11849m;
                    j6.w(c0354Qe.getContext(), c0354Qe.f9850k.f10189o.f1050k);
                    ByteBuffer t5 = c1263te.t();
                    boolean z6 = c1263te.f14308x;
                    String str = c1263te.f14298n;
                    if (str == null) {
                        E1.k.h("Stream cache URL is null.");
                        return;
                    }
                    C0354Qe c0354Qe2 = this.f11849m;
                    C0258Be c0258Be3 = new C0258Be(c0354Qe2.getContext(), this.f11851o, c0354Qe2, num);
                    E1.k.g("ExoPlayerAdapter initialized.");
                    this.f11854r = c0258Be3;
                    c0258Be3.p(new Uri[]{Uri.parse(str)}, t5, z6);
                } else {
                    E1.k.h("Stream cache miss: ".concat(String.valueOf(this.f11855s)));
                    return;
                }
            } else {
                C0354Qe c0354Qe3 = this.f11849m;
                C0258Be c0258Be4 = new C0258Be(c0354Qe3.getContext(), this.f11851o, c0354Qe3, num);
                E1.k.g("ExoPlayerAdapter initialized.");
                this.f11854r = c0258Be4;
                com.google.android.gms.ads.internal.util.J j7 = A1.r.f67A.f70c;
                C0354Qe c0354Qe4 = this.f11849m;
                j7.w(c0354Qe4.getContext(), c0354Qe4.f9850k.f10189o.f1050k);
                Uri[] uriArr = new Uri[this.f11856t.length];
                int i6 = 0;
                while (true) {
                    String[] strArr = this.f11856t;
                    if (i6 >= strArr.length) {
                        break;
                    }
                    uriArr[i6] = Uri.parse(strArr[i6]);
                    i6++;
                }
                C0258Be c0258Be5 = this.f11854r;
                c0258Be5.getClass();
                c0258Be5.p(uriArr, ByteBuffer.allocate(0), false);
            }
            this.f11854r.f7329t = this;
            I(this.f11853q);
            BD bd2 = this.f11854r.f7326q;
            if (bd2 != null) {
                int c6 = bd2.c();
                this.f11858v = c6;
                if (c6 == 3) {
                    F();
                }
            }
        }
    }

    public final void H() {
        if (this.f11854r != null) {
            I(null);
            C0258Be c0258Be = this.f11854r;
            if (c0258Be != null) {
                c0258Be.f7329t = null;
                BD bd = c0258Be.f7326q;
                if (bd != null) {
                    bd.f7297n.a();
                    bd.f7296m.i1(c0258Be);
                    BD bd2 = c0258Be.f7326q;
                    bd2.f7297n.a();
                    bd2.f7296m.C1();
                    c0258Be.f7326q = null;
                    C0258Be.f7315F.decrementAndGet();
                }
                this.f11854r = null;
            }
            this.f11858v = 1;
            this.f11857u = false;
            this.f11861y = false;
            this.f11862z = false;
        }
    }

    public final void I(Surface surface) {
        int i6;
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            try {
                BD bd = c0258Be.f7326q;
                if (bd != null) {
                    bd.f7297n.a();
                    ZC zc = bd.f7296m;
                    zc.v1();
                    zc.r1(surface);
                    if (surface == null) {
                        i6 = 0;
                    } else {
                        i6 = -1;
                    }
                    zc.p1(i6, i6);
                    return;
                }
                return;
            } catch (IOException unused) {
                E1.k.j(5);
                return;
            }
        }
        E1.k.h("Trying to set surface before player is initialized.");
    }

    public final boolean J() {
        return K() && this.f11858v != 1;
    }

    public final boolean K() {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null && c0258Be.f7326q != null && !this.f11857u) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void a(int i6) {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            C1439xe c1439xe = c0258Be.f7321l;
            synchronized (c1439xe) {
                c1439xe.f15314b = i6 * 1000;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void b(int i6) {
        C0258Be c0258Be;
        if (this.f11858v != i6) {
            this.f11858v = i6;
            if (i6 != 3) {
                if (i6 == 4) {
                    if (this.f11851o.f10677a && (c0258Be = this.f11854r) != null) {
                        c0258Be.q(false);
                    }
                    this.f11850n.f10799m = false;
                    C0401Yd c0401Yd = this.f9336l;
                    c0401Yd.f11052d = false;
                    c0401Yd.a();
                    com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0407Zd(this, 6));
                    return;
                }
                return;
            }
            F();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void c(int i6, int i7) {
        float f6;
        this.f11846A = i6;
        this.f11847B = i7;
        if (i7 > 0) {
            f6 = i6 / i7;
        } else {
            f6 = 1.0f;
        }
        if (this.f11848C != f6) {
            this.f11848C = f6;
            requestLayout();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void d(long j6, boolean z5) {
        if (this.f11849m != null) {
            AbstractC0257Bd.e.execute(new RunnableC0432ae(this, z5, j6, 0));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void e(IOException iOException) {
        String E5 = E("onLoadException", iOException);
        E1.k.h("ExoPlayerAdapter exception: ".concat(E5));
        A1.r.f67A.g.h("AdExoPlayerView.onException", iOException);
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0476be(this, E5, 0));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void f(String str, Exception exc) {
        C0258Be c0258Be;
        String E5 = E(str, exc);
        E1.k.h("ExoPlayerAdapter error: ".concat(E5));
        this.f11857u = true;
        if (this.f11851o.f10677a && (c0258Be = this.f11854r) != null) {
            c0258Be.q(false);
        }
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0476be(this, E5, 1));
        A1.r.f67A.g.h("AdExoPlayerView.onError", exc);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void g(int i6) {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            Iterator it = c0258Be.f7319D.iterator();
            while (it.hasNext()) {
                C1395we c1395we = (C1395we) ((WeakReference) it.next()).get();
                if (c1395we != null) {
                    c1395we.f15170B = i6;
                    Iterator it2 = c1395we.f15171C.iterator();
                    while (it2.hasNext()) {
                        Socket socket = (Socket) it2.next();
                        if (!socket.isClosed()) {
                            try {
                                socket.setReceiveBufferSize(c1395we.f15170B);
                            } catch (SocketException unused) {
                                E1.k.j(5);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void h(String str, String[] strArr, Integer num) {
        if (str == null) {
            return;
        }
        if (strArr == null) {
            this.f11856t = new String[]{str};
        } else {
            this.f11856t = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        String str2 = this.f11855s;
        boolean z5 = false;
        if (this.f11851o.f10685k && str2 != null && !str.equals(str2) && this.f11858v == 4) {
            z5 = true;
        }
        this.f11855s = str;
        G(z5, num);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final int i() {
        if (J()) {
            return (int) this.f11854r.f7326q.l1();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final int j() {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            return c0258Be.f7331v;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final int k() {
        if (J()) {
            return (int) this.f11854r.f7326q.m1();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final int l() {
        return this.f11847B;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0395Xd
    public final void m() {
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0407Zd(this, 2));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final int n() {
        return this.f11846A;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final long o() {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            return c0258Be.s();
        }
        return -1L;
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f6 = this.f11848C;
        if (f6 != 0.0f && this.f11859w == null) {
            float f7 = measuredWidth;
            float f8 = f7 / measuredHeight;
            if (f6 > f8) {
                measuredHeight = (int) (f7 / f6);
            }
            if (f6 < f8) {
                measuredWidth = (int) (measuredHeight * f6);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        C0377Ud c0377Ud = this.f11859w;
        if (c0377Ud != null) {
            c0377Ud.b(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i6, int i7) {
        C0258Be c0258Be;
        int i8;
        SurfaceTexture surfaceTexture2;
        if (this.f11860x) {
            C0377Ud c0377Ud = new C0377Ud(getContext());
            this.f11859w = c0377Ud;
            c0377Ud.f10436w = i6;
            c0377Ud.f10435v = i7;
            c0377Ud.f10438y = surfaceTexture;
            c0377Ud.start();
            C0377Ud c0377Ud2 = this.f11859w;
            if (c0377Ud2.f10438y == null) {
                surfaceTexture2 = null;
            } else {
                try {
                    c0377Ud2.f10416D.await();
                } catch (InterruptedException unused) {
                }
                surfaceTexture2 = c0377Ud2.f10437x;
            }
            if (surfaceTexture2 != null) {
                surfaceTexture = surfaceTexture2;
            } else {
                this.f11859w.c();
                this.f11859w = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.f11853q = surface;
        if (this.f11854r == null) {
            G(false, null);
        } else {
            I(surface);
            if (!this.f11851o.f10677a && (c0258Be = this.f11854r) != null) {
                c0258Be.q(true);
            }
        }
        int i9 = this.f11846A;
        float f6 = 1.0f;
        if (i9 != 0 && (i8 = this.f11847B) != 0) {
            if (i8 > 0) {
                f6 = i9 / i8;
            }
            if (this.f11848C != f6) {
                this.f11848C = f6;
                requestLayout();
            }
        } else {
            if (i7 > 0) {
                f6 = i6 / i7;
            }
            if (this.f11848C != f6) {
                this.f11848C = f6;
                requestLayout();
            }
        }
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0407Zd(this, 5));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        s();
        C0377Ud c0377Ud = this.f11859w;
        if (c0377Ud != null) {
            c0377Ud.c();
            this.f11859w = null;
        }
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            if (c0258Be != null) {
                c0258Be.q(false);
            }
            Surface surface = this.f11853q;
            if (surface != null) {
                surface.release();
            }
            this.f11853q = null;
            I(null);
        }
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0407Zd(this, 3));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i6, int i7) {
        C0377Ud c0377Ud = this.f11859w;
        if (c0377Ud != null) {
            c0377Ud.b(i6, i7);
        }
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0317Kd(this, i6, i7, 1));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f11850n.b(this);
        this.f9335k.a(surfaceTexture, this.f11852p);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        com.google.android.gms.ads.internal.util.E.k("AdExoPlayerView3 window visibility changed to " + i6);
        com.google.android.gms.ads.internal.util.J.f6997l.post(new G0.n(i6, 7, this));
        super.onWindowVisibilityChanged(i6);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final long p() {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            if (c0258Be.f7318C != null && c0258Be.f7318C.f15560y) {
                return 0L;
            }
            return c0258Be.f7330u;
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final long q() {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            return c0258Be.o();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final String r() {
        return "ExoPlayer/2".concat(true != this.f11860x ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void s() {
        C0258Be c0258Be;
        if (J()) {
            if (this.f11851o.f10677a && (c0258Be = this.f11854r) != null) {
                c0258Be.q(false);
            }
            BD bd = this.f11854r.f7326q;
            bd.f7297n.a();
            bd.f7296m.y1(false);
            this.f11850n.f10799m = false;
            C0401Yd c0401Yd = this.f9336l;
            c0401Yd.f11052d = false;
            c0401Yd.a();
            com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0407Zd(this, 4));
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void t() {
        C0258Be c0258Be;
        if (J()) {
            if (this.f11851o.f10677a && (c0258Be = this.f11854r) != null) {
                c0258Be.q(true);
            }
            BD bd = this.f11854r.f7326q;
            bd.f7297n.a();
            bd.f7296m.y1(true);
            C0389Wd c0389Wd = this.f11850n;
            c0389Wd.f10799m = true;
            if (c0389Wd.f10796j && !c0389Wd.f10797k) {
                L.s(c0389Wd.e, c0389Wd.f10792d, "vfp2");
                c0389Wd.f10797k = true;
            }
            C0401Yd c0401Yd = this.f9336l;
            c0401Yd.f11052d = true;
            c0401Yd.a();
            this.f9335k.f10150c = true;
            com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0407Zd(this, 1));
            return;
        }
        this.f11862z = true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void u(int i6) {
        if (J()) {
            long j6 = i6;
            BD bd = this.f11854r.f7326q;
            bd.T0(bd.W0(), j6);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void v(C0347Pd c0347Pd) {
        this.f11852p = c0347Pd;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void w(String str) {
        if (str != null) {
            h(str, null, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void x() {
        if (K()) {
            BD bd = this.f11854r.f7326q;
            bd.f7297n.a();
            bd.f7296m.w();
            H();
        }
        C0389Wd c0389Wd = this.f11850n;
        c0389Wd.f10799m = false;
        C0401Yd c0401Yd = this.f9336l;
        c0401Yd.f11052d = false;
        c0401Yd.a();
        c0389Wd.a();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void y(float f6, float f7) {
        C0377Ud c0377Ud = this.f11859w;
        if (c0377Ud != null) {
            c0377Ud.d(f6, f7);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final Integer z() {
        C0258Be c0258Be = this.f11854r;
        if (c0258Be != null) {
            return c0258Be.f7316A;
        }
        return null;
    }
}
