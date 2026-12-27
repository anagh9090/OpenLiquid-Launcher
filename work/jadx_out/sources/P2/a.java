package P2;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final float f2399a;

    public a(float f6) {
        this.f2399a = f6;
    }

    @Override // P2.c
    public final float a(RectF rectF) {
        return this.f2399a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && this.f2399a == ((a) obj).f2399a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2399a)});
    }
}
