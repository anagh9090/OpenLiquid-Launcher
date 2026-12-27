package B1;

import B1.C0031n;
import W1.InterfaceC0137b;
import W1.InterfaceC0138c;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1296uA;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.An;
import com.google.android.gms.internal.ads.Ao;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.C0264Cd;
import com.google.android.gms.internal.ads.C0266Cf;
import com.google.android.gms.internal.ads.C0273Df;
import com.google.android.gms.internal.ads.C0294Gf;
import com.google.android.gms.internal.ads.C0524cj;
import com.google.android.gms.internal.ads.C0567di;
import com.google.android.gms.internal.ads.C0653fh;
import com.google.android.gms.internal.ads.C0670fy;
import com.google.android.gms.internal.ads.C0677g4;
import com.google.android.gms.internal.ads.C0679g6;
import com.google.android.gms.internal.ads.C0772iB;
import com.google.android.gms.internal.ads.C0822jc;
import com.google.android.gms.internal.ads.C0857kA;
import com.google.android.gms.internal.ads.C0916li;
import com.google.android.gms.internal.ads.C0960mi;
import com.google.android.gms.internal.ads.C1010no;
import com.google.android.gms.internal.ads.C1087pd;
import com.google.android.gms.internal.ads.C1089pf;
import com.google.android.gms.internal.ads.C1100pq;
import com.google.android.gms.internal.ads.C1115q4;
import com.google.android.gms.internal.ads.C1156r2;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.C1187rq;
import com.google.android.gms.internal.ads.C1208sA;
import com.google.android.gms.internal.ads.C1231sq;
import com.google.android.gms.internal.ads.C1233ss;
import com.google.android.gms.internal.ads.C1244t2;
import com.google.android.gms.internal.ads.C1275tq;
import com.google.android.gms.internal.ads.C1308uf;
import com.google.android.gms.internal.ads.C1332v2;
import com.google.android.gms.internal.ads.C1335v5;
import com.google.android.gms.internal.ads.C1409ws;
import com.google.android.gms.internal.ads.C1426x8;
import com.google.android.gms.internal.ads.C1440xf;
import com.google.android.gms.internal.ads.C1453xs;
import com.google.android.gms.internal.ads.C1514z8;
import com.google.android.gms.internal.ads.C1539zq;
import com.google.android.gms.internal.ads.CA;
import com.google.android.gms.internal.ads.Cl;
import com.google.android.gms.internal.ads.Eq;
import com.google.android.gms.internal.ads.Fo;
import com.google.android.gms.internal.ads.GA;
import com.google.android.gms.internal.ads.Gh;
import com.google.android.gms.internal.ads.Gs;
import com.google.android.gms.internal.ads.Gz;
import com.google.android.gms.internal.ads.Hs;
import com.google.android.gms.internal.ads.InterfaceC0420a9;
import com.google.android.gms.internal.ads.InterfaceC0781id;
import com.google.android.gms.internal.ads.InterfaceC1320ur;
import com.google.android.gms.internal.ads.InterfaceC1470y8;
import com.google.android.gms.internal.ads.Is;
import com.google.android.gms.internal.ads.Jk;
import com.google.android.gms.internal.ads.Js;
import com.google.android.gms.internal.ads.Kk;
import com.google.android.gms.internal.ads.Lx;
import com.google.android.gms.internal.ads.O4;
import com.google.android.gms.internal.ads.O7;
import com.google.android.gms.internal.ads.Qq;
import com.google.android.gms.internal.ads.Qv;
import com.google.android.gms.internal.ads.RunnableC0746hm;
import com.google.android.gms.internal.ads.RunnableC1496yr;
import com.google.android.gms.internal.ads.RunnableC1540zr;
import com.google.android.gms.internal.ads.Sg;
import com.google.android.gms.internal.ads.Si;
import com.google.android.gms.internal.ads.Sp;
import com.google.android.gms.internal.ads.TA;
import com.google.android.gms.internal.ads.Tv;
import com.google.android.gms.internal.ads.U1;
import com.google.android.gms.internal.ads.Ux;
import com.google.android.gms.internal.ads.V7;
import com.google.android.gms.internal.ads.Wp;
import com.google.android.gms.internal.ads.Xg;
import com.google.android.gms.internal.ads.Yi;
import com.google.android.gms.internal.ads.Ym;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.InterfaceC1630n2;
import com.luutinhit.launcher6.W2;
import com.luutinhit.launcher6.f3;
import h5.C1804h;
import h5.C1808l;
import h5.RunnableC1812p;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import k0.AbstractC1854a;
import org.json.JSONException;
import org.json.JSONObject;
import w3.AbstractC2197t;
import y1.C2249a;
import y1.C2250b;

