package t2;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import com.google.android.gms.internal.ads.Up;

/* renamed from: t2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2130d {

    /* renamed from: a, reason: collision with root package name */
    public long f24114a;

    /* renamed from: c, reason: collision with root package name */
    public TimeInterpolator f24116c = null;

    /* renamed from: d, reason: collision with root package name */
    public int f24117d = 0;
    public int e = 1;

    /* renamed from: b, reason: collision with root package name */
    public long f24115b = 150;

    public C2130d(long j6) {
        this.f24114a = j6;
    }

    public final void a(ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay(this.f24114a);
        objectAnimator.setDuration(this.f24115b);
        objectAnimator.setInterpolator(b());
        objectAnimator.setRepeatCount(this.f24117d);
        objectAnimator.setRepeatMode(this.e);
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f24116c;
        if (timeInterpolator != null) {
            return timeInterpolator;
        }
        return AbstractC2127a.f24108b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2130d)) {
            return false;
        }
        C2130d c2130d = (C2130d) obj;
        if (this.f24114a != c2130d.f24114a || this.f24115b != c2130d.f24115b || this.f24117d != c2130d.f24117d || this.e != c2130d.e) {
            return false;
        }
        return b().getClass().equals(c2130d.b().getClass());
    }

    public final int hashCode() {
        long j6 = this.f24114a;
        long j7 = this.f24115b;
        return ((((b().getClass().hashCode() + (((((int) (j6 ^ (j6 >>> 32))) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31)) * 31) + this.f24117d) * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n");
        sb.append(C2130d.class.getName());
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" delay: ");
        sb.append(this.f24114a);
        sb.append(" duration: ");
        sb.append(this.f24115b);
        sb.append(" interpolator: ");
        sb.append(b().getClass());
        sb.append(" repeatCount: ");
        sb.append(this.f24117d);
        sb.append(" repeatMode: ");
        return Up.p(sb, this.e, "}\n");
    }
}
