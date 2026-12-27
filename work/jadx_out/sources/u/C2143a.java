package u;

import com.google.android.gms.internal.ads.Up;
import java.util.Arrays;
import t1.C2123b;

/* renamed from: u.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2143a {

    /* renamed from: b, reason: collision with root package name */
    public final C2144b f24197b;

    /* renamed from: c, reason: collision with root package name */
    public final C2123b f24198c;

    /* renamed from: a, reason: collision with root package name */
    public int f24196a = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f24199d = 8;
    public int[] e = new int[8];

    /* renamed from: f, reason: collision with root package name */
    public int[] f24200f = new int[8];
    public float[] g = new float[8];

    /* renamed from: h, reason: collision with root package name */
    public int f24201h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f24202i = -1;

    /* renamed from: j, reason: collision with root package name */
    public boolean f24203j = false;

    public C2143a(C2144b c2144b, C2123b c2123b) {
        this.f24197b = c2144b;
        this.f24198c = c2123b;
    }

    public final void a(g gVar, float f6, boolean z5) {
        if (f6 <= -0.001f || f6 >= 0.001f) {
            int i6 = this.f24201h;
            C2144b c2144b = this.f24197b;
            if (i6 == -1) {
                this.f24201h = 0;
                this.g[0] = f6;
                this.e[0] = gVar.f24228l;
                this.f24200f[0] = -1;
                gVar.f24237u++;
                gVar.a(c2144b);
                this.f24196a++;
                if (!this.f24203j) {
                    int i7 = this.f24202i + 1;
                    this.f24202i = i7;
                    int[] iArr = this.e;
                    if (i7 >= iArr.length) {
                        this.f24203j = true;
                        this.f24202i = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i8 = -1;
            for (int i9 = 0; i6 != -1 && i9 < this.f24196a; i9++) {
                int i10 = this.e[i6];
                int i11 = gVar.f24228l;
                if (i10 == i11) {
                    float[] fArr = this.g;
                    float f7 = fArr[i6] + f6;
                    if (f7 > -0.001f && f7 < 0.001f) {
                        f7 = 0.0f;
                    }
                    fArr[i6] = f7;
                    if (f7 == 0.0f) {
                        if (i6 == this.f24201h) {
                            this.f24201h = this.f24200f[i6];
                        } else {
                            int[] iArr2 = this.f24200f;
                            iArr2[i8] = iArr2[i6];
                        }
                        if (z5) {
                            gVar.b(c2144b);
                        }
                        if (this.f24203j) {
                            this.f24202i = i6;
                        }
                        gVar.f24237u--;
                        this.f24196a--;
                        return;
                    }
                    return;
                }
                if (i10 < i11) {
                    i8 = i6;
                }
                i6 = this.f24200f[i6];
            }
            int i12 = this.f24202i;
            int i13 = i12 + 1;
            if (this.f24203j) {
                int[] iArr3 = this.e;
                if (iArr3[i12] != -1) {
                    i12 = iArr3.length;
                }
            } else {
                i12 = i13;
            }
            int[] iArr4 = this.e;
            if (i12 >= iArr4.length && this.f24196a < iArr4.length) {
                int i14 = 0;
                while (true) {
                    int[] iArr5 = this.e;
                    if (i14 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i14] == -1) {
                        i12 = i14;
                        break;
                    }
                    i14++;
                }
            }
            int[] iArr6 = this.e;
            if (i12 >= iArr6.length) {
                i12 = iArr6.length;
                int i15 = this.f24199d * 2;
                this.f24199d = i15;
                this.f24203j = false;
                this.f24202i = i12 - 1;
                this.g = Arrays.copyOf(this.g, i15);
                this.e = Arrays.copyOf(this.e, this.f24199d);
                this.f24200f = Arrays.copyOf(this.f24200f, this.f24199d);
            }
            this.e[i12] = gVar.f24228l;
            this.g[i12] = f6;
            if (i8 != -1) {
                int[] iArr7 = this.f24200f;
                iArr7[i12] = iArr7[i8];
                iArr7[i8] = i12;
            } else {
                this.f24200f[i12] = this.f24201h;
                this.f24201h = i12;
            }
            gVar.f24237u++;
            gVar.a(c2144b);
            this.f24196a++;
            if (!this.f24203j) {
                this.f24202i++;
            }
            int i16 = this.f24202i;
            int[] iArr8 = this.e;
            if (i16 >= iArr8.length) {
                this.f24203j = true;
                this.f24202i = iArr8.length - 1;
            }
        }
    }

    public final void b() {
        int i6 = this.f24201h;
        for (int i7 = 0; i6 != -1 && i7 < this.f24196a; i7++) {
            g gVar = ((g[]) this.f24198c.f24104c)[this.e[i6]];
            if (gVar != null) {
                gVar.b(this.f24197b);
            }
            i6 = this.f24200f[i6];
        }
        this.f24201h = -1;
        this.f24202i = -1;
        this.f24203j = false;
        this.f24196a = 0;
    }

    public final float c(g gVar) {
        int i6 = this.f24201h;
        for (int i7 = 0; i6 != -1 && i7 < this.f24196a; i7++) {
            if (this.e[i6] == gVar.f24228l) {
                return this.g[i6];
            }
            i6 = this.f24200f[i6];
        }
        return 0.0f;
    }

    public final int d() {
        return this.f24196a;
    }

    public final g e(int i6) {
        int i7 = this.f24201h;
        for (int i8 = 0; i7 != -1 && i8 < this.f24196a; i8++) {
            if (i8 == i6) {
                return ((g[]) this.f24198c.f24104c)[this.e[i7]];
            }
            i7 = this.f24200f[i7];
        }
        return null;
    }

    public final float f(int i6) {
        int i7 = this.f24201h;
        for (int i8 = 0; i7 != -1 && i8 < this.f24196a; i8++) {
            if (i8 == i6) {
                return this.g[i7];
            }
            i7 = this.f24200f[i7];
        }
        return 0.0f;
    }

    public final void g(g gVar, float f6) {
        if (f6 == 0.0f) {
            h(gVar, true);
            return;
        }
        int i6 = this.f24201h;
        C2144b c2144b = this.f24197b;
        if (i6 == -1) {
            this.f24201h = 0;
            this.g[0] = f6;
            this.e[0] = gVar.f24228l;
            this.f24200f[0] = -1;
            gVar.f24237u++;
            gVar.a(c2144b);
            this.f24196a++;
            if (!this.f24203j) {
                int i7 = this.f24202i + 1;
                this.f24202i = i7;
                int[] iArr = this.e;
                if (i7 >= iArr.length) {
                    this.f24203j = true;
                    this.f24202i = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i8 = -1;
        for (int i9 = 0; i6 != -1 && i9 < this.f24196a; i9++) {
            int i10 = this.e[i6];
            int i11 = gVar.f24228l;
            if (i10 == i11) {
                this.g[i6] = f6;
                return;
            }
            if (i10 < i11) {
                i8 = i6;
            }
            i6 = this.f24200f[i6];
        }
        int i12 = this.f24202i;
        int i13 = i12 + 1;
        if (this.f24203j) {
            int[] iArr2 = this.e;
            if (iArr2[i12] != -1) {
                i12 = iArr2.length;
            }
        } else {
            i12 = i13;
        }
        int[] iArr3 = this.e;
        if (i12 >= iArr3.length && this.f24196a < iArr3.length) {
            int i14 = 0;
            while (true) {
                int[] iArr4 = this.e;
                if (i14 >= iArr4.length) {
                    break;
                }
                if (iArr4[i14] == -1) {
                    i12 = i14;
                    break;
                }
                i14++;
            }
        }
        int[] iArr5 = this.e;
        if (i12 >= iArr5.length) {
            i12 = iArr5.length;
            int i15 = this.f24199d * 2;
            this.f24199d = i15;
            this.f24203j = false;
            this.f24202i = i12 - 1;
            this.g = Arrays.copyOf(this.g, i15);
            this.e = Arrays.copyOf(this.e, this.f24199d);
            this.f24200f = Arrays.copyOf(this.f24200f, this.f24199d);
        }
        this.e[i12] = gVar.f24228l;
        this.g[i12] = f6;
        if (i8 != -1) {
            int[] iArr6 = this.f24200f;
            iArr6[i12] = iArr6[i8];
            iArr6[i8] = i12;
        } else {
            this.f24200f[i12] = this.f24201h;
            this.f24201h = i12;
        }
        gVar.f24237u++;
        gVar.a(c2144b);
        int i16 = this.f24196a + 1;
        this.f24196a = i16;
        if (!this.f24203j) {
            this.f24202i++;
        }
        int[] iArr7 = this.e;
        if (i16 >= iArr7.length) {
            this.f24203j = true;
        }
        if (this.f24202i >= iArr7.length) {
            this.f24203j = true;
            this.f24202i = iArr7.length - 1;
        }
    }

    public final float h(g gVar, boolean z5) {
        int i6 = this.f24201h;
        if (i6 != -1) {
            int i7 = 0;
            int i8 = -1;
            while (i6 != -1 && i7 < this.f24196a) {
                if (this.e[i6] == gVar.f24228l) {
                    if (i6 == this.f24201h) {
                        this.f24201h = this.f24200f[i6];
                    } else {
                        int[] iArr = this.f24200f;
                        iArr[i8] = iArr[i6];
                    }
                    if (z5) {
                        gVar.b(this.f24197b);
                    }
                    gVar.f24237u--;
                    this.f24196a--;
                    this.e[i6] = -1;
                    if (this.f24203j) {
                        this.f24202i = i6;
                    }
                    return this.g[i6];
                }
                i7++;
                i8 = i6;
                i6 = this.f24200f[i6];
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final String toString() {
        int i6 = this.f24201h;
        String str = "";
        for (int i7 = 0; i6 != -1 && i7 < this.f24196a; i7++) {
            str = (Up.n(str, " -> ") + this.g[i6] + " : ") + ((g[]) this.f24198c.f24104c)[this.e[i6]];
            i6 = this.f24200f[i6];
        }
        return str;
    }
}
