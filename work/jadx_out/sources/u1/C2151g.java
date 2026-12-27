package u1;

import B1.A0;
import B1.a1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: u1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2151g {

    /* renamed from: a, reason: collision with root package name */
    public final a1 f24273a;

    /* renamed from: b, reason: collision with root package name */
    public final D1.g f24274b;

    public C2151g(a1 a1Var) {
        D1.g b2;
        this.f24273a = a1Var;
        A0 a02 = a1Var.f384m;
        if (a02 == null) {
            b2 = null;
        } else {
            b2 = a02.b();
        }
        this.f24274b = b2;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        a1 a1Var = this.f24273a;
        jSONObject.put("Adapter", a1Var.f382k);
        jSONObject.put("Latency", a1Var.f383l);
        String str = a1Var.f386o;
        if (str == null) {
            jSONObject.put("Ad Source Name", "null");
        } else {
            jSONObject.put("Ad Source Name", str);
        }
        String str2 = a1Var.f387p;
        if (str2 == null) {
            jSONObject.put("Ad Source ID", "null");
        } else {
            jSONObject.put("Ad Source ID", str2);
        }
        String str3 = a1Var.f388q;
        if (str3 == null) {
            jSONObject.put("Ad Source Instance Name", "null");
        } else {
            jSONObject.put("Ad Source Instance Name", str3);
        }
        String str4 = a1Var.f389r;
        if (str4 == null) {
            jSONObject.put("Ad Source Instance ID", "null");
        } else {
            jSONObject.put("Ad Source Instance ID", str4);
        }
        JSONObject jSONObject2 = new JSONObject();
        for (String str5 : a1Var.f385n.keySet()) {
            jSONObject2.put(str5, a1Var.f385n.get(str5));
        }
        jSONObject.put("Credentials", jSONObject2);
        D1.g gVar = this.f24274b;
        if (gVar == null) {
            jSONObject.put("Ad Error", "null");
            return jSONObject;
        }
        jSONObject.put("Ad Error", gVar.f());
        return jSONObject;
    }

    public final String toString() {
        try {
            return a().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
