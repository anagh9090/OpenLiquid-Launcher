package f5;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Method f21409a;

    /* renamed from: b, reason: collision with root package name */
    public final ThreadMode f21410b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f21411c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21412d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public String f21413f;

    public l(Method method, Class cls, ThreadMode threadMode, int i6, boolean z5) {
        this.f21409a = method;
        this.f21410b = threadMode;
        this.f21411c = cls;
        this.f21412d = i6;
        this.e = z5;
    }

    public final synchronized void a() {
        if (this.f21413f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f21409a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f21409a.getName());
            sb.append('(');
            sb.append(this.f21411c.getName());
            this.f21413f = sb.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            a();
            l lVar = (l) obj;
            lVar.a();
            return this.f21413f.equals(lVar.f21413f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21409a.hashCode();
    }
}
