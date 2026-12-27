package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.content.Context;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class V9 implements S9, InterfaceC0778ia {

    /* renamed from: k, reason: collision with root package name */
    public final C0354Qe f10526k;

    public V9(Context context, E1.a aVar) {
        C0515ca c0515ca = A1.r.f67A.f71d;
        C0354Qe f6 = C0515ca.f(aVar, new I2.F(0, 0, 0), context, null, new C1073p6(), null, null, null, null, null, null, "", null, false, false);
        this.f10526k = f6;
        f6.setWillNotDraw(true);
    }

    public static final void j(Runnable runnable) {
        E1.f fVar = C0035p.f435f.f436a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.google.android.gms.ads.internal.util.E.k("runOnUiThread > the UI thread is the main thread, the runnable will be run now");
            runnable.run();
        } else {
            com.google.android.gms.ads.internal.util.E.k("runOnUiThread > the UI thread is not the main thread, the runnable will be added to the message queue");
            if (!com.google.android.gms.ads.internal.util.J.f6997l.post(runnable)) {
                E1.k.h("runOnUiThread > the runnable could not be placed to the message queue");
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.R9
    public final void a(String str, Map map) {
        try {
            b(str, C0035p.f435f.f436a.h((HashMap) map));
        } catch (JSONException unused) {
            E1.k.h("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.R9
    public final /* synthetic */ void b(String str, JSONObject jSONObject) {
        L.J(this, str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.S9
    public final void e(String str) {
        com.google.android.gms.ads.internal.util.E.k("invokeJavascript on adWebView from js");
        j(new T9(this, str, 1));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0778ia
    public final void f(String str, InterfaceC0944m9 interfaceC0944m9) {
        O4 o42 = new O4(13, interfaceC0944m9);
        C0390We c0390We = this.f10526k.f9850k.f10198x;
        if (c0390We != null) {
            synchronized (c0390We.f10823n) {
                try {
                    List<InterfaceC0944m9> list = (List) c0390We.f10822m.get(str);
                    if (list != null) {
                        ArrayList arrayList = new ArrayList();
                        for (InterfaceC0944m9 interfaceC0944m92 : list) {
                            InterfaceC0944m9 interfaceC0944m93 = interfaceC0944m92;
                            if ((interfaceC0944m93 instanceof U9) && ((U9) interfaceC0944m93).f10388k.equals((InterfaceC0944m9) o42.f9559l)) {
                                arrayList.add(interfaceC0944m92);
                            }
                        }
                        list.removeAll(arrayList);
                    }
                } finally {
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0778ia
    public final void k(String str, InterfaceC0944m9 interfaceC0944m9) {
        this.f10526k.K0(str, new U9(this, interfaceC0944m9));
    }

    @Override // com.google.android.gms.internal.ads.W9
    public final void l(String str, JSONObject jSONObject) {
        e(str + "(" + jSONObject.toString() + ");");
    }
}
