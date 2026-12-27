package T4;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final L f3439a;

    /* renamed from: b, reason: collision with root package name */
    public final C0127h f3440b;

    /* renamed from: c, reason: collision with root package name */
    public final List f3441c;

    /* renamed from: d, reason: collision with root package name */
    public final List f3442d;

    public n(L l2, C0127h c0127h, List list, List list2) {
        this.f3439a = l2;
        this.f3440b = c0127h;
        this.f3441c = list;
        this.f3442d = list2;
    }

    public static n a(SSLSession sSLSession) {
        Certificate[] certificateArr;
        List list;
        List list2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite != null) {
            if (!"SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
                C0127h a6 = C0127h.a(cipherSuite);
                String protocol = sSLSession.getProtocol();
                if (protocol != null) {
                    if (!"NONE".equals(protocol)) {
                        L a7 = L.a(protocol);
                        try {
                            certificateArr = sSLSession.getPeerCertificates();
                        } catch (SSLPeerUnverifiedException unused) {
                            certificateArr = null;
                        }
                        if (certificateArr != null) {
                            list = U4.b.k(certificateArr);
                        } else {
                            list = Collections.EMPTY_LIST;
                        }
                        Certificate[] localCertificates = sSLSession.getLocalCertificates();
                        if (localCertificates != null) {
                            list2 = U4.b.k(localCertificates);
                        } else {
                            list2 = Collections.EMPTY_LIST;
                        }
                        return new n(a7, a6, list, list2);
                    }
                    throw new IOException("tlsVersion == NONE");
                }
                throw new IllegalStateException("tlsVersion == null");
            }
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        throw new IllegalStateException("cipherSuite == null");
    }

    public static ArrayList b(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Certificate certificate = (Certificate) it.next();
            if (certificate instanceof X509Certificate) {
                arrayList.add(String.valueOf(((X509Certificate) certificate).getSubjectDN()));
            } else {
                arrayList.add(certificate.getType());
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (!this.f3439a.equals(nVar.f3439a) || !this.f3440b.equals(nVar.f3440b) || !this.f3441c.equals(nVar.f3441c) || !this.f3442d.equals(nVar.f3442d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f3442d.hashCode() + ((this.f3441c.hashCode() + ((this.f3440b.hashCode() + ((this.f3439a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Handshake{tlsVersion=" + this.f3439a + " cipherSuite=" + this.f3440b + " peerCertificates=" + b(this.f3441c) + " localCertificates=" + b(this.f3442d) + '}';
    }
}
