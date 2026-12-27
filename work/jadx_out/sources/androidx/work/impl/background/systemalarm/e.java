package androidx.work.impl.background.systemalarm;

import J0.n;
import Q0.i;
import R0.l;
import R0.s;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import com.google.android.gms.internal.ads.Up;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e implements N0.b, K0.a, s {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f6619t = 0;

    /* renamed from: k, reason: collision with root package name */
    public final Context f6620k;

    /* renamed from: l, reason: collision with root package name */
    public final int f6621l;

    /* renamed from: m, reason: collision with root package name */
    public final String f6622m;

    /* renamed from: n, reason: collision with root package name */
    public final g f6623n;

    /* renamed from: o, reason: collision with root package name */
    public final N0.c f6624o;

    /* renamed from: r, reason: collision with root package name */
    public PowerManager.WakeLock f6627r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f6628s = false;

    /* renamed from: q, reason: collision with root package name */
    public int f6626q = 0;

    /* renamed from: p, reason: collision with root package name */
    public final Object f6625p = new Object();

    static {
        n.e("DelayMetCommandHandler");
    }

    public e(Context context, int i6, String str, g gVar) {
        this.f6620k = context;
        this.f6621l = i6;
        this.f6623n = gVar;
        this.f6622m = str;
        this.f6624o = new N0.c(context, gVar.f6633l, this);
    }

    @Override // K0.a
    public final void a(String str, boolean z5) {
        n.c().a(new Throwable[0]);
        b();
        int i6 = this.f6621l;
        g gVar = this.f6623n;
        Context context = this.f6620k;
        if (z5) {
            gVar.f(new D.b(gVar, b.c(context, this.f6622m), i6, 4));
        }
        if (this.f6628s) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_CONSTRAINTS_CHANGED");
            gVar.f(new D.b(gVar, intent, i6, 4));
        }
    }

    public final void b() {
        synchronized (this.f6625p) {
            try {
                this.f6624o.d();
                this.f6623n.f6634m.b(this.f6622m);
                PowerManager.WakeLock wakeLock = this.f6627r;
                if (wakeLock != null && wakeLock.isHeld()) {
                    n c6 = n.c();
                    Objects.toString(this.f6627r);
                    c6.a(new Throwable[0]);
                    this.f6627r.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        StringBuilder sb = new StringBuilder();
        String str = this.f6622m;
        sb.append(str);
        sb.append(" (");
        this.f6627r = l.a(this.f6620k, Up.p(sb, this.f6621l, ")"));
        n c6 = n.c();
        Objects.toString(this.f6627r);
        c6.a(new Throwable[0]);
        this.f6627r.acquire();
        i h6 = this.f6623n.f6636o.f1846m.t().h(str);
        if (h6 == null) {
            f();
            return;
        }
        boolean b2 = h6.b();
        this.f6628s = b2;
        if (!b2) {
            n.c().a(new Throwable[0]);
            e(Collections.singletonList(str));
        } else {
            this.f6624o.c(Collections.singletonList(h6));
        }
    }

    @Override // N0.b
    public final void d(ArrayList arrayList) {
        f();
    }

    @Override // N0.b
    public final void e(List list) {
        if (!list.contains(this.f6622m)) {
            return;
        }
        synchronized (this.f6625p) {
            try {
                if (this.f6626q == 0) {
                    this.f6626q = 1;
                    n.c().a(new Throwable[0]);
                    if (this.f6623n.f6635n.h(this.f6622m, null)) {
                        this.f6623n.f6634m.a(this.f6622m, this);
                    } else {
                        b();
                    }
                } else {
                    n.c().a(new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (this.f6625p) {
            try {
                if (this.f6626q < 2) {
                    this.f6626q = 2;
                    n.c().a(new Throwable[0]);
                    Context context = this.f6620k;
                    String str = this.f6622m;
                    Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
                    intent.setAction("ACTION_STOP_WORK");
                    intent.putExtra("KEY_WORKSPEC_ID", str);
                    g gVar = this.f6623n;
                    gVar.f(new D.b(gVar, intent, this.f6621l, 4));
                    if (this.f6623n.f6635n.e(this.f6622m)) {
                        n.c().a(new Throwable[0]);
                        Intent c6 = b.c(this.f6620k, this.f6622m);
                        g gVar2 = this.f6623n;
                        gVar2.f(new D.b(gVar2, c6, this.f6621l, 4));
                    } else {
                        n.c().a(new Throwable[0]);
                    }
                } else {
                    n.c().a(new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
