package T4;

/* loaded from: classes.dex */
public enum L {
    f3362l("TLSv1.3"),
    f3363m("TLSv1.2"),
    f3364n("TLSv1.1"),
    f3365o("TLSv1"),
    f3366p("SSLv3");


    /* renamed from: k, reason: collision with root package name */
    public final String f3368k;

    L(String str) {
        this.f3368k = str;
    }

    public static L a(String str) {
        str.getClass();
        char c6 = 65535;
        switch (str.hashCode()) {
            case -503070503:
                if (str.equals("TLSv1.1")) {
                    c6 = 0;
                    break;
                }
                break;
            case -503070502:
                if (str.equals("TLSv1.2")) {
                    c6 = 1;
                    break;
                }
                break;
            case -503070501:
                if (str.equals("TLSv1.3")) {
                    c6 = 2;
                    break;
                }
                break;
            case 79201641:
                if (str.equals("SSLv3")) {
                    c6 = 3;
                    break;
                }
                break;
            case 79923350:
                if (str.equals("TLSv1")) {
                    c6 = 4;
                    break;
                }
                break;
        }
        switch (c6) {
            case 0:
                return f3364n;
            case 1:
                return f3363m;
            case 2:
                return f3362l;
            case 3:
                return f3366p;
            case 4:
                return f3365o;
            default:
                throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
        }
    }
}
