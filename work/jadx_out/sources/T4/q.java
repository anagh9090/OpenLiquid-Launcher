package T4;

import B1.C0017g;
import B1.C0031n;
import B1.C0035p;
import B1.C0053y0;
import B1.X0;
import B1.Y0;
import B1.b1;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.Rl;
import com.google.android.gms.internal.ads.U5;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3445a;

    /* renamed from: b, reason: collision with root package name */
    public String f3446b;

    /* renamed from: c, reason: collision with root package name */
    public int f3447c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3448d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f3449f;
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f3450h;

    /* renamed from: i, reason: collision with root package name */
    public Object f3451i;

    public q(Context context, String str, C0053y0 c0053y0, Rl rl) {
        this.f3445a = 1;
        this.f3450h = new BinderC1479ya();
        this.e = context;
        this.f3446b = str;
        this.f3449f = c0053y0;
        this.f3447c = 1;
        this.g = rl;
        this.f3451i = X0.f362k;
    }

    public r a() {
        if (this.f3446b != null) {
            if (((String) this.f3449f) != null) {
                return new r(this);
            }
            throw new IllegalStateException("host == null");
        }
        throw new IllegalStateException("scheme == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0220, code lost:
    
        if (r4 <= 65535) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(r rVar, String str) {
        char charAt;
        int i6;
        int i7;
        int i8;
        char c6;
        char c7;
        char c8;
        char c9;
        int i9;
        int g;
        char c10;
        String str2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String str3;
        char c11;
        boolean z5;
        ArrayList arrayList;
        char charAt2;
        String str4 = str;
        int q5 = U4.b.q(str4, 0, str4.length());
        int r5 = U4.b.r(str4, q5, str4.length());
        if (r5 - q5 >= 2 && (((charAt = str4.charAt(q5)) >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z'))) {
            int i15 = q5 + 1;
            while (true) {
                if (i15 >= r5) {
                    break;
                }
                char charAt3 = str4.charAt(i15);
                if ((charAt3 < 'a' || charAt3 > 'z') && ((charAt3 < 'A' || charAt3 > 'Z') && ((charAt3 < '0' || charAt3 > '9') && charAt3 != '+' && charAt3 != '-' && charAt3 != '.'))) {
                    if (charAt3 == ':') {
                        i6 = i15;
                    }
                } else {
                    i15++;
                }
            }
            if (i6 == -1) {
                if (str4.regionMatches(true, q5, "https:", 0, 6)) {
                    this.f3446b = "https";
                    q5 += 6;
                    str4 = str;
                } else {
                    str4 = str;
                    if (str4.regionMatches(true, q5, "http:", 0, 5)) {
                        this.f3446b = "http";
                        q5 += 5;
                    } else {
                        throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str4.substring(0, i6) + "'");
                    }
                }
            } else if (rVar != null) {
                this.f3446b = rVar.f3453a;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            i7 = q5;
            i8 = 0;
            while (true) {
                c6 = '/';
                c7 = '\\';
                if (i7 >= r5 || !((charAt2 = str4.charAt(i7)) == '\\' || charAt2 == '/')) {
                    break;
                }
                i8++;
                i7++;
            }
            ArrayList arrayList2 = (ArrayList) this.f3450h;
            c8 = '?';
            c9 = '#';
            if (i8 >= 2 && rVar != null && rVar.f3453a.equals(this.f3446b)) {
                this.f3448d = rVar.f();
                this.e = rVar.c();
                this.f3449f = rVar.f3456d;
                this.f3447c = rVar.e;
                arrayList2.clear();
                arrayList2.addAll(rVar.d());
                if (q5 == r5 || str4.charAt(q5) == '#') {
                    String e = rVar.e();
                    if (e != null) {
                        arrayList = r.j(r.a(e, 0, e.length(), " \"'<>#", true, false, true, true));
                    } else {
                        arrayList = null;
                    }
                    this.f3451i = arrayList;
                }
                str2 = str4;
            } else {
                i9 = q5 + i8;
                boolean z6 = false;
                boolean z7 = false;
                while (true) {
                    g = U4.b.g(i9, r5, str4, "@/\\?#");
                    if (g == r5) {
                        c10 = str4.charAt(g);
                    } else {
                        c10 = 65535;
                    }
                    if (c10 == 65535 || c10 == c9 || c10 == c6 || c10 == c7 || c10 == c8) {
                        break;
                    }
                    if (c10 != '@') {
                        str3 = str4;
                    } else {
                        if (!z6) {
                            int h6 = U4.b.h(str4, i9, g, ':');
                            String a6 = r.a(str, i9, h6, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                            if (z7) {
                                a6 = ((String) this.f3448d) + "%40" + a6;
                            }
                            this.f3448d = a6;
                            if (h6 != g) {
                                int i16 = h6 + 1;
                                i14 = g;
                                this.e = r.a(str, i16, i14, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                                z6 = true;
                            } else {
                                i14 = g;
                            }
                            str3 = str;
                            z7 = true;
                        } else {
                            i14 = g;
                            StringBuilder sb = new StringBuilder();
                            sb.append((String) this.e);
                            sb.append("%40");
                            str3 = str;
                            sb.append(r.a(str3, i9, i14, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true));
                            this.e = sb.toString();
                        }
                        i9 = i14 + 1;
                    }
                    str4 = str3;
                    c8 = '?';
                    c9 = '#';
                    c6 = '/';
                    c7 = '\\';
                }
                str2 = str4;
                int i17 = i9;
                i10 = i17;
                while (true) {
                    if (i10 < g) {
                        char charAt4 = str2.charAt(i10);
                        if (charAt4 != ':') {
                            if (charAt4 != '[') {
                                i10++;
                            }
                            do {
                                i10++;
                                if (i10 < g) {
                                }
                                i10++;
                            } while (str2.charAt(i10) != ']');
                            i10++;
                        } else {
                            i11 = i10;
                            break;
                        }
                    } else {
                        i11 = g;
                        break;
                    }
                }
                i12 = i11 + 1;
                if (i12 >= g) {
                    this.f3449f = U4.b.a(r.g(i17, i11, str2, false));
                    try {
                        i13 = Integer.parseInt(r.a(str2, i12, g, "", false, false, false, true));
                        if (i13 > 0) {
                        }
                    } catch (NumberFormatException unused) {
                    }
                    i13 = -1;
                    this.f3447c = i13;
                    if (i13 == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str2.substring(i12, g) + '\"');
                    }
                } else {
                    this.f3449f = U4.b.a(r.g(i17, i11, str2, false));
                    this.f3447c = r.b(this.f3446b);
                }
                if (((String) this.f3449f) == null) {
                    q5 = g;
                } else {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str2.substring(i17, i11) + '\"');
                }
            }
            int g5 = U4.b.g(q5, r5, str2, "?#");
            if (q5 != g5) {
                char charAt5 = str2.charAt(q5);
                if (charAt5 != '/' && charAt5 != '\\') {
                    arrayList2.set(arrayList2.size() - 1, "");
                } else {
                    arrayList2.clear();
                    arrayList2.add("");
                    q5++;
                }
                int i18 = q5;
                while (i18 < g5) {
                    int g6 = U4.b.g(i18, g5, str2, "/\\");
                    if (g6 < g5) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    String a7 = r.a(str2, i18, g6, " \"<>^`{}|/\\?#", true, false, false, true);
                    if (!a7.equals(".") && !a7.equalsIgnoreCase("%2e")) {
                        if (!a7.equals("..") && !a7.equalsIgnoreCase("%2e.") && !a7.equalsIgnoreCase(".%2e") && !a7.equalsIgnoreCase("%2e%2e")) {
                            if (((String) arrayList2.get(arrayList2.size() - 1)).isEmpty()) {
                                arrayList2.set(arrayList2.size() - 1, a7);
                            } else {
                                arrayList2.add(a7);
                            }
                            if (z5) {
                                arrayList2.add("");
                            }
                        } else if (((String) arrayList2.remove(arrayList2.size() - 1)).isEmpty() && !arrayList2.isEmpty()) {
                            arrayList2.set(arrayList2.size() - 1, "");
                        } else {
                            arrayList2.add("");
                        }
                    }
                    if (z5) {
                        g6++;
                    }
                    i18 = g6;
                }
            }
            if (g5 < r5 && str2.charAt(g5) == '?') {
                c11 = '#';
                int h7 = U4.b.h(str2, g5, r5, '#');
                this.f3451i = r.j(r.a(str2, g5 + 1, h7, " \"'<>#", true, false, true, true));
                g5 = h7;
            } else {
                c11 = '#';
            }
            if (g5 < r5 && str2.charAt(g5) == c11) {
                this.g = r.a(str2, g5 + 1, r5, "", true, false, false, false);
                return;
            }
            return;
        }
        i6 = -1;
        if (i6 == -1) {
        }
        i7 = q5;
        i8 = 0;
        while (true) {
            c6 = '/';
            c7 = '\\';
            if (i7 >= r5) {
                break;
            } else {
                break;
            }
            i8++;
            i7++;
        }
        ArrayList arrayList22 = (ArrayList) this.f3450h;
        c8 = '?';
        c9 = '#';
        if (i8 >= 2) {
        }
        i9 = q5 + i8;
        boolean z62 = false;
        boolean z72 = false;
        while (true) {
            g = U4.b.g(i9, r5, str4, "@/\\?#");
            if (g == r5) {
            }
            if (c10 == 65535) {
                break;
            } else {
                break;
            }
            str4 = str3;
            c8 = '?';
            c9 = '#';
            c6 = '/';
            c7 = '\\';
        }
        str2 = str4;
        int i172 = i9;
        i10 = i172;
        while (true) {
            if (i10 < g) {
            }
            i10++;
        }
        i12 = i11 + 1;
        if (i12 >= g) {
        }
        if (((String) this.f3449f) == null) {
        }
    }

    public void c() {
        C0053y0 c0053y0 = (C0053y0) this.f3449f;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            Y0 b2 = Y0.b();
            C0031n c0031n = C0035p.f435f.f437b;
            Context context = (Context) this.e;
            String str = this.f3446b;
            BinderC1479ya binderC1479ya = (BinderC1479ya) this.f3450h;
            c0031n.getClass();
            B1.J j6 = (B1.J) new C0017g(c0031n, context, b2, str, binderC1479ya).d(context, false);
            this.f3448d = j6;
            if (j6 != null) {
                int i6 = this.f3447c;
                if (i6 != 3) {
                    j6.b2(new b1(i6));
                }
                c0053y0.f462j = currentTimeMillis;
                ((B1.J) this.f3448d).k3(new U5((Rl) this.g, this.f3446b));
                B1.J j7 = (B1.J) this.f3448d;
                X0 x02 = (X0) this.f3451i;
                Context context2 = (Context) this.e;
                x02.getClass();
                j7.W2(X0.a(context2, c0053y0));
            }
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    public String toString() {
        switch (this.f3445a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                String str = this.f3446b;
                if (str != null) {
                    sb.append(str);
                    sb.append("://");
                } else {
                    sb.append("//");
                }
                if (!((String) this.f3448d).isEmpty() || !((String) this.e).isEmpty()) {
                    sb.append((String) this.f3448d);
                    if (!((String) this.e).isEmpty()) {
                        sb.append(':');
                        sb.append((String) this.e);
                    }
                    sb.append('@');
                }
                String str2 = (String) this.f3449f;
                if (str2 != null) {
                    if (str2.indexOf(58) != -1) {
                        sb.append('[');
                        sb.append((String) this.f3449f);
                        sb.append(']');
                    } else {
                        sb.append((String) this.f3449f);
                    }
                }
                int i6 = this.f3447c;
                if (i6 != -1 || this.f3446b != null) {
                    if (i6 == -1) {
                        i6 = r.b(this.f3446b);
                    }
                    String str3 = this.f3446b;
                    if (str3 == null || i6 != r.b(str3)) {
                        sb.append(':');
                        sb.append(i6);
                    }
                }
                ArrayList arrayList = (ArrayList) this.f3450h;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    sb.append('/');
                    sb.append((String) arrayList.get(i7));
                }
                if (((ArrayList) this.f3451i) != null) {
                    sb.append('?');
                    ArrayList arrayList2 = (ArrayList) this.f3451i;
                    int size2 = arrayList2.size();
                    for (int i8 = 0; i8 < size2; i8 += 2) {
                        String str4 = (String) arrayList2.get(i8);
                        String str5 = (String) arrayList2.get(i8 + 1);
                        if (i8 > 0) {
                            sb.append('&');
                        }
                        sb.append(str4);
                        if (str5 != null) {
                            sb.append('=');
                            sb.append(str5);
                        }
                    }
                }
                if (((String) this.g) != null) {
                    sb.append('#');
                    sb.append((String) this.g);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public q() {
        this.f3445a = 0;
        this.f3448d = "";
        this.e = "";
        this.f3447c = -1;
        ArrayList arrayList = new ArrayList();
        this.f3450h = arrayList;
        arrayList.add("");
    }
}
