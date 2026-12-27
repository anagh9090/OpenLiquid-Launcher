package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.StrictMode;
import java.io.ByteArrayInputStream;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ca, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0515ca implements InterfaceC0278Ed, InterfaceC0908la, InterfaceC0952ma, G1.b, I1.b, InterfaceC0369Tb, InterfaceC0271Dd, I, Qv, InterfaceC1531zi {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11619k;

    public /* synthetic */ C0515ca(int i6) {
        this.f11619k = i6;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Le] */
    public static final C0354Qe f(final E1.a aVar, final I2.F f6, final Context context, final L4 l42, final C1073p6 c1073p6, final F7 f7, final Yi yi, final Vm vm, final C1539zq c1539zq, final Bq bq, final Jq jq, final String str, final m2.h hVar, final boolean z5, final boolean z6) {
        AbstractC1293u7.a(context);
        try {
            ?? r02 = new Lt() { // from class: com.google.android.gms.internal.ads.Le
                /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.bf, android.content.MutableContextWrapper] */
                @Override // com.google.android.gms.internal.ads.Lt
                /* renamed from: b */
                public final Object mo5b() {
                    I2.F f8 = f6;
                    String str2 = str;
                    boolean z7 = z5;
                    C1073p6 c1073p62 = c1073p6;
                    boolean z8 = z6;
                    L4 l43 = l42;
                    C1539zq c1539zq2 = c1539zq;
                    F7 f72 = f7;
                    Yi yi2 = yi;
                    Bq bq2 = bq;
                    Context context2 = context;
                    E1.a aVar2 = aVar;
                    m2.h hVar2 = hVar;
                    Jq jq2 = jq;
                    Vm vm2 = vm;
                    try {
                        TrafficStats.setThreadStatsTag(264);
                        int i6 = ViewTreeObserverOnGlobalLayoutListenerC0366Se.f10151l0;
                        ?? mutableContextWrapper = new MutableContextWrapper(context2);
                        mutableContextWrapper.setBaseContext(context2);
                        C0354Qe c0354Qe = new C0354Qe(new ViewTreeObserverOnGlobalLayoutListenerC0366Se(mutableContextWrapper, f8, str2, z7, l43, f72, aVar2, yi2, hVar2, c1073p62, c1539zq2, bq2, jq2));
                        A1.r.f67A.e.getClass();
                        c0354Qe.setWebViewClient(new C0390We(c0354Qe, c1073p62, z8, new C1260tb(c0354Qe, c0354Qe.h0(), new C0533cs(c0354Qe.getContext())), vm2));
                        c0354Qe.setWebChromeClient(new C0300He(c0354Qe));
                        return c0354Qe;
                    } finally {
                        TrafficStats.clearThreadStatsTag();
                    }
                }
            };
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                Object mo5b = r02.mo5b();
                StrictMode.setThreadPolicy(threadPolicy);
                return (C0354Qe) mo5b;
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th;
            }
        } catch (Throwable th2) {
            throw new Exception("Webview initialization failed.", th2);
        }
    }

    public static final void g(String str, JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList(optJSONArray.length());
            for (int i6 = 0; i6 < optJSONArray.length(); i6++) {
                arrayList.add(optJSONArray.getString(i6));
            }
            Collections.unmodifiableList(arrayList);
        }
    }

    @Override // com.google.android.gms.internal.ads.I
    public F[] a(Uri uri, Map map) {
        switch (this.f11619k) {
            case 19:
                AtomicInteger atomicInteger = C0258Be.f7314E;
                return new F[]{new B1(), new C0543d1()};
            default:
                AtomicInteger atomicInteger2 = C0258Be.f7314E;
                return new F[]{new B1(), new C0543d1(), new C1507z1(W1.f10754h, 32, Iu.f8795o)};
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0908la
    public Object e(JSONObject jSONObject) {
        switch (this.f11619k) {
            case 2:
                return new ByteArrayInputStream(jSONObject.toString().getBytes(AbstractC0996na.f13247a));
            default:
                return jSONObject;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0278Ed
    public void k(Object obj) {
        switch (this.f11619k) {
            case 0:
                com.google.android.gms.ads.internal.util.E.k("Ending javascript session.");
                C0820ja c0820ja = (C0820ja) ((InterfaceC0778ia) obj);
                HashSet hashSet = c0820ja.f12634l;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    AbstractMap.SimpleEntry simpleEntry = (AbstractMap.SimpleEntry) it.next();
                    com.google.android.gms.ads.internal.util.E.k("Unregistering eventhandler: ".concat(String.valueOf(((InterfaceC0944m9) simpleEntry.getValue()).toString())));
                    c0820ja.f12633k.f((String) simpleEntry.getKey(), (InterfaceC0944m9) simpleEntry.getValue());
                }
                hashSet.clear();
                return;
            case 1:
                AbstractC0257Bd.e.execute(new Y9((V9) obj, 2));
                return;
            case 26:
                ((InterfaceC0005a) obj).y();
                return;
            case 27:
                ((Ih) obj).b();
                return;
            case 28:
                ((Mh) obj).p(K.G(11, null, null));
                return;
            default:
                ((Oh) obj).s();
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0952ma
    public /* bridge */ /* synthetic */ JSONObject l(Object obj) {
        return (JSONObject) obj;
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public /* synthetic */ void mo6l(Object obj) {
        ((Sg) obj).s();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0271Dd, com.google.android.gms.internal.ads.InterfaceC0881kr
    /* renamed from: b */
    public void mo3b() {
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0369Tb
    public void c(String str, Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0369Tb
    public void d(Throwable th, String str, float f6) {
    }
}
