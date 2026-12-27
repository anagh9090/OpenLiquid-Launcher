package P2;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public final c f2400a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2401b;

    public b(float f6, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f2400a;
            f6 += ((b) cVar).f2401b;
        }
        this.f2400a = cVar;
        this.f2401b = f6;
    }

    @Override // P2.c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f2400a.a(rectF) + this.f2401b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f2400a.equals(bVar.f2400a) && this.f2401b == bVar.f2401b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2400a, Float.valueOf(this.f2401b)});
    }
}
