package m;

import android.content.ComponentName;
import java.math.BigDecimal;

/* renamed from: m.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1930o {

    /* renamed from: a, reason: collision with root package name */
    public final ComponentName f22592a;

    /* renamed from: b, reason: collision with root package name */
    public final long f22593b;

    /* renamed from: c, reason: collision with root package name */
    public final float f22594c;

    public C1930o(ComponentName componentName, long j6, float f6) {
        this.f22592a = componentName;
        this.f22593b = j6;
        this.f22594c = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1930o.class != obj.getClass()) {
            return false;
        }
        C1930o c1930o = (C1930o) obj;
        ComponentName componentName = c1930o.f22592a;
        ComponentName componentName2 = this.f22592a;
        if (componentName2 == null) {
            if (componentName != null) {
                return false;
            }
        } else if (!componentName2.equals(componentName)) {
            return false;
        }
        if (this.f22593b == c1930o.f22593b && Float.floatToIntBits(this.f22594c) == Float.floatToIntBits(c1930o.f22594c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        ComponentName componentName = this.f22592a;
        if (componentName == null) {
            hashCode = 0;
        } else {
            hashCode = componentName.hashCode();
        }
        long j6 = this.f22593b;
        return Float.floatToIntBits(this.f22594c) + ((((hashCode + 31) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31);
    }

    public final String toString() {
        return "[; activity:" + this.f22592a + "; time:" + this.f22593b + "; weight:" + new BigDecimal(this.f22594c) + "]";
    }
}
