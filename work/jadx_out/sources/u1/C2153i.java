package u1;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: u1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2153i extends D1.g {

    /* renamed from: f, reason: collision with root package name */
    public final m f24276f;

    public C2153i(int i6, String str, String str2, D1.g gVar, m mVar) {
        super(i6, str, str2, gVar);
        this.f24276f = mVar;
    }

    @Override // D1.g
    public final JSONObject f() {
        JSONObject f6 = super.f();
        m mVar = this.f24276f;
        if (mVar == null) {
            f6.put("Response Info", "null");
            return f6;
        }
        f6.put("Response Info", mVar.a());
        return f6;
    }

    @Override // D1.g
    public final String toString() {
        try {
            return f().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
