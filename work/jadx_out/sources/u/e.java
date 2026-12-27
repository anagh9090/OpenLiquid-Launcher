package u;

import B.j;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class e extends C2144b {

    /* renamed from: f, reason: collision with root package name */
    public g[] f24223f;
    public g[] g;

    /* renamed from: h, reason: collision with root package name */
    public int f24224h;

    /* renamed from: i, reason: collision with root package name */
    public g2.g f24225i;

    @Override // u.C2144b
    public final g d(boolean[] zArr) {
        int i6 = -1;
        for (int i7 = 0; i7 < this.f24224h; i7++) {
            g[] gVarArr = this.f24223f;
            g gVar = gVarArr[i7];
            if (!zArr[gVar.f24228l]) {
                g2.g gVar2 = this.f24225i;
                gVar2.f21504l = gVar;
                int i8 = 8;
                if (i6 == -1) {
                    while (i8 >= 0) {
                        float f6 = ((g) gVar2.f21504l).f24234r[i8];
                        if (f6 <= 0.0f) {
                            if (f6 < 0.0f) {
                                i6 = i7;
                                break;
                            }
                            i8--;
                        }
                    }
                } else {
                    g gVar3 = gVarArr[i6];
                    while (true) {
                        if (i8 >= 0) {
                            float f7 = gVar3.f24234r[i8];
                            float f8 = ((g) gVar2.f21504l).f24234r[i8];
                            if (f8 == f7) {
                                i8--;
                            } else if (f8 >= f7) {
                            }
                        }
                    }
                }
            }
        }
        if (i6 == -1) {
            return null;
        }
        return this.f24223f[i6];
    }

    @Override // u.C2144b
    public final boolean e() {
        if (this.f24224h == 0) {
            return true;
        }
        return false;
    }

    @Override // u.C2144b
    public final void i(c cVar, C2144b c2144b, boolean z5) {
        g gVar = c2144b.f24204a;
        if (gVar == null) {
            return;
        }
        C2143a c2143a = c2144b.f24207d;
        int d6 = c2143a.d();
        for (int i6 = 0; i6 < d6; i6++) {
            g e = c2143a.e(i6);
            float f6 = c2143a.f(i6);
            g2.g gVar2 = this.f24225i;
            gVar2.f21504l = e;
            boolean z6 = e.f24227k;
            float[] fArr = gVar.f24234r;
            if (z6) {
                boolean z7 = true;
                for (int i7 = 0; i7 < 9; i7++) {
                    float[] fArr2 = ((g) gVar2.f21504l).f24234r;
                    float f7 = (fArr[i7] * f6) + fArr2[i7];
                    fArr2[i7] = f7;
                    if (Math.abs(f7) < 1.0E-4f) {
                        ((g) gVar2.f21504l).f24234r[i7] = 0.0f;
                    } else {
                        z7 = false;
                    }
                }
                if (z7) {
                    ((e) gVar2.f21505m).k((g) gVar2.f21504l);
                }
            } else {
                for (int i8 = 0; i8 < 9; i8++) {
                    float f8 = fArr[i8];
                    if (f8 != 0.0f) {
                        float f9 = f8 * f6;
                        if (Math.abs(f9) < 1.0E-4f) {
                            f9 = 0.0f;
                        }
                        ((g) gVar2.f21504l).f24234r[i8] = f9;
                    } else {
                        ((g) gVar2.f21504l).f24234r[i8] = 0.0f;
                    }
                }
                j(e);
            }
            this.f24205b = (c2144b.f24205b * f6) + this.f24205b;
        }
        k(gVar);
    }

    public final void j(g gVar) {
        int i6;
        int i7 = this.f24224h + 1;
        g[] gVarArr = this.f24223f;
        if (i7 > gVarArr.length) {
            g[] gVarArr2 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            this.f24223f = gVarArr2;
            this.g = (g[]) Arrays.copyOf(gVarArr2, gVarArr2.length * 2);
        }
        g[] gVarArr3 = this.f24223f;
        int i8 = this.f24224h;
        gVarArr3[i8] = gVar;
        int i9 = i8 + 1;
        this.f24224h = i9;
        if (i9 > 1 && gVarArr3[i8].f24228l > gVar.f24228l) {
            int i10 = 0;
            while (true) {
                i6 = this.f24224h;
                if (i10 >= i6) {
                    break;
                }
                this.g[i10] = this.f24223f[i10];
                i10++;
            }
            Arrays.sort(this.g, 0, i6, new j(10));
            for (int i11 = 0; i11 < this.f24224h; i11++) {
                this.f24223f[i11] = this.g[i11];
            }
        }
        gVar.f24227k = true;
        gVar.a(this);
    }

    public final void k(g gVar) {
        int i6 = 0;
        while (i6 < this.f24224h) {
            if (this.f24223f[i6] == gVar) {
                while (true) {
                    int i7 = this.f24224h;
                    if (i6 < i7 - 1) {
                        g[] gVarArr = this.f24223f;
                        int i8 = i6 + 1;
                        gVarArr[i6] = gVarArr[i8];
                        i6 = i8;
                    } else {
                        this.f24224h = i7 - 1;
                        gVar.f24227k = false;
                        return;
                    }
                }
            } else {
                i6++;
            }
        }
    }

    @Override // u.C2144b
    public final String toString() {
        String str = " goal -> (" + this.f24205b + ") : ";
        for (int i6 = 0; i6 < this.f24224h; i6++) {
            g gVar = this.f24223f[i6];
            g2.g gVar2 = this.f24225i;
            gVar2.f21504l = gVar;
            str = str + gVar2 + " ";
        }
        return str;
    }
}
