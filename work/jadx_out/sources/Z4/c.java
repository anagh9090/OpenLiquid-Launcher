package Z4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public final d5.q f4402b;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4401a = new ArrayList();
    public b[] e = new b[8];

    /* renamed from: f, reason: collision with root package name */
    public int f4405f = 7;
    public int g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f4406h = 0;

    /* renamed from: c, reason: collision with root package name */
    public final int f4403c = 4096;

    /* renamed from: d, reason: collision with root package name */
    public int f4404d = 4096;

    public c(r rVar) {
        Logger logger = d5.n.f21236a;
        this.f4402b = new d5.q(rVar);
    }

    public final int a(int i6) {
        int i7;
        int i8 = 0;
        if (i6 > 0) {
            int length = this.e.length;
            while (true) {
                length--;
                i7 = this.f4405f;
                if (length < i7 || i6 <= 0) {
                    break;
                }
                int i9 = this.e[length].f4400c;
                i6 -= i9;
                this.f4406h -= i9;
                this.g--;
                i8++;
            }
            b[] bVarArr = this.e;
            System.arraycopy(bVarArr, i7 + 1, bVarArr, i7 + 1 + i8, this.g);
            this.f4405f += i8;
        }
        return i8;
    }

    public final d5.i b(int i6) {
        if (i6 >= 0) {
            b[] bVarArr = e.f4413a;
            if (i6 <= bVarArr.length - 1) {
                return bVarArr[i6].f4398a;
            }
        }
        int length = this.f4405f + 1 + (i6 - e.f4413a.length);
        if (length >= 0) {
            b[] bVarArr2 = this.e;
            if (length < bVarArr2.length) {
                return bVarArr2[length].f4398a;
            }
        }
        throw new IOException("Header index too large " + (i6 + 1));
    }

    public final void c(b bVar) {
        this.f4401a.add(bVar);
        int i6 = this.f4404d;
        int i7 = bVar.f4400c;
        if (i7 > i6) {
            Arrays.fill(this.e, (Object) null);
            this.f4405f = this.e.length - 1;
            this.g = 0;
            this.f4406h = 0;
            return;
        }
        a((this.f4406h + i7) - i6);
        int i8 = this.g + 1;
        b[] bVarArr = this.e;
        if (i8 > bVarArr.length) {
            b[] bVarArr2 = new b[bVarArr.length * 2];
            System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
            this.f4405f = this.e.length - 1;
            this.e = bVarArr2;
        }
        int i9 = this.f4405f;
        this.f4405f = i9 - 1;
        this.e[i9] = bVar;
        this.g++;
        this.f4406h += i7;
    }

    public final d5.i d() {
        boolean z5;
        int i6;
        d5.q qVar = this.f4402b;
        byte g = qVar.g();
        int i7 = g & 255;
        if ((g & 128) == 128) {
            z5 = true;
        } else {
            z5 = false;
        }
        int e = e(i7, 127);
        if (z5) {
            y yVar = y.f4514d;
            long j6 = e;
            qVar.B(j6);
            byte[] D5 = qVar.f21243k.D(j6);
            yVar.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            x xVar = yVar.f4515a;
            x xVar2 = xVar;
            int i8 = 0;
            int i9 = 0;
            for (byte b2 : D5) {
                i8 = (i8 << 8) | (b2 & 255);
                i9 += 8;
                while (i9 >= 8) {
                    xVar2 = ((x[]) xVar2.f4511c)[(i8 >>> (i9 - 8)) & 255];
                    if (((x[]) xVar2.f4511c) == null) {
                        byteArrayOutputStream.write(xVar2.f4509a);
                        i9 -= xVar2.f4510b;
                        xVar2 = xVar;
                    } else {
                        i9 -= 8;
                    }
                }
            }
            while (i9 > 0) {
                x xVar3 = ((x[]) xVar2.f4511c)[(i8 << (8 - i9)) & 255];
                if (((x[]) xVar3.f4511c) != null || (i6 = xVar3.f4510b) > i9) {
                    break;
                }
                byteArrayOutputStream.write(xVar3.f4509a);
                i9 -= i6;
                xVar2 = xVar;
            }
            return d5.i.f(byteArrayOutputStream.toByteArray());
        }
        return qVar.j(e);
    }

    public final int e(int i6, int i7) {
        int i8 = i6 & i7;
        if (i8 < i7) {
            return i8;
        }
        int i9 = 0;
        while (true) {
            byte g = this.f4402b.g();
            int i10 = g & 255;
            if ((g & 128) != 0) {
                i7 += (g & Byte.MAX_VALUE) << i9;
                i9 += 7;
            } else {
                return i7 + (i10 << i9);
            }
        }
    }
}
