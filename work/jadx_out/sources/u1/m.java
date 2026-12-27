package u1;

import B1.C0035p;
import B1.InterfaceC0039r0;
import B1.a1;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0039r0 f24279a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f24280b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final C2151g f24281c;

    public m(InterfaceC0039r0 interfaceC0039r0) {
        C2151g c2151g;
        this.f24279a = interfaceC0039r0;
        if (interfaceC0039r0 != null) {
            try {
                List<a1> i6 = interfaceC0039r0.i();
                if (i6 != null) {
                    for (a1 a1Var : i6) {
                        if (a1Var != null) {
                            c2151g = new C2151g(a1Var);
                        } else {
                            c2151g = null;
                        }
                        if (c2151g != null) {
                            this.f24280b.add(c2151g);
                        }
                    }
                }
            } catch (RemoteException unused) {
                E1.k.f();
            }
        }
        InterfaceC0039r0 interfaceC0039r02 = this.f24279a;
        if (interfaceC0039r02 != null) {
            try {
                a1 c6 = interfaceC0039r02.c();
                if (c6 != null) {
                    this.f24281c = new C2151g(c6);
                }
            } catch (RemoteException unused2) {
                E1.k.f();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0043 A[LOOP:0: B:12:0x0041->B:13:0x0043, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject a() {
        String d6;
        int size;
        int i6;
        C2151g c2151g;
        Bundle a6;
        JSONObject jSONObject = new JSONObject();
        InterfaceC0039r0 interfaceC0039r0 = this.f24279a;
        String str = null;
        if (interfaceC0039r0 != null) {
            try {
                d6 = interfaceC0039r0.d();
            } catch (RemoteException unused) {
                E1.k.f();
            }
            if (d6 != null) {
                jSONObject.put("Response ID", "null");
            } else {
                jSONObject.put("Response ID", d6);
            }
            if (interfaceC0039r0 != null) {
                try {
                    str = interfaceC0039r0.h();
                } catch (RemoteException unused2) {
                    E1.k.f();
                }
            }
            if (str != null) {
                jSONObject.put("Mediation Adapter Class Name", "null");
            } else {
                jSONObject.put("Mediation Adapter Class Name", str);
            }
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = this.f24280b;
            size = arrayList.size();
            i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                jSONArray.put(((C2151g) obj).a());
            }
            jSONObject.put("Adapter Responses", jSONArray);
            c2151g = this.f24281c;
            if (c2151g != null) {
                jSONObject.put("Loaded Adapter Response", c2151g.a());
            }
            if (interfaceC0039r0 != null) {
                try {
                    a6 = interfaceC0039r0.a();
                } catch (RemoteException unused3) {
                    E1.k.f();
                }
                if (a6 != null) {
                    jSONObject.put("Response Extras", C0035p.f435f.f436a.g(a6));
                }
                return jSONObject;
            }
            a6 = new Bundle();
            if (a6 != null) {
            }
            return jSONObject;
        }
        d6 = null;
        if (d6 != null) {
        }
        if (interfaceC0039r0 != null) {
        }
        if (str != null) {
        }
        JSONArray jSONArray2 = new JSONArray();
        ArrayList arrayList2 = this.f24280b;
        size = arrayList2.size();
        i6 = 0;
        while (i6 < size) {
        }
        jSONObject.put("Adapter Responses", jSONArray2);
        c2151g = this.f24281c;
        if (c2151g != null) {
        }
        if (interfaceC0039r0 != null) {
        }
        a6 = new Bundle();
        if (a6 != null) {
        }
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
