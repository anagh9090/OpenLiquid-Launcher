package m3;

import B1.A0;
import B1.InterfaceC0005a;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.graphics.drawable.IconCompat;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1296uA;
import com.google.android.gms.internal.ads.AbstractC1397wg;
import com.google.android.gms.internal.ads.AbstractC1429xB;
import com.google.android.gms.internal.ads.Aq;
import com.google.android.gms.internal.ads.Bq;
import com.google.android.gms.internal.ads.C0354Qe;
import com.google.android.gms.internal.ads.C0390We;
import com.google.android.gms.internal.ads.C0488bq;
import com.google.android.gms.internal.ads.C0653fh;
import com.google.android.gms.internal.ads.C0758hy;
import com.google.android.gms.internal.ads.C0800iy;
import com.google.android.gms.internal.ads.C0932ly;
import com.google.android.gms.internal.ads.C0976my;
import com.google.android.gms.internal.ads.C1020ny;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.C1163r9;
import com.google.android.gms.internal.ads.C1207s9;
import com.google.android.gms.internal.ads.C1208sA;
import com.google.android.gms.internal.ads.C1251t9;
import com.google.android.gms.internal.ads.C1378w4;
import com.google.android.gms.internal.ads.C1422x4;
import com.google.android.gms.internal.ads.C1528zf;
import com.google.android.gms.internal.ads.C1539zq;
import com.google.android.gms.internal.ads.C7;
import com.google.android.gms.internal.ads.Cx;
import com.google.android.gms.internal.ads.Fx;
import com.google.android.gms.internal.ads.Gh;
import com.google.android.gms.internal.ads.InterfaceC0306Ie;
import com.google.android.gms.internal.ads.InterfaceC1320ur;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.L;
import com.google.android.gms.internal.ads.O7;
import com.google.android.gms.internal.ads.Os;
import com.google.android.gms.internal.ads.Qm;
import com.google.android.gms.internal.ads.Qv;
import com.google.android.gms.internal.ads.R9;
import com.google.android.gms.internal.ads.Rg;
import com.google.android.gms.internal.ads.RunnableC1496yr;
import com.google.android.gms.internal.ads.RunnableC1540zr;
import com.google.android.gms.internal.ads.SharedPreferencesOnSharedPreferenceChangeListenerC1249t7;
import com.google.android.gms.internal.ads.Uh;
import com.google.android.gms.internal.ads.Vx;
import com.google.android.gms.internal.ads.Xx;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import k0.AbstractC1854a;
import p.BinderC1995c;
import r.C2040f;

