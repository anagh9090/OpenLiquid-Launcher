package E1;

import P4.C0104l;
import Z2.n;
import android.util.JsonWriter;
import w0.InterfaceC2176c;
import w0.InterfaceC2177d;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements i, n, InterfaceC2177d {

    /* renamed from: m, reason: collision with root package name */
    public static g f1067m;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1068k;

    /* renamed from: l, reason: collision with root package name */
    public String f1069l;

    public /* synthetic */ g() {
        this.f1068k = 3;
    }

    @Override // w0.InterfaceC2177d
    public String c() {
        return this.f1069l;
    }

    @Override // E1.i
    public void k(JsonWriter jsonWriter) {
        Object obj = j.f1072b;
        jsonWriter.name("params").beginObject();
        String str = this.f1069l;
        if (str != null) {
            jsonWriter.name("error_description").value(str);
        }
        jsonWriter.endObject();
    }

    @Override // Z2.n
    public Object v() {
        switch (this.f1068k) {
            case 1:
                throw new C0104l(this.f1069l, 2);
            default:
                throw new C0104l(this.f1069l, 2);
        }
    }

    public /* synthetic */ g(String str, int i6) {
        this.f1068k = i6;
        this.f1069l = str;
    }

    public g(String str) {
        this.f1068k = 4;
        I4.d.e(str, "query");
        this.f1069l = str;
    }

    @Override // w0.InterfaceC2177d
    public void a(InterfaceC2176c interfaceC2176c) {
    }
}
