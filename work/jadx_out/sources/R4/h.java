package R4;

import P4.AbstractC0111t;
import com.google.android.gms.internal.ads.Up;
import java.io.Serializable;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements H4.a, M4.a, Serializable {

    /* renamed from: k, reason: collision with root package name */
    public transient M4.a f2983k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f2984l;

    /* renamed from: m, reason: collision with root package name */
    public final Class f2985m = AbstractC0111t.class;

    /* renamed from: n, reason: collision with root package name */
    public final String f2986n = "classSimpleName";

    /* renamed from: o, reason: collision with root package name */
    public final String f2987o = "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;";

    /* renamed from: p, reason: collision with root package name */
    public final boolean f2988p = true;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f2989q = false;

    public h(i iVar) {
        this.f2984l = iVar;
    }

    @Override // H4.a
    public final Object a() {
        return this.f2984l.getClass().getSimpleName();
    }

    public final M4.a b() {
        if (this.f2989q) {
            return this;
        }
        M4.a aVar = this.f2983k;
        if (aVar == null) {
            I4.h.f1742a.getClass();
            this.f2983k = this;
            return this;
        }
        return aVar;
    }

    public final I4.a c() {
        Class cls = this.f2985m;
        if (this.f2988p) {
            I4.h.f1742a.getClass();
            return new I4.f(cls);
        }
        I4.h.f1742a.getClass();
        return new I4.b(cls);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof h) {
                h hVar = (h) obj;
                if (c().equals(hVar.c()) && this.f2986n.equals(hVar.f2986n) && this.f2987o.equals(hVar.f2987o) && this.f2984l.equals(hVar.f2984l)) {
                    return true;
                }
                return false;
            }
            if (obj instanceof h) {
                return obj.equals(b());
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f2987o.hashCode() + ((this.f2986n.hashCode() + (c().hashCode() * 31)) * 31);
    }

    public final String toString() {
        M4.a b2 = b();
        if (b2 != this) {
            return b2.toString();
        }
        return Up.q(new StringBuilder("property "), this.f2986n, " (Kotlin reflection is not available)");
    }
}
