package T4;

import java.io.Serializable;

/* renamed from: T4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0128i {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3413a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3414b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3415c;

    /* renamed from: d, reason: collision with root package name */
    public Serializable f3416d;

    public C0128i(boolean z5) {
        this.f3413a = z5;
    }

    public void a(C0127h... c0127hArr) {
        if (this.f3413a) {
            String[] strArr = new String[c0127hArr.length];
            for (int i6 = 0; i6 < c0127hArr.length; i6++) {
                strArr[i6] = c0127hArr[i6].f3412a;
            }
            b(strArr);
            return;
        }
        throw new IllegalStateException("no cipher suites for cleartext connections");
    }

    public void b(String... strArr) {
        if (this.f3413a) {
            if (strArr.length != 0) {
                this.f3415c = (String[]) strArr.clone();
                return;
            }
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        throw new IllegalStateException("no cipher suites for cleartext connections");
    }

    public void c(L... lArr) {
        if (this.f3413a) {
            String[] strArr = new String[lArr.length];
            for (int i6 = 0; i6 < lArr.length; i6++) {
                strArr[i6] = lArr[i6].f3368k;
            }
            d(strArr);
            return;
        }
        throw new IllegalStateException("no TLS versions for cleartext connections");
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String[], java.io.Serializable] */
    public void d(String... strArr) {
        if (this.f3413a) {
            if (strArr.length != 0) {
                this.f3416d = (String[]) strArr.clone();
                return;
            }
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        throw new IllegalStateException("no TLS versions for cleartext connections");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String[], java.io.Serializable] */
    public C0128i(C0129j c0129j) {
        this.f3413a = c0129j.f3418a;
        this.f3415c = c0129j.f3420c;
        this.f3416d = c0129j.f3421d;
        this.f3414b = c0129j.f3419b;
    }
}
