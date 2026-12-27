package e3;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* renamed from: e3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1733b implements Closeable, Flushable, AutoCloseable {

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f21313s = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: t, reason: collision with root package name */
    public static final String[] f21314t = new String[128];

    /* renamed from: u, reason: collision with root package name */
    public static final String[] f21315u;

    /* renamed from: k, reason: collision with root package name */
    public final Writer f21316k;

    /* renamed from: l, reason: collision with root package name */
    public int[] f21317l;

    /* renamed from: m, reason: collision with root package name */
    public int f21318m;

    /* renamed from: n, reason: collision with root package name */
    public final String f21319n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f21320o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f21321p;

    /* renamed from: q, reason: collision with root package name */
    public String f21322q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f21323r;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f21314t[i6] = String.format("\\u%04x", Integer.valueOf(i6));
        }
        String[] strArr = f21314t;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f21315u = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C1733b(Writer writer) {
        int[] iArr = new int[32];
        this.f21317l = iArr;
        this.f21318m = 0;
        if (iArr.length == 0) {
            this.f21317l = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f21317l;
        int i6 = this.f21318m;
        this.f21318m = i6 + 1;
        iArr2[i6] = 6;
        this.f21319n = ":";
        this.f21323r = true;
        Objects.requireNonNull(writer, "out == null");
        this.f21316k = writer;
    }

    public C1733b A() {
        if (this.f21322q != null) {
            if (this.f21323r) {
                I();
            } else {
                this.f21322q = null;
                return this;
            }
        }
        a();
        this.f21316k.write("null");
        return this;
    }

    public final int B() {
        int i6 = this.f21318m;
        if (i6 != 0) {
            return this.f21317l[i6 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(String str) {
        String[] strArr;
        String str2;
        if (this.f21321p) {
            strArr = f21315u;
        } else {
            strArr = f21314t;
        }
        Writer writer = this.f21316k;
        writer.write(34);
        int length = str.length();
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            char charAt = str.charAt(i7);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
                if (i6 < i7) {
                    writer.write(str, i6, i7 - i6);
                }
                writer.write(str2);
                i6 = i7 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i6 < i7) {
                }
                writer.write(str2);
                i6 = i7 + 1;
            }
        }
        if (i6 < length) {
            writer.write(str, i6, length - i6);
        }
        writer.write(34);
    }

    public void D(double d6) {
        I();
        if (!this.f21320o && (Double.isNaN(d6) || Double.isInfinite(d6))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d6);
        }
        a();
        this.f21316k.append((CharSequence) Double.toString(d6));
    }

    public void E(long j6) {
        I();
        a();
        this.f21316k.write(Long.toString(j6));
    }

    public void F(Number number) {
        if (number == null) {
            A();
            return;
        }
        I();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !f21313s.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.f21320o) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(obj));
        }
        a();
        this.f21316k.append((CharSequence) obj);
    }

    public void G(String str) {
        if (str == null) {
            A();
            return;
        }
        I();
        a();
        C(str);
    }

    public void H(boolean z5) {
        String str;
        I();
        a();
        if (z5) {
            str = "true";
        } else {
            str = "false";
        }
        this.f21316k.write(str);
    }

    public final void I() {
        if (this.f21322q != null) {
            int B5 = B();
            if (B5 == 5) {
                this.f21316k.write(44);
            } else if (B5 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            z();
            this.f21317l[this.f21318m - 1] = 4;
            C(this.f21322q);
            this.f21322q = null;
        }
    }

    public final void a() {
        int B5 = B();
        if (B5 != 1) {
            Writer writer = this.f21316k;
            if (B5 != 2) {
                if (B5 != 4) {
                    if (B5 != 6) {
                        if (B5 == 7) {
                            if (!this.f21320o) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    this.f21317l[this.f21318m - 1] = 7;
                    return;
                }
                writer.append((CharSequence) this.f21319n);
                this.f21317l[this.f21318m - 1] = 5;
                return;
            }
            writer.append(',');
            z();
            return;
        }
        this.f21317l[this.f21318m - 1] = 2;
        z();
    }

    public void c() {
        I();
        a();
        int i6 = this.f21318m;
        int[] iArr = this.f21317l;
        if (i6 == iArr.length) {
            this.f21317l = Arrays.copyOf(iArr, i6 * 2);
        }
        int[] iArr2 = this.f21317l;
        int i7 = this.f21318m;
        this.f21318m = i7 + 1;
        iArr2[i7] = 1;
        this.f21316k.write(91);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f21316k.close();
        int i6 = this.f21318m;
        if (i6 <= 1 && (i6 != 1 || this.f21317l[i6 - 1] == 7)) {
            this.f21318m = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f21318m != 0) {
            this.f21316k.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public void g() {
        I();
        a();
        int i6 = this.f21318m;
        int[] iArr = this.f21317l;
        if (i6 == iArr.length) {
            this.f21317l = Arrays.copyOf(iArr, i6 * 2);
        }
        int[] iArr2 = this.f21317l;
        int i7 = this.f21318m;
        this.f21318m = i7 + 1;
        iArr2[i7] = 3;
        this.f21316k.write(123);
    }

    public final void j(int i6, int i7, char c6) {
        int B5 = B();
        if (B5 != i7 && B5 != i6) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f21322q == null) {
            this.f21318m--;
            if (B5 == i7) {
                z();
            }
            this.f21316k.write(c6);
            return;
        }
        throw new IllegalStateException("Dangling name: " + this.f21322q);
    }

    public void l() {
        j(1, 2, ']');
    }

    public void p() {
        j(3, 5, '}');
    }

    public void y(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f21322q == null) {
            if (this.f21318m != 0) {
                this.f21322q = str;
                return;
            }
            throw new IllegalStateException("JsonWriter is closed.");
        }
        throw new IllegalStateException();
    }

    public final void z() {
    }
}
