package d5;

import com.google.android.gms.internal.ads.Up;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public class i implements Serializable, Comparable {

    /* renamed from: n, reason: collision with root package name */
    public static final char[] f21221n = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: o, reason: collision with root package name */
    public static final i f21222o = f(new byte[0]);

    /* renamed from: k, reason: collision with root package name */
    public final byte[] f21223k;

    /* renamed from: l, reason: collision with root package name */
    public transient int f21224l;

    /* renamed from: m, reason: collision with root package name */
    public transient String f21225m;

    public i(byte[] bArr) {
        this.f21223k = bArr;
    }

    public static i a(String str) {
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = i6 * 2;
                bArr[i6] = (byte) (b(str.charAt(i7 + 1)) + (b(str.charAt(i7)) << 4));
            }
            return f(bArr);
        }
        throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
    }

    public static int b(char c6) {
        if (c6 >= '0' && c6 <= '9') {
            return c6 - '0';
        }
        if (c6 >= 'a' && c6 <= 'f') {
            return c6 - 'W';
        }
        if (c6 >= 'A' && c6 <= 'F') {
            return c6 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c6);
    }

    public static i c(String str) {
        if (str != null) {
            i iVar = new i(str.getBytes(y.f21260a));
            iVar.f21225m = str;
            return iVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    public static i f(byte... bArr) {
        if (bArr != null) {
            return new i((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i iVar = (i) obj;
        int i6 = i();
        int i7 = iVar.i();
        int min = Math.min(i6, i7);
        for (int i8 = 0; i8 < min; i8++) {
            int d6 = d(i8) & 255;
            int d7 = iVar.d(i8) & 255;
            if (d6 != d7) {
                if (d6 < d7) {
                    return -1;
                }
                return 1;
            }
        }
        if (i6 == i7) {
            return 0;
        }
        if (i6 < i7) {
            return -1;
        }
        return 1;
    }

    public byte d(int i6) {
        return this.f21223k[i6];
    }

    public String e() {
        byte[] bArr = this.f21223k;
        char[] cArr = new char[bArr.length * 2];
        int i6 = 0;
        for (byte b2 : bArr) {
            int i7 = i6 + 1;
            char[] cArr2 = f21221n;
            cArr[i6] = cArr2[(b2 >> 4) & 15];
            i6 += 2;
            cArr[i7] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            int i6 = iVar.i();
            byte[] bArr = this.f21223k;
            if (i6 == bArr.length && iVar.g(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public boolean g(int i6, int i7, int i8, byte[] bArr) {
        if (i6 >= 0) {
            byte[] bArr2 = this.f21223k;
            if (i6 <= bArr2.length - i8 && i7 >= 0 && i7 <= bArr.length - i8) {
                Charset charset = y.f21260a;
                for (int i9 = 0; i9 < i8; i9++) {
                    if (bArr2[i9 + i6] == bArr[i9 + i7]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public boolean h(i iVar, int i6) {
        return iVar.g(0, 0, i6, this.f21223k);
    }

    public int hashCode() {
        int i6 = this.f21224l;
        if (i6 != 0) {
            return i6;
        }
        int hashCode = Arrays.hashCode(this.f21223k);
        this.f21224l = hashCode;
        return hashCode;
    }

    public int i() {
        return this.f21223k.length;
    }

    public i j() {
        byte[] bArr = this.f21223k;
        if (64 <= bArr.length) {
            if (64 == bArr.length) {
                return this;
            }
            byte[] bArr2 = new byte[64];
            System.arraycopy(bArr, 0, bArr2, 0, 64);
            return new i(bArr2);
        }
        throw new IllegalArgumentException(Up.p(new StringBuilder("endIndex > length("), bArr.length, ")"));
    }

    public i k() {
        int i6 = 0;
        while (true) {
            byte[] bArr = this.f21223k;
            if (i6 < bArr.length) {
                byte b2 = bArr[i6];
                if (b2 >= 65 && b2 <= 90) {
                    byte[] bArr2 = (byte[]) bArr.clone();
                    bArr2[i6] = (byte) (b2 + 32);
                    for (int i7 = i6 + 1; i7 < bArr2.length; i7++) {
                        byte b6 = bArr2[i7];
                        if (b6 >= 65 && b6 <= 90) {
                            bArr2[i7] = (byte) (b6 + 32);
                        }
                    }
                    return new i(bArr2);
                }
                i6++;
            } else {
                return this;
            }
        }
    }

    public String l() {
        String str = this.f21225m;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f21223k, y.f21260a);
        this.f21225m = str2;
        return str2;
    }

    public void m(f fVar) {
        byte[] bArr = this.f21223k;
        fVar.N(bArr, 0, bArr.length);
    }

    public String toString() {
        byte[] bArr = this.f21223k;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        String l2 = l();
        int length = l2.length();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 < length) {
                if (i7 == 64) {
                    break;
                }
                int codePointAt = l2.codePointAt(i6);
                if ((!Character.isISOControl(codePointAt) || codePointAt == 10 || codePointAt == 13) && codePointAt != 65533) {
                    i7++;
                    i6 += Character.charCount(codePointAt);
                }
            } else {
                i6 = l2.length();
                break;
            }
        }
        i6 = -1;
        if (i6 == -1) {
            if (bArr.length <= 64) {
                return "[hex=" + e() + "]";
            }
            return "[size=" + bArr.length + " hex=" + j().e() + "…]";
        }
        String replace = l2.substring(0, i6).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (i6 < l2.length()) {
            return "[size=" + bArr.length + " text=" + replace + "…]";
        }
        return AbstractC1854a.o("[text=", replace, "]");
    }
}
