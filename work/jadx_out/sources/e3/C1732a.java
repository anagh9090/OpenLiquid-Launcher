package e3;

import com.bumptech.glide.manager.d;
import com.google.android.gms.internal.ads.Up;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* renamed from: e3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1732a implements Closeable, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final Reader f21298k;

    /* renamed from: s, reason: collision with root package name */
    public long f21306s;

    /* renamed from: t, reason: collision with root package name */
    public int f21307t;

    /* renamed from: u, reason: collision with root package name */
    public String f21308u;

    /* renamed from: v, reason: collision with root package name */
    public int[] f21309v;

    /* renamed from: x, reason: collision with root package name */
    public String[] f21311x;

    /* renamed from: y, reason: collision with root package name */
    public int[] f21312y;

    /* renamed from: l, reason: collision with root package name */
    public boolean f21299l = false;

    /* renamed from: m, reason: collision with root package name */
    public final char[] f21300m = new char[1024];

    /* renamed from: n, reason: collision with root package name */
    public int f21301n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f21302o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f21303p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f21304q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f21305r = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f21310w = 1;

    static {
        d.f6851l = new d(9);
    }

    public C1732a(Reader reader) {
        int[] iArr = new int[32];
        this.f21309v = iArr;
        iArr[0] = 6;
        this.f21311x = new String[32];
        this.f21312y = new int[32];
        this.f21298k = reader;
    }

    public final boolean A() {
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 != 2 && i6 != 4 && i6 != 17) {
            return true;
        }
        return false;
    }

    public final boolean B(char c6) {
        if (c6 != '\t' && c6 != '\n' && c6 != '\f' && c6 != '\r' && c6 != ' ') {
            if (c6 != '#') {
                if (c6 != ',') {
                    if (c6 != '/' && c6 != '=') {
                        if (c6 != '{' && c6 != '}' && c6 != ':') {
                            if (c6 != ';') {
                                switch (c6) {
                                    case '[':
                                    case ']':
                                        return false;
                                    case '\\':
                                        break;
                                    default:
                                        return true;
                                }
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
            g();
            return false;
        }
        return false;
    }

    public final String C() {
        StringBuilder r5 = Up.r(" at line ", this.f21303p + 1, " column ", (this.f21301n - this.f21304q) + 1, " path ");
        r5.append(z(false));
        return r5.toString();
    }

    public final boolean D() {
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 == 5) {
            this.f21305r = 0;
            int[] iArr = this.f21312y;
            int i7 = this.f21310w - 1;
            iArr[i7] = iArr[i7] + 1;
            return true;
        }
        if (i6 == 6) {
            this.f21305r = 0;
            int[] iArr2 = this.f21312y;
            int i8 = this.f21310w - 1;
            iArr2[i8] = iArr2[i8] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + Up.v(N()) + C());
    }

    public final double E() {
        char c6;
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 == 15) {
            this.f21305r = 0;
            int[] iArr = this.f21312y;
            int i7 = this.f21310w - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f21306s;
        }
        if (i6 == 16) {
            this.f21308u = new String(this.f21300m, this.f21301n, this.f21307t);
            this.f21301n += this.f21307t;
        } else if (i6 != 8 && i6 != 9) {
            if (i6 == 10) {
                this.f21308u = M();
            } else if (i6 != 11) {
                throw new IllegalStateException("Expected a double but was " + Up.v(N()) + C());
            }
        } else {
            if (i6 == 8) {
                c6 = '\'';
            } else {
                c6 = '\"';
            }
            this.f21308u = K(c6);
        }
        this.f21305r = 11;
        double parseDouble = Double.parseDouble(this.f21308u);
        if (!this.f21299l && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new IOException("JSON forbids NaN and infinities: " + parseDouble + C());
        }
        this.f21308u = null;
        this.f21305r = 0;
        int[] iArr2 = this.f21312y;
        int i8 = this.f21310w - 1;
        iArr2[i8] = iArr2[i8] + 1;
        return parseDouble;
    }

    public final int F() {
        char c6;
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 == 15) {
            long j6 = this.f21306s;
            int i7 = (int) j6;
            if (j6 == i7) {
                this.f21305r = 0;
                int[] iArr = this.f21312y;
                int i8 = this.f21310w - 1;
                iArr[i8] = iArr[i8] + 1;
                return i7;
            }
            throw new NumberFormatException("Expected an int but was " + this.f21306s + C());
        }
        if (i6 == 16) {
            this.f21308u = new String(this.f21300m, this.f21301n, this.f21307t);
            this.f21301n += this.f21307t;
        } else {
            if (i6 != 8 && i6 != 9 && i6 != 10) {
                throw new IllegalStateException("Expected an int but was " + Up.v(N()) + C());
            }
            if (i6 == 10) {
                this.f21308u = M();
            } else {
                if (i6 == 8) {
                    c6 = '\'';
                } else {
                    c6 = '\"';
                }
                this.f21308u = K(c6);
            }
            try {
                int parseInt = Integer.parseInt(this.f21308u);
                this.f21305r = 0;
                int[] iArr2 = this.f21312y;
                int i9 = this.f21310w - 1;
                iArr2[i9] = iArr2[i9] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f21305r = 11;
        double parseDouble = Double.parseDouble(this.f21308u);
        int i10 = (int) parseDouble;
        if (i10 == parseDouble) {
            this.f21308u = null;
            this.f21305r = 0;
            int[] iArr3 = this.f21312y;
            int i11 = this.f21310w - 1;
            iArr3[i11] = iArr3[i11] + 1;
            return i10;
        }
        throw new NumberFormatException("Expected an int but was " + this.f21308u + C());
    }

    public final long G() {
        char c6;
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 == 15) {
            this.f21305r = 0;
            int[] iArr = this.f21312y;
            int i7 = this.f21310w - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f21306s;
        }
        if (i6 == 16) {
            this.f21308u = new String(this.f21300m, this.f21301n, this.f21307t);
            this.f21301n += this.f21307t;
        } else {
            if (i6 != 8 && i6 != 9 && i6 != 10) {
                throw new IllegalStateException("Expected a long but was " + Up.v(N()) + C());
            }
            if (i6 == 10) {
                this.f21308u = M();
            } else {
                if (i6 == 8) {
                    c6 = '\'';
                } else {
                    c6 = '\"';
                }
                this.f21308u = K(c6);
            }
            try {
                long parseLong = Long.parseLong(this.f21308u);
                this.f21305r = 0;
                int[] iArr2 = this.f21312y;
                int i8 = this.f21310w - 1;
                iArr2[i8] = iArr2[i8] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.f21305r = 11;
        double parseDouble = Double.parseDouble(this.f21308u);
        long j6 = (long) parseDouble;
        if (j6 == parseDouble) {
            this.f21308u = null;
            this.f21305r = 0;
            int[] iArr3 = this.f21312y;
            int i9 = this.f21310w - 1;
            iArr3[i9] = iArr3[i9] + 1;
            return j6;
        }
        throw new NumberFormatException("Expected a long but was " + this.f21308u + C());
    }

    public final String H() {
        String K5;
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 == 14) {
            K5 = M();
        } else if (i6 == 12) {
            K5 = K('\'');
        } else if (i6 == 13) {
            K5 = K('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + Up.v(N()) + C());
        }
        this.f21305r = 0;
        this.f21311x[this.f21310w - 1] = K5;
        return K5;
    }

    public final int I(boolean z5) {
        char c6;
        int i6 = this.f21301n;
        int i7 = this.f21302o;
        while (true) {
            if (i6 == i7) {
                this.f21301n = i6;
                if (!y(1)) {
                    if (!z5) {
                        return -1;
                    }
                    throw new EOFException("End of input" + C());
                }
                i6 = this.f21301n;
                i7 = this.f21302o;
            }
            int i8 = i6 + 1;
            char[] cArr = this.f21300m;
            c6 = cArr[i6];
            if (c6 == '\n') {
                this.f21303p++;
                this.f21304q = i8;
            } else if (c6 != ' ' && c6 != '\r' && c6 != '\t') {
                if (c6 == '/') {
                    this.f21301n = i8;
                    if (i8 == i7) {
                        this.f21301n = i6;
                        boolean y5 = y(2);
                        this.f21301n++;
                        if (!y5) {
                            break;
                        }
                    }
                    g();
                    int i9 = this.f21301n;
                    char c7 = cArr[i9];
                    if (c7 != '*') {
                        if (c7 != '/') {
                            break;
                        }
                        this.f21301n = i9 + 1;
                        R();
                        i6 = this.f21301n;
                        i7 = this.f21302o;
                    } else {
                        this.f21301n = i9 + 1;
                        while (true) {
                            if (this.f21301n + 2 > this.f21302o && !y(2)) {
                                U("Unterminated comment");
                                throw null;
                            }
                            int i10 = this.f21301n;
                            if (cArr[i10] == '\n') {
                                this.f21303p++;
                                this.f21304q = i10 + 1;
                            } else {
                                for (int i11 = 0; i11 < 2; i11++) {
                                    if (cArr[this.f21301n + i11] != "*/".charAt(i11)) {
                                        break;
                                    }
                                }
                                i6 = this.f21301n + 2;
                                i7 = this.f21302o;
                                break;
                            }
                            this.f21301n++;
                        }
                    }
                } else if (c6 == '#') {
                    this.f21301n = i8;
                    g();
                    R();
                    i6 = this.f21301n;
                    i7 = this.f21302o;
                } else {
                    this.f21301n = i8;
                    return c6;
                }
            }
            i6 = i8;
        }
        return c6;
    }

    public final void J() {
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 == 7) {
            this.f21305r = 0;
            int[] iArr = this.f21312y;
            int i7 = this.f21310w - 1;
            iArr[i7] = iArr[i7] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + Up.v(N()) + C());
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r10.f21301n = r8;
        r8 = r8 - r3;
        r2 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r8 * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        r1.append(r5, r3, r2 - r3);
        r10.f21301n = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String K(char c6) {
        char[] cArr;
        int i6;
        StringBuilder sb = null;
        do {
            int i7 = this.f21301n;
            int i8 = this.f21302o;
            while (true) {
                int i9 = i8;
                int i10 = i7;
                while (true) {
                    cArr = this.f21300m;
                    if (i7 >= i9) {
                        break;
                    }
                    int i11 = i7 + 1;
                    char c7 = cArr[i7];
                    if (c7 == c6) {
                        this.f21301n = i11;
                        int i12 = (i11 - i10) - 1;
                        if (sb == null) {
                            return new String(cArr, i10, i12);
                        }
                        sb.append(cArr, i10, i12);
                        return sb.toString();
                    }
                    if (c7 == '\\') {
                        break;
                    }
                    if (c7 == '\n') {
                        this.f21303p++;
                        this.f21304q = i11;
                    }
                    i7 = i11;
                }
                sb.append(cArr, i10, i6);
                sb.append(P());
                i7 = this.f21301n;
                i8 = this.f21302o;
            }
        } while (y(1));
        U("Unterminated string");
        throw null;
    }

    public final String L() {
        String str;
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 == 10) {
            str = M();
        } else if (i6 == 8) {
            str = K('\'');
        } else if (i6 == 9) {
            str = K('\"');
        } else if (i6 == 11) {
            str = this.f21308u;
            this.f21308u = null;
        } else if (i6 == 15) {
            str = Long.toString(this.f21306s);
        } else if (i6 == 16) {
            str = new String(this.f21300m, this.f21301n, this.f21307t);
            this.f21301n += this.f21307t;
        } else {
            throw new IllegalStateException("Expected a string but was " + Up.v(N()) + C());
        }
        this.f21305r = 0;
        int[] iArr = this.f21312y;
        int i7 = this.f21310w - 1;
        iArr[i7] = iArr[i7] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        g();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String M() {
        char[] cArr;
        String sb;
        StringBuilder sb2 = null;
        int i6 = 0;
        do {
            int i7 = 0;
            while (true) {
                int i8 = this.f21301n;
                int i9 = i8 + i7;
                int i10 = this.f21302o;
                cArr = this.f21300m;
                if (i9 < i10) {
                    char c6 = cArr[i8 + i7];
                    if (c6 != '\t' && c6 != '\n' && c6 != '\f' && c6 != '\r' && c6 != ' ') {
                        if (c6 != '#') {
                            if (c6 != ',') {
                                if (c6 != '/' && c6 != '=') {
                                    if (c6 != '{' && c6 != '}' && c6 != ':') {
                                        if (c6 != ';') {
                                            switch (c6) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i7++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i7 < cArr.length) {
                    if (y(i7 + 1)) {
                    }
                } else {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i7, 16));
                    }
                    sb2.append(cArr, this.f21301n, i7);
                    this.f21301n += i7;
                }
            }
            i6 = i7;
            if (sb2 != null) {
                sb = new String(cArr, this.f21301n, i6);
            } else {
                sb2.append(cArr, this.f21301n, i6);
                sb = sb2.toString();
            }
            this.f21301n += i6;
            return sb;
        } while (y(1));
        if (sb2 != null) {
        }
        this.f21301n += i6;
        return sb;
    }

    public final int N() {
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        switch (i6) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final void O(int i6) {
        int i7 = this.f21310w;
        int[] iArr = this.f21309v;
        if (i7 == iArr.length) {
            int i8 = i7 * 2;
            this.f21309v = Arrays.copyOf(iArr, i8);
            this.f21312y = Arrays.copyOf(this.f21312y, i8);
            this.f21311x = (String[]) Arrays.copyOf(this.f21311x, i8);
        }
        int[] iArr2 = this.f21309v;
        int i9 = this.f21310w;
        this.f21310w = i9 + 1;
        iArr2[i9] = i6;
    }

    public final char P() {
        int i6;
        if (this.f21301n == this.f21302o && !y(1)) {
            U("Unterminated escape sequence");
            throw null;
        }
        int i7 = this.f21301n;
        int i8 = i7 + 1;
        this.f21301n = i8;
        char[] cArr = this.f21300m;
        char c6 = cArr[i7];
        if (c6 != '\n') {
            if (c6 != '\"' && c6 != '\'' && c6 != '/' && c6 != '\\') {
                if (c6 != 'b') {
                    if (c6 != 'f') {
                        if (c6 == 'n') {
                            return '\n';
                        }
                        if (c6 != 'r') {
                            if (c6 != 't') {
                                if (c6 == 'u') {
                                    if (i7 + 5 > this.f21302o && !y(4)) {
                                        U("Unterminated escape sequence");
                                        throw null;
                                    }
                                    int i9 = this.f21301n;
                                    int i10 = i9 + 4;
                                    char c7 = 0;
                                    while (i9 < i10) {
                                        char c8 = cArr[i9];
                                        char c9 = (char) (c7 << 4);
                                        if (c8 >= '0' && c8 <= '9') {
                                            i6 = c8 - '0';
                                        } else if (c8 >= 'a' && c8 <= 'f') {
                                            i6 = c8 - 'W';
                                        } else if (c8 >= 'A' && c8 <= 'F') {
                                            i6 = c8 - '7';
                                        } else {
                                            throw new NumberFormatException("\\u".concat(new String(cArr, this.f21301n, 4)));
                                        }
                                        c7 = (char) (i6 + c9);
                                        i9++;
                                    }
                                    this.f21301n += 4;
                                    return c7;
                                }
                                U("Invalid escape sequence");
                                throw null;
                            }
                            return '\t';
                        }
                        return '\r';
                    }
                    return '\f';
                }
                return '\b';
            }
            return c6;
        }
        this.f21303p++;
        this.f21304q = i8;
        return c6;
    }

    public final void Q(char c6) {
        do {
            int i6 = this.f21301n;
            int i7 = this.f21302o;
            while (i6 < i7) {
                int i8 = i6 + 1;
                char c7 = this.f21300m[i6];
                if (c7 == c6) {
                    this.f21301n = i8;
                    return;
                }
                if (c7 == '\\') {
                    this.f21301n = i8;
                    P();
                    i6 = this.f21301n;
                    i7 = this.f21302o;
                } else {
                    if (c7 == '\n') {
                        this.f21303p++;
                        this.f21304q = i8;
                    }
                    i6 = i8;
                }
            }
            this.f21301n = i6;
        } while (y(1));
        U("Unterminated string");
        throw null;
    }

    public final void R() {
        char c6;
        do {
            if (this.f21301n < this.f21302o || y(1)) {
                int i6 = this.f21301n;
                int i7 = i6 + 1;
                this.f21301n = i7;
                c6 = this.f21300m[i6];
                if (c6 == '\n') {
                    this.f21303p++;
                    this.f21304q = i7;
                    return;
                }
            } else {
                return;
            }
        } while (c6 != '\r');
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.RegionMaker.calcSwitchOut(RegionMaker.java:923)
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:797)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:157)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:411)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:201)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:242)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    public final void S() {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f21301n
            int r2 = r1 + r0
            int r3 = r4.f21302o
            if (r2 >= r3) goto L51
            char[] r2 = r4.f21300m
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.g()
        L4b:
            int r1 = r4.f21301n
            int r1 = r1 + r0
            r4.f21301n = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f21301n = r1
            r0 = 1
            boolean r0 = r4.y(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.C1732a.S():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0011. Please report as an issue. */
    public final void T() {
        int i6 = 0;
        do {
            int i7 = this.f21305r;
            if (i7 == 0) {
                i7 = j();
            }
            switch (i7) {
                case 1:
                    O(3);
                    i6++;
                    this.f21305r = 0;
                    break;
                case 2:
                    if (i6 == 0) {
                        this.f21311x[this.f21310w - 1] = null;
                    }
                    this.f21310w--;
                    i6--;
                    this.f21305r = 0;
                    break;
                case 3:
                    O(1);
                    i6++;
                    this.f21305r = 0;
                    break;
                case 4:
                    this.f21310w--;
                    i6--;
                    this.f21305r = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f21305r = 0;
                    break;
                case 8:
                    Q('\'');
                    this.f21305r = 0;
                    break;
                case 9:
                    Q('\"');
                    this.f21305r = 0;
                    break;
                case 10:
                    S();
                    this.f21305r = 0;
                    break;
                case 12:
                    Q('\'');
                    if (i6 == 0) {
                        this.f21311x[this.f21310w - 1] = "<skipped>";
                    }
                    this.f21305r = 0;
                    break;
                case 13:
                    Q('\"');
                    if (i6 == 0) {
                        this.f21311x[this.f21310w - 1] = "<skipped>";
                    }
                    this.f21305r = 0;
                    break;
                case 14:
                    S();
                    if (i6 == 0) {
                        this.f21311x[this.f21310w - 1] = "<skipped>";
                    }
                    this.f21305r = 0;
                    break;
                case 16:
                    this.f21301n += this.f21307t;
                    this.f21305r = 0;
                    break;
                case 17:
                    return;
            }
        } while (i6 > 0);
        int[] iArr = this.f21312y;
        int i8 = this.f21310w - 1;
        iArr[i8] = iArr[i8] + 1;
    }

    public final void U(String str) {
        throw new IOException(str + C());
    }

    public final void a() {
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 == 3) {
            O(1);
            this.f21312y[this.f21310w - 1] = 0;
            this.f21305r = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + Up.v(N()) + C());
        }
    }

    public final void c() {
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 == 1) {
            O(3);
            this.f21305r = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + Up.v(N()) + C());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f21305r = 0;
        this.f21309v[0] = 8;
        this.f21310w = 1;
        this.f21298k.close();
    }

    public final void g() {
        if (this.f21299l) {
            return;
        }
        U("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x020e, code lost:
    
        if (B(r7) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x019f, code lost:
    
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0211, code lost:
    
        if (r11 != 2) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0213, code lost:
    
        if (r14 == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0219, code lost:
    
        if (r1 != Long.MIN_VALUE) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x021b, code lost:
    
        if (r17 == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0222, code lost:
    
        if (r1 != 0) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0224, code lost:
    
        if (r17 != false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0226, code lost:
    
        if (r17 == false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0229, code lost:
    
        r1 = -r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x022a, code lost:
    
        r25.f21306s = r1;
        r25.f21301n += r13;
        r10 = 15;
        r25.f21305r = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x021e, code lost:
    
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0236, code lost:
    
        if (r11 == r8) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0239, code lost:
    
        if (r11 == 4) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x023c, code lost:
    
        if (r11 != 7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x023e, code lost:
    
        r25.f21307t = r13;
        r10 = 16;
        r25.f21305r = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0266 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int j() {
        int I5;
        int I6;
        String str;
        String str2;
        int i6;
        char c6;
        boolean z5;
        int i7;
        int[] iArr = this.f21309v;
        int i8 = this.f21310w - 1;
        int i9 = iArr[i8];
        char[] cArr = this.f21300m;
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int I7 = I(true);
            if (I7 != 44) {
                if (I7 != 59) {
                    if (I7 == 93) {
                        this.f21305r = 4;
                        return 4;
                    }
                    U("Unterminated array");
                    throw null;
                }
                g();
            }
        } else if (i9 != 3 && i9 != 5) {
            if (i9 == 4) {
                iArr[i8] = 5;
                int I8 = I(true);
                if (I8 != 58) {
                    if (I8 == 61) {
                        g();
                        if (this.f21301n < this.f21302o || y(1)) {
                            int i10 = this.f21301n;
                            if (cArr[i10] == '>') {
                                this.f21301n = i10 + 1;
                            }
                        }
                    } else {
                        U("Expected ':'");
                        throw null;
                    }
                }
            } else if (i9 == 6) {
                if (this.f21299l) {
                    I(true);
                    int i11 = this.f21301n;
                    this.f21301n = i11 - 1;
                    if (i11 + 4 <= this.f21302o || y(5)) {
                        int i12 = this.f21301n;
                        if (cArr[i12] == ')' && cArr[i12 + 1] == ']' && cArr[i12 + 2] == '}' && cArr[i12 + 3] == '\'' && cArr[i12 + 4] == '\n') {
                            this.f21301n = i12 + 5;
                        }
                    }
                }
                this.f21309v[this.f21310w - 1] = 7;
            } else {
                if (i9 == 7) {
                    if (I(false) == -1) {
                        this.f21305r = 17;
                        return 17;
                    }
                    g();
                    this.f21301n--;
                } else if (i9 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                I6 = I(true);
                if (I6 == 34) {
                    if (I6 != 39) {
                        if (I6 != 44 && I6 != 59) {
                            if (I6 != 91) {
                                if (I6 != 93) {
                                    if (I6 != 123) {
                                        int i13 = this.f21301n - 1;
                                        this.f21301n = i13;
                                        char c7 = cArr[i13];
                                        if (c7 != 't' && c7 != 'T') {
                                            if (c7 != 'f' && c7 != 'F') {
                                                if (c7 == 'n' || c7 == 'N') {
                                                    str = "null";
                                                    str2 = "NULL";
                                                    i6 = 7;
                                                }
                                                i6 = 0;
                                                if (i6 == 0) {
                                                    return i6;
                                                }
                                                int i14 = this.f21301n;
                                                int i15 = this.f21302o;
                                                int i16 = i14;
                                                long j6 = 0;
                                                char c8 = 0;
                                                int i17 = 0;
                                                boolean z6 = true;
                                                boolean z7 = false;
                                                while (true) {
                                                    if (i16 + i17 == i15) {
                                                        if (i17 == cArr.length) {
                                                            break;
                                                        }
                                                        if (!y(i17 + 1)) {
                                                            break;
                                                        }
                                                        i16 = this.f21301n;
                                                        i15 = this.f21302o;
                                                    }
                                                    char c9 = cArr[i16 + i17];
                                                    if (c9 != '+') {
                                                        if (c9 != 'E' && c9 != 'e') {
                                                            if (c9 != '-') {
                                                                if (c9 != '.') {
                                                                    if (c9 < '0' || c9 > '9') {
                                                                        break;
                                                                    }
                                                                    if (c8 != 1 && c8 != 0) {
                                                                        if (c8 == 2) {
                                                                            if (j6 == 0) {
                                                                                break;
                                                                            }
                                                                            long j7 = (10 * j6) - (c9 - '0');
                                                                            if (j6 <= -922337203685477580L && (j6 != -922337203685477580L || j7 >= j6)) {
                                                                                z5 = false;
                                                                            } else {
                                                                                z5 = true;
                                                                            }
                                                                            z6 &= z5;
                                                                            j6 = j7;
                                                                        } else if (c8 == 3) {
                                                                            c8 = 4;
                                                                        } else if (c8 == 5 || c8 == 6) {
                                                                            c8 = 7;
                                                                        }
                                                                    } else {
                                                                        j6 = -(c9 - '0');
                                                                        c8 = 2;
                                                                    }
                                                                    i17++;
                                                                } else {
                                                                    if (c8 != 2) {
                                                                        break;
                                                                    }
                                                                    c8 = 3;
                                                                    i17++;
                                                                }
                                                            } else if (c8 == 0) {
                                                                c8 = 1;
                                                                z7 = true;
                                                                i17++;
                                                            } else {
                                                                if (c8 != 5) {
                                                                    break;
                                                                }
                                                                c8 = 6;
                                                                i17++;
                                                            }
                                                        } else {
                                                            if (c8 != 2 && c8 != 4) {
                                                                break;
                                                            }
                                                            c8 = 5;
                                                            i17++;
                                                        }
                                                        if (i7 == 0) {
                                                            return i7;
                                                        }
                                                        if (B(cArr[this.f21301n])) {
                                                            g();
                                                            this.f21305r = 10;
                                                            return 10;
                                                        }
                                                        U("Expected value");
                                                        throw null;
                                                    }
                                                    if (c8 != 5) {
                                                        break;
                                                    }
                                                    c8 = 6;
                                                    i17++;
                                                }
                                                i7 = 0;
                                                if (i7 == 0) {
                                                }
                                            } else {
                                                str = "false";
                                                str2 = "FALSE";
                                                i6 = 6;
                                            }
                                        } else {
                                            str = "true";
                                            str2 = "TRUE";
                                            i6 = 5;
                                        }
                                        int length = str.length();
                                        int i18 = 1;
                                        while (true) {
                                            if (i18 < length) {
                                                if ((this.f21301n + i18 >= this.f21302o && !y(i18 + 1)) || ((c6 = cArr[this.f21301n + i18]) != str.charAt(i18) && c6 != str2.charAt(i18))) {
                                                    break;
                                                }
                                                i18++;
                                            } else if ((this.f21301n + length >= this.f21302o && !y(length + 1)) || !B(cArr[this.f21301n + length])) {
                                                this.f21301n += length;
                                                this.f21305r = i6;
                                            }
                                        }
                                        i6 = 0;
                                        if (i6 == 0) {
                                        }
                                    } else {
                                        this.f21305r = 1;
                                        return 1;
                                    }
                                } else if (i9 == 1) {
                                    this.f21305r = 4;
                                    return 4;
                                }
                            } else {
                                this.f21305r = 3;
                                return 3;
                            }
                        }
                        if (i9 != 1 && i9 != 2) {
                            U("Unexpected value");
                            throw null;
                        }
                        g();
                        this.f21301n--;
                        this.f21305r = 7;
                        return 7;
                    }
                    g();
                    this.f21305r = 8;
                    return 8;
                }
                this.f21305r = 9;
                return 9;
            }
        } else {
            iArr[i8] = 4;
            if (i9 == 5 && (I5 = I(true)) != 44) {
                if (I5 != 59) {
                    if (I5 == 125) {
                        this.f21305r = 2;
                        return 2;
                    }
                    U("Unterminated object");
                    throw null;
                }
                g();
            }
            int I9 = I(true);
            if (I9 != 34) {
                if (I9 != 39) {
                    if (I9 != 125) {
                        g();
                        this.f21301n--;
                        if (B((char) I9)) {
                            this.f21305r = 14;
                            return 14;
                        }
                        U("Expected name");
                        throw null;
                    }
                    if (i9 != 5) {
                        this.f21305r = 2;
                        return 2;
                    }
                    U("Expected name");
                    throw null;
                }
                g();
                this.f21305r = 12;
                return 12;
            }
            this.f21305r = 13;
            return 13;
        }
        I6 = I(true);
        if (I6 == 34) {
        }
    }

    public final void l() {
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 == 4) {
            int i7 = this.f21310w;
            this.f21310w = i7 - 1;
            int[] iArr = this.f21312y;
            int i8 = i7 - 2;
            iArr[i8] = iArr[i8] + 1;
            this.f21305r = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + Up.v(N()) + C());
    }

    public final void p() {
        int i6 = this.f21305r;
        if (i6 == 0) {
            i6 = j();
        }
        if (i6 == 2) {
            int i7 = this.f21310w;
            int i8 = i7 - 1;
            this.f21310w = i8;
            this.f21311x[i8] = null;
            int[] iArr = this.f21312y;
            int i9 = i7 - 2;
            iArr[i9] = iArr[i9] + 1;
            this.f21305r = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + Up.v(N()) + C());
    }

    public final String toString() {
        return C1732a.class.getSimpleName() + C();
    }

    public final boolean y(int i6) {
        int i7;
        int i8;
        int i9 = this.f21304q;
        int i10 = this.f21301n;
        this.f21304q = i9 - i10;
        int i11 = this.f21302o;
        char[] cArr = this.f21300m;
        if (i11 != i10) {
            int i12 = i11 - i10;
            this.f21302o = i12;
            System.arraycopy(cArr, i10, cArr, 0, i12);
        } else {
            this.f21302o = 0;
        }
        this.f21301n = 0;
        do {
            int i13 = this.f21302o;
            int read = this.f21298k.read(cArr, i13, cArr.length - i13);
            if (read == -1) {
                return false;
            }
            i7 = this.f21302o + read;
            this.f21302o = i7;
            if (this.f21303p == 0 && (i8 = this.f21304q) == 0 && i7 > 0 && cArr[0] == 65279) {
                this.f21301n++;
                this.f21304q = i8 + 1;
                i6++;
            }
        } while (i7 < i6);
        return true;
    }

    public final String z(boolean z5) {
        StringBuilder sb = new StringBuilder("$");
        int i6 = 0;
        while (true) {
            int i7 = this.f21310w;
            if (i6 < i7) {
                int i8 = this.f21309v[i6];
                if (i8 != 1 && i8 != 2) {
                    if (i8 == 3 || i8 == 4 || i8 == 5) {
                        sb.append('.');
                        String str = this.f21311x[i6];
                        if (str != null) {
                            sb.append(str);
                        }
                    }
                } else {
                    int i9 = this.f21312y[i6];
                    if (z5 && i9 > 0 && i6 == i7 - 1) {
                        i9--;
                    }
                    sb.append('[');
                    sb.append(i9);
                    sb.append(']');
                }
                i6++;
            } else {
                return sb.toString();
            }
        }
    }
}
