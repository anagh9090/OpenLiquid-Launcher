package com.google.android.gms.internal.ads;

import B1.C0010c0;
import B1.InterfaceC0014e0;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import d2.InterfaceC1722a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.bk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0482bk implements Jj {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0326Ma f11489a;

    /* renamed from: b, reason: collision with root package name */
    public final Nh f11490b;

    /* renamed from: c, reason: collision with root package name */
    public final Ch f11491c;

    /* renamed from: d, reason: collision with root package name */
    public final Qi f11492d;
    public final Context e;

    /* renamed from: f, reason: collision with root package name */
    public final C1539zq f11493f;
    public final E1.a g;

    /* renamed from: h, reason: collision with root package name */
    public final Iq f11494h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f11495i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f11496j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f11497k = true;

    /* renamed from: l, reason: collision with root package name */
    public final C0302Ia f11498l;

    /* renamed from: m, reason: collision with root package name */
    public final C0308Ja f11499m;

    public C0482bk(C0302Ia c0302Ia, C0308Ja c0308Ja, InterfaceC0326Ma interfaceC0326Ma, Nh nh, Ch ch, Qi qi, Context context, C1539zq c1539zq, E1.a aVar, Iq iq) {
        this.f11498l = c0302Ia;
        this.f11499m = c0308Ja;
        this.f11489a = interfaceC0326Ma;
        this.f11490b = nh;
        this.f11491c = ch;
        this.f11492d = qi;
        this.e = context;
        this.f11493f = c1539zq;
        this.g = aVar;
        this.f11494h = iq;
    }

    public static final HashMap v(Map map) {
        HashMap hashMap = new HashMap();
        if (map == null) {
            return hashMap;
        }
        synchronized (map) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    View view = (View) ((WeakReference) entry.getValue()).get();
                    if (view != null) {
                        hashMap.put((String) entry.getKey(), view);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashMap;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final boolean C() {
        return this.f11493f.f15928L;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final boolean I() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void M(String str) {
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void a(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final int b() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void d() {
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final JSONObject e(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void f(View view, View view2, Map map, Map map2, boolean z5, ImageView.ScaleType scaleType, int i6) {
        if (!this.f11496j) {
            E1.k.h("Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.");
        } else if (!this.f11493f.f15928L) {
            E1.k.h("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        } else {
            u(view2);
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void g() {
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void h(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        boolean z5;
        try {
            if (!this.f11495i) {
                this.f11495i = A1.r.f67A.f78m.l(this.e, this.g.f1050k, this.f11493f.f15919C.toString(), this.f11494h.f8778f);
            }
            if (this.f11497k) {
                InterfaceC0326Ma interfaceC0326Ma = this.f11489a;
                Nh nh = this.f11490b;
                if (interfaceC0326Ma != null && !interfaceC0326Ma.C()) {
                    interfaceC0326Ma.z();
                    nh.f();
                    return;
                }
                boolean z6 = false;
                C0302Ia c0302Ia = this.f11498l;
                if (c0302Ia != null) {
                    Parcel f0 = c0302Ia.f0(c0302Ia.Q(), 13);
                    ClassLoader classLoader = AbstractC1467y5.f15509a;
                    if (f0.readInt() != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    f0.recycle();
                    if (!z5) {
                        c0302Ia.s2(c0302Ia.Q(), 10);
                        nh.f();
                        return;
                    }
                }
                C0308Ja c0308Ja = this.f11499m;
                if (c0308Ja != null) {
                    Parcel f02 = c0308Ja.f0(c0308Ja.Q(), 11);
                    ClassLoader classLoader2 = AbstractC1467y5.f15509a;
                    if (f02.readInt() != 0) {
                        z6 = true;
                    }
                    f02.recycle();
                    if (!z6) {
                        c0308Ja.s2(c0308Ja.Q(), 8);
                        nh.f();
                    }
                }
            }
        } catch (RemoteException unused) {
            E1.k.j(5);
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final boolean i(Bundle bundle) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void j(InterfaceC0014e0 interfaceC0014e0) {
        E1.k.h("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void k(View view) {
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void m(View view, Map map, Map map2, Yj yj, Yj yj2) {
        Map map3;
        Map map4;
        Object obj;
        InterfaceC1722a m5;
        try {
            d2.b bVar = new d2.b(view);
            JSONObject jSONObject = this.f11493f.f15959j0;
            boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14637n1)).booleanValue();
            boolean z5 = true;
            InterfaceC0326Ma interfaceC0326Ma = this.f11489a;
            C0308Ja c0308Ja = this.f11499m;
            C0302Ia c0302Ia = this.f11498l;
            if (booleanValue && jSONObject.length() != 0) {
                if (map == null) {
                    map3 = new HashMap();
                } else {
                    map3 = map;
                }
                if (map2 == null) {
                    map4 = new HashMap();
                } else {
                    map4 = map2;
                }
                HashMap hashMap = new HashMap();
                hashMap.putAll(map3);
                hashMap.putAll(map4);
                Iterator<String> keys = jSONObject.keys();
                loop0: while (keys.hasNext()) {
                    String next = keys.next();
                    JSONArray optJSONArray = jSONObject.optJSONArray(next);
                    if (optJSONArray != null) {
                        WeakReference weakReference = (WeakReference) hashMap.get(next);
                        if (weakReference != null && (obj = weakReference.get()) != null) {
                            Class<?> cls = obj.getClass();
                            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14642o1)).booleanValue() && next.equals("3010")) {
                                Object obj2 = null;
                                if (interfaceC0326Ma != null) {
                                    try {
                                        m5 = interfaceC0326Ma.m();
                                    } catch (RemoteException | IllegalArgumentException unused) {
                                    }
                                } else if (c0302Ia != null) {
                                    m5 = c0302Ia.d3();
                                } else if (c0308Ja != null) {
                                    m5 = c0308Ja.d3();
                                } else {
                                    m5 = null;
                                }
                                if (m5 != null) {
                                    obj2 = d2.b.U2(m5);
                                }
                                if (obj2 != null) {
                                    cls = obj2.getClass();
                                }
                            }
                            try {
                                ArrayList arrayList = new ArrayList();
                                android.support.v4.media.session.i.e0(optJSONArray, arrayList);
                                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                                ClassLoader classLoader = this.e.getClassLoader();
                                int size = arrayList.size();
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj3 = arrayList.get(i6);
                                    i6++;
                                    if (Class.forName((String) obj3, false, classLoader).isAssignableFrom(cls)) {
                                        break;
                                    }
                                }
                            } catch (JSONException unused2) {
                                continue;
                            }
                        }
                        z5 = false;
                        break loop0;
                    }
                }
            }
            this.f11497k = z5;
            HashMap v5 = v(map);
            HashMap v6 = v(map2);
            if (interfaceC0326Ma != null) {
                interfaceC0326Ma.P0(bVar, new d2.b(v5), new d2.b(v6));
                return;
            }
            if (c0302Ia != null) {
                d2.b bVar2 = new d2.b(v5);
                d2.b bVar3 = new d2.b(v6);
                Parcel Q5 = c0302Ia.Q();
                AbstractC1467y5.e(Q5, bVar);
                AbstractC1467y5.e(Q5, bVar2);
                AbstractC1467y5.e(Q5, bVar3);
                c0302Ia.s2(Q5, 22);
                Parcel Q6 = c0302Ia.Q();
                AbstractC1467y5.e(Q6, bVar);
                c0302Ia.s2(Q6, 12);
                return;
            }
            if (c0308Ja != null) {
                d2.b bVar4 = new d2.b(v5);
                d2.b bVar5 = new d2.b(v6);
                Parcel Q7 = c0308Ja.Q();
                AbstractC1467y5.e(Q7, bVar);
                AbstractC1467y5.e(Q7, bVar4);
                AbstractC1467y5.e(Q7, bVar5);
                c0308Ja.s2(Q7, 22);
                Parcel Q8 = c0308Ja.Q();
                AbstractC1467y5.e(Q8, bVar);
                c0308Ja.s2(Q8, 10);
            }
        } catch (RemoteException unused3) {
            E1.k.j(5);
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void n(View view) {
        try {
            d2.b bVar = new d2.b(view);
            InterfaceC0326Ma interfaceC0326Ma = this.f11489a;
            if (interfaceC0326Ma != null) {
                interfaceC0326Ma.o2(bVar);
                return;
            }
            C0302Ia c0302Ia = this.f11498l;
            if (c0302Ia != null) {
                Parcel Q5 = c0302Ia.Q();
                AbstractC1467y5.e(Q5, bVar);
                c0302Ia.s2(Q5, 16);
            } else {
                C0308Ja c0308Ja = this.f11499m;
                if (c0308Ja != null) {
                    Parcel Q6 = c0308Ja.Q();
                    AbstractC1467y5.e(Q6, bVar);
                    c0308Ja.s2(Q6, 14);
                }
            }
        } catch (RemoteException unused) {
            E1.k.j(5);
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void o(C0010c0 c0010c0) {
        E1.k.h("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void p() {
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final JSONObject q(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void r(View view, View view2, Map map, Map map2, boolean z5, ImageView.ScaleType scaleType) {
        if (this.f11496j && this.f11493f.f15928L) {
            return;
        }
        u(view);
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void s() {
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void t(Bundle bundle) {
    }

    public final void u(View view) {
        boolean z5;
        InterfaceC0326Ma interfaceC0326Ma = this.f11489a;
        Qi qi = this.f11492d;
        Ch ch = this.f11491c;
        if (interfaceC0326Ma != null) {
            try {
                if (!interfaceC0326Ma.I()) {
                    interfaceC0326Ma.h1(new d2.b(view));
                    ch.y();
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.O9)).booleanValue()) {
                        qi.j0();
                        return;
                    }
                    return;
                }
            } catch (RemoteException unused) {
                E1.k.j(5);
                return;
            }
        }
        boolean z6 = false;
        C0302Ia c0302Ia = this.f11498l;
        if (c0302Ia != null) {
            Parcel f0 = c0302Ia.f0(c0302Ia.Q(), 14);
            ClassLoader classLoader = AbstractC1467y5.f15509a;
            if (f0.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            f0.recycle();
            if (!z5) {
                d2.b bVar = new d2.b(view);
                Parcel Q5 = c0302Ia.Q();
                AbstractC1467y5.e(Q5, bVar);
                c0302Ia.s2(Q5, 11);
                ch.y();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.O9)).booleanValue()) {
                    qi.j0();
                    return;
                }
                return;
            }
        }
        C0308Ja c0308Ja = this.f11499m;
        if (c0308Ja != null) {
            Parcel f02 = c0308Ja.f0(c0308Ja.Q(), 12);
            ClassLoader classLoader2 = AbstractC1467y5.f15509a;
            if (f02.readInt() != 0) {
                z6 = true;
            }
            f02.recycle();
            if (!z6) {
                d2.b bVar2 = new d2.b(view);
                Parcel Q6 = c0308Ja.Q();
                AbstractC1467y5.e(Q6, bVar2);
                c0308Ja.s2(Q6, 9);
                ch.y();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.O9)).booleanValue()) {
                    qi.j0();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void x() {
        this.f11496j = true;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void l(X8 x8) {
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void c(View view, MotionEvent motionEvent) {
    }
}
