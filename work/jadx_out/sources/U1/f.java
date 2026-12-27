package U1;

import V1.A;
import V1.C0132a;
import V1.C0133b;
import V1.C0135d;
import V1.D;
import V1.m;
import V1.v;
import W1.w;
import android.content.Context;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.internal.ads.Xs;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Set;
import r.C2040f;
import r2.l;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: k, reason: collision with root package name */
    public final Context f3538k;

    /* renamed from: l, reason: collision with root package name */
    public final String f3539l;

    /* renamed from: m, reason: collision with root package name */
    public final m2.h f3540m;

    /* renamed from: n, reason: collision with root package name */
    public final b f3541n;

    /* renamed from: o, reason: collision with root package name */
    public final C0133b f3542o;

    /* renamed from: p, reason: collision with root package name */
    public final int f3543p;

    /* renamed from: q, reason: collision with root package name */
    public final C0132a f3544q;

    /* renamed from: r, reason: collision with root package name */
    public final C0135d f3545r;

    public f(Context context, FragmentActivity fragmentActivity, m2.h hVar, b bVar, e eVar) {
        w.f(context, "Null context is not permitted.");
        w.f(hVar, "Api must not be null.");
        w.f(eVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f3538k = context.getApplicationContext();
        String str = null;
        if (a2.b.f()) {
            try {
                str = (String) Context.class.getMethod("getAttributionTag", null).invoke(context, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        this.f3539l = str;
        this.f3540m = hVar;
        this.f3541n = bVar;
        C0133b c0133b = new C0133b(hVar, bVar, str);
        this.f3542o = c0133b;
        C0135d g = C0135d.g(this.f3538k);
        this.f3545r = g;
        this.f3543p = g.f3696r.getAndIncrement();
        this.f3544q = eVar.f3537a;
        if (fragmentActivity != null && Looper.myLooper() == Looper.getMainLooper()) {
            V1.f b2 = LifecycleCallback.b(fragmentActivity);
            m mVar = (m) ((D) b2).U(m.class, "ConnectionlessLifecycleHelper");
            if (mVar == null) {
                Object obj = T1.e.f3186c;
                mVar = new m(b2, g);
            }
            mVar.f3717p.add(c0133b);
            g.a(mVar);
        }
        Xs xs = g.f3702x;
        xs.sendMessage(xs.obtainMessage(7, this));
    }

    public final g2.e a() {
        g2.e eVar = new g2.e(9, false);
        Set set = Collections.EMPTY_SET;
        if (((C2040f) eVar.f21497l) == null) {
            eVar.f21497l = new C2040f(0);
        }
        ((C2040f) eVar.f21497l).addAll(set);
        Context context = this.f3538k;
        eVar.f21499n = context.getClass().getName();
        eVar.f21498m = context.getPackageName();
        return eVar;
    }

    public final l b(int i6, V1.l lVar) {
        r2.g gVar = new r2.g();
        C0135d c0135d = this.f3545r;
        c0135d.getClass();
        c0135d.f(gVar, lVar.f3711c, this);
        A a6 = new A(i6, lVar, gVar, this.f3544q);
        Xs xs = c0135d.f3702x;
        xs.sendMessage(xs.obtainMessage(4, new v(a6, c0135d.f3697s.get(), this)));
        return gVar.f23886a;
    }
}
