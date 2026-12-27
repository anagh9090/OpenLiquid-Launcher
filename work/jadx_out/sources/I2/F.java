package I2;

import B1.Y0;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public int f1553a;

    /* renamed from: b, reason: collision with root package name */
    public int f1554b;

    /* renamed from: c, reason: collision with root package name */
    public int f1555c;

    public F() {
        this.f1553a = 0;
        this.f1554b = 0;
        this.f1555c = 0;
    }

    public static F a(Y0 y02) {
        if (y02.f366n) {
            return new F(3, 0, 0);
        }
        if (y02.f371s) {
            return new F(2, 0, 0);
        }
        if (y02.f370r) {
            return new F(0, 0, 0);
        }
        return new F(1, y02.f368p, y02.f365m);
    }

    public boolean b() {
        if (this.f1553a == 3) {
            return true;
        }
        return false;
    }

    public F(int i6, int i7, int i8) {
        this.f1553a = i6;
        this.f1555c = i7;
        this.f1554b = i8;
    }

    public /* synthetic */ F(int i6, int i7, int i8, boolean z5) {
        this.f1553a = i6;
        this.f1554b = i7;
        this.f1555c = i8;
    }
}
