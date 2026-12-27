package h0;

import android.graphics.Color;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f21601a;

    /* renamed from: b, reason: collision with root package name */
    public final int f21602b;

    /* renamed from: c, reason: collision with root package name */
    public final int f21603c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21604d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f21605f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f21606h;

    /* renamed from: i, reason: collision with root package name */
    public float[] f21607i;

    public d(int i6, int i7) {
        this.f21601a = Color.red(i6);
        this.f21602b = Color.green(i6);
        this.f21603c = Color.blue(i6);
        this.f21604d = i6;
        this.e = i7;
    }

    public final void a() {
        int i6;
        int i7;
        if (!this.f21605f) {
            int i8 = this.f21604d;
            int f6 = H.a.f(-1, 4.5f, i8);
            int f7 = H.a.f(-1, 3.0f, i8);
            if (f6 != -1 && f7 != -1) {
                this.f21606h = H.a.i(-1, f6);
                this.g = H.a.i(-1, f7);
                this.f21605f = true;
                return;
            }
            int f8 = H.a.f(-16777216, 4.5f, i8);
            int f9 = H.a.f(-16777216, 3.0f, i8);
            if (f8 != -1 && f9 != -1) {
                this.f21606h = H.a.i(-16777216, f8);
                this.g = H.a.i(-16777216, f9);
                this.f21605f = true;
                return;
            }
            if (f6 != -1) {
                i6 = H.a.i(-1, f6);
            } else {
                i6 = H.a.i(-16777216, f8);
            }
            this.f21606h = i6;
            if (f7 != -1) {
                i7 = H.a.i(-1, f7);
            } else {
                i7 = H.a.i(-16777216, f9);
            }
            this.g = i7;
            this.f21605f = true;
        }
    }

    public final float[] b() {
        if (this.f21607i == null) {
            this.f21607i = new float[3];
        }
        H.a.a(this.f21601a, this.f21602b, this.f21603c, this.f21607i);
        return this.f21607i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.e == dVar.e && this.f21604d == dVar.f21604d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f21604d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(d.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.f21604d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.f21606h));
        sb.append(']');
        return sb.toString();
    }
}
