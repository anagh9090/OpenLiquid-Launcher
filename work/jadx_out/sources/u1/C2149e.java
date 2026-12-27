package u1;

import com.google.android.gms.internal.ads.Up;
import com.luutinhit.launcher6.Launcher;

/* renamed from: u1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2149e {

    /* renamed from: h, reason: collision with root package name */
    public static final C2149e f24265h = new C2149e("320x50_mb", 320, 50);

    /* renamed from: i, reason: collision with root package name */
    public static final C2149e f24266i;

    /* renamed from: j, reason: collision with root package name */
    public static final C2149e f24267j;

    /* renamed from: a, reason: collision with root package name */
    public final int f24268a;

    /* renamed from: b, reason: collision with root package name */
    public final int f24269b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24270c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f24271d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f24272f;
    public int g;

    static {
        new C2149e("468x60_as", 468, 60);
        new C2149e("320x100_as", 320, 100);
        new C2149e("728x90_as", 728, 90);
        new C2149e("300x250_as", Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT, 250);
        new C2149e("160x600_as", 160, 600);
        new C2149e("smart_banner", -1, -2);
        f24266i = new C2149e("fluid", -3, -4);
        f24267j = new C2149e("invalid", 0, 0);
        new C2149e("50x50_mb", 50, 50);
        new C2149e("search_v2", -3, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2149e(int i6, int i7) {
        this(r0 + "x" + (i7 == -2 ? "AUTO" : String.valueOf(i7)) + "_as", i6, i7);
        String valueOf;
        if (i6 == -1) {
            valueOf = "FULL";
        } else {
            valueOf = String.valueOf(i6);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2149e)) {
            return false;
        }
        C2149e c2149e = (C2149e) obj;
        if (this.f24268a != c2149e.f24268a || this.f24269b != c2149e.f24269b || !this.f24270c.equals(c2149e.f24270c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f24270c.hashCode();
    }

    public final String toString() {
        return this.f24270c;
    }

    public C2149e(String str, int i6, int i7) {
        if (i6 < 0 && i6 != -1 && i6 != -3) {
            throw new IllegalArgumentException(Up.j(i6, "Invalid width for AdSize: "));
        }
        if (i7 < 0 && i7 != -2 && i7 != -4) {
            throw new IllegalArgumentException(Up.j(i7, "Invalid height for AdSize: "));
        }
        this.f24268a = i6;
        this.f24269b = i7;
        this.f24270c = str;
    }
}
