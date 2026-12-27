package androidx.work.impl.background.systemalarm;

import J0.n;
import R0.j;
import R0.l;
import android.content.Intent;
import android.os.PowerManager;
import java.util.Objects;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6629k;

    /* renamed from: l, reason: collision with root package name */
    public final g f6630l;

    public /* synthetic */ f(g gVar, int i6) {
        this.f6629k = i6;
        this.f6630l = gVar;
    }

    private final void a() {
        int i6 = 1;
        synchronized (this.f6630l.f6639r) {
            g gVar = this.f6630l;
            gVar.f6640s = (Intent) gVar.f6639r.get(0);
        }
        Intent intent = this.f6630l.f6640s;
        if (intent != null) {
            String action = intent.getAction();
            int intExtra = this.f6630l.f6640s.getIntExtra("KEY_START_ID", 0);
            n c6 = n.c();
            int i7 = g.f6631u;
            String.format("Processing command %s, %s", this.f6630l.f6640s, Integer.valueOf(intExtra));
            c6.a(new Throwable[0]);
            PowerManager.WakeLock a6 = l.a(this.f6630l.f6632k, action + " (" + intExtra + ")");
            try {
                n c7 = n.c();
                Objects.toString(a6);
                c7.a(new Throwable[0]);
                a6.acquire();
                g gVar2 = this.f6630l;
                gVar2.f6637p.e(gVar2.f6640s, intExtra, gVar2);
                n c8 = n.c();
                a6.toString();
                c8.a(new Throwable[0]);
                a6.release();
                g gVar3 = this.f6630l;
                gVar3.f(new f(gVar3, i6));
            } catch (Throwable th) {
                try {
                    n c9 = n.c();
                    int i8 = g.f6631u;
                    c9.b(th);
                    n c10 = n.c();
                    Objects.toString(a6);
                    c10.a(new Throwable[0]);
                    a6.release();
                    g gVar4 = this.f6630l;
                    gVar4.f(new f(gVar4, i6));
                } catch (Throwable th2) {
                    n c11 = n.c();
                    int i9 = g.f6631u;
                    Objects.toString(a6);
                    c11.a(new Throwable[0]);
                    a6.release();
                    g gVar5 = this.f6630l;
                    gVar5.f(new f(gVar5, i6));
                    throw th2;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6629k) {
            case 0:
                a();
                return;
            default:
                g gVar = this.f6630l;
                gVar.getClass();
                n c6 = n.c();
                int i6 = g.f6631u;
                c6.a(new Throwable[0]);
                gVar.c();
                synchronized (gVar.f6639r) {
                    try {
                        if (gVar.f6640s != null) {
                            n c7 = n.c();
                            String.format("Removing command %s", gVar.f6640s);
                            c7.a(new Throwable[0]);
                            if (((Intent) gVar.f6639r.remove(0)).equals(gVar.f6640s)) {
                                gVar.f6640s = null;
                            } else {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                        }
                        j jVar = (j) gVar.f6633l.f21497l;
                        if (!gVar.f6637p.d() && gVar.f6639r.isEmpty() && !jVar.a()) {
                            n.c().a(new Throwable[0]);
                            SystemAlarmService systemAlarmService = gVar.f6641t;
                            if (systemAlarmService != null) {
                                systemAlarmService.b();
                            }
                        } else if (!gVar.f6639r.isEmpty()) {
                            gVar.g();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
