package V1;

import java.util.Arrays;

/* renamed from: V1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0133b {

    /* renamed from: a, reason: collision with root package name */
    public final int f3676a;

    /* renamed from: b, reason: collision with root package name */
    public final m2.h f3677b;

    /* renamed from: c, reason: collision with root package name */
    public final U1.b f3678c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3679d;

    public C0133b(m2.h hVar, U1.b bVar, String str) {
        this.f3677b = hVar;
        this.f3678c = bVar;
        this.f3679d = str;
        this.f3676a = Arrays.hashCode(new Object[]{hVar, bVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0133b)) {
            return false;
        }
        C0133b c0133b = (C0133b) obj;
        if (!W1.w.g(this.f3677b, c0133b.f3677b) || !W1.w.g(this.f3678c, c0133b.f3678c) || !W1.w.g(this.f3679d, c0133b.f3679d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f3676a;
    }
}
