package androidx.lifecycle;

import java.lang.reflect.Method;

/* renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0199b {

    /* renamed from: a, reason: collision with root package name */
    public final int f6275a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f6276b;

    public C0199b(int i6, Method method) {
        this.f6275a = i6;
        this.f6276b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0199b)) {
            return false;
        }
        C0199b c0199b = (C0199b) obj;
        if (this.f6275a == c0199b.f6275a && this.f6276b.getName().equals(c0199b.f6276b.getName())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6276b.getName().hashCode() + (this.f6275a * 31);
    }
}
