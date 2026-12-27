package K1;

import B1.G0;
import com.google.android.gms.internal.ads.AbstractC0419a8;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0846k;
import com.google.android.gms.internal.ads.O3;
import java.util.Locale;
import m3.C1956d;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class r extends M1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1972a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1973b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1974c;

    public /* synthetic */ r(int i6, Object obj, String str) {
        this.f1972a = i6;
        this.f1973b = str;
        this.f1974c = obj;
    }

    @Override // M1.a
    public final void a(String str) {
        long j6;
        int i6 = 0;
        String str2 = this.f1973b;
        Object obj = this.f1974c;
        switch (this.f1972a) {
            case 0:
                E1.k.h("Failed to generate query info for the tagging library, error: ".concat(String.valueOf(str)));
                Locale locale = Locale.getDefault();
                O3 o32 = AbstractC0419a8.f11300a;
                if (((Boolean) o32.t()).booleanValue()) {
                    j6 = ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.V8)).longValue();
                } else {
                    j6 = 0;
                }
                String format = String.format(locale, "window.postMessage({'paw_id': '%1$s', 'error': '%2$s', 'sdk_ttl_ms': %3$d}, '*');", str2, str, Long.valueOf(j6));
                C0064a c0064a = (C0064a) obj;
                if (((Boolean) o32.t()).booleanValue()) {
                    try {
                        c0064a.f1887h.execute(new q(this, format, i6));
                        return;
                    } catch (RuntimeException e) {
                        A1.r.f67A.g.h("TaggingLibraryJsInterface.getQueryInfo.onFailure", e);
                        return;
                    }
                }
                c0064a.f1883b.evaluateJavascript(format, null);
                return;
            default:
                E1.k.h("Failed to generate query info for Custom Tab error: ".concat(String.valueOf(str)));
                try {
                    C0846k c0846k = (C0846k) obj;
                    ((C1956d) c0846k.g).e(c0846k.h(str2, str).toString());
                    return;
                } catch (JSONException unused) {
                    E1.k.f();
                    return;
                }
        }
    }

    @Override // M1.a
    public final void b(I0.j jVar) {
        String format;
        long j6;
        String str = this.f1973b;
        Object obj = this.f1974c;
        int i6 = 1;
        switch (this.f1972a) {
            case 0:
                String str2 = ((G0) jVar.f1536l).f316a;
                long j7 = 0;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("paw_id", str);
                    jSONObject.put("signal", str2);
                    if (((Boolean) AbstractC0419a8.f11300a.t()).booleanValue()) {
                        j6 = ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.V8)).longValue();
                    } else {
                        j6 = 0;
                    }
                    jSONObject.put("sdk_ttl_ms", j6);
                    format = String.format(Locale.getDefault(), "window.postMessage(%1$s, '*');", jSONObject);
                } catch (JSONException unused) {
                    Locale locale = Locale.getDefault();
                    G0 g02 = (G0) jVar.f1536l;
                    if (((Boolean) AbstractC0419a8.f11300a.t()).booleanValue()) {
                        j7 = ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.V8)).longValue();
                    }
                    format = String.format(locale, "window.postMessage({'paw_id': '%1$s', 'signal': '%2$s', 'sdk_ttl_ms': %3$d}, '*');", str, g02.f316a, Long.valueOf(j7));
                }
                C0064a c0064a = (C0064a) obj;
                if (((Boolean) AbstractC0419a8.f11300a.t()).booleanValue()) {
                    try {
                        c0064a.f1887h.execute(new q(this, format, i6));
                        return;
                    } catch (RuntimeException e) {
                        A1.r.f67A.g.h("TaggingLibraryJsInterface.getQueryInfo.onSuccess", e);
                        return;
                    }
                }
                c0064a.f1883b.evaluateJavascript(format, null);
                return;
            default:
                try {
                    C0846k c0846k = (C0846k) obj;
                    ((C1956d) c0846k.g).e(c0846k.i(str, ((G0) jVar.f1536l).f316a).toString());
                    return;
                } catch (JSONException unused2) {
                    E1.k.f();
                    return;
                }
        }
    }
}
