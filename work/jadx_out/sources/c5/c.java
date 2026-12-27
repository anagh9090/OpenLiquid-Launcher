package c5;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* loaded from: classes.dex */
public final class c implements HostnameVerifier {

    /* renamed from: a, reason: collision with root package name */
    public static final c f6752a = new Object();

    public static ArrayList a(X509Certificate x509Certificate) {
        List b2 = b(x509Certificate, 7);
        List b6 = b(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(b6.size() + b2.size());
        arrayList.addAll(b2);
        arrayList.addAll(b6);
        return arrayList;
    }

    public static List b(X509Certificate x509Certificate, int i6) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.EMPTY_LIST;
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i6 && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[LOOP:1: B:14:0x003a->B:43:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(String str, X509Certificate x509Certificate) {
        boolean z5;
        String str2;
        int length;
        if (U4.b.f3594k.matcher(str).matches()) {
            List b2 = b(x509Certificate, 7);
            int size = b2.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (str.equalsIgnoreCase((String) b2.get(i6))) {
                    return true;
                }
            }
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        for (String str3 : b(x509Certificate, 2)) {
            if (lowerCase != null && lowerCase.length() != 0 && !lowerCase.startsWith(".") && !lowerCase.endsWith("..") && str3 != null && str3.length() != 0 && !str3.startsWith(".") && !str3.endsWith("..")) {
                if (!lowerCase.endsWith(".")) {
                    str2 = lowerCase.concat(".");
                } else {
                    str2 = lowerCase;
                }
                if (!str3.endsWith(".")) {
                    str3 = str3.concat(".");
                }
                String lowerCase2 = str3.toLowerCase(Locale.US);
                if (!lowerCase2.contains("*")) {
                    z5 = str2.equals(lowerCase2);
                } else if (lowerCase2.startsWith("*.") && lowerCase2.indexOf(42, 1) == -1 && str2.length() >= lowerCase2.length() && !"*.".equals(lowerCase2)) {
                    String substring = lowerCase2.substring(1);
                    if (str2.endsWith(substring) && ((length = str2.length() - substring.length()) <= 0 || str2.lastIndexOf(46, length - 1) == -1)) {
                        z5 = true;
                    }
                }
                if (!z5) {
                    return true;
                }
            }
            z5 = false;
            if (!z5) {
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            return c(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
