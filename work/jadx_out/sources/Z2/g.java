package Z2;

import com.google.gson.reflect.TypeToken;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class g implements X2.k, Cloneable {

    /* renamed from: m, reason: collision with root package name */
    public static final g f4347m;

    /* renamed from: k, reason: collision with root package name */
    public List f4348k;

    /* renamed from: l, reason: collision with root package name */
    public List f4349l;

    /* JADX WARN: Type inference failed for: r0v0, types: [Z2.g, java.lang.Object] */
    static {
        ?? obj = new Object();
        List list = Collections.EMPTY_LIST;
        obj.f4348k = list;
        obj.f4349l = list;
        f4347m = obj;
    }

    public static boolean d(Class cls) {
        if (!Enum.class.isAssignableFrom(cls) && (cls.getModifiers() & 8) == 0) {
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X2.k
    public final X2.j a(D1.m mVar, TypeToken typeToken) {
        boolean z5;
        boolean z6;
        boolean d6 = d(typeToken.getRawType());
        if (!d6) {
            b(true);
            z5 = false;
        } else {
            z5 = true;
        }
        if (!d6) {
            b(false);
            z6 = false;
        } else {
            z6 = true;
        }
        if (!z5 && !z6) {
            return null;
        }
        return new f(this, z6, z5, mVar, typeToken);
    }

    public final void b(boolean z5) {
        List list;
        if (z5) {
            list = this.f4348k;
        } else {
            list = this.f4349l;
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
        } else {
            throw AbstractC1854a.m(it);
        }
    }

    public final Object clone() {
        try {
            return (g) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
