package Z4;

import com.google.android.gms.internal.ads.Up;
import java.util.Locale;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final d5.i f4394d = d5.i.c(":");
    public static final d5.i e = d5.i.c(":status");

    /* renamed from: f, reason: collision with root package name */
    public static final d5.i f4395f = d5.i.c(":method");
    public static final d5.i g = d5.i.c(":path");

    /* renamed from: h, reason: collision with root package name */
    public static final d5.i f4396h = d5.i.c(":scheme");

    /* renamed from: i, reason: collision with root package name */
    public static final d5.i f4397i = d5.i.c(":authority");

    /* renamed from: a, reason: collision with root package name */
    public final d5.i f4398a;

    /* renamed from: b, reason: collision with root package name */
    public final d5.i f4399b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4400c;

    public b(String str, String str2) {
        this(d5.i.c(str), d5.i.c(str2));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f4398a.equals(bVar.f4398a) && this.f4399b.equals(bVar.f4399b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4399b.hashCode() + ((this.f4398a.hashCode() + 527) * 31);
    }

    public final String toString() {
        String l2 = this.f4398a.l();
        String l5 = this.f4399b.l();
        byte[] bArr = U4.b.f3586a;
        Locale locale = Locale.US;
        return Up.o(l2, ": ", l5);
    }

    public b(d5.i iVar, String str) {
        this(iVar, d5.i.c(str));
    }

    public b(d5.i iVar, d5.i iVar2) {
        this.f4398a = iVar;
        this.f4399b = iVar2;
        this.f4400c = iVar2.i() + iVar.i() + 32;
    }
}
