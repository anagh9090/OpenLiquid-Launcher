package J0;

import android.net.Uri;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f1758a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1759b;

    public d(boolean z5, Uri uri) {
        this.f1758a = uri;
        this.f1759b = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f1759b == dVar.f1759b && this.f1758a.equals(dVar.f1758a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f1758a.hashCode() * 31) + (this.f1759b ? 1 : 0);
    }
}
