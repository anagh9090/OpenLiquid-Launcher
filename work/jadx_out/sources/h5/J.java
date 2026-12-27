package h5;

import B1.C0031n;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: l, reason: collision with root package name */
    public static final char[] f21713l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f21714m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: a, reason: collision with root package name */
    public final String f21715a;

    /* renamed from: b, reason: collision with root package name */
    public final T4.r f21716b;

    /* renamed from: c, reason: collision with root package name */
    public String f21717c;

    /* renamed from: d, reason: collision with root package name */
    public T4.q f21718d;
    public final C0031n e = new C0031n(2);

    /* renamed from: f, reason: collision with root package name */
    public final T4.o f21719f;
    public T4.t g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f21720h;

    /* renamed from: i, reason: collision with root package name */
    public final g2.e f21721i;

    /* renamed from: j, reason: collision with root package name */
    public final g2.g f21722j;

    /* renamed from: k, reason: collision with root package name */
    public T4.E f21723k;

    public J(String str, T4.r rVar, String str2, T4.p pVar, T4.t tVar, boolean z5, boolean z6, boolean z7) {
        this.f21715a = str;
        this.f21716b = rVar;
        this.f21717c = str2;
        this.g = tVar;
        this.f21720h = z5;
        if (pVar != null) {
            this.f21719f = pVar.e();
        } else {
            this.f21719f = new T4.o(0);
        }
        if (z6) {
            this.f21722j = new g2.g(7);
            return;
        }
        if (z7) {
            g2.e eVar = new g2.e(8);
            this.f21721i = eVar;
            T4.t tVar2 = T4.v.f3466f;
            if (tVar2 != null) {
                if (tVar2.f3462b.equals("multipart")) {
                    eVar.f21498m = tVar2;
                    return;
                } else {
                    throw new IllegalArgumentException("multipart != " + tVar2);
                }
            }
            throw new NullPointerException("type == null");
        }
    }

    public final void a(String str, String str2, boolean z5) {
        g2.g gVar = this.f21722j;
        if (z5) {
            gVar.getClass();
            if (str != null) {
                ((ArrayList) gVar.f21504l).add(T4.r.a(str, 0, str.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true));
                ((ArrayList) gVar.f21505m).add(T4.r.a(str2, 0, str2.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true));
                return;
            }
            throw new NullPointerException("name == null");
        }
        gVar.getClass();
        if (str != null) {
            ((ArrayList) gVar.f21504l).add(T4.r.a(str, 0, str.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true));
            ((ArrayList) gVar.f21505m).add(T4.r.a(str2, 0, str2.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true));
            return;
        }
        throw new NullPointerException("name == null");
    }

    public final void b(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.g = T4.t.a(str2);
                return;
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Malformed content type: " + str2, e);
            }
        }
        T4.o oVar = this.f21719f;
        oVar.getClass();
        T4.p.a(str);
        T4.p.b(str2, str);
        oVar.a(str, str2);
    }

    public final void c(T4.p pVar, T4.E e) {
        g2.e eVar = this.f21721i;
        eVar.getClass();
        if (e != null) {
            if (pVar.c("Content-Type") == null) {
                if (pVar.c("Content-Length") == null) {
                    ((ArrayList) eVar.f21499n).add(new T4.u(pVar, e));
                    return;
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        throw new NullPointerException("body == null");
    }

    public final void d(String str, String str2, boolean z5) {
        T4.q qVar;
        String str3 = this.f21717c;
        String str4 = null;
        if (str3 != null) {
            T4.r rVar = this.f21716b;
            rVar.getClass();
            try {
                qVar = new T4.q();
                qVar.b(rVar, str3);
            } catch (IllegalArgumentException unused) {
                qVar = null;
            }
            this.f21718d = qVar;
            if (qVar != null) {
                this.f21717c = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + rVar + ", Relative: " + this.f21717c);
            }
        }
        if (z5) {
            T4.q qVar2 = this.f21718d;
            if (str != null) {
                if (((ArrayList) qVar2.f3451i) == null) {
                    qVar2.f3451i = new ArrayList();
                }
                ((ArrayList) qVar2.f3451i).add(T4.r.a(str, 0, str.length(), " \"'<>#&=", true, false, true, true));
                ArrayList arrayList = (ArrayList) qVar2.f3451i;
                if (str2 != null) {
                    str4 = T4.r.a(str2, 0, str2.length(), " \"'<>#&=", true, false, true, true);
                }
                arrayList.add(str4);
                return;
            }
            qVar2.getClass();
            throw new NullPointerException("encodedName == null");
        }
        T4.q qVar3 = this.f21718d;
        if (str != null) {
            if (((ArrayList) qVar3.f3451i) == null) {
                qVar3.f3451i = new ArrayList();
            }
            ((ArrayList) qVar3.f3451i).add(T4.r.a(str, 0, str.length(), " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
            ArrayList arrayList2 = (ArrayList) qVar3.f3451i;
            if (str2 != null) {
                str4 = T4.r.a(str2, 0, str2.length(), " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true);
            }
            arrayList2.add(str4);
            return;
        }
        qVar3.getClass();
        throw new NullPointerException("name == null");
    }
}
