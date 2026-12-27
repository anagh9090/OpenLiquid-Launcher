package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import q3.C2030b;

/* renamed from: com.google.android.gms.internal.ads.vr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1364vr implements InterfaceC1320ur {

    /* renamed from: a, reason: collision with root package name */
    public final Context f15052a;

    /* renamed from: p, reason: collision with root package name */
    public final int f15065p;

    /* renamed from: b, reason: collision with root package name */
    public long f15053b = 0;

    /* renamed from: c, reason: collision with root package name */
    public long f15054c = -1;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15055d = false;

    /* renamed from: q, reason: collision with root package name */
    public int f15066q = 2;

    /* renamed from: r, reason: collision with root package name */
    public int f15067r = 2;
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f15056f = "";
    public String g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f15057h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f15058i = "";

    /* renamed from: j, reason: collision with root package name */
    public int f15059j = 2;

    /* renamed from: k, reason: collision with root package name */
    public String f15060k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f15061l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f15062m = "";

    /* renamed from: n, reason: collision with root package name */
    public boolean f15063n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f15064o = false;

    public C1364vr(Context context, int i6) {
        this.f15052a = context;
        this.f15065p = i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final InterfaceC1320ur B(String str) {
        synchronized (this) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.T7)).booleanValue()) {
                this.f15062m = str;
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final InterfaceC1320ur H(String str) {
        synchronized (this) {
            this.f15057h = str;
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final InterfaceC1320ur a(int i6) {
        synchronized (this) {
            this.f15059j = i6;
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final InterfaceC1320ur a0(String str) {
        synchronized (this) {
            this.f15058i = str;
        }
        return this;
    }

    public final synchronized void b() {
        A1.r.f67A.f75j.getClass();
        this.f15054c = SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final InterfaceC1320ur c(int i6) {
        synchronized (this) {
            this.f15066q = i6;
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final /* bridge */ /* synthetic */ InterfaceC1320ur d() {
        h();
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        r2.g = r0.f15946b0;
     */
    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC1320ur e(C2030b c2030b) {
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(((Bq) c2030b.f23488l).f7398b)) {
                    this.f15056f = ((Bq) c2030b.f23488l).f7398b;
                }
                Iterator it = ((List) c2030b.f23487k).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C1539zq c1539zq = (C1539zq) it.next();
                    if (!TextUtils.isEmpty(c1539zq.f15946b0)) {
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final InterfaceC1320ur f(Throwable th) {
        synchronized (this) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.T7)).booleanValue()) {
                String a6 = E1.f.a(C0363Sb.g(th), "SHA-256");
                if (a6 == null) {
                    a6 = "";
                }
                this.f15061l = a6;
                String g = C0363Sb.g(th);
                Cl q5 = Cl.q(new C1454xt('\n'));
                g.getClass();
                this.f15060k = (String) ((Jt) ((Kt) q5.f7545l).m(q5, g)).next();
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final InterfaceC1320ur g(boolean z5) {
        synchronized (this) {
            this.f15055d = z5;
        }
        return this;
    }

    public final synchronized void h() {
        Configuration configuration;
        A1.r rVar = A1.r.f67A;
        this.e = rVar.e.B(this.f15052a);
        Resources resources = this.f15052a.getResources();
        int i6 = 2;
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            i6 = configuration.orientation == 2 ? 4 : 3;
        }
        this.f15067r = i6;
        rVar.f75j.getClass();
        this.f15053b = SystemClock.elapsedRealtime();
        this.f15064o = true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final /* bridge */ /* synthetic */ InterfaceC1320ur i() {
        b();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final synchronized boolean k() {
        return this.f15064o;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final boolean l() {
        if (!TextUtils.isEmpty(this.f15057h)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final synchronized C1408wr o() {
        try {
            if (this.f15063n) {
                return null;
            }
            this.f15063n = true;
            if (!this.f15064o) {
                h();
            }
            if (this.f15054c < 0) {
                b();
            }
            return new C1408wr(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1320ur
    public final InterfaceC1320ur p(B1.A0 a02) {
        synchronized (this) {
            try {
                IBinder iBinder = a02.f293o;
                if (iBinder != null) {
                    Bh bh = (Bh) iBinder;
                    String str = bh.f7345n;
                    if (!TextUtils.isEmpty(str)) {
                        this.f15056f = str;
                    }
                    String str2 = bh.f7343l;
                    if (!TextUtils.isEmpty(str2)) {
                        this.g = str2;
                    }
                }
            } finally {
            }
        }
        return this;
    }
}
