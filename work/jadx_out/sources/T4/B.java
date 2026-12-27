package T4;

import B1.C0031n;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public final r f3316a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3317b;

    /* renamed from: c, reason: collision with root package name */
    public final p f3318c;

    /* renamed from: d, reason: collision with root package name */
    public final E f3319d;
    public final Map e;

    /* renamed from: f, reason: collision with root package name */
    public volatile C0123d f3320f;

    public B(C0031n c0031n) {
        Map unmodifiableMap;
        this.f3316a = (r) c0031n.f429l;
        this.f3317b = (String) c0031n.f430m;
        o oVar = (o) c0031n.f431n;
        oVar.getClass();
        this.f3318c = new p(oVar);
        this.f3319d = (E) c0031n.f432o;
        Map map = (Map) c0031n.f433p;
        byte[] bArr = U4.b.f3586a;
        if (map.isEmpty()) {
            unmodifiableMap = Collections.EMPTY_MAP;
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        this.e = unmodifiableMap;
    }

    public final C0031n a() {
        C0031n c0031n = new C0031n(false);
        Object obj = Collections.EMPTY_MAP;
        c0031n.f433p = obj;
        c0031n.f429l = this.f3316a;
        c0031n.f430m = this.f3317b;
        c0031n.f432o = this.f3319d;
        Map map = this.e;
        if (!map.isEmpty()) {
            obj = new LinkedHashMap(map);
        }
        c0031n.f433p = obj;
        c0031n.f431n = this.f3318c.e();
        return c0031n;
    }

    public final String toString() {
        return "Request{method=" + this.f3317b + ", url=" + this.f3316a + ", tags=" + this.e + '}';
    }
}
