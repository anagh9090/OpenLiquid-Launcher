package T4;

import java.util.concurrent.TimeUnit;

/* renamed from: T4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0123d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3382a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3383b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3384c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3385d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f3386f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final int f3387h;

    /* renamed from: i, reason: collision with root package name */
    public final int f3388i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f3389j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f3390k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f3391l;

    /* renamed from: m, reason: collision with root package name */
    public String f3392m;

    static {
        C0122c c0122c = new C0122c();
        c0122c.f3379a = true;
        new C0123d(c0122c);
        C0122c c0122c2 = new C0122c();
        c0122c2.f3381c = true;
        int i6 = Integer.MAX_VALUE;
        long seconds = TimeUnit.SECONDS.toSeconds(Integer.MAX_VALUE);
        if (seconds <= 2147483647L) {
            i6 = (int) seconds;
        }
        c0122c2.f3380b = i6;
        new C0123d(c0122c2);
    }

    public C0123d(boolean z5, boolean z6, int i6, int i7, boolean z7, boolean z8, boolean z9, int i8, int i9, boolean z10, boolean z11, boolean z12, String str) {
        this.f3382a = z5;
        this.f3383b = z6;
        this.f3384c = i6;
        this.f3385d = i7;
        this.e = z7;
        this.f3386f = z8;
        this.g = z9;
        this.f3387h = i8;
        this.f3388i = i9;
        this.f3389j = z10;
        this.f3390k = z11;
        this.f3391l = z12;
        this.f3392m = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0123d a(p pVar) {
        String str;
        int i6;
        int i7;
        String str2;
        char charAt;
        p pVar2 = pVar;
        int g = pVar2.g();
        int i8 = 0;
        boolean z5 = true;
        String str3 = null;
        boolean z6 = false;
        boolean z7 = false;
        int i9 = -1;
        int i10 = -1;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        int i11 = -1;
        int i12 = -1;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (i8 < g) {
            String d6 = pVar2.d(i8);
            String h6 = pVar2.h(i8);
            if (d6.equalsIgnoreCase("Cache-Control")) {
                if (str3 == null) {
                    str3 = h6;
                    for (i6 = 0; i6 < h6.length(); i6 = i7) {
                        int e = X4.d.e(i6, h6, "=,;");
                        String trim = h6.substring(i6, e).trim();
                        if (e != h6.length() && h6.charAt(e) != ',' && h6.charAt(e) != ';') {
                            while (true) {
                                e++;
                                if (e >= h6.length() || ((charAt = h6.charAt(e)) != ' ' && charAt != '\t')) {
                                    break;
                                }
                            }
                            if (e < h6.length() && h6.charAt(e) == '\"') {
                                int i13 = e + 1;
                                int e4 = X4.d.e(i13, h6, "\"");
                                str2 = h6.substring(i13, e4);
                                i7 = e4 + 1;
                            } else {
                                i7 = X4.d.e(e, h6, ",;");
                                str2 = h6.substring(e, i7).trim();
                            }
                        } else {
                            i7 = e + 1;
                            str2 = null;
                        }
                        if ("no-cache".equalsIgnoreCase(trim)) {
                            z6 = true;
                        } else if ("no-store".equalsIgnoreCase(trim)) {
                            z7 = true;
                        } else if ("max-age".equalsIgnoreCase(trim)) {
                            i9 = X4.d.c(-1, str2);
                        } else if ("s-maxage".equalsIgnoreCase(trim)) {
                            i10 = X4.d.c(-1, str2);
                        } else if ("private".equalsIgnoreCase(trim)) {
                            z8 = true;
                        } else if ("public".equalsIgnoreCase(trim)) {
                            z9 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(trim)) {
                            z10 = true;
                        } else if ("max-stale".equalsIgnoreCase(trim)) {
                            i11 = X4.d.c(Integer.MAX_VALUE, str2);
                        } else if ("min-fresh".equalsIgnoreCase(trim)) {
                            i12 = X4.d.c(-1, str2);
                        } else if ("only-if-cached".equalsIgnoreCase(trim)) {
                            z11 = true;
                        } else if ("no-transform".equalsIgnoreCase(trim)) {
                            z12 = true;
                        } else if ("immutable".equalsIgnoreCase(trim)) {
                            z13 = true;
                        }
                    }
                    i8++;
                    pVar2 = pVar;
                }
            } else if (!d6.equalsIgnoreCase("Pragma")) {
                i8++;
                pVar2 = pVar;
            }
            z5 = false;
            while (i6 < h6.length()) {
            }
            i8++;
            pVar2 = pVar;
        }
        if (!z5) {
            str = null;
        } else {
            str = str3;
        }
        return new C0123d(z6, z7, i9, i10, z8, z9, z10, i11, i12, z11, z12, z13, str);
    }

    public final String toString() {
        String sb;
        String str = this.f3392m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f3382a) {
            sb2.append("no-cache, ");
        }
        if (this.f3383b) {
            sb2.append("no-store, ");
        }
        int i6 = this.f3384c;
        if (i6 != -1) {
            sb2.append("max-age=");
            sb2.append(i6);
            sb2.append(", ");
        }
        int i7 = this.f3385d;
        if (i7 != -1) {
            sb2.append("s-maxage=");
            sb2.append(i7);
            sb2.append(", ");
        }
        if (this.e) {
            sb2.append("private, ");
        }
        if (this.f3386f) {
            sb2.append("public, ");
        }
        if (this.g) {
            sb2.append("must-revalidate, ");
        }
        int i8 = this.f3387h;
        if (i8 != -1) {
            sb2.append("max-stale=");
            sb2.append(i8);
            sb2.append(", ");
        }
        int i9 = this.f3388i;
        if (i9 != -1) {
            sb2.append("min-fresh=");
            sb2.append(i9);
            sb2.append(", ");
        }
        if (this.f3389j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f3390k) {
            sb2.append("no-transform, ");
        }
        if (this.f3391l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            sb = "";
        } else {
            sb2.delete(sb2.length() - 2, sb2.length());
            sb = sb2.toString();
        }
        this.f3392m = sb;
        return sb;
    }

    public C0123d(C0122c c0122c) {
        this.f3382a = c0122c.f3379a;
        this.f3383b = false;
        this.f3384c = -1;
        this.f3385d = -1;
        this.e = false;
        this.f3386f = false;
        this.g = false;
        this.f3387h = c0122c.f3380b;
        this.f3388i = -1;
        this.f3389j = c0122c.f3381c;
        this.f3390k = false;
        this.f3391l = false;
    }
}
