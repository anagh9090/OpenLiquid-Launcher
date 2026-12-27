package J0;

import android.content.Context;
import com.google.android.gms.internal.ads.C0866kc;
import com.google.android.gms.internal.ads.DD;
import com.google.android.gms.internal.ads.ED;
import com.google.android.gms.internal.ads.InterfaceC1531zi;
import com.google.android.gms.internal.ads.Ul;

/* loaded from: classes.dex */
public final class n implements InterfaceC1531zi, Ul, e2.b {

    /* renamed from: m, reason: collision with root package name */
    public static n f1770m;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1771k;

    /* renamed from: l, reason: collision with root package name */
    public int f1772l;

    public static synchronized n c() {
        n nVar;
        synchronized (n.class) {
            try {
                if (f1770m == null) {
                    f1770m = new n(3, 0);
                }
                nVar = f1770m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVar;
    }

    public static String e(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public void a(Throwable... thArr) {
        if (this.f1772l <= 3 && thArr.length >= 1) {
            Throwable th = thArr[0];
        }
    }

    public void b(Throwable... thArr) {
        if (this.f1772l <= 6 && thArr.length >= 1) {
            Throwable th = thArr[0];
        }
    }

    public void d(Throwable... thArr) {
        if (this.f1772l <= 4 && thArr.length >= 1) {
            Throwable th = thArr[0];
        }
    }

    public void f(Throwable... thArr) {
        if (this.f1772l <= 5 && thArr.length >= 1) {
            Throwable th = thArr[0];
        }
    }

    @Override // e2.b
    public int g(Context context, String str) {
        return this.f1772l;
    }

    public int h() {
        int i6 = this.f1772l;
        if (i6 != 2) {
            if (i6 != 5) {
                if (i6 != 29) {
                    if (i6 != 42) {
                        if (i6 != 22) {
                            if (i6 != 23) {
                                return 0;
                            }
                            return 15;
                        }
                        return 1073741824;
                    }
                    return 16;
                }
                return 12;
            }
            return 11;
        }
        return 10;
    }

    @Override // e2.b
    public int j(Context context, String str, boolean z5) {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        switch (this.f1771k) {
            case 4:
                ((D1.j) obj).U2(this.f1772l);
                return;
            case 5:
            case 6:
            default:
                ((ED) obj).l(this.f1772l);
                return;
            case 7:
                ((ED) obj).j0(this.f1772l);
                return;
            case 8:
                ((ED) obj).z(this.f1772l);
                return;
        }
    }

    public /* synthetic */ n(int i6, int i7) {
        this.f1771k = i7;
        this.f1772l = i6;
    }

    public /* synthetic */ n(n nVar) {
        this.f1771k = 6;
        this.f1772l = nVar.f1772l;
    }

    public /* synthetic */ n(DD dd, int i6) {
        this.f1771k = 8;
        this.f1772l = i6;
    }

    public /* synthetic */ n(DD dd, int i6, long j6) {
        this.f1771k = 7;
        this.f1772l = i6;
    }

    public /* synthetic */ n(DD dd, int i6, C0866kc c0866kc, C0866kc c0866kc2) {
        this.f1771k = 9;
        this.f1772l = i6;
    }
}