/* renamed from: B1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0031n implements Qv, U1, A1.f, InterfaceC0137b, InterfaceC0138c, InterfaceC1630n2 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f428k;

    /* renamed from: l, reason: collision with root package name */
    public Object f429l;

    /* renamed from: m, reason: collision with root package name */
    public Object f430m;

    /* renamed from: n, reason: collision with root package name */
    public Object f431n;

    /* renamed from: o, reason: collision with root package name */
    public Object f432o;

    /* renamed from: p, reason: collision with root package name */
    public Object f433p;

    public C0031n(Context context, A1.c cVar, E1.a aVar) {
        this.f428k = 6;
        this.f429l = new Object();
        this.f430m = context.getApplicationContext();
        this.f433p = aVar;
        this.f432o = cVar;
    }

    private final void A(Object obj) {
        RunnableC1496yr runnableC1496yr;
        C0524cj c0524cj = (C0524cj) obj;
        synchronized (((C1100pq) this.f433p)) {
            try {
                ((C1100pq) this.f433p).f13711i = null;
                C1161r7 c1161r7 = AbstractC1293u7.p7;
                r rVar = r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    O4 o42 = c0524cj.g.f13144k;
                    C1100pq c1100pq = (C1100pq) this.f433p;
                    Ao ao = c1100pq.f13708d;
                    C0960mi c0960mi = (C0960mi) o42.f9559l;
                    c0960mi.f13145l = ao;
                    c0960mi.f13148o = c1100pq.e;
                }
                ((Fo) this.f429l).a(c0524cj);
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    final int i6 = 0;
                    ((C1100pq) this.f433p).f13706b.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.oq

                        /* renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ C0031n f13444l;

                        {
                            this.f13444l = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i6) {
                                case 0:
                                    ((C1100pq) this.f13444l.f433p).f13708d.a0();
                                    return;
                                default:
                                    ((C1100pq) this.f13444l.f433p).e.a0();
                                    return;
                            }
                        }
                    });
                    final int i7 = 1;
                    ((C1100pq) this.f433p).f13706b.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.oq

                        /* renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ C0031n f13444l;

                        {
                            this.f13444l = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i7) {
                                case 0:
                                    ((C1100pq) this.f13444l.f433p).f13708d.a0();
                                    return;
                                default:
                                    ((C1100pq) this.f13444l.f433p).e.a0();
                                    return;
                            }
                        }
                    });
                }
                if (((Boolean) O7.f9566c.t()).booleanValue() && (runnableC1496yr = (RunnableC1496yr) this.f430m) != null) {
                    runnableC1496yr.g(c0524cj.f10203a.f7933b);
                    runnableC1496yr.e(c0524cj.f10207f.f7342k);
                    InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f431n;
                    interfaceC1320ur.g(true);
                    runnableC1496yr.a(interfaceC1320ur);
                    runnableC1496yr.h();
                } else {
                    RunnableC1540zr runnableC1540zr = ((C1100pq) this.f433p).g;
                    InterfaceC1320ur interfaceC1320ur2 = (InterfaceC1320ur) this.f431n;
                    interfaceC1320ur2.e(c0524cj.f10203a.f7933b);
                    interfaceC1320ur2.H(c0524cj.f10207f.f7342k);
                    interfaceC1320ur2.g(true);
                    runnableC1540zr.b(interfaceC1320ur2.o());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static JSONObject B(Context context, E1.a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (((Boolean) V7.f10516b.t()).booleanValue()) {
                jSONObject.put("package_name", context.getPackageName());
            }
            jSONObject.put("js", aVar.f1050k);
            jSONObject.put("mf", V7.f10517c.t());
            jSONObject.put("cl", "661295874");
            jSONObject.put("rapid_rc", "dev");
            jSONObject.put("rapid_rollup", "HEAD");
            jSONObject.put("admob_module_version", 12451000);
            jSONObject.put("dynamite_local_version", ModuleDescriptor.MODULE_VERSION);
            jSONObject.put("dynamite_version", e2.d.d(context, ModuleDescriptor.MODULE_ID, false));
            jSONObject.put("container_version", 12451000);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, com.google.android.gms.internal.ads.ws] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, com.google.android.gms.internal.ads.xs] */
    public static C0031n D(Context context, ExecutorService executorService, V0.b bVar, C1233ss c1233ss) {
        final C0031n c0031n = new C0031n(context, executorService, bVar, c1233ss, (C1409ws) new Object(), (C1453xs) new Object());
        if (c1233ss.f14171b) {
            final int i6 = 0;
            c0031n.f432o = c0031n.G(new Callable(c0031n) { // from class: com.google.android.gms.internal.ads.vs

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0031n f15069l;

                {
                    this.f15069l = c0031n;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    switch (i6) {
                        case 0:
                            C0031n c0031n2 = this.f15069l;
                            C0677g4 X5 = C1115q4.X();
                            C2249a a6 = C2250b.a((Context) c0031n2.f429l);
                            String str = a6.f25115a;
                            if (str != null && str.matches("^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$")) {
                                UUID fromString = UUID.fromString(str);
                                byte[] bArr = new byte[16];
                                ByteBuffer wrap = ByteBuffer.wrap(bArr);
                                wrap.putLong(fromString.getMostSignificantBits());
                                wrap.putLong(fromString.getLeastSignificantBits());
                                str = Base64.encodeToString(bArr, 11);
                            }
                            if (str != null) {
                                X5.e();
                                C1115q4.d0((C1115q4) X5.f8546l, str);
                                X5.e();
                                C1115q4.e0((C1115q4) X5.f8546l, a6.f25116b);
                                X5.e();
                                C1115q4.q0((C1115q4) X5.f8546l);
                            }
                            return (C1115q4) X5.b();
                        default:
                            Context context2 = (Context) this.f15069l.f429l;
                            return K.i(context2, context2.getPackageName(), Integer.toString(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode));
                    }
                }
            });
        } else {
            C1115q4 c1115q4 = C1409ws.f15239a;
            r2.l lVar = new r2.l();
            lVar.h(c1115q4);
            c0031n.f432o = lVar;
        }
        final int i7 = 1;
        c0031n.f433p = c0031n.G(new Callable(c0031n) { // from class: com.google.android.gms.internal.ads.vs

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ C0031n f15069l;

            {
                this.f15069l = c0031n;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                switch (i7) {
                    case 0:
                        C0031n c0031n2 = this.f15069l;
                        C0677g4 X5 = C1115q4.X();
                        C2249a a6 = C2250b.a((Context) c0031n2.f429l);
                        String str = a6.f25115a;
                        if (str != null && str.matches("^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$")) {
                            UUID fromString = UUID.fromString(str);
                            byte[] bArr = new byte[16];
                            ByteBuffer wrap = ByteBuffer.wrap(bArr);
                            wrap.putLong(fromString.getMostSignificantBits());
                            wrap.putLong(fromString.getLeastSignificantBits());
                            str = Base64.encodeToString(bArr, 11);
                        }
                        if (str != null) {
                            X5.e();
                            C1115q4.d0((C1115q4) X5.f8546l, str);
                            X5.e();
                            C1115q4.e0((C1115q4) X5.f8546l, a6.f25116b);
                            X5.e();
                            C1115q4.q0((C1115q4) X5.f8546l);
                        }
                        return (C1115q4) X5.b();
                    default:
                        Context context2 = (Context) this.f15069l.f429l;
                        return K.i(context2, context2.getPackageName(), Integer.toString(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode));
                }
            }
        });
        return c0031n;
    }

    public static void H(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("action", "no_ads_fallback");
        bundle.putString("flow", str);
        C0035p c0035p = C0035p.f435f;
        E1.f fVar = c0035p.f436a;
        String str2 = c0035p.f439d.f1050k;
        fVar.getClass();
        E1.f.m(context, str2, bundle, new P2.e(5, fVar));
    }

    public static void j(androidx.constraintlayout.motion.widget.G g) {
        androidx.constraintlayout.widget.u sharedValues = ConstraintLayout.getSharedValues();
        int i6 = g.f5417u;
        P2.e eVar = new P2.e(24);
        HashMap hashMap = sharedValues.f5842a;
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i6));
        if (hashSet == null) {
            hashSet = new HashSet();
            hashMap.put(Integer.valueOf(i6), hashSet);
        }
        hashSet.add(new WeakReference(eVar));
    }

    public static C1115q4 t() {
        C0677g4 X5 = C1115q4.X();
        X5.e();
        C1115q4.H0((C1115q4) X5.f8546l, 32768L);
        return (C1115q4) X5.b();
    }

    private final void u(Throwable th) {
        A0 s4;
        RunnableC1496yr runnableC1496yr;
        C1440xf c1440xf = (C1440xf) ((Wp) this.f433p).e.j();
        if (c1440xf == null) {
            s4 = com.google.android.gms.internal.ads.K.s(th, null);
        } else {
            s4 = com.google.android.gms.internal.ads.K.s(th, c1440xf.e().f12142l);
        }
        synchronized (((Wp) this.f433p)) {
            try {
                Wp wp = (Wp) this.f433p;
                wp.f10867j = null;
                if (c1440xf != null) {
                    ((Gh) c1440xf.f15421w0.e()).z0(s4);
                    if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.o7)).booleanValue()) {
                        ((Wp) this.f433p).f10861b.execute(new Ym(5, this, s4));
                    }
                } else {
                    wp.f10863d.z0(s4);
                    ((Wp) this.f433p).b((Sp) this.f432o).a().e().f12137f.g();
                }
                com.google.android.gms.internal.ads.L.H(s4.f289k, "AppOpenAdLoader.onFailure", th);
                ((Fo) this.f429l).mo0b();
                if (((Boolean) O7.f9566c.t()).booleanValue() && (runnableC1496yr = (RunnableC1496yr) this.f430m) != null) {
                    runnableC1496yr.c(s4);
                    InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f431n;
                    interfaceC1320ur.f(th);
                    interfaceC1320ur.g(false);
                    runnableC1496yr.a(interfaceC1320ur);
                    runnableC1496yr.h();
                } else {
                    RunnableC1540zr runnableC1540zr = ((Wp) this.f433p).f10865h;
                    InterfaceC1320ur interfaceC1320ur2 = (InterfaceC1320ur) this.f431n;
                    interfaceC1320ur2.p(s4);
                    interfaceC1320ur2.f(th);
                    interfaceC1320ur2.g(false);
                    runnableC1540zr.b(interfaceC1320ur2.o());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void x(Throwable th) {
        RunnableC1496yr runnableC1496yr;
        final A0 s4 = com.google.android.gms.internal.ads.K.s(th, ((C0653fh) ((C0273Df) this.f432o).f7672J0.e()).f12142l);
        synchronized (((C1100pq) this.f433p)) {
            try {
                ((C1100pq) this.f433p).f13711i = null;
                ((Gh) ((C0273Df) this.f432o).f7762v0.e()).z0(s4);
                if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.p7)).booleanValue()) {
                    final int i6 = 0;
                    ((C1100pq) this.f433p).f13706b.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.nq

                        /* renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ C0031n f13302l;

                        {
                            this.f13302l = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i6) {
                                case 0:
                                    ((C1100pq) this.f13302l.f433p).f13708d.z0(s4);
                                    return;
                                default:
                                    ((C1100pq) this.f13302l.f433p).e.z0(s4);
                                    return;
                            }
                        }
                    });
                    final int i7 = 1;
                    ((C1100pq) this.f433p).f13706b.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.nq

                        /* renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ C0031n f13302l;

                        {
                            this.f13302l = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i7) {
                                case 0:
                                    ((C1100pq) this.f13302l.f433p).f13708d.z0(s4);
                                    return;
                                default:
                                    ((C1100pq) this.f13302l.f433p).e.z0(s4);
                                    return;
                            }
                        }
                    });
                }
                com.google.android.gms.internal.ads.L.H(s4.f289k, "InterstitialAdLoader.onFailure", th);
                ((Fo) this.f429l).mo0b();
                if (((Boolean) O7.f9566c.t()).booleanValue() && (runnableC1496yr = (RunnableC1496yr) this.f430m) != null) {
                    runnableC1496yr.c(s4);
                    InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f431n;
                    interfaceC1320ur.f(th);
                    interfaceC1320ur.g(false);
                    runnableC1496yr.a(interfaceC1320ur);
                    runnableC1496yr.h();
                } else {
                    RunnableC1540zr runnableC1540zr = ((C1100pq) this.f433p).g;
                    InterfaceC1320ur interfaceC1320ur2 = (InterfaceC1320ur) this.f431n;
                    interfaceC1320ur2.p(s4);
                    interfaceC1320ur2.f(th);
                    interfaceC1320ur2.g(false);
                    runnableC1540zr.b(interfaceC1320ur2.o());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void y(Object obj) {
        RunnableC1496yr runnableC1496yr;
        Sg sg = (Sg) obj;
        synchronized (((C0679g6) this.f433p)) {
            try {
                ((C0960mi) sg.g.f13144k.f9559l).f13145l = (Ao) ((Qq) ((C0679g6) this.f433p).f12240m).f9901m;
                ((Yi) this.f429l).a(sg);
                ((C1308uf) ((C0679g6) this.f433p).f12239l).a().execute(new Xg(this, 1));
                if (((Boolean) O7.f9566c.t()).booleanValue() && (runnableC1496yr = (RunnableC1496yr) this.f430m) != null) {
                    runnableC1496yr.g(sg.f10203a.f7933b);
                    runnableC1496yr.e(sg.f10207f.f7342k);
                    InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f431n;
                    interfaceC1320ur.g(true);
                    runnableC1496yr.a(interfaceC1320ur);
                    runnableC1496yr.h();
                } else {
                    RunnableC1540zr runnableC1540zr = (RunnableC1540zr) ((C0679g6) this.f433p).f12241n;
                    InterfaceC1320ur interfaceC1320ur2 = (InterfaceC1320ur) this.f431n;
                    interfaceC1320ur2.e(sg.f10203a.f7933b);
                    interfaceC1320ur2.H(sg.f10207f.f7342k);
                    interfaceC1320ur2.g(true);
                    runnableC1540zr.b(interfaceC1320ur2.o());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void z(Object obj) {
        RunnableC1496yr runnableC1496yr;
        Sg sg = (Sg) obj;
        synchronized (((Wp) this.f433p)) {
            try {
                ((Wp) this.f433p).f10867j = null;
                if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.o7)).booleanValue()) {
                    ((C0960mi) sg.g.f13144k.f9559l).f13147n = ((Wp) this.f433p).f10863d;
                }
                ((Fo) this.f429l).a(sg);
                if (((Boolean) O7.f9566c.t()).booleanValue() && (runnableC1496yr = (RunnableC1496yr) this.f430m) != null) {
                    runnableC1496yr.g(sg.f10203a.f7933b);
                    runnableC1496yr.e(sg.f10207f.f7342k);
                    InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f431n;
                    interfaceC1320ur.g(true);
                    runnableC1496yr.a(interfaceC1320ur);
                    runnableC1496yr.h();
                } else {
                    RunnableC1540zr runnableC1540zr = ((Wp) this.f433p).f10865h;
                    InterfaceC1320ur interfaceC1320ur2 = (InterfaceC1320ur) this.f431n;
                    interfaceC1320ur2.e(sg.f10203a.f7933b);
                    interfaceC1320ur2.H(sg.f10207f.f7342k);
                    interfaceC1320ur2.g(true);
                    runnableC1540zr.b(interfaceC1320ur2.o());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void E(Object obj, Gz gz, boolean z5) {
        byte[] b2;
        if (((HashMap) this.f430m) != null) {
            if (gz.F() == 3) {
                int ordinal = gz.A().ordinal();
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            if (ordinal != 4) {
                                throw new GeneralSecurityException("unknown output prefix type");
                            }
                        } else {
                            b2 = GA.f8287Q;
                        }
                    }
                    b2 = Ux.a(gz.x()).b();
                } else {
                    b2 = Ux.b(gz.x()).b();
                }
                C0857kA a6 = C0857kA.a(b2);
                C0670fy c0670fy = new C0670fy(obj, a6, gz.F(), gz.A(), gz.x(), gz.y().B());
                HashMap hashMap = (HashMap) this.f430m;
                ArrayList arrayList = (ArrayList) this.f431n;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(c0670fy);
                List list = (List) hashMap.put(a6, Collections.unmodifiableList(arrayList2));
                if (list != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.addAll(list);
                    arrayList3.add(c0670fy);
                    hashMap.put(a6, Collections.unmodifiableList(arrayList3));
                }
                arrayList.add(c0670fy);
                if (z5) {
                    if (((C0670fy) this.f432o) == null) {
                        this.f432o = c0670fy;
                        return;
                    }
                    throw new IllegalStateException("you cannot set two primary primitives");
                }
                return;
            }
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        throw new IllegalStateException("addEntry cannot be called after build");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] F() {
        byte[] bArr;
        FileInputStream fileInputStream;
        byte[] bArr2;
        C1208sA s4;
        FileInputStream fileInputStream2 = null;
        if (((byte[]) this.f433p) == null) {
            try {
                fileInputStream = new FileInputStream((File) this.f432o);
            } catch (IOException unused) {
                fileInputStream = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                ArrayList arrayList = new ArrayList();
                int i6 = 256;
                while (true) {
                    byte[] bArr3 = new byte[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        int read = fileInputStream.read(bArr3, i7, i6 - i7);
                        if (read == -1) {
                            break;
                        }
                        i7 += read;
                    }
                    if (i7 == 0) {
                        s4 = null;
                    } else {
                        s4 = AbstractC1296uA.s(bArr3, 0, i7);
                    }
                    if (s4 == null) {
                        break;
                    }
                    arrayList.add(s4);
                    i6 = Math.min(i6 + i6, 8192);
                }
                bArr2 = AbstractC1296uA.r(arrayList).c();
                a2.b.b(fileInputStream);
            } catch (IOException unused2) {
                a2.b.b(fileInputStream);
                bArr2 = null;
                this.f433p = bArr2;
                bArr = (byte[]) this.f433p;
                if (bArr != null) {
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                a2.b.b(fileInputStream2);
                throw th;
            }
            this.f433p = bArr2;
        }
        bArr = (byte[]) this.f433p;
        if (bArr != null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    public r2.l G(Callable callable) {
        ExecutorService executorService = (ExecutorService) this.f430m;
        W1.w.f(executorService, "Executor must not be null");
        r2.l lVar = new r2.l();
        executorService.execute(new RunnableC1812p(8, lVar, callable));
        lVar.f23896b.h(new r2.i(executorService, new Yi(29, this)));
        lVar.l();
        return lVar;
    }

    @Override // W1.InterfaceC0137b
    public void O(int i6) {
        try {
            ((LinkedBlockingQueue) this.f432o).put(t());
        } catch (InterruptedException unused) {
        }
    }

    @Override // W1.InterfaceC0137b
    public void Q() {
        Js js;
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) this.f432o;
        HandlerThread handlerThread = (HandlerThread) this.f433p;
        try {
            js = (Js) ((Gs) this.f429l).u();
        } catch (DeadObjectException | IllegalStateException unused) {
            js = null;
        }
        if (js != null) {
            try {
                try {
                    Hs hs = new Hs(1, (String) this.f430m, (String) this.f431n);
                    Parcel Q5 = js.Q();
                    AbstractC1467y5.c(Q5, hs);
                    Parcel f0 = js.f0(Q5, 1);
                    Is is = (Is) AbstractC1467y5.a(f0, Is.CREATOR);
                    f0.recycle();
                    if (is.f8793l == null) {
                        try {
                            byte[] bArr = is.f8794m;
                            CA ca = CA.f7448a;
                            C0772iB c0772iB = C0772iB.f12463c;
                            is.f8793l = C1115q4.s0(bArr, CA.f7449b);
                            is.f8794m = null;
                        } catch (TA | NullPointerException e) {
                            throw new IllegalStateException(e);
                        }
                    }
                    is.b();
                    linkedBlockingQueue.put(is.f8793l);
                } catch (Throwable unused2) {
                    linkedBlockingQueue.put(t());
                }
            } catch (InterruptedException unused3) {
            } catch (Throwable th) {
                f();
                handlerThread.quit();
                throw th;
            }
            f();
            handlerThread.quit();
        }
    }

    public void a(C1558c c1558c) {
        ArrayList arrayList = (ArrayList) this.f429l;
        ComponentName componentName = c1558c.f17842E;
        com.luutinhit.launcher6.compat.q qVar = c1558c.f18356A;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            C1558c c1558c2 = (C1558c) arrayList.get(i6);
            if (c1558c2.f18356A.equals(qVar) && c1558c2.f17842E.equals(componentName)) {
                return;
            }
        }
        arrayList.add(c1558c);
        ((ArrayList) this.f430m).add(c1558c);
    }

    @Override // com.google.android.gms.internal.ads.U1
    public int b() {
        return ((long[]) this.f430m).length;
    }

    public void c(String str) {
        T4.q qVar = new T4.q();
        qVar.b(null, str);
        T4.r a6 = qVar.a();
        if ("".equals(a6.f3457f.get(r0.size() - 1))) {
            this.f431n = a6;
        } else {
            throw new IllegalArgumentException("baseUrl must end in /: " + a6);
        }
    }

    @Override // com.google.android.gms.internal.ads.U1
    public ArrayList d(long j6) {
        C1244t2 c1244t2 = (C1244t2) this.f429l;
        ArrayList arrayList = new ArrayList();
        c1244t2.h(j6, c1244t2.f14197h, arrayList);
        TreeMap treeMap = new TreeMap();
        c1244t2.j(j6, false, c1244t2.f14197h, treeMap);
        HashMap hashMap = (HashMap) this.f432o;
        c1244t2.i(j6, (Map) this.f431n, hashMap, c1244t2.f14197h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            Pair pair = (Pair) arrayList.get(i6);
            String str = (String) ((HashMap) this.f433p).get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                C1332v2 c1332v2 = (C1332v2) hashMap.get(pair.first);
                c1332v2.getClass();
                arrayList2.add(new C0916li(null, null, null, decodeByteArray, c1332v2.f14932c, 0, c1332v2.e, c1332v2.f14931b, 0, Integer.MIN_VALUE, -3.4028235E38f, c1332v2.f14934f, c1332v2.g, c1332v2.f14937j, 0.0f));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C1332v2 c1332v22 = (C1332v2) hashMap.get(entry.getKey());
            c1332v22.getClass();
            C0567di c0567di = (C0567di) entry.getValue();
            CharSequence charSequence = c0567di.f11874a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (C1156r2 c1156r2 : (C1156r2[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C1156r2.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c1156r2), spannableStringBuilder.getSpanEnd(c1156r2), (CharSequence) "");
            }
            int i7 = 0;
            while (i7 < spannableStringBuilder.length()) {
                int i8 = i7 + 1;
                if (spannableStringBuilder.charAt(i7) == ' ') {
                    int i9 = i8;
                    while (i9 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i9) == ' ') {
                        i9++;
                    }
                    int i10 = i9 - i8;
                    if (i10 > 0) {
                        spannableStringBuilder.delete(i7, i10 + i7);
                    }
                }
                i7 = i8;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            int i11 = 0;
            while (i11 < spannableStringBuilder.length() - 1) {
                int i12 = i11 + 1;
                if (spannableStringBuilder.charAt(i11) == '\n' && spannableStringBuilder.charAt(i12) == ' ') {
                    spannableStringBuilder.delete(i12, i11 + 2);
                }
                i11 = i12;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            int i13 = 0;
            while (i13 < spannableStringBuilder.length() - 1) {
                int i14 = i13 + 1;
                if (spannableStringBuilder.charAt(i13) == ' ' && spannableStringBuilder.charAt(i14) == '\n') {
                    spannableStringBuilder.delete(i13, i14);
                }
                i13 = i14;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            c0567di.e = c1332v22.f14932c;
            c0567di.f11878f = c1332v22.f14933d;
            c0567di.g = c1332v22.e;
            c0567di.f11879h = c1332v22.f14931b;
            c0567di.f11883l = c1332v22.f14934f;
            c0567di.f11882k = c1332v22.f14936i;
            c0567di.f11881j = c1332v22.f14935h;
            c0567di.f11885n = c1332v22.f14937j;
            arrayList2.add(c0567di.a());
        }
        return arrayList2;
    }

    @Override // A1.f
    public void f() {
        switch (this.f428k) {
            case 8:
                return;
            default:
                Gs gs = (Gs) this.f429l;
                if (gs != null) {
                    if (gs.a() || gs.f()) {
                        gs.k();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // W1.InterfaceC0138c
    public void f0(T1.b bVar) {
        try {
            ((LinkedBlockingQueue) this.f432o).put(t());
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1630n2
    public boolean g(com.luutinhit.launcher6.P0 p02, AbstractC1584i1 abstractC1584i1, ComponentName componentName) {
        ArrayList arrayList;
        boolean v5 = AbstractC1854a.v(p02);
        com.luutinhit.launcher6.compat.q qVar = (com.luutinhit.launcher6.compat.q) this.f430m;
        HashSet hashSet = (HashSet) this.f429l;
        if (v5) {
            if (hashSet.contains(componentName) && abstractC1584i1.f18356A.equals(qVar)) {
                HashMap hashMap = (HashMap) this.f431n;
                if (hashMap.containsKey(p02)) {
                    arrayList = (ArrayList) hashMap.get(p02);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    hashMap.put(p02, arrayList2);
                    arrayList = arrayList2;
                }
                arrayList.add((W2) abstractC1584i1);
                return true;
            }
            return false;
        }
        if (hashSet.contains(componentName) && abstractC1584i1.f18356A.equals(qVar)) {
            ((ArrayList) this.f432o).add((View) ((HashMap) this.f433p).get(abstractC1584i1));
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [h5.b, java.lang.Object] */
    public A1.p h() {
        List singletonList;
        List list;
        if (((T4.r) this.f431n) != null) {
            T4.x xVar = (T4.x) this.f430m;
            if (xVar == null) {
                xVar = new T4.x(new T4.w());
            }
            T4.x xVar2 = xVar;
            h5.I i6 = (h5.I) this.f429l;
            Executor a6 = i6.a();
            ArrayList arrayList = new ArrayList((ArrayList) this.f433p);
            C1808l c1808l = new C1808l(a6);
            boolean z5 = i6.f21711a;
            if (z5) {
                singletonList = Arrays.asList(C1804h.f21779a, c1808l);
            } else {
                singletonList = Collections.singletonList(c1808l);
            }
            arrayList.addAll(singletonList);
            ArrayList arrayList2 = (ArrayList) this.f432o;
            ArrayList arrayList3 = new ArrayList(arrayList2.size() + 1 + (z5 ? 1 : 0));
            ?? obj = new Object();
            obj.f21777a = true;
            arrayList3.add(obj);
            arrayList3.addAll(arrayList2);
            if (z5) {
                list = Collections.singletonList(h5.v.f21810a);
            } else {
                list = Collections.EMPTY_LIST;
            }
            arrayList3.addAll(list);
            return new A1.p(xVar2, (T4.r) this.f431n, Collections.unmodifiableList(arrayList3), Collections.unmodifiableList(arrayList), a6);
        }
        throw new IllegalStateException("Base URL required.");
    }

    public T4.B i() {
        if (((T4.r) this.f429l) != null) {
            return new T4.B(this);
        }
        throw new IllegalStateException("url == null");
    }

    public void k(String str, T4.E e) {
        if (str != null) {
            if (str.length() != 0) {
                if (e != null && !c2.a.T(str)) {
                    throw new IllegalArgumentException(AbstractC1854a.o("method ", str, " must not have a request body."));
                }
                if (e == null && (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT"))) {
                    throw new IllegalArgumentException(AbstractC1854a.o("method ", str, " must have a request body."));
                }
                this.f430m = str;
                this.f432o = e;
                return;
            }
            throw new IllegalArgumentException("method.length() == 0");
        }
        throw new NullPointerException("method == null");
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        RunnableC1496yr runnableC1496yr;
        switch (this.f428k) {
            case 1:
                K1.n nVar = (K1.n) obj;
                RunnableC1496yr P32 = K1.g.P3((W2.a) this.f429l, (C1087pd) this.f430m);
                K1.g gVar = (K1.g) this.f433p;
                AtomicBoolean atomicBoolean = gVar.f1917M;
                String str = gVar.f1906B;
                String str2 = gVar.f1907C;
                atomicBoolean.set(true);
                boolean booleanValue = ((Boolean) r.f441d.f444c.a(AbstractC1293u7.O6)).booleanValue();
                InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f432o;
                InterfaceC0781id interfaceC0781id = (InterfaceC0781id) this.f431n;
                if (!booleanValue) {
                    try {
                        interfaceC0781id.E("QueryInfo generation has been disabled.");
                    } catch (RemoteException e) {
                        E1.k.e("QueryInfo generation has been disabled.".concat(e.toString()));
                    }
                    if (((Boolean) O7.e.t()).booleanValue() && P32 != null) {
                        interfaceC1320ur.B("QueryInfo generation has been disabled.");
                        interfaceC1320ur.g(false);
                        P32.a(interfaceC1320ur);
                        P32.h();
                        return;
                    }
                    return;
                }
                try {
                    try {
                        if (nVar == null) {
                            interfaceC0781id.B1(null, null, null);
                            interfaceC1320ur.g(true);
                            if (!((Boolean) O7.e.t()).booleanValue() || P32 == null) {
                                return;
                            }
                        } else {
                            try {
                                if (TextUtils.isEmpty(new JSONObject(nVar.f1959b).optString("request_id", ""))) {
                                    E1.k.h("The request ID is empty in request JSON.");
                                    interfaceC0781id.E("Internal error: request ID is empty in request JSON.");
                                    interfaceC1320ur.B("Request ID empty");
                                    interfaceC1320ur.g(false);
                                    if (!((Boolean) O7.e.t()).booleanValue() || P32 == null) {
                                        return;
                                    }
                                } else {
                                    Bundle bundle = nVar.f1961d;
                                    if (gVar.f1905A && bundle != null && bundle.getInt(str2, -1) == -1) {
                                        bundle.putInt(str2, gVar.f1908D.get());
                                    }
                                    if (gVar.f1935z && bundle != null && TextUtils.isEmpty(bundle.getString(str))) {
                                        if (TextUtils.isEmpty(gVar.f1910F)) {
                                            gVar.f1910F = A1.r.f67A.f70c.w(gVar.f1922m, gVar.f1909E.f1050k);
                                        }
                                        bundle.putString(str, gVar.f1910F);
                                    }
                                    interfaceC0781id.B1(nVar.f1958a, nVar.f1959b, bundle);
                                    interfaceC1320ur.g(true);
                                    if (!((Boolean) O7.e.t()).booleanValue() || P32 == null) {
                                        return;
                                    }
                                }
                            } catch (JSONException e4) {
                                E1.k.h("Failed to create JSON object from the request string.");
                                interfaceC0781id.E("Internal error for request JSON: " + e4.toString());
                                interfaceC1320ur.f(e4);
                                interfaceC1320ur.g(false);
                                A1.r.f67A.g.i("SignalGeneratorImpl.generateSignals.onSuccess", e4);
                                if (!((Boolean) O7.e.t()).booleanValue() || P32 == null) {
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        if (((Boolean) O7.e.t()).booleanValue() && P32 != null) {
                            P32.a(interfaceC1320ur);
                            P32.h();
                        }
                        throw th;
                    }
                } catch (RemoteException e6) {
                    interfaceC1320ur.f(e6);
                    interfaceC1320ur.g(false);
                    E1.k.f();
                    A1.r.f67A.g.i("SignalGeneratorImpl.generateSignals.onSuccess", e6);
                    if (!((Boolean) O7.e.t()).booleanValue() || P32 == null) {
                        return;
                    }
                }
                P32.a(interfaceC1320ur);
                P32.h();
                return;
            case 9:
                y(obj);
                return;
            case 10:
                z(obj);
                return;
            case 11:
                A(obj);
                return;
            default:
                Jk jk = (Jk) obj;
                synchronized (((C1275tq) this.f433p)) {
                    try {
                        ((C0960mi) jk.g.f13144k.f9559l).f13148o = ((C1275tq) this.f433p).f14352d;
                        ((Fo) this.f429l).a(jk);
                        C1275tq c1275tq = (C1275tq) this.f433p;
                        Executor executor = c1275tq.f14350b;
                        C1187rq c1187rq = c1275tq.f14352d;
                        Objects.requireNonNull(c1187rq);
                        executor.execute(new RunnableC0746hm(10, c1187rq));
                        ((C1275tq) this.f433p).f14352d.e();
                        if (((Boolean) O7.f9566c.t()).booleanValue() && (runnableC1496yr = (RunnableC1496yr) this.f430m) != null) {
                            runnableC1496yr.g(jk.f10203a.f7933b);
                            runnableC1496yr.e(jk.f10207f.f7342k);
                            InterfaceC1320ur interfaceC1320ur2 = (InterfaceC1320ur) this.f431n;
                            interfaceC1320ur2.g(true);
                            runnableC1496yr.a(interfaceC1320ur2);
                            runnableC1496yr.h();
                        } else {
                            RunnableC1540zr runnableC1540zr = ((C1275tq) this.f433p).g;
                            InterfaceC1320ur interfaceC1320ur3 = (InterfaceC1320ur) this.f431n;
                            interfaceC1320ur3.e(jk.f10203a.f7933b);
                            interfaceC1320ur3.H(jk.f10207f.f7342k);
                            interfaceC1320ur3.g(true);
                            runnableC1540zr.b(interfaceC1320ur3.o());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }

    public void m(String str) {
        ((T4.o) this.f431n).e(str);
    }

    public void n(Class cls, Object obj) {
        if (cls != null) {
            if (obj == null) {
                ((Map) this.f433p).remove(cls);
                return;
            }
            if (((Map) this.f433p).isEmpty()) {
                this.f433p = new LinkedHashMap();
            }
            ((Map) this.f433p).put(cls, cls.cast(obj));
            return;
        }
        throw new NullPointerException("type == null");
    }

    public void o(HashSet hashSet, com.luutinhit.launcher6.compat.q qVar, ArrayList arrayList) {
        boolean z5;
        ArrayList arrayList2 = (ArrayList) this.f429l;
        int size = arrayList2.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList2.get(i6);
            i6++;
            C1558c c1558c = (C1558c) obj;
            if (c1558c.f18356A.equals(qVar) && hashSet != null && hashSet.contains(c1558c.f17842E.getPackageName())) {
                com.luutinhit.launcher6.X0 x02 = (com.luutinhit.launcher6.X0) this.f433p;
                synchronized (x02) {
                    com.luutinhit.launcher6.T0 e = x02.e(c1558c.f17842E, null, c1558c.f18356A, false, c1558c.f17841D);
                    Bitmap bitmap = e.f17357a;
                    if (bitmap != null) {
                        if (x02.g.get(c1558c.f18356A) == bitmap) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z5) {
                            c1558c.f18371y = f3.J(e.f17360d);
                            c1558c.f17840C = e.f17357a;
                            c1558c.f18372z = e.e;
                            c1558c.f17841D = e.f17361f;
                        }
                    }
                }
                arrayList.add(c1558c);
            }
        }
    }

    @Override // A1.f
    public void p(View view) {
        Cl cl = (Cl) ((An) this.f433p).e;
        Kk kk = new Kk(new Si(18, (byte) 0), null, 1);
        C0266Cf a6 = ((C0273Df) cl.f7545l).a(new Qq((Eq) this.f430m, (C1539zq) this.f431n, (String) null), kk);
        Yi yi = new Yi(14, a6);
        C1010no c1010no = (C1010no) this.f432o;
        synchronized (c1010no) {
            c1010no.f13299k = yi;
        }
        ((C0264Cd) this.f429l).b(a6.f0());
    }

    public void q(Context context, String str, com.luutinhit.launcher6.compat.q qVar) {
        C1558c c1558c;
        List<com.luutinhit.launcher6.compat.f> b2 = com.luutinhit.launcher6.compat.j.c(context).b(str, qVar);
        int size = b2.size();
        ArrayList arrayList = (ArrayList) this.f431n;
        com.luutinhit.launcher6.X0 x02 = (com.luutinhit.launcher6.X0) this.f433p;
        ArrayList arrayList2 = (ArrayList) this.f429l;
        if (size > 0) {
            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                C1558c c1558c2 = (C1558c) arrayList2.get(size2);
                ComponentName component = c1558c2.f17839B.getComponent();
                if (component != null && qVar.equals(c1558c2.f18356A) && str.equals(component.getPackageName())) {
                    Iterator it = b2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((com.luutinhit.launcher6.compat.f) it.next()).b().equals(component)) {
                                break;
                            }
                        } else {
                            arrayList.add(c1558c2);
                            arrayList2.remove(size2);
                            break;
                        }
                    }
                }
            }
            for (com.luutinhit.launcher6.compat.f fVar : b2) {
                String packageName = fVar.b().getPackageName();
                String className = fVar.b().getClassName();
                int size3 = arrayList2.size();
                int i6 = 0;
                while (true) {
                    if (i6 < size3) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        c1558c = (C1558c) obj;
                        ComponentName component2 = c1558c.f17839B.getComponent();
                        if (qVar.equals(c1558c.f18356A) && packageName.equals(component2.getPackageName()) && className.equals(component2.getClassName())) {
                            break;
                        }
                    } else {
                        c1558c = null;
                        break;
                    }
                }
                if (c1558c == null) {
                    a(new C1558c(context, fVar, qVar, x02));
                } else {
                    x02.z(c1558c, fVar);
                    ((ArrayList) this.f432o).add(c1558c);
                }
            }
            return;
        }
        for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
            C1558c c1558c3 = (C1558c) arrayList2.get(size4);
            ComponentName component3 = c1558c3.f17839B.getComponent();
            if (component3 != null && qVar.equals(c1558c3.f18356A) && str.equals(component3.getPackageName())) {
                arrayList.add(c1558c3);
                x02.O(component3, qVar);
                arrayList2.remove(size4);
            }
        }
    }

    public void r(w3.j0 j0Var, com.luutinhit.launcher6.compat.q qVar, AbstractC2197t abstractC2197t) {
        ArrayList arrayList = (ArrayList) this.f429l;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1558c c1558c = (C1558c) arrayList.get(size);
            ComponentName component = c1558c.f17839B.getComponent();
            if (c1558c.f18356A.equals(qVar) && j0Var.B(component.getPackageName())) {
                c1558c.f17845H = abstractC2197t.a(c1558c.f17845H);
                ((ArrayList) this.f432o).add(c1558c);
            }
        }
    }

    public W2.a s() {
        synchronized (this.f429l) {
            try {
                if (((SharedPreferences) this.f431n) == null) {
                    this.f431n = ((Context) this.f430m).getSharedPreferences("google_ads_flags_meta", 0);
                }
            } finally {
            }
        }
        SharedPreferences sharedPreferences = (SharedPreferences) this.f431n;
        long j6 = 0;
        if (sharedPreferences != null) {
            j6 = sharedPreferences.getLong("js_last_update", 0L);
        }
        A1.r.f67A.f75j.getClass();
        if (System.currentTimeMillis() - j6 < ((Long) V7.f10518d.t()).longValue()) {
            return Tv.f10353l;
        }
        return At.X(((A1.c) this.f432o).b(B((Context) this.f430m, (E1.a) this.f433p)), new C0822jc(0, this), AbstractC0257Bd.f7313f);
    }

    @Override // com.google.android.gms.internal.ads.U1
    public long v(int i6) {
        return ((long[]) this.f430m)[i6];
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        RunnableC1496yr runnableC1496yr;
        A0 s4;
        RunnableC1496yr runnableC1496yr2;
        switch (this.f428k) {
            case 1:
                String message = th.getMessage();
                if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.T6)).booleanValue()) {
                    A1.r.f67A.g.h("SignalGeneratorImpl.generateSignals", th);
                } else {
                    A1.r.f67A.g.i("SignalGeneratorImpl.generateSignals", th);
                }
                RunnableC1496yr P32 = K1.g.P3((W2.a) this.f429l, (C1087pd) this.f430m);
                if (((Boolean) O7.e.t()).booleanValue() && P32 != null) {
                    InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f432o;
                    interfaceC1320ur.f(th);
                    interfaceC1320ur.g(false);
                    P32.a(interfaceC1320ur);
                    P32.h();
                }
                try {
                    if (!"Unknown format is no longer supported.".equals(message)) {
                        message = "Internal error. " + message;
                    }
                    ((InterfaceC0781id) this.f431n).E(message);
                    return;
                } catch (RemoteException unused) {
                    E1.k.f();
                    return;
                }
            case 9:
                C1089pf c1089pf = (C1089pf) this.f432o;
                A0 s5 = com.google.android.gms.internal.ads.K.s(th, ((C0653fh) c1089pf.f13582M0.e()).f12142l);
                ((Gh) c1089pf.f13674y0.e()).z0(s5);
                C0679g6 c0679g6 = (C0679g6) this.f433p;
                ((C1308uf) c0679g6.f12239l).a().execute(new Ym(4, this, s5));
                com.google.android.gms.internal.ads.L.H(s5.f289k, "NativeAdLoader.onFailure", th);
                ((Yi) this.f429l).mo0b();
                boolean booleanValue = ((Boolean) O7.f9566c.t()).booleanValue();
                InterfaceC1320ur interfaceC1320ur2 = (InterfaceC1320ur) this.f431n;
                if (booleanValue && (runnableC1496yr = (RunnableC1496yr) this.f430m) != null) {
                    runnableC1496yr.c(s5);
                    interfaceC1320ur2.f(th);
                    interfaceC1320ur2.g(false);
                    runnableC1496yr.a(interfaceC1320ur2);
                    runnableC1496yr.h();
                    return;
                }
                interfaceC1320ur2.p(s5);
                interfaceC1320ur2.f(th);
                interfaceC1320ur2.g(false);
                ((RunnableC1540zr) c0679g6.f12241n).b(interfaceC1320ur2.o());
                return;
            case 10:
                u(th);
                return;
            case 11:
                x(th);
                return;
            default:
                C0294Gf c0294Gf = (C0294Gf) ((C1275tq) this.f433p).e.j();
                if (c0294Gf == null) {
                    s4 = com.google.android.gms.internal.ads.K.s(th, null);
                } else {
                    s4 = com.google.android.gms.internal.ads.K.s(th, c0294Gf.e().f12142l);
                }
                synchronized (((C1275tq) this.f433p)) {
                    try {
                        if (c0294Gf != null) {
                            ((Gh) c0294Gf.f8409m0.e()).z0(s4);
                            ((C1275tq) this.f433p).f14350b.execute(new Ym(6, this, s4));
                        } else {
                            ((C1275tq) this.f433p).f14352d.z0(s4);
                            ((C1275tq) this.f433p).b((C1231sq) this.f432o).b().e().f12137f.g();
                        }
                        com.google.android.gms.internal.ads.L.H(s4.f289k, "RewardedAdLoader.onFailure", th);
                        ((Fo) this.f429l).mo0b();
                        if (((Boolean) O7.f9566c.t()).booleanValue() && (runnableC1496yr2 = (RunnableC1496yr) this.f430m) != null) {
                            runnableC1496yr2.c(s4);
                            InterfaceC1320ur interfaceC1320ur3 = (InterfaceC1320ur) this.f431n;
                            interfaceC1320ur3.f(th);
                            interfaceC1320ur3.g(false);
                            runnableC1496yr2.a(interfaceC1320ur3);
                            runnableC1496yr2.h();
                        } else {
                            RunnableC1540zr runnableC1540zr = ((C1275tq) this.f433p).g;
                            InterfaceC1320ur interfaceC1320ur4 = (InterfaceC1320ur) this.f431n;
                            interfaceC1320ur4.p(s4);
                            interfaceC1320ur4.f(th);
                            interfaceC1320ur4.g(false);
                            runnableC1540zr.b(interfaceC1320ur4.o());
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    public C0031n(Context context, ExecutorService executorService, V0.b bVar, C1233ss c1233ss, C1409ws c1409ws, C1453xs c1453xs) {
        this.f428k = 14;
        this.f429l = context;
        this.f430m = executorService;
        this.f431n = bVar;
    }

    public C0031n(C1335v5 c1335v5, File file, File file2, File file3) {
        this.f428k = 15;
        this.f429l = c1335v5;
        this.f430m = file;
        this.f431n = file3;
        this.f432o = file2;
    }

    public C0031n(InterfaceC0420a9 interfaceC0420a9) {
        InterfaceC1470y8 interfaceC1470y8;
        IBinder iBinder;
        this.f428k = 5;
        this.f430m = new ArrayList();
        this.f432o = new m2.h(29);
        this.f433p = new ArrayList();
        this.f429l = interfaceC0420a9;
        C1514z8 c1514z8 = null;
        try {
            List t5 = interfaceC0420a9.t();
            if (t5 != null) {
                for (Object obj : t5) {
                    if (!(obj instanceof IBinder) || (iBinder = (IBinder) obj) == null) {
                        interfaceC1470y8 = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        interfaceC1470y8 = queryLocalInterface instanceof InterfaceC1470y8 ? (InterfaceC1470y8) queryLocalInterface : new C1426x8(iBinder);
                    }
                    if (interfaceC1470y8 != null) {
                        ((ArrayList) this.f430m).add(new C1514z8(interfaceC1470y8));
                    }
                }
            }
        } catch (RemoteException unused) {
            E1.k.f();
        }
        try {
            List x2 = ((InterfaceC0420a9) this.f429l).x();
            if (x2 != null) {
                for (Object obj2 : x2) {
                    InterfaceC0014e0 G32 = obj2 instanceof IBinder ? F0.G3((IBinder) obj2) : null;
                    if (G32 != null) {
                        ((ArrayList) this.f433p).add(new C0016f0(G32));
                    }
                }
            }
        } catch (RemoteException unused2) {
            E1.k.f();
        }
        try {
            InterfaceC1470y8 k5 = ((InterfaceC0420a9) this.f429l).k();
            if (k5 != null) {
                c1514z8 = new C1514z8(k5);
            }
        } catch (RemoteException unused3) {
            E1.k.f();
        }
        this.f431n = c1514z8;
        try {
            if (((InterfaceC0420a9) this.f429l).d() != null) {
                new O4(((InterfaceC0420a9) this.f429l).d());
            }
        } catch (RemoteException unused4) {
            E1.k.f();
        }
    }

    public /* synthetic */ C0031n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i6) {
        this.f428k = i6;
        this.f429l = obj;
        this.f430m = obj2;
        this.f431n = obj3;
        this.f432o = obj4;
        this.f433p = obj5;
    }

    private final void C() {
    }

    @Override // A1.f
    /* renamed from: e */
    public void mo8e() {
    }

    public /* synthetic */ C0031n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i6, boolean z5) {
        this.f428k = i6;
        this.f429l = obj2;
        this.f430m = obj3;
        this.f431n = obj4;
        this.f432o = obj5;
        this.f433p = obj;
    }

    public /* synthetic */ C0031n(boolean z5) {
        this.f428k = 2;
    }

    public C0031n(Context context, String str, String str2) {
        this.f428k = 13;
        this.f430m = str;
        this.f431n = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.f433p = handlerThread;
        handlerThread.start();
        Gs gs = new Gs(9200000, this, this, context, handlerThread.getLooper());
        this.f429l = gs;
        this.f432o = new LinkedBlockingQueue();
        gs.n();
    }

    public C0031n(C1244t2 c1244t2, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.f428k = 4;
        this.f429l = c1244t2;
        this.f432o = hashMap2;
        this.f433p = hashMap3;
        this.f431n = Collections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i6 = 0;
        c1244t2.g(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i6] = ((Long) it.next()).longValue();
            i6++;
        }
        this.f430m = jArr;
    }

    public /* synthetic */ C0031n(Class cls) {
        this.f428k = 16;
        this.f430m = new HashMap();
        this.f431n = new ArrayList();
        this.f429l = cls;
        this.f433p = Lx.f9265b;
    }

    public C0031n(MotionLayout motionLayout) {
        this.f428k = 3;
        this.f430m = new ArrayList();
        this.f433p = new ArrayList();
        this.f429l = motionLayout;
    }

    public C0031n(int i6) {
        this.f428k = i6;
        switch (i6) {
            case 18:
                return;
            case 19:
            default:
                this.f433p = Collections.EMPTY_MAP;
                this.f430m = "GET";
                this.f431n = new T4.o(0);
                return;
            case 20:
                h5.I i7 = h5.I.f21710c;
                this.f432o = new ArrayList();
                this.f433p = new ArrayList();
                this.f429l = i7;
                return;
        }
    }
}
