package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class Ll {

    /* renamed from: a, reason: collision with root package name */
    public final El f9225a;

    /* renamed from: b, reason: collision with root package name */
    public final Wk f9226b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9227c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f9228d = new ArrayList();
    public boolean e;

    public Ll(El el, Wk wk) {
        this.f9225a = el;
        this.f9226b = wk;
    }

    public final JSONArray a() {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f9227c) {
            try {
                if (!this.e) {
                    El el = this.f9225a;
                    if (el.f7909b) {
                        b(el.a());
                    } else {
                        B1.D0 d02 = new B1.D0(1, this);
                        El el2 = this.f9225a;
                        el2.getClass();
                        el2.e.f7474k.a(new Rv(27, el2, d02), el2.f7915j);
                        return jSONArray;
                    }
                }
                ArrayList arrayList = this.f9228d;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    jSONArray.put(((Kl) obj).a());
                }
                return jSONArray;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(List list) {
        String str;
        boolean z5;
        String str2;
        C0909lb c0909lb;
        Vk a6;
        C0909lb c0909lb2;
        synchronized (this.f9227c) {
            try {
                if (this.e) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    F9 f9 = (F9) it.next();
                    C1161r7 c1161r7 = AbstractC1293u7.u8;
                    B1.r rVar = B1.r.f441d;
                    if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                        Vk a7 = this.f9226b.a(f9.f8153k);
                        if (a7 != null && (c0909lb2 = a7.f10699c) != null) {
                            str = c0909lb2.toString();
                        }
                        str = "";
                    } else {
                        str = "";
                    }
                    String str3 = str;
                    if (!((Boolean) rVar.f444c.a(AbstractC1293u7.v8)).booleanValue() || (a6 = this.f9226b.a(f9.f8153k)) == null || !a6.f10700d) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    ArrayList arrayList = this.f9228d;
                    String str4 = f9.f8153k;
                    Vk a8 = this.f9226b.a(str4);
                    if (a8 != null && (c0909lb = a8.f10698b) != null) {
                        str2 = c0909lb.toString();
                        String str5 = str2;
                        arrayList.add(new Kl(str4, str3, str5, f9.f8154l ? 1 : 0, f9.f8156n, f9.f8155m, z5));
                    }
                    str2 = "";
                    String str52 = str2;
                    arrayList.add(new Kl(str4, str3, str52, f9.f8154l ? 1 : 0, f9.f8156n, f9.f8155m, z5));
                }
                this.e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
