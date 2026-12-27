package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Yk {

    /* renamed from: a, reason: collision with root package name */
    public final Qq f11063a;

    /* renamed from: b, reason: collision with root package name */
    public final Wk f11064b;

    public Yk(Qq qq, Wk wk) {
        this.f11063a = qq;
        this.f11064b = wk;
    }

    public final InterfaceC0691gb a(String str) {
        InterfaceC0247Aa interfaceC0247Aa = (InterfaceC0247Aa) ((AtomicReference) this.f11063a.f9902n).get();
        if (interfaceC0247Aa != null) {
            InterfaceC0691gb B5 = interfaceC0247Aa.B(str);
            Wk wk = this.f11064b;
            synchronized (wk) {
                if (wk.f10849a.containsKey(str)) {
                    return B5;
                }
                try {
                    wk.f10849a.put(str, new Vk(str, B5.c(), B5.h(), true));
                    return B5;
                } catch (Throwable unused) {
                    return B5;
                }
            }
        }
        E1.k.h("Unexpected call to adapter creator.");
        throw new RemoteException();
    }

    public final Rq b(String str, JSONObject jSONObject) {
        InterfaceC0261Ca E5;
        Wk wk = this.f11064b;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                E5 = new BinderC0350Qa(new AdMobAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                E5 = new BinderC0350Qa(new zzbre());
            } else {
                InterfaceC0247Aa interfaceC0247Aa = (InterfaceC0247Aa) ((AtomicReference) this.f11063a.f9902n).get();
                if (interfaceC0247Aa != null) {
                    if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                        try {
                            String string = jSONObject.getString("class_name");
                            if (interfaceC0247Aa.a0(string)) {
                                E5 = interfaceC0247Aa.E("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
                            } else if (interfaceC0247Aa.H(string)) {
                                E5 = interfaceC0247Aa.E(string);
                            } else {
                                E5 = interfaceC0247Aa.E("com.google.ads.mediation.customevent.CustomEventAdapter");
                            }
                        } catch (JSONException unused) {
                            E1.k.f();
                        }
                    }
                    E5 = interfaceC0247Aa.E(str);
                } else {
                    E1.k.h("Unexpected call to adapter creator.");
                    throw new RemoteException();
                }
            }
            Rq rq = new Rq(E5);
            wk.b(str, rq);
            return rq;
        } catch (Throwable th) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.v8)).booleanValue()) {
                wk.b(str, null);
            }
            throw new Exception(th);
        }
    }
}
