package V1;

import W1.AbstractC0140e;
import W1.C0142g;
import W1.G;
import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.Xs;
import h2.AbstractC1784b;
import h2.AbstractC1785c;
import i2.AbstractC1826c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import r.C2035a;
import r.C2040f;

/* renamed from: V1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0135d implements Handler.Callback {

    /* renamed from: C, reason: collision with root package name */
    public static C0135d f3687C;

    /* renamed from: k, reason: collision with root package name */
    public long f3689k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3690l;

    /* renamed from: m, reason: collision with root package name */
    public W1.n f3691m;

    /* renamed from: n, reason: collision with root package name */
    public Y1.c f3692n;

    /* renamed from: o, reason: collision with root package name */
    public final Context f3693o;

    /* renamed from: p, reason: collision with root package name */
    public final T1.e f3694p;

    /* renamed from: q, reason: collision with root package name */
    public final g2.g f3695q;

    /* renamed from: r, reason: collision with root package name */
    public final AtomicInteger f3696r;

    /* renamed from: s, reason: collision with root package name */
    public final AtomicInteger f3697s;

    /* renamed from: t, reason: collision with root package name */
    public final ConcurrentHashMap f3698t;

    /* renamed from: u, reason: collision with root package name */
    public m f3699u;

    /* renamed from: v, reason: collision with root package name */
    public final C2040f f3700v;

    /* renamed from: w, reason: collision with root package name */
    public final C2040f f3701w;

    /* renamed from: x, reason: collision with root package name */
    public final Xs f3702x;

    /* renamed from: y, reason: collision with root package name */
    public volatile boolean f3703y;

    /* renamed from: z, reason: collision with root package name */
    public static final Status f3688z = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* renamed from: A, reason: collision with root package name */
    public static final Status f3685A = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* renamed from: B, reason: collision with root package name */
    public static final Object f3686B = new Object();

    public C0135d(Context context, Looper looper) {
        T1.e eVar = T1.e.f3187d;
        this.f3689k = 10000L;
        this.f3690l = false;
        this.f3696r = new AtomicInteger(1);
        this.f3697s = new AtomicInteger(0);
        this.f3698t = new ConcurrentHashMap(5, 0.75f, 1);
        this.f3699u = null;
        this.f3700v = new C2040f(0);
        this.f3701w = new C2040f(0);
        this.f3703y = true;
        this.f3693o = context;
        Xs xs = new Xs(looper, this, 1);
        this.f3702x = xs;
        this.f3694p = eVar;
        this.f3695q = new g2.g(11);
        PackageManager packageManager = context.getPackageManager();
        if (a2.b.f4609f == null) {
            a2.b.f4609f = Boolean.valueOf(a2.b.e() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (a2.b.f4609f.booleanValue()) {
            this.f3703y = false;
        }
        xs.sendMessage(xs.obtainMessage(6));
    }

    public static Status d(C0133b c0133b, T1.b bVar) {
        String str = (String) c0133b.f3677b.f22688m;
        String valueOf = String.valueOf(bVar);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), bVar.f3178m, bVar);
    }

    public static C0135d g(Context context) {
        C0135d c0135d;
        synchronized (f3686B) {
            try {
                if (f3687C == null) {
                    Looper looper = G.b().getLooper();
                    Context applicationContext = context.getApplicationContext();
                    Object obj = T1.e.f3186c;
                    f3687C = new C0135d(applicationContext, looper);
                }
                c0135d = f3687C;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0135d;
    }

    public final void a(m mVar) {
        synchronized (f3686B) {
            try {
                if (this.f3699u != mVar) {
                    this.f3699u = mVar;
                    this.f3700v.clear();
                }
                this.f3700v.addAll(mVar.f3717p);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        if (!this.f3690l) {
            W1.m mVar = (W1.m) W1.l.b().f3898k;
            if (mVar == null || mVar.f3900l) {
                int i6 = ((SparseIntArray) this.f3695q.f21504l).get(203400000, -1);
                if (i6 != -1 && i6 != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean c(T1.b bVar, int i6) {
        boolean z5;
        T1.e eVar = this.f3694p;
        eVar.getClass();
        Context context = this.f3693o;
        if (!c2.a.F(context)) {
            int i7 = bVar.f3177l;
            PendingIntent pendingIntent = bVar.f3178m;
            if (i7 != 0 && pendingIntent != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                pendingIntent = null;
                Intent b2 = eVar.b(i7, context, null);
                if (b2 != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, b2, AbstractC1826c.f21841a | 134217728);
                }
            }
            if (pendingIntent != null) {
                int i8 = GoogleApiActivity.f7096l;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i6);
                intent.putExtra("notify_manager", true);
                eVar.g(context, i7, PendingIntent.getActivity(context, 0, intent, AbstractC1785c.f21622a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final o e(U1.f fVar) {
        C0133b c0133b = fVar.f3542o;
        ConcurrentHashMap concurrentHashMap = this.f3698t;
        o oVar = (o) concurrentHashMap.get(c0133b);
        if (oVar == null) {
            oVar = new o(this, fVar);
            concurrentHashMap.put(c0133b, oVar);
        }
        if (oVar.f3721l.l()) {
            this.f3701w.add(c0133b);
        }
        oVar.j();
        return oVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(r2.g gVar, int i6, U1.f fVar) {
        long j6;
        C0135d c0135d;
        if (i6 != 0) {
            C0133b c0133b = fVar.f3542o;
            t tVar = null;
            if (b()) {
                W1.m mVar = (W1.m) W1.l.b().f3898k;
                boolean z5 = true;
                if (mVar != null) {
                    if (mVar.f3900l) {
                        o oVar = (o) this.f3698t.get(c0133b);
                        if (oVar != null) {
                            Object obj = oVar.f3721l;
                            if (obj instanceof AbstractC0140e) {
                                AbstractC0140e abstractC0140e = (AbstractC0140e) obj;
                                if (abstractC0140e.f3860v != null && !abstractC0140e.f()) {
                                    C0142g a6 = t.a(oVar, abstractC0140e, i6);
                                    if (a6 != null) {
                                        oVar.f3731v++;
                                        z5 = a6.f3866m;
                                    }
                                }
                            }
                        }
                        z5 = mVar.f3901m;
                    }
                }
                long j7 = 0;
                if (z5) {
                    j6 = System.currentTimeMillis();
                } else {
                    j6 = 0;
                }
                if (z5) {
                    j7 = SystemClock.elapsedRealtime();
                }
                c0135d = this;
                tVar = new t(c0135d, i6, c0133b, j6, j7);
                if (tVar == null) {
                    r2.l lVar = gVar.f23886a;
                    Xs xs = c0135d.f3702x;
                    xs.getClass();
                    T0.b bVar = new T0.b(1, xs);
                    lVar.getClass();
                    lVar.f23896b.h(new r2.i(bVar, tVar));
                    lVar.l();
                    return;
                }
                return;
            }
            c0135d = this;
            if (tVar == null) {
            }
        }
    }

    public final void h(T1.b bVar, int i6) {
        if (!c(bVar, i6)) {
            Xs xs = this.f3702x;
            xs.sendMessage(xs.obtainMessage(5, i6, 0, bVar));
        }
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [U1.f, Y1.c] */
    /* JADX WARN: Type inference failed for: r11v3, types: [U1.f, Y1.c] */
    /* JADX WARN: Type inference failed for: r11v4, types: [U1.f, Y1.c] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        o oVar;
        Status status;
        T1.d[] b2;
        int i6 = 20;
        long j6 = 300000;
        switch (message.what) {
            case 1:
                if (true == ((Boolean) message.obj).booleanValue()) {
                    j6 = 10000;
                }
                this.f3689k = j6;
                this.f3702x.removeMessages(12);
                for (C0133b c0133b : this.f3698t.keySet()) {
                    Xs xs = this.f3702x;
                    xs.sendMessageDelayed(xs.obtainMessage(12, c0133b), this.f3689k);
                }
                return true;
            case 2:
                message.obj.getClass();
                throw new ClassCastException();
            case 3:
                for (o oVar2 : this.f3698t.values()) {
                    W1.w.a(oVar2.f3732w.f3702x);
                    oVar2.f3730u = null;
                    oVar2.j();
                }
                return true;
            case 4:
            case 8:
            case 13:
                v vVar = (v) message.obj;
                o oVar3 = (o) this.f3698t.get(vVar.f3747c.f3542o);
                if (oVar3 == null) {
                    oVar3 = e(vVar.f3747c);
                }
                if (oVar3.f3721l.l() && this.f3697s.get() != vVar.f3746b) {
                    vVar.f3745a.c(f3688z);
                    oVar3.m();
                    return true;
                }
                oVar3.k(vVar.f3745a);
                return true;
            case 5:
                int i7 = message.arg1;
                T1.b bVar = (T1.b) message.obj;
                Iterator it = this.f3698t.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        oVar = (o) it.next();
                        if (oVar.f3726q == i7) {
                        }
                    } else {
                        oVar = null;
                    }
                }
                if (oVar != null) {
                    int i8 = bVar.f3177l;
                    if (i8 == 13) {
                        this.f3694p.getClass();
                        AtomicBoolean atomicBoolean = T1.i.f3192a;
                        String b6 = T1.b.b(i8);
                        String str = bVar.f3179n;
                        StringBuilder sb = new StringBuilder(String.valueOf(b6).length() + 69 + String.valueOf(str).length());
                        sb.append("Error resolution was canceled by the user, original error message: ");
                        sb.append(b6);
                        sb.append(": ");
                        sb.append(str);
                        oVar.b(new Status(17, sb.toString(), null, null));
                        return true;
                    }
                    oVar.b(d(oVar.f3722m, bVar));
                    return true;
                }
                new Exception();
                return true;
            case 6:
                if (this.f3693o.getApplicationContext() instanceof Application) {
                    Application application = (Application) this.f3693o.getApplicationContext();
                    ComponentCallbacks2C0134c componentCallbacks2C0134c = ComponentCallbacks2C0134c.f3680o;
                    synchronized (componentCallbacks2C0134c) {
                        try {
                            if (!componentCallbacks2C0134c.f3684n) {
                                application.registerActivityLifecycleCallbacks(componentCallbacks2C0134c);
                                application.registerComponentCallbacks(componentCallbacks2C0134c);
                                componentCallbacks2C0134c.f3684n = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    componentCallbacks2C0134c.a(new n(this));
                    AtomicBoolean atomicBoolean2 = componentCallbacks2C0134c.f3682l;
                    boolean z5 = atomicBoolean2.get();
                    AtomicBoolean atomicBoolean3 = componentCallbacks2C0134c.f3681k;
                    if (!z5) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!atomicBoolean2.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            atomicBoolean3.set(true);
                        }
                    }
                    if (!atomicBoolean3.get()) {
                        this.f3689k = 300000L;
                        return true;
                    }
                }
                return true;
            case 7:
                e((U1.f) message.obj);
                return true;
            case 9:
                if (this.f3698t.containsKey(message.obj)) {
                    o oVar4 = (o) this.f3698t.get(message.obj);
                    W1.w.a(oVar4.f3732w.f3702x);
                    if (oVar4.f3728s) {
                        oVar4.j();
                        return true;
                    }
                }
                return true;
            case 10:
                C2040f c2040f = this.f3701w;
                c2040f.getClass();
                C2035a c2035a = new C2035a(c2040f);
                while (c2035a.hasNext()) {
                    o oVar5 = (o) this.f3698t.remove((C0133b) c2035a.next());
                    if (oVar5 != null) {
                        oVar5.m();
                    }
                }
                this.f3701w.clear();
                return true;
            case 11:
                if (this.f3698t.containsKey(message.obj)) {
                    o oVar6 = (o) this.f3698t.get(message.obj);
                    C0135d c0135d = oVar6.f3732w;
                    W1.w.a(c0135d.f3702x);
                    boolean z6 = oVar6.f3728s;
                    if (z6) {
                        if (z6) {
                            C0135d c0135d2 = oVar6.f3732w;
                            Xs xs2 = c0135d2.f3702x;
                            C0133b c0133b2 = oVar6.f3722m;
                            xs2.removeMessages(11, c0133b2);
                            c0135d2.f3702x.removeMessages(9, c0133b2);
                            oVar6.f3728s = false;
                        }
                        if (c0135d.f3694p.c(c0135d.f3693o, T1.f.f3188a) == 18) {
                            status = new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null);
                        } else {
                            status = new Status(22, "API failed to connect while resuming due to an unknown error.", null, null);
                        }
                        oVar6.b(status);
                        oVar6.f3721l.c("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (this.f3698t.containsKey(message.obj)) {
                    o oVar7 = (o) this.f3698t.get(message.obj);
                    W1.w.a(oVar7.f3732w.f3702x);
                    U1.c cVar = oVar7.f3721l;
                    if (cVar.a() && oVar7.f3725p.size() == 0) {
                        m2.h hVar = oVar7.f3723n;
                        if (((Map) hVar.f22687l).isEmpty() && ((Map) hVar.f22688m).isEmpty()) {
                            cVar.c("Timing out service connection.");
                            return true;
                        }
                        oVar7.g();
                        return true;
                    }
                }
                return true;
            case 14:
                message.obj.getClass();
                throw new ClassCastException();
            case 15:
                p pVar = (p) message.obj;
                if (this.f3698t.containsKey(pVar.f3733a)) {
                    o oVar8 = (o) this.f3698t.get(pVar.f3733a);
                    if (oVar8.f3729t.contains(pVar) && !oVar8.f3728s) {
                        if (!oVar8.f3721l.a()) {
                            oVar8.j();
                            return true;
                        }
                        oVar8.d();
                        return true;
                    }
                }
                return true;
            case 16:
                p pVar2 = (p) message.obj;
                if (this.f3698t.containsKey(pVar2.f3733a)) {
                    o oVar9 = (o) this.f3698t.get(pVar2.f3733a);
                    if (oVar9.f3729t.remove(pVar2)) {
                        C0135d c0135d3 = oVar9.f3732w;
                        c0135d3.f3702x.removeMessages(15, pVar2);
                        c0135d3.f3702x.removeMessages(16, pVar2);
                        T1.d dVar = pVar2.f3734b;
                        LinkedList<s> linkedList = oVar9.f3720k;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (s sVar : linkedList) {
                            if (sVar != null && (b2 = sVar.b(oVar9)) != null && a2.b.c(b2, dVar)) {
                                arrayList.add(sVar);
                            }
                        }
                        int size = arrayList.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            s sVar2 = (s) arrayList.get(i9);
                            linkedList.remove(sVar2);
                            sVar2.d(new U1.k(dVar));
                        }
                    }
                }
                return true;
            case 17:
                W1.n nVar = this.f3691m;
                if (nVar != null) {
                    if (nVar.f3904k > 0 || b()) {
                        if (this.f3692n == null) {
                            this.f3692n = new U1.f(this.f3693o, null, Y1.c.f4108s, W1.o.f3906b, U1.e.f3536b);
                        }
                        Y1.c cVar2 = this.f3692n;
                        cVar2.getClass();
                        l b7 = l.b();
                        b7.f3709a = new T1.d[]{AbstractC1784b.f21620a};
                        b7.f3710b = false;
                        b7.f3712d = new R0.f(i6, nVar);
                        cVar2.b(2, b7.a());
                    }
                    this.f3691m = null;
                    return true;
                }
                return true;
            case 18:
                u uVar = (u) message.obj;
                if (uVar.f3743c == 0) {
                    W1.n nVar2 = new W1.n(uVar.f3742b, Arrays.asList(uVar.f3741a));
                    if (this.f3692n == null) {
                        this.f3692n = new U1.f(this.f3693o, null, Y1.c.f4108s, W1.o.f3906b, U1.e.f3536b);
                    }
                    Y1.c cVar3 = this.f3692n;
                    cVar3.getClass();
                    l b8 = l.b();
                    b8.f3709a = new T1.d[]{AbstractC1784b.f21620a};
                    b8.f3710b = false;
                    b8.f3712d = new R0.f(i6, nVar2);
                    cVar3.b(2, b8.a());
                    return true;
                }
                W1.n nVar3 = this.f3691m;
                if (nVar3 != null) {
                    List list = nVar3.f3905l;
                    if (nVar3.f3904k == uVar.f3742b && (list == null || list.size() < uVar.f3744d)) {
                        W1.n nVar4 = this.f3691m;
                        W1.k kVar = uVar.f3741a;
                        if (nVar4.f3905l == null) {
                            nVar4.f3905l = new ArrayList();
                        }
                        nVar4.f3905l.add(kVar);
                    } else {
                        this.f3702x.removeMessages(17);
                        W1.n nVar5 = this.f3691m;
                        if (nVar5 != null) {
                            if (nVar5.f3904k > 0 || b()) {
                                if (this.f3692n == null) {
                                    this.f3692n = new U1.f(this.f3693o, null, Y1.c.f4108s, W1.o.f3906b, U1.e.f3536b);
                                }
                                Y1.c cVar4 = this.f3692n;
                                cVar4.getClass();
                                l b9 = l.b();
                                b9.f3709a = new T1.d[]{AbstractC1784b.f21620a};
                                b9.f3710b = false;
                                b9.f3712d = new R0.f(i6, nVar5);
                                cVar4.b(2, b9.a());
                            }
                            this.f3691m = null;
                        }
                    }
                }
                if (this.f3691m == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(uVar.f3741a);
                    this.f3691m = new W1.n(uVar.f3742b, arrayList2);
                    Xs xs3 = this.f3702x;
                    xs3.sendMessageDelayed(xs3.obtainMessage(17), uVar.f3743c);
                    return true;
                }
                return true;
            case 19:
                this.f3690l = false;
                return true;
            default:
                return false;
        }
    }
}
