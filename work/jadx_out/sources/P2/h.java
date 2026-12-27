package P2;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class h implements c {

    /* renamed from: a, reason: collision with root package name */
    public final float f2442a;

    public h(float f6) {
        this.f2442a = f6;
    }

    @Override // P2.c
    public final float a(RectF rectF) {
        return rectF.height() * this.f2442a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof h) && this.f2442a == ((h) obj).f2442a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2442a)});
    }
}
