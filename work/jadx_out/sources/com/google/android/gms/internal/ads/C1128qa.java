package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.qa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1128qa implements InterfaceC1542zt {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13810a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13811b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13812c;

    public /* synthetic */ C1128qa(int i6, Object obj, Object obj2) {
        this.f13810a = i6;
        this.f13811b = obj;
        this.f13812c = obj2;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
    public final Object a(Object obj) {
        switch (this.f13810a) {
            case 0:
                InterfaceC0778ia interfaceC0778ia = (InterfaceC0778ia) obj;
                interfaceC0778ia.f((String) this.f13811b, (InterfaceC0944m9) this.f13812c);
                return interfaceC0778ia;
            case 1:
                List list = (List) obj;
                C0874kk c0874kk = (C0874kk) this.f13811b;
                c0874kk.getClass();
                Integer num = null;
                if (list == null || list.isEmpty()) {
                    return null;
                }
                JSONObject jSONObject = (JSONObject) this.f13812c;
                String optString = jSONObject.optString("text");
                Integer d6 = C0874kk.d("bg_color", jSONObject);
                Integer d7 = C0874kk.d("text_color", jSONObject);
                int optInt = jSONObject.optInt("text_size", -1);
                jSONObject.optBoolean("allow_pub_rendering");
                int optInt2 = jSONObject.optInt("animation_ms", 1000);
                int optInt3 = jSONObject.optInt("presentation_ms", 4000);
                if (optInt > 0) {
                    num = Integer.valueOf(optInt);
                }
                return new BinderC0943m8(optString, list, d6, d7, num, optInt3 + optInt2, c0874kk.f12823h.f13776o);
            default:
                Cm cm = (Cm) obj;
                Q0.j jVar = (Q0.j) this.f13811b;
                cm.f7548c.put("Content-Type", cm.e);
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                C0910lc c0910lc = (C0910lc) this.f13812c;
                String w5 = j6.w((Context) jVar.f2697h, c0910lc.f12931l.f1050k);
                HashMap hashMap = cm.f7548c;
                hashMap.put("User-Agent", w5);
                Bundle bundle = new Bundle();
                for (Map.Entry entry : hashMap.entrySet()) {
                    bundle.putString((String) entry.getKey(), (String) entry.getValue());
                }
                return new C0405Zb(cm.f7546a, cm.f7547b, bundle, cm.f7549d, cm.f7550f, c0910lc.f12933n, c0910lc.f12937r);
        }
    }
}
