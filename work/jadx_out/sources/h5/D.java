package h5;

import java.lang.reflect.Method;
import java.util.Objects;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class D extends U {

    /* renamed from: b, reason: collision with root package name */
    public final Method f21703b;

    /* renamed from: c, reason: collision with root package name */
    public final int f21704c;

    /* renamed from: d, reason: collision with root package name */
    public final String f21705d;
    public final C1797a e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f21706f;

    public D(Method method, int i6, String str, boolean z5) {
        C1797a c1797a = C1797a.f21770l;
        this.f21703b = method;
        this.f21704c = i6;
        Objects.requireNonNull(str, "name == null");
        this.f21705d = str;
        this.e = c1797a;
        this.f21706f = z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea  */
    /* JADX WARN: Type inference failed for: r2v10, types: [d5.f] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r7v2, types: [d5.f, java.lang.Object] */
    @Override // h5.U
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(J j6, Object obj) {
        String str;
        String replace;
        String str2 = this.f21705d;
        if (obj != null) {
            this.e.getClass();
            String obj2 = obj.toString();
            if (j6.f21717c != null) {
                int length = obj2.length();
                int i6 = 0;
                while (i6 < length) {
                    int codePointAt = obj2.codePointAt(i6);
                    boolean z5 = this.f21706f;
                    int i7 = 47;
                    int i8 = -1;
                    if (codePointAt >= 32 && codePointAt < 127 && " \"<>^`{}|\\?#".indexOf(codePointAt) == -1 && (z5 || (codePointAt != 47 && codePointAt != 37))) {
                        i6 += Character.charCount(codePointAt);
                    } else {
                        ?? obj3 = new Object();
                        obj3.S(obj2, 0, i6);
                        ?? r22 = 0;
                        while (i6 < length) {
                            int codePointAt2 = obj2.codePointAt(i6);
                            if (!z5 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                                if (codePointAt2 >= 32 && codePointAt2 < 127 && " \"<>^`{}|\\?#".indexOf(codePointAt2) == i8 && (z5 || (codePointAt2 != i7 && codePointAt2 != 37))) {
                                    obj3.T(codePointAt2);
                                } else {
                                    if (r22 == 0) {
                                        r22 = new Object();
                                    }
                                    r22.T(codePointAt2);
                                    while (!r22.z()) {
                                        byte C2 = r22.C();
                                        obj3.O(37);
                                        char[] cArr = J.f21713l;
                                        obj3.O(cArr[((C2 & 255) >> 4) & 15]);
                                        obj3.O(cArr[C2 & 15]);
                                    }
                                }
                            }
                            i6 += Character.charCount(codePointAt2);
                            i7 = 47;
                            i8 = -1;
                            r22 = r22;
                        }
                        str = obj3.I();
                        replace = j6.f21717c.replace("{" + str2 + "}", str);
                        if (J.f21714m.matcher(replace).matches()) {
                            j6.f21717c = replace;
                            return;
                        }
                        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(obj2));
                    }
                }
                str = obj2;
                replace = j6.f21717c.replace("{" + str2 + "}", str);
                if (J.f21714m.matcher(replace).matches()) {
                }
            } else {
                throw new AssertionError();
            }
        } else {
            throw U.k(this.f21703b, this.f21704c, AbstractC1854a.o("Path parameter \"", str2, "\" value must not be null."), new Object[0]);
        }
    }
}
