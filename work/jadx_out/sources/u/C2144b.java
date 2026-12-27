package u;

import com.google.android.gms.internal.ads.Up;
import java.util.ArrayList;
import t1.C2123b;

/* renamed from: u.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2144b {

    /* renamed from: d, reason: collision with root package name */
    public final C2143a f24207d;

    /* renamed from: a, reason: collision with root package name */
    public g f24204a = null;

    /* renamed from: b, reason: collision with root package name */
    public float f24205b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f24206c = new ArrayList();
    public boolean e = false;

    public C2144b(C2123b c2123b) {
        this.f24207d = new C2143a(this, c2123b);
    }

    public final void a(c cVar, int i6) {
        this.f24207d.g(cVar.j(i6), 1.0f);
        this.f24207d.g(cVar.j(i6), -1.0f);
    }

    public final void b(g gVar, g gVar2, g gVar3, int i6) {
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            this.f24205b = i6;
        }
        if (!z5) {
            this.f24207d.g(gVar, -1.0f);
            this.f24207d.g(gVar2, 1.0f);
            this.f24207d.g(gVar3, 1.0f);
        } else {
            this.f24207d.g(gVar, 1.0f);
            this.f24207d.g(gVar2, -1.0f);
            this.f24207d.g(gVar3, -1.0f);
        }
    }

    public final void c(g gVar, g gVar2, g gVar3, int i6) {
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            this.f24205b = i6;
        }
        if (!z5) {
            this.f24207d.g(gVar, -1.0f);
            this.f24207d.g(gVar2, 1.0f);
            this.f24207d.g(gVar3, -1.0f);
        } else {
            this.f24207d.g(gVar, 1.0f);
            this.f24207d.g(gVar2, -1.0f);
            this.f24207d.g(gVar3, 1.0f);
        }
    }

    public g d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        if (this.f24204a == null && this.f24205b == 0.0f && this.f24207d.d() == 0) {
            return true;
        }
        return false;
    }

    public final g f(boolean[] zArr, g gVar) {
        int i6;
        int d6 = this.f24207d.d();
        g gVar2 = null;
        float f6 = 0.0f;
        for (int i7 = 0; i7 < d6; i7++) {
            float f7 = this.f24207d.f(i7);
            if (f7 < 0.0f) {
                g e = this.f24207d.e(i7);
                if ((zArr == null || !zArr[e.f24228l]) && e != gVar && (((i6 = e.f24238v) == 3 || i6 == 4) && f7 < f6)) {
                    f6 = f7;
                    gVar2 = e;
                }
            }
        }
        return gVar2;
    }

    public final void g(g gVar) {
        g gVar2 = this.f24204a;
        if (gVar2 != null) {
            this.f24207d.g(gVar2, -1.0f);
            this.f24204a.f24229m = -1;
            this.f24204a = null;
        }
        float h6 = this.f24207d.h(gVar, true) * (-1.0f);
        this.f24204a = gVar;
        if (h6 == 1.0f) {
            return;
        }
        this.f24205b /= h6;
        C2143a c2143a = this.f24207d;
        int i6 = c2143a.f24201h;
        for (int i7 = 0; i6 != -1 && i7 < c2143a.f24196a; i7++) {
            float[] fArr = c2143a.g;
            fArr[i6] = fArr[i6] / h6;
            i6 = c2143a.f24200f[i6];
        }
    }

    public final void h(c cVar, g gVar, boolean z5) {
        if (gVar != null && gVar.f24232p) {
            float c6 = this.f24207d.c(gVar);
            this.f24205b = (gVar.f24231o * c6) + this.f24205b;
            this.f24207d.h(gVar, z5);
            if (z5) {
                gVar.b(this);
            }
            if (this.f24207d.d() == 0) {
                this.e = true;
                cVar.f24210b = true;
            }
        }
    }

    public void i(c cVar, C2144b c2144b, boolean z5) {
        C2143a c2143a = this.f24207d;
        c2143a.getClass();
        float c6 = c2143a.c(c2144b.f24204a);
        c2143a.h(c2144b.f24204a, z5);
        C2143a c2143a2 = c2144b.f24207d;
        int d6 = c2143a2.d();
        for (int i6 = 0; i6 < d6; i6++) {
            g e = c2143a2.e(i6);
            c2143a.a(e, c2143a2.c(e) * c6, z5);
        }
        this.f24205b = (c2144b.f24205b * c6) + this.f24205b;
        if (z5) {
            c2144b.f24204a.b(this);
        }
        if (this.f24204a != null && this.f24207d.d() == 0) {
            this.e = true;
            cVar.f24210b = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String str;
        boolean z5;
        if (this.f24204a == null) {
            str = "0";
        } else {
            str = "" + this.f24204a;
        }
        String n2 = Up.n(str, " = ");
        if (this.f24205b != 0.0f) {
            n2 = n2 + this.f24205b;
            z5 = true;
        } else {
            z5 = false;
        }
        int d6 = this.f24207d.d();
        for (int i6 = 0; i6 < d6; i6++) {
            g e = this.f24207d.e(i6);
            if (e != null) {
                float f6 = this.f24207d.f(i6);
                if (f6 != 0.0f) {
                    String gVar = e.toString();
                    if (!z5) {
                        if (f6 < 0.0f) {
                            n2 = Up.n(n2, "- ");
                            f6 *= -1.0f;
                        }
                        if (f6 == 1.0f) {
                            n2 = Up.n(n2, gVar);
                        } else {
                            n2 = n2 + f6 + " " + gVar;
                        }
                        z5 = true;
                    } else if (f6 > 0.0f) {
                        n2 = Up.n(n2, " + ");
                        if (f6 == 1.0f) {
                        }
                        z5 = true;
                    } else {
                        n2 = Up.n(n2, " - ");
                        f6 *= -1.0f;
                        if (f6 == 1.0f) {
                        }
                        z5 = true;
                    }
                }
            }
        }
        if (!z5) {
            return Up.n(n2, "0.0");
        }
        return n2;
    }
}
