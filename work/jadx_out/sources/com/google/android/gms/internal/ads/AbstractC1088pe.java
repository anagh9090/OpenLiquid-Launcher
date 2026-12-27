package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.pe */
/* loaded from: classes.dex */
public abstract class AbstractC1088pe {

    /* renamed from: k */
    public final Context f13554k;

    /* renamed from: l */
    public final String f13555l;

    /* renamed from: m */
    public final WeakReference f13556m;

    public AbstractC1088pe(InterfaceC0306Ie interfaceC0306Ie) {
        Context context = interfaceC0306Ie.getContext();
        this.f13554k = context;
        this.f13555l = A1.r.f67A.f70c.w(context, interfaceC0306Ie.m().f1050k);
        this.f13556m = new WeakReference(interfaceC0306Ie);
    }

    public static /* bridge */ /* synthetic */ void h(AbstractC1088pe abstractC1088pe, HashMap hashMap) {
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) abstractC1088pe.f13556m.get();
        if (interfaceC0306Ie != null) {
            interfaceC0306Ie.a("onPrecacheEvent", hashMap);
        }
    }

    public void g() {
    }

    public abstract void j();

    public final void l(String str, String str2, String str3, String str4) {
        E1.f.f1061b.post(new R0.o((Object) this, (Object) str, (Serializable) str2, (Object) str3, (Object) str4, 2));
    }

    public void m(int i6) {
    }

    public void n(int i6) {
    }

    public void o(int i6) {
    }

    public void p(int i6) {
    }

    public abstract boolean q(String str);

    public boolean r(String str, String[] strArr) {
        return q(str);
    }

    public boolean s(String str, String[] strArr, C0782ie c0782ie) {
        return q(str);
    }
}
