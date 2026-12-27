package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OC implements InterfaceC0686gD {

    /* renamed from: a, reason: collision with root package name */
    public final Im f9568a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9569b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9570c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9571d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9572f;
    public final HashMap g;

    /* renamed from: h, reason: collision with root package name */
    public long f9573h;

    public OC() {
        Im im = new Im();
        j(2500, 0, "bufferForPlaybackMs", "0");
        j(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        j(50000, 2500, "minBufferMs", "bufferForPlaybackMs");
        j(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        j(50000, 50000, "maxBufferMs", "minBufferMs");
        j(0, 0, "backBufferDurationMs", "0");
        this.f9568a = im;
        long u4 = AbstractC1230sp.u(50000L);
        this.f9569b = u4;
        this.f9570c = u4;
        this.f9571d = AbstractC1230sp.u(2500L);
        this.e = AbstractC1230sp.u(5000L);
        this.f9572f = AbstractC1230sp.u(0L);
        this.g = new HashMap();
        this.f9573h = -1L;
    }

    public static void j(int i6, int i7, String str, String str2) {
        boolean z5;
        String o5 = Up.o(str, " cannot be less than ", str2);
        if (i6 >= i7) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.S(o5, z5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final boolean a(C0642fD c0642fD) {
        long j6;
        int i6;
        boolean z5 = c0642fD.f12108d;
        long j7 = c0642fD.f12106b;
        float f6 = c0642fD.f12107c;
        int i7 = AbstractC1230sp.f14158a;
        if (f6 != 1.0f) {
            j7 = Math.round(j7 / f6);
        }
        if (z5) {
            j6 = this.e;
        } else {
            j6 = this.f9571d;
        }
        long j8 = c0642fD.e;
        if (j8 != -9223372036854775807L) {
            j6 = Math.min(j8 / 2, j6);
        }
        if (j6 > 0 && j7 < j6) {
            Im im = this.f9568a;
            synchronized (im) {
                i6 = im.f8763b * 65536;
            }
            if (i6 < h()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final void b(OD od, VE[] veArr, InterfaceC0951mG[] interfaceC0951mGArr) {
        NC nc = (NC) this.g.get(od);
        nc.getClass();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int length = veArr.length;
            int i8 = 13107200;
            if (i6 >= 2) {
                break;
            }
            if (interfaceC0951mGArr[i6] != null) {
                if (veArr[i6].f10581l != 1) {
                    i8 = 131072000;
                }
                i7 += i8;
            }
            i6++;
        }
        nc.f9448b = Math.max(13107200, i7);
        boolean isEmpty = this.g.isEmpty();
        Im im = this.f9568a;
        if (isEmpty) {
            synchronized (im) {
                im.x(0);
            }
        } else {
            im.x(h());
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final void c(OD od) {
        if (this.g.remove(od) != null) {
            boolean isEmpty = this.g.isEmpty();
            Im im = this.f9568a;
            if (isEmpty) {
                synchronized (im) {
                    im.x(0);
                }
            } else {
                im.x(h());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final boolean d(C0642fD c0642fD) {
        int i6;
        NC nc = (NC) this.g.get(c0642fD.f12105a);
        nc.getClass();
        Im im = this.f9568a;
        synchronized (im) {
            i6 = im.f8763b * 65536;
        }
        int h6 = h();
        long j6 = this.f9570c;
        long j7 = this.f9569b;
        float f6 = c0642fD.f12107c;
        if (f6 > 1.0f) {
            j7 = Math.min(AbstractC1230sp.t(j7, f6), j6);
        }
        long max = Math.max(j7, 500000L);
        long j8 = c0642fD.f12106b;
        boolean z5 = false;
        if (j8 < max) {
            if (i6 < h6) {
                z5 = true;
            }
            nc.f9447a = z5;
            if (!z5 && j8 < 500000) {
                AbstractC0821jb.x("Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j8 >= j6 || i6 >= h6) {
            nc.f9447a = false;
        }
        return nc.f9447a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final long e() {
        return this.f9572f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final void f(OD od) {
        if (this.g.remove(od) != null) {
            boolean isEmpty = this.g.isEmpty();
            Im im = this.f9568a;
            if (isEmpty) {
                synchronized (im) {
                    im.x(0);
                }
            } else {
                im.x(h());
            }
        }
        if (this.g.isEmpty()) {
            this.f9573h = -1L;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final void g(OD od) {
        long id = Thread.currentThread().getId();
        long j6 = this.f9573h;
        boolean z5 = true;
        if (j6 != -1 && j6 != id) {
            z5 = false;
        }
        if (z5) {
            this.f9573h = id;
            HashMap hashMap = this.g;
            if (!hashMap.containsKey(od)) {
                hashMap.put(od, new Object());
            }
            NC nc = (NC) hashMap.get(od);
            nc.getClass();
            nc.f9448b = 13107200;
            nc.f9447a = false;
            return;
        }
        throw new IllegalStateException("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
    }

    public final int h() {
        Iterator it = this.g.values().iterator();
        int i6 = 0;
        while (it.hasNext()) {
            i6 += ((NC) it.next()).f9448b;
        }
        return i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final Im i() {
        return this.f9568a;
    }
}
