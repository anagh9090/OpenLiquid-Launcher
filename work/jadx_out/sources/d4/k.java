package d4;

import android.content.Context;
import android.text.TextUtils;
import com.luutinhit.weather.network.n;
import h4.InterfaceC1795b;
import java.util.List;

/* loaded from: classes.dex */
public final class k implements f4.b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Context f21181k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ double f21182l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ double f21183m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f21184n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f21185o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f21186p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f21187q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f21188r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ m f21189s;

    public k(m mVar, Context context, double d6, double d7, String str, boolean z5, boolean z6, String str2, int i6) {
        this.f21189s = mVar;
        this.f21181k = context;
        this.f21182l = d6;
        this.f21183m = d7;
        this.f21184n = str;
        this.f21185o = z5;
        this.f21186p = z6;
        this.f21187q = str2;
        this.f21188r = i6;
    }

    @Override // f4.b
    public final void a(Object obj) {
        String f6 = m.f((List) obj);
        if (!TextUtils.isEmpty(f6)) {
            n.G(this.f21181k, f6, this.f21182l, this.f21183m, this.f21184n);
        }
        this.f21189s.g(this.f21181k, f6, this.f21182l, this.f21183m, this.f21185o, this.f21186p, this.f21187q, this.f21184n, this.f21188r);
    }

    @Override // f4.b
    public final void d() {
        this.f21189s.g(this.f21181k, null, this.f21182l, this.f21183m, this.f21185o, this.f21186p, this.f21187q, this.f21184n, this.f21188r);
    }

    @Override // f4.b
    public final void onError(Throwable th) {
        this.f21189s.g(this.f21181k, null, this.f21182l, this.f21183m, this.f21185o, this.f21186p, this.f21187q, this.f21184n, this.f21188r);
    }

    @Override // f4.b
    public final void c(InterfaceC1795b interfaceC1795b) {
    }
}
