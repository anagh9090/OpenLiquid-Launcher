package d1;

import com.google.android.gms.internal.ads.Up;

/* renamed from: d1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1718l {

    /* renamed from: a, reason: collision with root package name */
    public final String f21073a;

    public C1718l(String str) {
        this.f21073a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1718l) {
            return this.f21073a.equals(((C1718l) obj).f21073a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21073a.hashCode();
    }

    public final String toString() {
        return Up.q(new StringBuilder("StringHeaderFactory{value='"), this.f21073a, "'}");
    }
}
