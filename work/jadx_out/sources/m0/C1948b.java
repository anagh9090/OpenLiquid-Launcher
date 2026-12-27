package m0;

import I4.d;
import O.n0;
import P4.AbstractC0111t;
import P4.AbstractC0117z;
import R4.m;
import android.content.Context;
import android.os.Build;
import com.bumptech.glide.e;
import j0.C1841a;
import o0.C1980a;
import o0.C1983d;
import o0.f;

/* renamed from: m0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1948b {

    /* renamed from: a, reason: collision with root package name */
    public final f f22668a;

    public C1948b(f fVar) {
        this.f22668a = fVar;
    }

    public static final C1948b a(Context context) {
        int i6;
        C1983d c1983d;
        Object systemService;
        Object systemService2;
        int i7 = Build.VERSION.SDK_INT;
        C1841a c1841a = C1841a.f21870a;
        int i8 = 0;
        if (i7 >= 30) {
            i6 = c1841a.a();
        } else {
            i6 = 0;
        }
        if (i6 >= 5) {
            systemService2 = context.getSystemService((Class<Object>) n0.v());
            d.d(systemService2, "context.getSystemService…opicsManager::class.java)");
            c1983d = new C1983d(n0.k(systemService2), 1);
        } else {
            if (i7 >= 30) {
                i8 = c1841a.a();
            }
            if (i8 == 4) {
                systemService = context.getSystemService((Class<Object>) n0.v());
                d.d(systemService, "context.getSystemService…opicsManager::class.java)");
                c1983d = new C1983d(n0.k(systemService), 0);
            } else {
                c1983d = null;
            }
        }
        if (c1983d == null) {
            return null;
        }
        return new C1948b(c1983d);
    }

    public W2.a b(C1980a c1980a) {
        d.e(c1980a, "request");
        S4.d dVar = AbstractC0117z.f2657a;
        return e.a(AbstractC0111t.b(AbstractC0111t.a(m.f3000a), new C1947a(this, c1980a, null)));
    }
}