/* renamed from: m3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1956d implements Qv {

    /* renamed from: p, reason: collision with root package name */
    public static volatile C1956d f22830p;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22831k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f22832l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f22833m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f22834n;

    /* renamed from: o, reason: collision with root package name */
    public Object f22835o;

    public C1956d(View view, C0354Qe c0354Qe, Rg rg, Aq aq) {
        this.f22831k = 6;
        this.f22833m = view;
        this.f22835o = c0354Qe;
        this.f22832l = rg;
        this.f22834n = aq;
    }

    public static synchronized C1956d b() {
        C1956d c1956d;
        synchronized (C1956d.class) {
            try {
                if (f22830p != null) {
                    if (!f22830p.c()) {
                    }
                    c1956d = f22830p;
                }
                f22830p = new C1956d(0);
                c1956d = f22830p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1956d;
    }

    public static String p(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        C1378w4 x2 = C1422x4.x();
        x2.e();
        C1422x4.A((C1422x4) x2.f8546l);
        C1208sA s4 = AbstractC1296uA.s(bArr, 0, bArr.length);
        x2.e();
        C1422x4.y((C1422x4) x2.f8546l, s4);
        return Base64.encodeToString(((C1422x4) x2.b()).d(), 11);
    }

    public EGLSurface a() {
        if (!c()) {
            return EGL14.EGL_NO_SURFACE;
        }
        return EGL14.eglCreatePbufferSurface((EGLDisplay) this.f22832l, (EGLConfig) this.f22834n, new int[]{12375, Math.max(1, 1), 12374, Math.max(1, 1), 12344}, 0);
    }

    public boolean c() {
        if (((EGLDisplay) this.f22832l) != EGL14.EGL_NO_DISPLAY && ((EGLContext) this.f22833m) != EGL14.EGL_NO_CONTEXT) {
            return true;
        }
        return false;
    }

    public synchronized void d() {
        try {
            if (((EGLSurface) this.f22835o) == EGL14.EGL_NO_SURFACE) {
                this.f22835o = a();
            }
            EGLSurface eGLSurface = (EGLSurface) this.f22835o;
            if (c() && eGLSurface != EGL14.EGL_NO_SURFACE && (!((EGLContext) this.f22833m).equals(EGL14.eglGetCurrentContext()) || !eGLSurface.equals(EGL14.eglGetCurrentSurface(12377)) || !eGLSurface.equals(EGL14.eglGetCurrentSurface(12378)))) {
                EGL14.eglMakeCurrent((EGLDisplay) this.f22832l, eGLSurface, eGLSurface, (EGLContext) this.f22833m);
            }
        } finally {
        }
    }

    public void e(String str) {
        Bundle bundle = new Bundle();
        synchronized (this.f22832l) {
            try {
                try {
                    ((a.d) this.f22833m).e2((BinderC1995c) this.f22834n, str, bundle);
                } catch (RemoteException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(Cx cx) {
        cx.getClass();
        C0932ly c0932ly = new C0932ly(C0758hy.class, cx.f7569a);
        HashMap hashMap = (HashMap) this.f22833m;
        if (hashMap.containsKey(c0932ly)) {
            Cx cx2 = (Cx) hashMap.get(c0932ly);
            if (cx2.equals(cx) && cx.equals(cx2)) {
                return;
            } else {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(c0932ly.toString()));
            }
        }
        hashMap.put(c0932ly, cx);
    }

    public void g(Fx fx) {
        C0976my c0976my = new C0976my(fx.f8234a, C0758hy.class);
        HashMap hashMap = (HashMap) this.f22832l;
        if (hashMap.containsKey(c0976my)) {
            Fx fx2 = (Fx) hashMap.get(c0976my);
            if (fx2.equals(fx) && fx.equals(fx2)) {
                return;
            } else {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(c0976my.toString()));
            }
        }
        hashMap.put(c0976my, fx);
    }

    public void h(Vx vx) {
        vx.getClass();
        C0932ly c0932ly = new C0932ly(C0800iy.class, vx.f10746a);
        HashMap hashMap = (HashMap) this.f22835o;
        if (hashMap.containsKey(c0932ly)) {
            Vx vx2 = (Vx) hashMap.get(c0932ly);
            if (vx2.equals(vx) && vx.equals(vx2)) {
                return;
            } else {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(c0932ly.toString()));
            }
        }
        hashMap.put(c0932ly, vx);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Uh, com.google.android.gms.internal.ads.xB] */
    public Uh i(Set set) {
        return new AbstractC1429xB(set);
    }

    public synchronized void j(MotionEvent motionEvent) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            HashMap hashMap = new HashMap();
            hashMap.put("t", new Throwable());
            hashMap.put("aid", null);
            hashMap.put("evt", motionEvent);
            this.f22832l.getClass().getDeclaredMethod("he", Map.class).invoke(this.f22832l, hashMap);
            ((V0.b) this.f22835o).h(3003, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e) {
            throw new Os(2005, e);
        }
    }

    public void k(Xx xx) {
        C0976my c0976my = new C0976my(xx.f10982a, C0800iy.class);
        HashMap hashMap = (HashMap) this.f22834n;
        if (hashMap.containsKey(c0976my)) {
            Xx xx2 = (Xx) hashMap.get(c0976my);
            if (xx2.equals(xx) && xx.equals(xx2)) {
                return;
            } else {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(c0976my.toString()));
            }
        }
        hashMap.put(c0976my, xx);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01f5  */
    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6l(Object obj) {
        String str;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        RunnableC1496yr runnableC1496yr;
        switch (this.f22831k) {
            case 4:
                String str2 = (String) obj;
                C1161r7 c1161r7 = AbstractC1293u7.e9;
                B1.r rVar = B1.r.f441d;
                boolean booleanValue = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
                Map map = (Map) this.f22832l;
                if (booleanValue) {
                    map.put("u", str2);
                }
                C1251t9 c1251t9 = (C1251t9) this.f22835o;
                c1251t9.getClass();
                InterfaceC0005a interfaceC0005a = (InterfaceC0005a) this.f22833m;
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) interfaceC0005a;
                C1539zq q5 = interfaceC0306Ie.q();
                Bq i02 = interfaceC0306Ie.i0();
                if (q5 == null || i02 == null) {
                    str = "";
                    z5 = false;
                } else {
                    String str3 = i02.f7398b;
                    z5 = q5.f15957i0;
                    str = str3;
                }
                C1161r7 c1161r72 = AbstractC1293u7.M9;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("0")) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.Jb)).booleanValue() && map.containsKey("ig_cl") && ((String) map.get("ig_cl")).equals("true")) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                String str4 = (String) this.f22834n;
                if ("expand".equalsIgnoreCase(str4)) {
                    if (interfaceC0306Ie.p0()) {
                        E1.k.h("Cannot expand WebView that is already expanded.");
                        return;
                    } else {
                        c1251t9.g(false);
                        interfaceC0306Ie.F(C1251t9.a(map), "1".equals(map.get("custom_close")), z6);
                        return;
                    }
                }
                if ("webapp".equalsIgnoreCase(str4)) {
                    c1251t9.g(false);
                    if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.Sa)).booleanValue() && Objects.equals(map.get("is_allowed_for_lock_screen"), "1")) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (str2 != null) {
                        interfaceC0306Ie.Q("1".equals(map.get("custom_close")), C1251t9.a(map), str2, z6, z10);
                        return;
                    } else {
                        interfaceC0306Ie.u0("1".equals(map.get("custom_close")), C1251t9.a(map), (String) map.get("html"), (String) map.get("baseurl"), z6);
                        return;
                    }
                }
                boolean equalsIgnoreCase = "chrome_custom_tab".equalsIgnoreCase(str4);
                Qm qm = c1251t9.f14221o;
                if (equalsIgnoreCase) {
                    interfaceC0306Ie.getContext();
                    if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14568b4)).booleanValue()) {
                        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14593f4)).booleanValue()) {
                            E.k("User opt out chrome custom tab.");
                        } else {
                            z9 = true;
                            boolean a6 = C7.a(interfaceC0306Ie.getContext());
                            if (z9) {
                                if (!a6) {
                                    c1251t9.i(4);
                                } else {
                                    c1251t9.g(true);
                                    if (TextUtils.isEmpty(str2)) {
                                        E1.k.h("Cannot open browser with null or empty url");
                                        c1251t9.i(7);
                                        return;
                                    }
                                    Uri c6 = C1251t9.c(C1251t9.b(interfaceC0306Ie.getContext(), interfaceC0306Ie.g0(), Uri.parse(str2), interfaceC0306Ie.L(), interfaceC0306Ie.d(), interfaceC0306Ie.S()));
                                    if (!z5 || qm == null || !c1251t9.h(interfaceC0005a, interfaceC0306Ie.getContext(), c6.toString(), str)) {
                                        c1251t9.f14223q = new C1163r9(c1251t9);
                                        interfaceC0306Ie.C(new D1.c(null, c6.toString(), null, null, null, null, null, null, new d2.b(c1251t9.f14223q), true), z6, z7);
                                        return;
                                    }
                                    return;
                                }
                            }
                            map.put("use_first_package", "true");
                            map.put("use_running_process", "true");
                            c1251t9.e(interfaceC0005a, map, z5, str, z6, z7);
                            return;
                        }
                    }
                    z9 = false;
                    boolean a62 = C7.a(interfaceC0306Ie.getContext());
                    if (z9) {
                    }
                    map.put("use_first_package", "true");
                    map.put("use_running_process", "true");
                    c1251t9.e(interfaceC0005a, map, z5, str, z6, z7);
                    return;
                }
                if ("app".equalsIgnoreCase(str4) && "true".equalsIgnoreCase((String) map.get("system_browser"))) {
                    c1251t9.e(interfaceC0005a, map, z5, str, z6, z7);
                    return;
                }
                if ("open_app".equalsIgnoreCase(str4)) {
                    if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.r7)).booleanValue()) {
                        c1251t9.g(true);
                        String str5 = (String) map.get("p");
                        if (str5 == null) {
                            E1.k.h("Package name missing from open app action.");
                            return;
                        }
                        if (!z5 || qm == null || !c1251t9.h(interfaceC0005a, interfaceC0306Ie.getContext(), str5, str)) {
                            PackageManager packageManager = interfaceC0306Ie.getContext().getPackageManager();
                            if (packageManager == null) {
                                E1.k.h("Cannot get package manager from open app action.");
                                return;
                            }
                            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str5);
                            if (launchIntentForPackage != null) {
                                interfaceC0306Ie.C(new D1.c(launchIntentForPackage, c1251t9.f14223q), z6, z7);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                c1251t9.g(true);
                String str6 = (String) map.get("intent_url");
                Intent intent = null;
                if (!TextUtils.isEmpty(str6)) {
                    try {
                        intent = Intent.parseUri(str6, 0);
                    } catch (URISyntaxException unused) {
                        "Error parsing the url: ".concat(String.valueOf(str6));
                        E1.k.f();
                    }
                }
                Intent intent2 = intent;
                if (intent2 != null && intent2.getData() != null) {
                    Uri data = intent2.getData();
                    if (!Uri.EMPTY.equals(data)) {
                        Uri c7 = C1251t9.c(C1251t9.b(interfaceC0306Ie.getContext(), interfaceC0306Ie.g0(), data, interfaceC0306Ie.L(), interfaceC0306Ie.d(), interfaceC0306Ie.S()));
                        if (!TextUtils.isEmpty(intent2.getType())) {
                            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.s7)).booleanValue()) {
                                intent2.setDataAndType(c7, intent2.getType());
                            }
                        }
                        intent2.setData(c7);
                    }
                }
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.K7)).booleanValue() && "intent_async".equalsIgnoreCase(str4) && map.containsKey("event_id")) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                HashMap hashMap = new HashMap();
                if (z8) {
                    c1251t9.f14223q = new C1207s9(z6, interfaceC0005a, hashMap, map);
                    z6 = false;
                }
                if (intent2 != null) {
                    if (z5 && qm != null && c1251t9.h(interfaceC0005a, interfaceC0306Ie.getContext(), intent2.getData().toString(), str)) {
                        if (z8) {
                            hashMap.put((String) map.get("event_id"), Boolean.TRUE);
                            ((R9) interfaceC0005a).a("openIntentAsync", hashMap);
                            return;
                        }
                        return;
                    }
                    interfaceC0306Ie.C(new D1.c(intent2, c1251t9.f14223q), z6, z7);
                    return;
                }
                if (!TextUtils.isEmpty(str2)) {
                    str2 = C1251t9.c(C1251t9.b(interfaceC0306Ie.getContext(), interfaceC0306Ie.g0(), Uri.parse(str2), interfaceC0306Ie.L(), interfaceC0306Ie.d(), interfaceC0306Ie.S())).toString();
                }
                if (z5 && qm != null && c1251t9.h(interfaceC0005a, interfaceC0306Ie.getContext(), str2, str)) {
                    if (z8) {
                        hashMap.put((String) map.get("event_id"), Boolean.TRUE);
                        ((R9) interfaceC0005a).a("openIntentAsync", hashMap);
                        return;
                    }
                    return;
                }
                interfaceC0306Ie.C(new D1.c((String) map.get("i"), str2, (String) map.get("m"), (String) map.get("p"), (String) map.get("c"), (String) map.get("f"), (String) map.get("e"), c1251t9.f14223q), z6, z7);
                return;
            case 5:
                ((C0390We) this.f22835o).H((Map) obj, (List) this.f22832l, (String) this.f22833m);
                return;
            default:
                AbstractC1397wg abstractC1397wg = (AbstractC1397wg) obj;
                synchronized (((C0488bq) this.f22835o)) {
                    try {
                        C0488bq c0488bq = (C0488bq) this.f22835o;
                        if (c0488bq.f11522m) {
                            c0488bq.d();
                        }
                        if (((Boolean) O7.f9566c.t()).booleanValue() && (runnableC1496yr = (RunnableC1496yr) this.f22832l) != null) {
                            runnableC1496yr.g(abstractC1397wg.f10203a.f7933b);
                            runnableC1496yr.e(abstractC1397wg.f10207f.f7342k);
                            InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f22833m;
                            interfaceC1320ur.g(true);
                            runnableC1496yr.a(interfaceC1320ur);
                            runnableC1496yr.h();
                        } else {
                            RunnableC1540zr runnableC1540zr = ((C0488bq) this.f22835o).f11518i;
                            InterfaceC1320ur interfaceC1320ur2 = (InterfaceC1320ur) this.f22833m;
                            interfaceC1320ur2.e(abstractC1397wg.f10203a.f7933b);
                            interfaceC1320ur2.H(abstractC1397wg.f10207f.f7342k);
                            interfaceC1320ur2.g(true);
                            runnableC1540zr.b(interfaceC1320ur2.o());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    public synchronized int m() {
        try {
        } catch (Exception e) {
            throw new Os(2006, e);
        }
        return ((Integer) this.f22832l.getClass().getDeclaredMethod("lcs", null).invoke(this.f22832l, null)).intValue();
    }

    public synchronized void n() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.f22832l.getClass().getDeclaredMethod("close", null).invoke(this.f22832l, null);
            ((V0.b) this.f22835o).h(3001, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e) {
            throw new Os(2003, e);
        }
    }

    public synchronized boolean o() {
        try {
        } catch (Exception e) {
            throw new Os(2001, e);
        }
        return ((Boolean) this.f22832l.getClass().getDeclaredMethod("init", null).invoke(this.f22832l, null)).booleanValue();
    }

    public synchronized byte[] q(HashMap hashMap) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e) {
            ((V0.b) this.f22835o).g(2007, System.currentTimeMillis() - currentTimeMillis, e);
            return null;
        }
        return (byte[]) this.f22832l.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(this.f22832l, null, hashMap);
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        RunnableC1496yr runnableC1496yr;
        switch (this.f22831k) {
            case 4:
                A1.r.f67A.g.i("OpenGmsgHandler.attributionReportingManager", th);
                return;
            case 5:
                E1.k.h("Failed to parse gmsg params for: ".concat(String.valueOf((Uri) this.f22834n)));
                return;
            default:
                A0 s4 = K.s(th, ((C0653fh) ((C1528zf) this.f22834n).f15872t0.e()).f12142l);
                C0488bq c0488bq = (C0488bq) this.f22835o;
                c0488bq.f11523n = s4;
                synchronized (c0488bq) {
                    try {
                        ((Gh) ((C1528zf) this.f22834n).f15856l0.e()).z0(((C0488bq) this.f22835o).f11523n);
                        L.H(((C0488bq) this.f22835o).f11523n.f289k, "BannerAdLoader.onFailure", th);
                        C0488bq c0488bq2 = (C0488bq) this.f22835o;
                        if (c0488bq2.f11522m) {
                            c0488bq2.f();
                            C0488bq c0488bq3 = (C0488bq) this.f22835o;
                            c0488bq3.f11517h.i1(c0488bq3.f11519j.a());
                        }
                        if (((Boolean) O7.f9566c.t()).booleanValue() && (runnableC1496yr = (RunnableC1496yr) this.f22832l) != null) {
                            runnableC1496yr.c(((C0488bq) this.f22835o).f11523n);
                            InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f22833m;
                            interfaceC1320ur.f(th);
                            interfaceC1320ur.g(false);
                            runnableC1496yr.a(interfaceC1320ur);
                            runnableC1496yr.h();
                        } else {
                            C0488bq c0488bq4 = (C0488bq) this.f22835o;
                            RunnableC1540zr runnableC1540zr = c0488bq4.f11518i;
                            InterfaceC1320ur interfaceC1320ur2 = (InterfaceC1320ur) this.f22833m;
                            interfaceC1320ur2.p(c0488bq4.f11523n);
                            interfaceC1320ur2.f(th);
                            interfaceC1320ur2.g(false);
                            runnableC1540zr.b(interfaceC1320ur2.o());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }

    public /* synthetic */ C1956d(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f22831k = i6;
        this.f22832l = obj2;
        this.f22833m = obj3;
        this.f22834n = obj4;
        this.f22835o = obj;
    }

    public /* synthetic */ C1956d(Object obj, Object obj2, Object obj3, Object obj4, int i6, boolean z5) {
        this.f22831k = i6;
        this.f22832l = obj;
        this.f22833m = obj2;
        this.f22834n = obj3;
        this.f22835o = obj4;
    }

    public C1956d(C1020ny c1020ny) {
        this.f22831k = 10;
        this.f22832l = new HashMap(c1020ny.f13320a);
        this.f22833m = new HashMap(c1020ny.f13321b);
        this.f22834n = new HashMap(c1020ny.f13322c);
        this.f22835o = new HashMap(c1020ny.f13323d);
    }

    public C1956d(WorkDatabase_Impl workDatabase_Impl) {
        this.f22831k = 2;
        this.f22832l = workDatabase_Impl;
        this.f22833m = new Q0.b(workDatabase_Impl, 4);
        this.f22834n = new Q0.e(workDatabase_Impl, 1);
        this.f22835o = new Q0.e(workDatabase_Impl, 2);
    }

    public C1956d(int i6) {
        EGLConfig eGLConfig;
        this.f22831k = i6;
        switch (i6) {
            case 10:
                this.f22832l = new HashMap();
                this.f22833m = new HashMap();
                this.f22834n = new HashMap();
                this.f22835o = new HashMap();
                return;
            default:
                EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
                this.f22832l = EGL14.EGL_NO_DISPLAY;
                this.f22833m = EGL14.EGL_NO_CONTEXT;
                this.f22834n = null;
                this.f22835o = EGL14.EGL_NO_SURFACE;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                this.f22832l = eglGetDisplay;
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    return;
                }
                int[] iArr = new int[2];
                if (EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
                    eGLContext = eGLContext == null ? EGL14.EGL_NO_CONTEXT : eGLContext;
                    EGLConfig[] eGLConfigArr = new EGLConfig[1];
                    int[] iArr2 = new int[1];
                    if (EGL14.eglChooseConfig((EGLDisplay) this.f22832l, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 64, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) && iArr2[0] > 0 && (eGLConfig = eGLConfigArr[0]) != null) {
                        EGLContext eglCreateContext = EGL14.eglCreateContext((EGLDisplay) this.f22832l, eGLConfig, eGLContext, new int[]{12440, 3, 12344}, 0);
                        if (eglCreateContext != null && eglCreateContext != EGL14.EGL_NO_CONTEXT && EGL14.eglGetError() == 12288) {
                            this.f22834n = eGLConfigArr[0];
                            this.f22833m = eglCreateContext;
                        } else {
                            if (eglCreateContext != null && eglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                EGL14.eglDestroyContext((EGLDisplay) this.f22832l, eglCreateContext);
                            }
                            EGL14.eglGetError();
                        }
                    }
                    if (((EGLConfig) this.f22834n) == null || ((EGLContext) this.f22833m) == EGL14.EGL_NO_CONTEXT) {
                        EGLConfig[] eGLConfigArr2 = new EGLConfig[1];
                        int[] iArr3 = new int[1];
                        if (!EGL14.eglChooseConfig((EGLDisplay) this.f22832l, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr2, 0, 1, iArr3, 0) || iArr3[0] == 0) {
                            return;
                        }
                        EGLConfig eGLConfig2 = eGLConfigArr2[0];
                        this.f22834n = eGLConfig2;
                        EGLContext eglCreateContext2 = EGL14.eglCreateContext((EGLDisplay) this.f22832l, eGLConfig2, eGLContext, new int[]{12440, 2, 12344}, 0);
                        this.f22833m = eglCreateContext2;
                        if (eglCreateContext2 == EGL14.EGL_NO_CONTEXT) {
                            return;
                        }
                    }
                    this.f22835o = a();
                    return;
                }
                return;
        }
    }

    public C1956d(D.t tVar) {
        Bundle bundle;
        int i6;
        ArrayList arrayList;
        Notification.Action.Builder builder;
        Bundle bundle2;
        int i7;
        this.f22831k = 1;
        new ArrayList();
        this.f22835o = new Bundle();
        this.f22834n = tVar;
        Context context = tVar.f796a;
        this.f22832l = context;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            this.f22833m = D.w.a(context, tVar.f807n);
        } else {
            this.f22833m = new Notification.Builder(tVar.f796a);
        }
        Notification notification = tVar.f809p;
        ((Notification.Builder) this.f22833m).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(tVar.e).setContentText(tVar.f800f).setContentInfo(null).setContentIntent(tVar.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        int i9 = 23;
        if (i8 < 23) {
            Notification.Builder builder2 = (Notification.Builder) this.f22833m;
            IconCompat iconCompat = tVar.f801h;
            builder2.setLargeIcon(iconCompat == null ? null : iconCompat.c());
        } else {
            Notification.Builder builder3 = (Notification.Builder) this.f22833m;
            IconCompat iconCompat2 = tVar.f801h;
            D.c.p(builder3, iconCompat2 == null ? null : iconCompat2.g(context));
        }
        ((Notification.Builder) this.f22833m).setSubText(null).setUsesChronometer(false).setPriority(tVar.f802i);
        ArrayList arrayList2 = tVar.f797b;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            D.o oVar = (D.o) obj;
            int i11 = Build.VERSION.SDK_INT;
            if (oVar.f788b == null && (i7 = oVar.e) != 0) {
                oVar.f788b = IconCompat.b(i7);
            }
            IconCompat iconCompat3 = oVar.f788b;
            PendingIntent pendingIntent = oVar.g;
            CharSequence charSequence = oVar.f791f;
            if (i11 >= i9) {
                builder = D.c.a(iconCompat3 != null ? iconCompat3.g(null) : null, charSequence, pendingIntent);
            } else {
                builder = new Notification.Action.Builder(iconCompat3 != null ? iconCompat3.d() : 0, charSequence, pendingIntent);
            }
            Bundle bundle3 = oVar.f787a;
            if (bundle3 != null) {
                bundle2 = new Bundle(bundle3);
            } else {
                bundle2 = new Bundle();
            }
            boolean z5 = oVar.f789c;
            bundle2.putBoolean("android.support.allowGeneratedReplies", z5);
            if (i11 >= 24) {
                D.v.f(builder, z5);
            }
            bundle2.putInt("android.support.action.semanticAction", 0);
            if (i11 >= 28) {
                D.x.o(builder);
            }
            if (i11 >= 29) {
                D.h.f(builder);
            }
            if (i11 >= 31) {
                D.y.a(builder);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", oVar.f790d);
            builder.addExtras(bundle2);
            ((Notification.Builder) this.f22833m).addAction(builder.build());
            i9 = 23;
        }
        Bundle bundle4 = tVar.f806m;
        if (bundle4 != null) {
            ((Bundle) this.f22835o).putAll(bundle4);
        }
        int i12 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f22833m).setShowWhen(tVar.f803j);
        ((Notification.Builder) this.f22833m).setLocalOnly(tVar.f805l);
        ((Notification.Builder) this.f22833m).setGroup(null);
        ((Notification.Builder) this.f22833m).setSortKey(null);
        ((Notification.Builder) this.f22833m).setGroupSummary(false);
        ((Notification.Builder) this.f22833m).setCategory(null);
        ((Notification.Builder) this.f22833m).setColor(0);
        ((Notification.Builder) this.f22833m).setVisibility(0);
        ((Notification.Builder) this.f22833m).setPublicVersion(null);
        ((Notification.Builder) this.f22833m).setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList3 = tVar.f810q;
        ArrayList arrayList4 = tVar.f798c;
        if (i12 < 28) {
            if (arrayList4 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList4.size());
                Iterator it = arrayList4.iterator();
                if (it.hasNext()) {
                    throw AbstractC1854a.m(it);
                }
            }
            if (arrayList != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList;
                } else {
                    C2040f c2040f = new C2040f(arrayList3.size() + arrayList.size());
                    c2040f.addAll(arrayList);
                    c2040f.addAll(arrayList3);
                    arrayList3 = new ArrayList(c2040f);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            int i13 = 0;
            while (i13 < size2) {
                Object obj2 = arrayList3.get(i13);
                i13++;
                ((Notification.Builder) this.f22833m).addPerson((String) obj2);
            }
        }
        ArrayList arrayList5 = tVar.f799d;
        if (arrayList5.size() > 0) {
            if (tVar.f806m == null) {
                tVar.f806m = new Bundle();
            }
            Bundle bundle5 = tVar.f806m.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                String num = Integer.toString(i14);
                D.o oVar2 = (D.o) arrayList5.get(i14);
                Bundle bundle8 = new Bundle();
                if (oVar2.f788b == null && (i6 = oVar2.e) != 0) {
                    oVar2.f788b = IconCompat.b(i6);
                }
                IconCompat iconCompat4 = oVar2.f788b;
                bundle8.putInt("icon", iconCompat4 != null ? iconCompat4.d() : 0);
                bundle8.putCharSequence("title", oVar2.f791f);
                bundle8.putParcelable("actionIntent", oVar2.g);
                Bundle bundle9 = oVar2.f787a;
                if (bundle9 != null) {
                    bundle = new Bundle(bundle9);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", oVar2.f789c);
                bundle8.putBundle("extras", bundle);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", oVar2.f790d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(num, bundle8);
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (tVar.f806m == null) {
                tVar.f806m = new Bundle();
            }
            tVar.f806m.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.f22835o).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 24) {
            ((Notification.Builder) this.f22833m).setExtras(tVar.f806m);
            D.v.g((Notification.Builder) this.f22833m);
        }
        if (i15 >= 26) {
            D.w.h((Notification.Builder) this.f22833m);
            D.w.n((Notification.Builder) this.f22833m);
            D.w.o((Notification.Builder) this.f22833m);
            D.w.p((Notification.Builder) this.f22833m);
            D.w.j((Notification.Builder) this.f22833m);
            if (!TextUtils.isEmpty(tVar.f807n)) {
                ((Notification.Builder) this.f22833m).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i15 >= 28) {
            Iterator it2 = arrayList4.iterator();
            if (it2.hasNext()) {
                throw AbstractC1854a.m(it2);
            }
        }
        if (i15 >= 29) {
            D.h.d((Notification.Builder) this.f22833m, tVar.f808o);
            D.h.e((Notification.Builder) this.f22833m);
        }
    }

    public C1956d(Typeface typeface, Y.b bVar) {
        int i6;
        int i7;
        int i8;
        int i9;
        this.f22831k = 3;
        this.f22835o = typeface;
        this.f22832l = bVar;
        this.f22834n = new androidx.emoji2.text.p(1024);
        int a6 = bVar.a(6);
        if (a6 != 0) {
            int i10 = a6 + bVar.f2202k;
            i6 = ((ByteBuffer) bVar.f2205n).getInt(((ByteBuffer) bVar.f2205n).getInt(i10) + i10);
        } else {
            i6 = 0;
        }
        this.f22833m = new char[i6 * 2];
        int a7 = bVar.a(6);
        if (a7 != 0) {
            int i11 = a7 + bVar.f2202k;
            i7 = ((ByteBuffer) bVar.f2205n).getInt(((ByteBuffer) bVar.f2205n).getInt(i11) + i11);
        } else {
            i7 = 0;
        }
        for (int i12 = 0; i12 < i7; i12++) {
            androidx.emoji2.text.k kVar = new androidx.emoji2.text.k(this, i12);
            Y.a b2 = kVar.b();
            int a8 = b2.a(4);
            Character.toChars(a8 != 0 ? ((ByteBuffer) b2.f2205n).getInt(a8 + b2.f2202k) : 0, (char[]) this.f22833m, i12 * 2);
            Y.a b6 = kVar.b();
            int a9 = b6.a(16);
            if (a9 != 0) {
                int i13 = a9 + b6.f2202k;
                i8 = ((ByteBuffer) b6.f2205n).getInt(((ByteBuffer) b6.f2205n).getInt(i13) + i13);
            } else {
                i8 = 0;
            }
            com.bumptech.glide.d.g("invalid metadata codepoint length", i8 > 0);
            Y.a b7 = kVar.b();
            int a10 = b7.a(16);
            if (a10 != 0) {
                int i14 = a10 + b7.f2202k;
                i9 = ((ByteBuffer) b7.f2205n).getInt(((ByteBuffer) b7.f2205n).getInt(i14) + i14);
            } else {
                i9 = 0;
            }
            ((androidx.emoji2.text.p) this.f22834n).a(kVar, 0, i9 - 1);
        }
    }

    public C1956d(a.d dVar, BinderC1995c binderC1995c, ComponentName componentName) {
        this.f22831k = 12;
        this.f22832l = new Object();
        this.f22833m = dVar;
        this.f22834n = binderC1995c;
        this.f22835o = componentName;
    }
}
